package org.smartregister.chw.core;

import android.app.Application;
import android.database.Cursor;
import android.os.Build;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.util.ReflectionHelpers;
import org.smartregister.chw.core.utils.CoreConstants;
import org.smartregister.chw.hps.presenter.BaseHpsRegisterFragmentPresenter;
import org.smartregister.commonregistry.CommonRepository;
import org.smartregister.cursoradapter.RecyclerViewPaginatedAdapter;

import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(RobolectricTestRunner.class)
@Config(application = Application.class, sdk = Build.VERSION_CODES.P)
public class CoreHpsRegisterFragmentSearchTest {

    @Test
    public void householdSearchMatchesFamilyColumnsInListAndCount() {
        assertQueriesContain(CoreConstants.TABLE_NAME.HPS_HOUSEHOLD, CoreConstants.TABLE_NAME.FAMILY,
                "Tessa", "ec_family.first_name like '%Tessa%' or ec_family.last_name like '%Tessa%'"
                        + " or ec_family.unique_id like '%Tessa%'");
    }

    @Test
    public void householdSearchEscapesApostrophesInListAndCount() {
        assertQueriesContain(CoreConstants.TABLE_NAME.HPS_HOUSEHOLD, CoreConstants.TABLE_NAME.FAMILY,
                "O'Neil", "ec_family.first_name like '%O''Neil%' or ec_family.last_name like '%O''Neil%'"
                        + " or ec_family.unique_id like '%O''Neil%'");
    }

    @Test
    public void memberSearchEscapesApostrophesAndKeepsMiddleNameInListAndCount() {
        assertQueriesContain(CoreConstants.TABLE_NAME.HPS_MEMBERS, CoreConstants.TABLE_NAME.FAMILY_MEMBER,
                "O'Neil", "ec_family_member.first_name like '%O''Neil%' or ec_family_member.last_name like '%O''Neil%'"
                        + " or ec_family_member.middle_name like '%O''Neil%' or ec_family_member.unique_id like '%O''Neil%'");
    }

    private void assertQueriesContain(String registerTable, String searchTable, String search, String expectedSearch) {
        CoreHpsRegisterFragment fragment = spy(new CoreHpsRegisterFragment());
        CommonRepository repository = mock(CommonRepository.class);
        RecyclerViewPaginatedAdapter adapter = mock(RecyclerViewPaginatedAdapter.class);
        BaseHpsRegisterFragmentPresenter presenter = mock(BaseHpsRegisterFragmentPresenter.class);
        Cursor cursor = mock(Cursor.class);
        String mainCondition = registerTable + ".is_closed = 0";
        String mainSelect = "SELECT " + registerTable + ".id FROM " + registerTable
                + " INNER JOIN " + searchTable + " ON " + registerTable + ".base_entity_id = "
                + searchTable + ".base_entity_id WHERE " + mainCondition;
        ReflectionHelpers.setField(fragment, "tablename", registerTable);
        ReflectionHelpers.setField(fragment, "mainSelect", mainSelect);
        ReflectionHelpers.setField(fragment, "clientAdapter", adapter);
        ReflectionHelpers.setField(fragment, "filters", search);
        doReturn(presenter).when(fragment).presenter();
        doReturn(repository).when(fragment).commonRepository();
        when(presenter.getMainTable()).thenReturn(registerTable);
        when(presenter.getMainCondition()).thenReturn(mainCondition);
        when(adapter.getCurrentlimit()).thenReturn(20);
        when(repository.rawCustomQueryForAdapter(anyString())).thenReturn(cursor);

        String listQuery = ReflectionHelpers.callInstanceMethod(fragment, "defaultFilterAndSortQuery");
        fragment.countExecute();
        ArgumentCaptor<String> countQuery = ArgumentCaptor.forClass(String.class);
        verify(repository).rawCustomQueryForAdapter(countQuery.capture());

        String expectedCondition = mainCondition + " and (" + expectedSearch + ")";
        assertTrue(listQuery, listQuery.contains(expectedCondition));
        assertTrue(countQuery.getValue(), countQuery.getValue().contains(expectedCondition));
    }
}
