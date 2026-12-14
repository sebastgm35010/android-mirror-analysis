package com.carbit.map.sdk.db.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Dao
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J%\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH§@ø\u0001\u0000¢\u0006\u0002\u0010\fJ%\u0010\r\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH§@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0017\u001a\u00020\u0014H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u001b\u001a\u00020\u0014H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J%\u0010\u001c\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/carbit/map/sdk/db/dao/WayPointDao;", "", "delete", "", "entity", "", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "([Lcom/carbit/map/sdk/db/entity/WayPointEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteById", "Ljava/lang/Void;", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "selectAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectById", "selectByLog", "isLog", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectByLogAndPlan", "isPlan", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectByPlan", "selectByVisible", "visible", "update", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface WayPointDao {
    @Delete
    @Nullable
    Object delete(@NotNull WayPointEntity[] wayPointEntityArr, @NotNull Continuation<? super Unit> continuation);

    @Query("delete from way_point where id = :id")
    @Nullable
    Object deleteById(@NotNull String str, @NotNull Continuation<? super Void> continuation);

    @Insert(onConflict = 1)
    @Nullable
    Object insert(@NotNull WayPointEntity[] wayPointEntityArr, @NotNull Continuation<? super Unit> continuation);

    @Query("select * from way_point order by time desc")
    @Nullable
    Object selectAll(@NotNull Continuation<? super List<WayPointEntity>> continuation);

    @Query("select * from way_point where id = :id")
    @Nullable
    Object selectById(@NotNull String str, @NotNull Continuation<? super WayPointEntity> continuation);

    @Query("select * from way_point where isLog = :isLog")
    @Nullable
    Object selectByLog(boolean z6, @NotNull Continuation<? super List<WayPointEntity>> continuation);

    @Query("select * from way_point where isLog = :isLog or isPlan = :isPlan")
    @Nullable
    Object selectByLogAndPlan(boolean z6, boolean z7, @NotNull Continuation<? super List<WayPointEntity>> continuation);

    @Query("select * from way_point where isPlan = :isPlan")
    @Nullable
    Object selectByPlan(boolean z6, @NotNull Continuation<? super List<WayPointEntity>> continuation);

    @Query("select * from way_point where visible = :visible")
    @Nullable
    Object selectByVisible(boolean z6, @NotNull Continuation<? super List<WayPointEntity>> continuation);

    @Update
    @Nullable
    Object update(@NotNull WayPointEntity[] wayPointEntityArr, @NotNull Continuation<? super Unit> continuation);
}
