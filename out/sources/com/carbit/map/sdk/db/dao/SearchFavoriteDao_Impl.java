package com.carbit.map.sdk.db.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.carbit.map.sdk.db.entity.SearchFavoriteEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class SearchFavoriteDao_Impl implements SearchFavoriteDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<SearchFavoriteEntity> __deletionAdapterOfSearchFavoriteEntity;
    private final EntityInsertionAdapter<SearchFavoriteEntity> __insertionAdapterOfSearchFavoriteEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<SearchFavoriteEntity> __updateAdapterOfSearchFavoriteEntity;

    public SearchFavoriteDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfSearchFavoriteEntity = new EntityInsertionAdapter<SearchFavoriteEntity>(roomDatabase) { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `search_favorite` (`id`,`time`,`data`) VALUES (?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SearchFavoriteEntity searchFavoriteEntity) {
                if (searchFavoriteEntity.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, searchFavoriteEntity.getId());
                }
                supportSQLiteStatement.bindLong(2, searchFavoriteEntity.getTime());
                if (searchFavoriteEntity.getData() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, searchFavoriteEntity.getData());
                }
            }
        };
        this.__deletionAdapterOfSearchFavoriteEntity = new EntityDeletionOrUpdateAdapter<SearchFavoriteEntity>(roomDatabase) { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `search_favorite` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SearchFavoriteEntity searchFavoriteEntity) {
                if (searchFavoriteEntity.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, searchFavoriteEntity.getId());
                }
            }
        };
        this.__updateAdapterOfSearchFavoriteEntity = new EntityDeletionOrUpdateAdapter<SearchFavoriteEntity>(roomDatabase) { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `search_favorite` SET `id` = ?,`time` = ?,`data` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, SearchFavoriteEntity searchFavoriteEntity) {
                if (searchFavoriteEntity.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, searchFavoriteEntity.getId());
                }
                supportSQLiteStatement.bindLong(2, searchFavoriteEntity.getTime());
                if (searchFavoriteEntity.getData() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, searchFavoriteEntity.getData());
                }
                if (searchFavoriteEntity.getId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, searchFavoriteEntity.getId());
                }
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(roomDatabase) { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from search_favorite";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.carbit.map.sdk.db.dao.SearchFavoriteDao
    public Object delete(final SearchFavoriteEntity[] searchFavoriteEntityArr, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.6
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SearchFavoriteDao_Impl.this.__db.beginTransaction();
                try {
                    SearchFavoriteDao_Impl.this.__deletionAdapterOfSearchFavoriteEntity.handleMultiple(searchFavoriteEntityArr);
                    SearchFavoriteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f48771a;
                } finally {
                    SearchFavoriteDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.SearchFavoriteDao
    public Object deleteAll(Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.8
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = SearchFavoriteDao_Impl.this.__preparedStmtOfDeleteAll.acquire();
                SearchFavoriteDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    SearchFavoriteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f48771a;
                } finally {
                    SearchFavoriteDao_Impl.this.__db.endTransaction();
                    SearchFavoriteDao_Impl.this.__preparedStmtOfDeleteAll.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.SearchFavoriteDao
    public Object insert(final SearchFavoriteEntity[] searchFavoriteEntityArr, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.5
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SearchFavoriteDao_Impl.this.__db.beginTransaction();
                try {
                    SearchFavoriteDao_Impl.this.__insertionAdapterOfSearchFavoriteEntity.insert((Object[]) searchFavoriteEntityArr);
                    SearchFavoriteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f48771a;
                } finally {
                    SearchFavoriteDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.SearchFavoriteDao
    public Object selectAll(Continuation<? super List<SearchFavoriteEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from search_favorite order by time desc", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<List<SearchFavoriteEntity>>() { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.9
            @Override // java.util.concurrent.Callable
            public List<SearchFavoriteEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(SearchFavoriteDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new SearchFavoriteEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.SearchFavoriteDao
    public Object selectFromId(String str, Continuation<? super List<SearchFavoriteEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from search_favorite where id = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<List<SearchFavoriteEntity>>() { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.10
            @Override // java.util.concurrent.Callable
            public List<SearchFavoriteEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(SearchFavoriteDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new SearchFavoriteEntity(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.SearchFavoriteDao
    public Object update(final SearchFavoriteEntity[] searchFavoriteEntityArr, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.carbit.map.sdk.db.dao.SearchFavoriteDao_Impl.7
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SearchFavoriteDao_Impl.this.__db.beginTransaction();
                try {
                    SearchFavoriteDao_Impl.this.__updateAdapterOfSearchFavoriteEntity.handleMultiple(searchFavoriteEntityArr);
                    SearchFavoriteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f48771a;
                } finally {
                    SearchFavoriteDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }
}
