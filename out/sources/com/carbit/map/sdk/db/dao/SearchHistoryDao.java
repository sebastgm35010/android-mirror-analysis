package com.carbit.map.sdk.db.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.carbit.map.sdk.db.entity.SearchHistoryEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Dao
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\bg\u0018\u00002\u00020\u0001J%\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0011\u0010\b\u001a\u00020\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\tJ%\u0010\n\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/carbit/map/sdk/db/dao/SearchHistoryDao;", "", "delete", "", "history", "", "Lcom/carbit/map/sdk/db/entity/SearchHistoryEntity;", "([Lcom/carbit/map/sdk/db/entity/SearchHistoryEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "selectAll", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SearchHistoryDao {
    @Delete
    @Nullable
    Object delete(@NotNull SearchHistoryEntity[] searchHistoryEntityArr, @NotNull Continuation<? super Unit> continuation);

    @Query("delete from search_history")
    @Nullable
    Object deleteAll(@NotNull Continuation<? super Unit> continuation);

    @Insert(onConflict = 1)
    @Nullable
    Object insert(@NotNull SearchHistoryEntity[] searchHistoryEntityArr, @NotNull Continuation<? super Unit> continuation);

    @Query("Select * from search_history order by time desc")
    @Nullable
    Object selectAll(@NotNull Continuation<? super List<SearchHistoryEntity>> continuation);
}
