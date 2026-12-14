package com.mapbox.search.base.record;

import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.common.AsyncOperationTask;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J5\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tH\u0016ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"com/mapbox/search/base/record/SearchHistoryService$Companion$STUB$1", "Lcom/mapbox/search/base/record/SearchHistoryService;", "addToHistoryIfNeeded", "Lcom/mapbox/search/common/AsyncOperationTask;", "searchResult", "Lcom/mapbox/search/base/result/BaseSearchResult;", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "", "", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchHistoryService$Companion$STUB$1 implements SearchHistoryService {
    SearchHistoryService$Companion$STUB$1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addToHistoryIfNeeded$lambda-0, reason: not valid java name */
    public static final void m2365addToHistoryIfNeeded$lambda0(Function1 callback) {
        Intrinsics.j(callback, "$callback");
        Result.Companion companion = Result.INSTANCE;
        callback.invoke(Result.a(Result.b(Boolean.FALSE)));
    }

    @Override // com.mapbox.search.base.record.SearchHistoryService
    @NotNull
    public AsyncOperationTask addToHistoryIfNeeded(@NotNull BaseSearchResult searchResult, @NotNull Executor executor, @NotNull final Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.j(searchResult, "searchResult");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        executor.execute(new Runnable() { // from class: com.mapbox.search.base.record.b
            @Override // java.lang.Runnable
            public final void run() {
                SearchHistoryService$Companion$STUB$1.m2365addToHistoryIfNeeded$lambda0(callback);
            }
        });
        return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
    }
}
