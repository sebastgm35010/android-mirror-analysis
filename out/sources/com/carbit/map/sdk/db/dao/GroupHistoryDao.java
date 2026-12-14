package com.carbit.map.sdk.db.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.carbit.group.bean.JoinType;
import com.carbit.map.sdk.db.entity.GroupHistoryEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Dao
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J%\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0011\u0010\u000b\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J%\u0010\f\u001a\u00020\u00062\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J!\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J)\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/carbit/map/sdk/db/dao/GroupHistoryDao;", "", "countAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "", "history", "", "Lcom/carbit/map/sdk/db/entity/GroupHistoryEntity;", "([Lcom/carbit/map/sdk/db/entity/GroupHistoryEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAll", "insert", "selectAll", "", "updateName", "id", "", "name", "", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePassword", "joinType", "Lcom/carbit/group/bean/JoinType;", "password", "(JLcom/carbit/group/bean/JoinType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface GroupHistoryDao {
    @Query("Select count(*) from group_history")
    @Nullable
    Object countAll(@NotNull Continuation<? super Integer> continuation);

    @Delete
    @Nullable
    Object delete(@NotNull GroupHistoryEntity[] groupHistoryEntityArr, @NotNull Continuation<? super Unit> continuation);

    @Query("delete from group_history")
    @Nullable
    Object deleteAll(@NotNull Continuation<? super Unit> continuation);

    @Insert(onConflict = 1)
    @Nullable
    Object insert(@NotNull GroupHistoryEntity[] groupHistoryEntityArr, @NotNull Continuation<? super Unit> continuation);

    @Query("Select * from group_history order by time desc")
    @Nullable
    Object selectAll(@NotNull Continuation<? super List<GroupHistoryEntity>> continuation);

    @Query("Update group_history Set name = :name Where id = :id")
    @Nullable
    Object updateName(long j7, @NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @Query("Update group_history Set joinType = :joinType, password = :password Where id = :id")
    @Nullable
    Object updatePassword(long j7, @NotNull JoinType joinType, @NotNull String str, @NotNull Continuation<? super Unit> continuation);
}
