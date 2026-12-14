package com.mapbox.search.base.record;

import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.common.AsyncOperationTask;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J=\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\r0\nH\u0016ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"com/mapbox/search/base/record/IndexableRecordResolver$Companion$EMPTY$1", "Lcom/mapbox/search/base/record/IndexableRecordResolver;", "resolve", "Lcom/mapbox/search/common/AsyncOperationTask;", "dataProviderName", "", "userRecordId", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/mapbox/search/base/record/BaseIndexableRecord;", "", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IndexableRecordResolver$Companion$EMPTY$1 implements IndexableRecordResolver {
    IndexableRecordResolver$Companion$EMPTY$1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: resolve$lambda-0, reason: not valid java name */
    public static final void m2364resolve$lambda0(Function1 callback) {
        Intrinsics.j(callback, "$callback");
        Result.Companion companion = Result.INSTANCE;
        callback.invoke(Result.a(Result.b(ResultKt.a(new Exception("Not found")))));
    }

    @Override // com.mapbox.search.base.record.IndexableRecordResolver
    @NotNull
    public AsyncOperationTask resolve(@NotNull String dataProviderName, @NotNull String userRecordId, @NotNull Executor executor, @NotNull final Function1<? super Result<BaseIndexableRecord>, Unit> callback) {
        Intrinsics.j(dataProviderName, "dataProviderName");
        Intrinsics.j(userRecordId, "userRecordId");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        executor.execute(new Runnable() { // from class: com.mapbox.search.base.record.a
            @Override // java.lang.Runnable
            public final void run() {
                IndexableRecordResolver$Companion$EMPTY$1.m2364resolve$lambda0(callback);
            }
        });
        return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
    }
}
