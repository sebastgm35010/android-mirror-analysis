package androidx.room;

import androidx.annotation.RestrictTo;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/room/RoomDatabase;", "Lkotlinx/coroutines/j0;", "getQueryDispatcher", "(Landroidx/room/RoomDatabase;)Lkotlinx/coroutines/j0;", "getTransactionDispatcher", "transactionDispatcher", "room-ktx_release"}, k = 2, mv = {1, 6, 0})
public final class CoroutinesRoomKt {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public static final kotlinx.coroutines.j0 getQueryDispatcher(@NotNull RoomDatabase roomDatabase) {
        Intrinsics.j(roomDatabase, "<this>");
        Map<String, Object> backingFieldMap = roomDatabase.getBackingFieldMap();
        Intrinsics.i(backingFieldMap, "backingFieldMap");
        Object objA = backingFieldMap.get("QueryDispatcher");
        if (objA == null) {
            Executor queryExecutor = roomDatabase.getQueryExecutor();
            Intrinsics.i(queryExecutor, "queryExecutor");
            objA = r1.a(queryExecutor);
            backingFieldMap.put("QueryDispatcher", objA);
        }
        if (objA != null) {
            return (kotlinx.coroutines.j0) objA;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
    }

    @NotNull
    public static final kotlinx.coroutines.j0 getTransactionDispatcher(@NotNull RoomDatabase roomDatabase) {
        Intrinsics.j(roomDatabase, "<this>");
        Map<String, Object> backingFieldMap = roomDatabase.getBackingFieldMap();
        Intrinsics.i(backingFieldMap, "backingFieldMap");
        Object objA = backingFieldMap.get("TransactionDispatcher");
        if (objA == null) {
            Executor transactionExecutor = roomDatabase.getTransactionExecutor();
            Intrinsics.i(transactionExecutor, "transactionExecutor");
            objA = r1.a(transactionExecutor);
            backingFieldMap.put("TransactionDispatcher", objA);
        }
        if (objA != null) {
            return (kotlinx.coroutines.j0) objA;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
    }
}
