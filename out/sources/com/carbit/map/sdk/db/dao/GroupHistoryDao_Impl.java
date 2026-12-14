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
import com.carbit.group.bean.JoinType;
import com.carbit.map.sdk.db.entity.GroupHistoryEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class GroupHistoryDao_Impl implements GroupHistoryDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<GroupHistoryEntity> __deletionAdapterOfGroupHistoryEntity;
    private final EntityInsertionAdapter<GroupHistoryEntity> __insertionAdapterOfGroupHistoryEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfUpdateName;
    private final SharedSQLiteStatement __preparedStmtOfUpdatePassword;

    /* JADX INFO: renamed from: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl$13, reason: invalid class name */
    static /* synthetic */ class AnonymousClass13 {
        static final /* synthetic */ int[] $SwitchMap$com$carbit$group$bean$JoinType;

        static {
            int[] iArr = new int[JoinType.values().length];
            $SwitchMap$com$carbit$group$bean$JoinType = iArr;
            try {
                iArr[JoinType.ALLIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$carbit$group$bean$JoinType[JoinType.NEEDPASSWD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public GroupHistoryDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfGroupHistoryEntity = new EntityInsertionAdapter<GroupHistoryEntity>(roomDatabase) { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `group_history` (`id`,`name`,`joinType`,`password`,`time`) VALUES (?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, GroupHistoryEntity groupHistoryEntity) {
                supportSQLiteStatement.bindLong(1, groupHistoryEntity.getId());
                if (groupHistoryEntity.getName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, groupHistoryEntity.getName());
                }
                if (groupHistoryEntity.getJoinType() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, GroupHistoryDao_Impl.this.__JoinType_enumToString(groupHistoryEntity.getJoinType()));
                }
                if (groupHistoryEntity.getPassword() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, groupHistoryEntity.getPassword());
                }
                supportSQLiteStatement.bindLong(5, groupHistoryEntity.getTime());
            }
        };
        this.__deletionAdapterOfGroupHistoryEntity = new EntityDeletionOrUpdateAdapter<GroupHistoryEntity>(roomDatabase) { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `group_history` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, GroupHistoryEntity groupHistoryEntity) {
                supportSQLiteStatement.bindLong(1, groupHistoryEntity.getId());
            }
        };
        this.__preparedStmtOfUpdateName = new SharedSQLiteStatement(roomDatabase) { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "Update group_history Set name = ? Where id = ?";
            }
        };
        this.__preparedStmtOfUpdatePassword = new SharedSQLiteStatement(roomDatabase) { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "Update group_history Set joinType = ?, password = ? Where id = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(roomDatabase) { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from group_history";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String __JoinType_enumToString(JoinType joinType) {
        if (joinType == null) {
            return null;
        }
        int i7 = AnonymousClass13.$SwitchMap$com$carbit$group$bean$JoinType[joinType.ordinal()];
        if (i7 == 1) {
            return "ALLIN";
        }
        if (i7 == 2) {
            return "NEEDPASSWD";
        }
        throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + joinType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JoinType __JoinType_stringToEnum(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("NEEDPASSWD")) {
            return JoinType.NEEDPASSWD;
        }
        if (str.equals("ALLIN")) {
            return JoinType.ALLIN;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + str);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.carbit.map.sdk.db.dao.GroupHistoryDao
    public Object countAll(Continuation<? super Integer> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select count(*) from group_history", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<Integer>() { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.12
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer numValueOf = null;
                Cursor cursorQuery = DBUtil.query(GroupHistoryDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(0));
                    }
                    return numValueOf;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.GroupHistoryDao
    public Object delete(final GroupHistoryEntity[] groupHistoryEntityArr, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.7
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                GroupHistoryDao_Impl.this.__db.beginTransaction();
                try {
                    GroupHistoryDao_Impl.this.__deletionAdapterOfGroupHistoryEntity.handleMultiple(groupHistoryEntityArr);
                    GroupHistoryDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f48771a;
                } finally {
                    GroupHistoryDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.GroupHistoryDao
    public Object deleteAll(Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.10
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = GroupHistoryDao_Impl.this.__preparedStmtOfDeleteAll.acquire();
                GroupHistoryDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    GroupHistoryDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f48771a;
                } finally {
                    GroupHistoryDao_Impl.this.__db.endTransaction();
                    GroupHistoryDao_Impl.this.__preparedStmtOfDeleteAll.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.GroupHistoryDao
    public Object insert(final GroupHistoryEntity[] groupHistoryEntityArr, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.6
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                GroupHistoryDao_Impl.this.__db.beginTransaction();
                try {
                    GroupHistoryDao_Impl.this.__insertionAdapterOfGroupHistoryEntity.insert((Object[]) groupHistoryEntityArr);
                    GroupHistoryDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f48771a;
                } finally {
                    GroupHistoryDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.GroupHistoryDao
    public Object selectAll(Continuation<? super List<GroupHistoryEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from group_history order by time desc", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<List<GroupHistoryEntity>>() { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.11
            @Override // java.util.concurrent.Callable
            public List<GroupHistoryEntity> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(GroupHistoryDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "joinType");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "password");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new GroupHistoryEntity(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), GroupHistoryDao_Impl.this.__JoinType_stringToEnum(cursorQuery.getString(columnIndexOrThrow3)), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getLong(columnIndexOrThrow5)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.GroupHistoryDao
    public Object updateName(final long j7, final String str, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.8
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = GroupHistoryDao_Impl.this.__preparedStmtOfUpdateName.acquire();
                String str2 = str;
                if (str2 == null) {
                    supportSQLiteStatementAcquire.bindNull(1);
                } else {
                    supportSQLiteStatementAcquire.bindString(1, str2);
                }
                supportSQLiteStatementAcquire.bindLong(2, j7);
                GroupHistoryDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    GroupHistoryDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f48771a;
                } finally {
                    GroupHistoryDao_Impl.this.__db.endTransaction();
                    GroupHistoryDao_Impl.this.__preparedStmtOfUpdateName.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.carbit.map.sdk.db.dao.GroupHistoryDao
    public Object updatePassword(final long j7, final JoinType joinType, final String str, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.carbit.map.sdk.db.dao.GroupHistoryDao_Impl.9
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = GroupHistoryDao_Impl.this.__preparedStmtOfUpdatePassword.acquire();
                JoinType joinType2 = joinType;
                if (joinType2 == null) {
                    supportSQLiteStatementAcquire.bindNull(1);
                } else {
                    supportSQLiteStatementAcquire.bindString(1, GroupHistoryDao_Impl.this.__JoinType_enumToString(joinType2));
                }
                String str2 = str;
                if (str2 == null) {
                    supportSQLiteStatementAcquire.bindNull(2);
                } else {
                    supportSQLiteStatementAcquire.bindString(2, str2);
                }
                supportSQLiteStatementAcquire.bindLong(3, j7);
                GroupHistoryDao_Impl.this.__db.beginTransaction();
                try {
                    supportSQLiteStatementAcquire.executeUpdateDelete();
                    GroupHistoryDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f48771a;
                } finally {
                    GroupHistoryDao_Impl.this.__db.endTransaction();
                    GroupHistoryDao_Impl.this.__preparedStmtOfUpdatePassword.release(supportSQLiteStatementAcquire);
                }
            }
        }, continuation);
    }
}
