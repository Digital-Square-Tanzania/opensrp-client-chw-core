package org.smartregister.chw.core.fragment;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import org.junit.Test;
import org.robolectric.util.ReflectionHelpers;
import org.smartregister.chw.core.BaseUnitTest;
import org.smartregister.commonregistry.CommonRepository;
import org.smartregister.cursoradapter.RecyclerViewPaginatedAdapter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class CoreMalariaRegisterQueryTest extends BaseUnitTest {
    @Test
    public void searchAndCountUseTheSameApostropheSafeCondition() {
        CommonRepository repository = mock(CommonRepository.class);
        RecyclerViewPaginatedAdapter adapter = mock(RecyclerViewPaginatedAdapter.class);
        when(adapter.getCurrentlimit()).thenReturn(20);
        TestFragment fragment = new TestFragment(repository, adapter);
        fragment.filters = "O'Neil";

        try (SQLiteDatabase database = SQLiteDatabase.create(null)) {
            database.execSQL("CREATE TABLE ec_family_member (id, first_name, middle_name, last_name, unique_id)");
            database.execSQL("INSERT INTO ec_family_member (id, last_name) VALUES (?, ?)", new String[]{"matched", "O'Neil"});
            database.execSQL("INSERT INTO ec_family_member (id, last_name) VALUES (?, ?)", new String[]{"other", "Kariuki"});
            when(repository.rawCustomQueryForAdapter(anyString())).thenAnswer(call -> database.rawQuery(call.getArgument(0), null));

            String query = ReflectionHelpers.callInstanceMethod(fragment, "defaultFilterAndSortQuery");
            try (Cursor cursor = database.rawQuery(query, null)) {
                assertEquals(1, cursor.getCount());
                assertTrue(cursor.moveToFirst());
                assertEquals("matched", cursor.getString(0));
            }

            fragment.countExecute();
            verify(adapter).setTotalcount(1);
        }
    }

    private static class TestFragment extends CoreMalariaRegisterFragment {
        private final CommonRepository repository;

        TestFragment(CommonRepository repository, RecyclerViewPaginatedAdapter adapter) {
            this.repository = repository;
            clientAdapter = adapter;
            mainSelect = "SELECT id AS _id FROM ec_family_member WHERE id IS NOT NULL";
            Sortqueries = "id";
        }

        @Override
        public CommonRepository commonRepository() {
            return repository;
        }
    }
}
