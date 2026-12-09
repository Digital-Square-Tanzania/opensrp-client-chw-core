package org.smartregister.chw.core.fragment;

import android.app.Application;
import android.os.Build;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.util.ReflectionHelpers;
import org.robolectric.util.ReflectionHelpers.ClassParameter;
import org.smartregister.chw.core.provider.CoreAllClientsRegisterQueryProvider;
import org.smartregister.commonregistry.CommonRepository;
import org.smartregister.cursoradapter.RecyclerViewPaginatedAdapter;

import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(application = Application.class, sdk = Build.VERSION_CODES.P)
public class CoreAllClientsRegisterSearchTest {
    private CoreAllClientsRegisterFragment fragment;
    private CommonRepository repository;

    @Before
    public void setUp() {
        fragment = Mockito.mock(CoreAllClientsRegisterFragment.class, Mockito.CALLS_REAL_METHODS);
        repository = Mockito.mock(CommonRepository.class);
        RecyclerViewPaginatedAdapter adapter = Mockito.mock(RecyclerViewPaginatedAdapter.class);
        Mockito.doReturn(repository).when(fragment).commonRepository();
        Mockito.when(repository.isFts()).thenReturn(true);
        Mockito.when(repository.findSearchIds(Mockito.anyString())).thenReturn(Collections.singletonList("person"));
        Mockito.when(adapter.getCurrentlimit()).thenReturn(20);
        ReflectionHelpers.setField(fragment, "clientAdapter", adapter);
        ReflectionHelpers.setField(fragment, "Sortqueries", "");
        fragment.setOpdRegisterQueryProvider(new CoreAllClientsRegisterQueryProvider() {
            @Override
            public String mainSelectWhereIDsIn() {
                return "SELECT id FROM clients WHERE id IN (%s)";
            }
        });
    }

    @Test
    public void searchesForNameContainingLikeAsText() {
        assertTrue(findSearchQuery("Malike Mwangi").contains("phrase MATCH 'Malike Mwangi*'"));
    }

    @Test
    public void keepsOrdinaryNameSearch() {
        assertTrue(findSearchQuery("Amina").contains("phrase MATCH 'Amina*'"));
    }

    @Test
    public void keepsBlankSearchBrowsing() {
        assertFalse(findSearchQuery("").contains("MATCH"));
    }

    @Test
    public void keepsLegacyHandlingForAnExplicitPrimarySelect() {
        ReflectionHelpers.setField(fragment, "mainSelect", "SELECT id FROM clients WHERE active = 1");
        fragment.filters = "AND visible = 1";

        String query = ReflectionHelpers.callInstanceMethod(fragment, "filterAndSortQuery");

        assertEquals("SELECT id FROM clients WHERE active = 1 AND visible = 1 LIMIT 0,20;", query);
        Mockito.verify(repository, Mockito.never()).findSearchIds(Mockito.anyString());
    }

    @Test
    public void requiresAnFtsEnabledRepository() {
        fragment.filters = "Malike Mwangi";
        Mockito.when(repository.isFts()).thenReturn(false);

        boolean valid = ReflectionHelpers.callInstanceMethod(fragment, "isValidFilterForFts",
                ClassParameter.from(CommonRepository.class, repository));

        assertFalse(valid);
    }

    private String findSearchQuery(String search) {
        fragment.filters = search;
        String query = ReflectionHelpers.callInstanceMethod(fragment, "filterAndSortQuery");
        assertEquals("SELECT id FROM clients WHERE id IN ('person')", query);
        ArgumentCaptor<String> searchQuery = ArgumentCaptor.forClass(String.class);
        Mockito.verify(repository).findSearchIds(searchQuery.capture());
        return searchQuery.getValue();
    }
}
