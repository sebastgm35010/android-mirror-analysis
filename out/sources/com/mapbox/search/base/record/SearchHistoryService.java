package com.mapbox.search.base.record;

import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.concurrent.SearchSdkMainThreadWorker;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u0000 \r2\u00020\u0001:\u0001\rJ7\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tH&ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/base/record/SearchHistoryService;", "", "addToHistoryIfNeeded", "Lcom/mapbox/search/common/AsyncOperationTask;", "searchResult", "Lcom/mapbox/search/base/result/BaseSearchResult;", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "", "", "Companion", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SearchHistoryService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/base/record/SearchHistoryService$Companion;", "", "()V", "STUB", "Lcom/mapbox/search/base/record/SearchHistoryService;", "getSTUB", "()Lcom/mapbox/search/base/record/SearchHistoryService;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final SearchHistoryService STUB = new SearchHistoryService$Companion$STUB$1();

        private Companion() {
        }

        @NotNull
        public final SearchHistoryService getSTUB() {
            return STUB;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AsyncOperationTask addToHistoryIfNeeded$default(SearchHistoryService searchHistoryService, BaseSearchResult baseSearchResult, Executor executor, Function1 function1, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addToHistoryIfNeeded");
            }
            if ((i7 & 2) != 0) {
                executor = SearchSdkMainThreadWorker.INSTANCE.getMainExecutor();
            }
            return searchHistoryService.addToHistoryIfNeeded(baseSearchResult, executor, function1);
        }
    }

    @NotNull
    AsyncOperationTask addToHistoryIfNeeded(@NotNull BaseSearchResult searchResult, @NotNull Executor executor, @NotNull Function1<? super Result<Boolean>, Unit> callback);
}
