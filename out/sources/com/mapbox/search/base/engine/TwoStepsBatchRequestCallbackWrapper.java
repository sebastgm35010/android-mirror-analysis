package com.mapbox.search.base.engine;

import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.BaseResponseInfo;
import com.mapbox.search.base.BaseSearchMultipleSelectionCallback;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.result.BaseRawSearchResultKt;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.base.result.SearchRequestContext;
import com.mapbox.search.base.result.SearchResultFactory;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.base.utils.extension.SearchResponseErrorKt;
import com.mapbox.search.common.SearchCancellationException;
import com.mapbox.search.internal.bindgen.Error;
import com.mapbox.search.internal.bindgen.RequestOptions;
import com.mapbox.search.internal.bindgen.SearchCallback;
import com.mapbox.search.internal.bindgen.SearchResponse;
import com.mapbox.search.internal.bindgen.SearchResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002Ba\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u001e\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mapbox/search/base/engine/TwoStepsBatchRequestCallbackWrapper;", "Lcom/mapbox/search/internal/bindgen/SearchCallback;", "Lcom/mapbox/search/base/core/CoreSearchCallback;", "suggestions", "", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "searchResultFactory", "Lcom/mapbox/search/base/result/SearchResultFactory;", "callbackExecutor", "Ljava/util/concurrent/Executor;", "workerExecutor", "searchRequestTask", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/base/BaseSearchMultipleSelectionCallback;", "resultingFunction", "Lkotlin/Function1;", "Lcom/mapbox/search/base/result/BaseSearchResult;", "searchRequestContext", "Lcom/mapbox/search/base/result/SearchRequestContext;", "(Ljava/util/List;Lcom/mapbox/search/base/result/SearchResultFactory;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;Lkotlin/jvm/functions/Function1;Lcom/mapbox/search/base/result/SearchRequestContext;)V", "run", "", "response", "Lcom/mapbox/search/internal/bindgen/SearchResponse;", "Lcom/mapbox/search/base/core/CoreSearchResponse;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TwoStepsBatchRequestCallbackWrapper implements SearchCallback {

    @NotNull
    private final Executor callbackExecutor;

    @NotNull
    private final Function1<List<? extends BaseSearchResult>, List<BaseSearchResult>> resultingFunction;

    @NotNull
    private final SearchRequestContext searchRequestContext;

    @NotNull
    private final AsyncOperationTaskImpl<BaseSearchMultipleSelectionCallback> searchRequestTask;

    @NotNull
    private final SearchResultFactory searchResultFactory;

    @NotNull
    private final List<BaseSearchSuggestion> suggestions;

    @NotNull
    private final Executor workerExecutor;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Error.Type.values().length];
            iArr[Error.Type.CONNECTION_ERROR.ordinal()] = 1;
            iArr[Error.Type.HTTP_ERROR.ordinal()] = 2;
            iArr[Error.Type.INTERNAL_ERROR.ordinal()] = 3;
            iArr[Error.Type.REQUEST_CANCELLED.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TwoStepsBatchRequestCallbackWrapper(@NotNull List<? extends BaseSearchSuggestion> suggestions, @NotNull SearchResultFactory searchResultFactory, @NotNull Executor callbackExecutor, @NotNull Executor workerExecutor, @NotNull AsyncOperationTaskImpl<BaseSearchMultipleSelectionCallback> searchRequestTask, @NotNull Function1<? super List<? extends BaseSearchResult>, ? extends List<? extends BaseSearchResult>> resultingFunction, @NotNull SearchRequestContext searchRequestContext) {
        Intrinsics.j(suggestions, "suggestions");
        Intrinsics.j(searchResultFactory, "searchResultFactory");
        Intrinsics.j(callbackExecutor, "callbackExecutor");
        Intrinsics.j(workerExecutor, "workerExecutor");
        Intrinsics.j(searchRequestTask, "searchRequestTask");
        Intrinsics.j(resultingFunction, "resultingFunction");
        Intrinsics.j(searchRequestContext, "searchRequestContext");
        this.suggestions = suggestions;
        this.searchResultFactory = searchResultFactory;
        this.callbackExecutor = callbackExecutor;
        this.workerExecutor = workerExecutor;
        this.searchRequestTask = searchRequestTask;
        this.resultingFunction = resultingFunction;
        this.searchRequestContext = searchRequestContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run$lambda-5, reason: not valid java name */
    public static final void m2358run$lambda5(final TwoStepsBatchRequestCallbackWrapper this$0, SearchResponse response) throws Exception {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(response, "$response");
        if (this$0.searchRequestTask.isCompleted()) {
            return;
        }
        SearchRequestContext searchRequestContextCopy$default = SearchRequestContext.copy$default(this$0.searchRequestContext, null, null, null, response.getResponseUUID(), 7, null);
        try {
            boolean z6 = true;
            if (response.getResults().isError()) {
                final Error error = response.getResults().getError();
                if (error == null) {
                    new IllegalStateException("CoreSearchResponse.isError == true but error is null".toString(), null);
                    LogKt.logw$default("CoreSearchResponse.isError == true but error is null".toString(), null, 2, null);
                    return;
                }
                Error.Type typeInfo = error.getTypeInfo();
                int i7 = typeInfo == null ? -1 : WhenMappings.$EnumSwitchMapping$0[typeInfo.ordinal()];
                if (i7 == -1) {
                    final IllegalStateException illegalStateException = new IllegalStateException("CoreSearchResponse.error.typeInfo is null");
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchMultipleSelectionCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsBatchRequestCallbackWrapper$run$1$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchMultipleSelectionCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchMultipleSelectionCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(illegalStateException);
                        }
                    });
                    return;
                }
                if (i7 == 1) {
                    final IOException iOException = new IOException(Intrinsics.s("Unable to perform search request: ", error.getConnectionError().getMessage()));
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchMultipleSelectionCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsBatchRequestCallbackWrapper$run$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchMultipleSelectionCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchMultipleSelectionCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(iOException);
                        }
                    });
                    return;
                }
                if (i7 == 2) {
                    final Exception platformHttpException = SearchResponseErrorKt.toPlatformHttpException(error);
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchMultipleSelectionCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsBatchRequestCallbackWrapper$run$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchMultipleSelectionCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchMultipleSelectionCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(platformHttpException);
                        }
                    });
                    return;
                } else if (i7 == 3) {
                    final Exception exc = new Exception(Intrinsics.s("Unable to perform search request: ", error.getInternalError().getMessage()));
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchMultipleSelectionCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsBatchRequestCallbackWrapper$run$1$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchMultipleSelectionCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchMultipleSelectionCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(exc);
                        }
                    });
                    return;
                } else {
                    if (i7 != 4) {
                        return;
                    }
                    this$0.searchRequestTask.markCancelledAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchMultipleSelectionCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsBatchRequestCallbackWrapper$run$1$5
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchMultipleSelectionCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchMultipleSelectionCallback markCancelledAndRunOnCallback) {
                            Intrinsics.j(markCancelledAndRunOnCallback, "$this$markCancelledAndRunOnCallback");
                            String reason = error.getRequestCancelled().getReason();
                            Intrinsics.i(reason, "coreError.requestCancelled.reason");
                            markCancelledAndRunOnCallback.onError(new SearchCancellationException(reason));
                        }
                    });
                    return;
                }
            }
            List<SearchResult> value = response.getResults().getValue();
            if (value == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            List<SearchResult> list = value;
            RequestOptions request = response.getRequest();
            Intrinsics.i(request, "response.request");
            BaseRequestOptions baseRequestOptions = new BaseRequestOptions(request, searchRequestContextCopy$default);
            final ArrayList<BaseSearchResult> arrayList = new ArrayList();
            for (SearchResult it : list) {
                Intrinsics.i(it, "it");
                BaseSearchResult baseSearchResultCreateSearchResult = this$0.searchResultFactory.createSearchResult(BaseRawSearchResultKt.mapToBase(it), baseRequestOptions);
                if (baseSearchResultCreateSearchResult != null) {
                    arrayList.add(baseSearchResultCreateSearchResult);
                }
            }
            final BaseResponseInfo baseResponseInfo = new BaseResponseInfo(baseRequestOptions, null, false);
            if (arrayList.size() != list.size()) {
                z6 = false;
            }
            if (!z6) {
                StringBuilder sb = new StringBuilder();
                sb.append("Can't parse some data. Original: ");
                List<SearchResult> list2 = list;
                ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
                for (SearchResult searchResult : list2) {
                    arrayList2.add(TuplesKt.a(searchResult.getId(), searchResult.getTypes()));
                }
                sb.append(arrayList2);
                sb.append(", parsed: ");
                ArrayList arrayList3 = new ArrayList(g.v(arrayList, 10));
                for (BaseSearchResult baseSearchResult : arrayList) {
                    arrayList3.add(TuplesKt.a(baseSearchResult.getId(), baseSearchResult.getTypes()));
                }
                sb.append(arrayList3);
                sb.append(", requestOptions: ");
                sb.append(baseRequestOptions);
                LogKt.logw$default(sb.toString().toString(), null, 2, null);
            }
            this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchMultipleSelectionCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsBatchRequestCallbackWrapper$run$1$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((BaseSearchMultipleSelectionCallback) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull BaseSearchMultipleSelectionCallback markExecutedAndRunOnCallback) {
                    Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                    markExecutedAndRunOnCallback.onResult(this.this$0.suggestions, (List) this.this$0.resultingFunction.invoke(arrayList), baseResponseInfo);
                }
            });
        } catch (Exception e7) {
            if (this$0.searchRequestTask.isCancelled() || this$0.searchRequestTask.getCallbackActionExecuted()) {
                throw e7;
            }
            this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchMultipleSelectionCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsBatchRequestCallbackWrapper$run$1$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((BaseSearchMultipleSelectionCallback) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull BaseSearchMultipleSelectionCallback markExecutedAndRunOnCallback) {
                    Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                    markExecutedAndRunOnCallback.onError(e7);
                }
            });
        }
    }

    @Override // com.mapbox.search.internal.bindgen.SearchCallback
    public void run(@NotNull final SearchResponse response) {
        Intrinsics.j(response, "response");
        this.workerExecutor.execute(new Runnable() { // from class: com.mapbox.search.base.engine.b
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                TwoStepsBatchRequestCallbackWrapper.m2358run$lambda5(this.f45582b, response);
            }
        });
    }
}
