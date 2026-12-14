package com.mapbox.search.base.engine;

import androidx.collection.SparseArrayCompat;
import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.BaseResponseInfo;
import com.mapbox.search.base.BaseSearchSelectionCallback;
import com.mapbox.search.base.BaseSearchSuggestionsCallback;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.record.SearchHistoryService;
import com.mapbox.search.base.result.BaseRawSearchResultKt;
import com.mapbox.search.base.result.BaseSearchResponse;
import com.mapbox.search.base.result.BaseSearchResponseKt;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.base.result.BaseSearchSuggestionType;
import com.mapbox.search.base.result.SearchRequestContext;
import com.mapbox.search.base.result.SearchResultFactory;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.base.utils.extension.SearchResponseErrorKt;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.SearchCancellationException;
import com.mapbox.search.internal.bindgen.ApiType;
import com.mapbox.search.internal.bindgen.Error;
import com.mapbox.search.internal.bindgen.RequestOptions;
import com.mapbox.search.internal.bindgen.SearchCallback;
import com.mapbox.search.internal.bindgen.SearchEngineInterface;
import com.mapbox.search.internal.bindgen.SearchResponse;
import com.mapbox.search.internal.bindgen.SearchResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002Be\u0012\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005\u0012\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\u00020\u001b2\n\u0010\u001c\u001a\u00060\u001dj\u0002`\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0014\u0010!\u001a\u00020\"2\n\u0010#\u001a\u00060\u001dj\u0002`\u001eH\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00060\u0007j\u0002`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mapbox/search/base/engine/TwoStepsRequestCallbackWrapper;", "Lcom/mapbox/search/internal/bindgen/SearchCallback;", "Lcom/mapbox/search/base/core/CoreSearchCallback;", "apiType", "Lcom/mapbox/search/internal/bindgen/ApiType;", "Lcom/mapbox/search/base/core/CoreApiType;", "coreEngine", "Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;", "Lcom/mapbox/search/base/core/CoreSearchEngineInterface;", "historyService", "Lcom/mapbox/search/base/record/SearchHistoryService;", "searchResultFactory", "Lcom/mapbox/search/base/result/SearchResultFactory;", "callbackExecutor", "Ljava/util/concurrent/Executor;", "workerExecutor", "searchRequestTask", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/base/BaseSearchSuggestionsCallback;", "searchRequestContext", "Lcom/mapbox/search/base/result/SearchRequestContext;", "suggestion", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "addResultToHistory", "", "(Lcom/mapbox/search/internal/bindgen/ApiType;Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;Lcom/mapbox/search/base/record/SearchHistoryService;Lcom/mapbox/search/base/result/SearchResultFactory;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;Lcom/mapbox/search/base/result/SearchRequestContext;Lcom/mapbox/search/base/result/BaseSearchSuggestion;Z)V", "createResponseInfo", "Lcom/mapbox/search/base/BaseResponseInfo;", "coreSearchResponse", "Lcom/mapbox/search/internal/bindgen/SearchResponse;", "Lcom/mapbox/search/base/core/CoreSearchResponse;", "request", "Lcom/mapbox/search/base/BaseRequestOptions;", "run", "", "response", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TwoStepsRequestCallbackWrapper implements SearchCallback {
    private final boolean addResultToHistory;

    @NotNull
    private final ApiType apiType;

    @NotNull
    private final Executor callbackExecutor;

    @NotNull
    private final SearchEngineInterface coreEngine;

    @NotNull
    private final SearchHistoryService historyService;

    @NotNull
    private final SearchRequestContext searchRequestContext;

    @NotNull
    private final AsyncOperationTaskImpl<BaseSearchSuggestionsCallback> searchRequestTask;

    @NotNull
    private final SearchResultFactory searchResultFactory;

    @Nullable
    private final BaseSearchSuggestion suggestion;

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

    public TwoStepsRequestCallbackWrapper(@NotNull ApiType apiType, @NotNull SearchEngineInterface coreEngine, @NotNull SearchHistoryService historyService, @NotNull SearchResultFactory searchResultFactory, @NotNull Executor callbackExecutor, @NotNull Executor workerExecutor, @NotNull AsyncOperationTaskImpl<BaseSearchSuggestionsCallback> searchRequestTask, @NotNull SearchRequestContext searchRequestContext, @Nullable BaseSearchSuggestion baseSearchSuggestion, boolean z6) {
        Intrinsics.j(apiType, "apiType");
        Intrinsics.j(coreEngine, "coreEngine");
        Intrinsics.j(historyService, "historyService");
        Intrinsics.j(searchResultFactory, "searchResultFactory");
        Intrinsics.j(callbackExecutor, "callbackExecutor");
        Intrinsics.j(workerExecutor, "workerExecutor");
        Intrinsics.j(searchRequestTask, "searchRequestTask");
        Intrinsics.j(searchRequestContext, "searchRequestContext");
        this.apiType = apiType;
        this.coreEngine = coreEngine;
        this.historyService = historyService;
        this.searchResultFactory = searchResultFactory;
        this.callbackExecutor = callbackExecutor;
        this.workerExecutor = workerExecutor;
        this.searchRequestTask = searchRequestTask;
        this.searchRequestContext = searchRequestContext;
        this.suggestion = baseSearchSuggestion;
        this.addResultToHistory = z6;
    }

    private final BaseResponseInfo createResponseInfo(SearchResponse coreSearchResponse, BaseRequestOptions request) {
        BaseSearchResponse baseSearchResponseMapToBase = BaseSearchResponseKt.mapToBase(coreSearchResponse);
        BaseSearchSuggestion baseSearchSuggestion = this.suggestion;
        if (baseSearchSuggestion == null || (baseSearchSuggestion.getType() instanceof BaseSearchSuggestionType.Query)) {
            return new BaseResponseInfo(request, baseSearchResponseMapToBase, true);
        }
        return this.suggestion.getType() instanceof BaseSearchSuggestionType.Category ? new BaseResponseInfo(request, baseSearchResponseMapToBase, false) : new BaseResponseInfo(request, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run$lambda-7, reason: not valid java name */
    public static final void m2360run$lambda7(final TwoStepsRequestCallbackWrapper this$0, final SearchResponse response) throws Exception {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(response, "$response");
        if (this$0.searchRequestTask.isCompleted()) {
            return;
        }
        SearchRequestContext searchRequestContextCopy$default = SearchRequestContext.copy$default(this$0.searchRequestContext, null, null, null, response.getResponseUUID(), 7, null);
        ArrayList arrayList = new ArrayList();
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
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchSuggestionsCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(illegalStateException);
                        }
                    });
                    return;
                }
                if (i7 == 1) {
                    final IOException iOException = new IOException(Intrinsics.s("Unable to perform search request: ", error.getConnectionError().getMessage()));
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchSuggestionsCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(iOException);
                        }
                    });
                    return;
                }
                if (i7 == 2) {
                    final Exception platformHttpException = SearchResponseErrorKt.toPlatformHttpException(error);
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchSuggestionsCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(platformHttpException);
                        }
                    });
                    return;
                } else if (i7 == 3) {
                    final Exception exc = new Exception(Intrinsics.s("Unable to perform search request: ", error.getInternalError().getMessage()));
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchSuggestionsCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(exc);
                        }
                    });
                    return;
                } else {
                    if (i7 != 4) {
                        return;
                    }
                    this$0.searchRequestTask.markCancelledAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$5
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchSuggestionsCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchSuggestionsCallback markCancelledAndRunOnCallback) {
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
            final List<SearchResult> list = value;
            RequestOptions request = response.getRequest();
            Intrinsics.i(request, "response.request");
            BaseRequestOptions baseRequestOptions = new BaseRequestOptions(request, searchRequestContextCopy$default);
            final BaseResponseInfo baseResponseInfoCreateResponseInfo = this$0.createResponseInfo(response, baseRequestOptions);
            BaseSearchSuggestion baseSearchSuggestion = this$0.suggestion;
            final int i8 = 0;
            if (!((baseSearchSuggestion == null ? null : baseSearchSuggestion.getType()) instanceof BaseSearchSuggestionType.Category)) {
                BaseSearchSuggestion baseSearchSuggestion2 = this$0.suggestion;
                if (!((baseSearchSuggestion2 == null ? null : baseSearchSuggestion2.getType()) instanceof BaseSearchSuggestionType.Brand)) {
                    if (this$0.suggestion != null && list.size() == 1) {
                        SearchResultFactory searchResultFactory = this$0.searchResultFactory;
                        Object objG0 = CollectionsKt___CollectionsKt.g0(list);
                        Intrinsics.i(objG0, "responseResult.first()");
                        if (searchResultFactory.isResolvedSearchResult(BaseRawSearchResultKt.mapToBase((SearchResult) objG0))) {
                            SearchResultFactory searchResultFactory2 = this$0.searchResultFactory;
                            Object objG1 = CollectionsKt___CollectionsKt.g0(list);
                            Intrinsics.i(objG1, "responseResult.first()");
                            final BaseSearchResult baseSearchResultCreateSearchResult = searchResultFactory2.createSearchResult(BaseRawSearchResultKt.mapToBase((SearchResult) objG1), baseRequestOptions);
                            if (baseSearchResultCreateSearchResult == null) {
                                this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$9
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((BaseSearchSuggestionsCallback) obj);
                                        return Unit.f48771a;
                                    }

                                    public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                                        Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                                        markExecutedAndRunOnCallback.onError(new Exception(Intrinsics.s("Can't parse received search result: ", CollectionsKt___CollectionsKt.g0(list))));
                                    }
                                });
                                return;
                            }
                            this$0.coreEngine.onSelected(response.getRequest(), (SearchResult) CollectionsKt___CollectionsKt.g0(list));
                            AsyncOperationTask asyncOperationTaskAddToHistoryIfNeeded = this$0.addResultToHistory ? this$0.historyService.addToHistoryIfNeeded(baseSearchResultCreateSearchResult, this$0.workerExecutor, new Function1<Result<? extends Boolean>, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$asyncTask$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m2363invoke(((Result) obj).getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String());
                                    return Unit.f48771a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m2363invoke(@NotNull Object obj) {
                                    TwoStepsRequestCallbackWrapper twoStepsRequestCallbackWrapper = this.this$0;
                                    BaseSearchResult baseSearchResult = baseSearchResultCreateSearchResult;
                                    BaseResponseInfo baseResponseInfo = baseResponseInfoCreateResponseInfo;
                                    if (Result.g(obj)) {
                                        ((Boolean) obj).booleanValue();
                                        TwoStepsRequestCallbackWrapper.m2361run$lambda7$publishResult(twoStepsRequestCallbackWrapper, baseSearchResult, baseResponseInfo);
                                    }
                                    TwoStepsRequestCallbackWrapper twoStepsRequestCallbackWrapper2 = this.this$0;
                                    final Throwable thD = Result.d(obj);
                                    if (thD != null) {
                                        twoStepsRequestCallbackWrapper2.searchRequestTask.markExecutedAndRunOnCallback(twoStepsRequestCallbackWrapper2.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$asyncTask$1$2$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                invoke((BaseSearchSuggestionsCallback) obj2);
                                                return Unit.f48771a;
                                            }

                                            public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                                                Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                                                Throwable th = thD;
                                                Exception exc2 = th instanceof Exception ? (Exception) th : null;
                                                if (exc2 == null) {
                                                    exc2 = new Exception(thD);
                                                }
                                                markExecutedAndRunOnCallback.onError(exc2);
                                            }
                                        });
                                    }
                                }
                            }) : null;
                            if (asyncOperationTaskAddToHistoryIfNeeded == null) {
                                m2361run$lambda7$publishResult(this$0, baseSearchResultCreateSearchResult, baseResponseInfoCreateResponseInfo);
                                return;
                            } else {
                                this$0.searchRequestTask.plusAssign(asyncOperationTaskAddToHistoryIfNeeded);
                                arrayList.add(asyncOperationTaskAddToHistoryIfNeeded);
                                return;
                            }
                        }
                    }
                    final SparseArrayCompat sparseArrayCompat = new SparseArrayCompat();
                    for (Object obj : list) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            f.u();
                        }
                        SearchResult searchResult = (SearchResult) obj;
                        Intrinsics.i(searchResult, "searchResult");
                        final BaseResponseInfo baseResponseInfo = baseResponseInfoCreateResponseInfo;
                        AsyncOperationTask asyncOperationTaskCreateSearchSuggestionAsync = this$0.searchResultFactory.createSearchSuggestionAsync(BaseRawSearchResultKt.mapToBase(searchResult), baseRequestOptions, this$0.apiType, this$0.workerExecutor, new Function1<Result<? extends BaseSearchSuggestion>, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$10$task$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) throws Exception {
                                m2362invoke(((Result) obj2).getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String());
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m2362invoke(@NotNull Object obj2) throws Exception {
                                if (Result.f(obj2)) {
                                    Throwable thD = Result.d(obj2);
                                    SearchResponse searchResponse = response;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("Can't create suggestions ");
                                    sb.append(searchResponse.getResults());
                                    sb.append(": ");
                                    sb.append((Object) (thD == null ? null : thD.getMessage()));
                                    new IllegalStateException(sb.toString().toString(), thD);
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("Can't create suggestions ");
                                    sb2.append(searchResponse.getResults());
                                    sb2.append(": ");
                                    sb2.append((Object) (thD == null ? null : thD.getMessage()));
                                    LogKt.loge$default(sb2.toString().toString(), null, 2, null);
                                }
                                sparseArrayCompat.append(i8, Result.a(obj2));
                                if (sparseArrayCompat.size() == list.size()) {
                                    try {
                                        final ArrayList arrayList2 = new ArrayList();
                                        IntRange intRangeL = f.l(list);
                                        SparseArrayCompat<Result<BaseSearchSuggestion>> sparseArrayCompat2 = sparseArrayCompat;
                                        Iterator<Integer> it = intRangeL.iterator();
                                        while (it.hasNext()) {
                                            Result<BaseSearchSuggestion> result = sparseArrayCompat2.get(((IntIterator) it).nextInt());
                                            if (result != null && Result.g(result.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String())) {
                                                Object obj3 = result.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
                                                ResultKt.b(obj3);
                                                arrayList2.add(obj3);
                                            }
                                        }
                                        AsyncOperationTaskImpl asyncOperationTaskImpl = this$0.searchRequestTask;
                                        Executor executor = this$0.callbackExecutor;
                                        final BaseResponseInfo baseResponseInfo2 = baseResponseInfo;
                                        asyncOperationTaskImpl.markExecutedAndRunOnCallback(executor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$10$task$1.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                                invoke((BaseSearchSuggestionsCallback) obj4);
                                                return Unit.f48771a;
                                            }

                                            public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                                                Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                                                markExecutedAndRunOnCallback.onSuggestions(arrayList2, baseResponseInfo2);
                                            }
                                        });
                                    } catch (Exception e7) {
                                        if (this$0.searchRequestTask.isCancelled() || this$0.searchRequestTask.getCallbackActionExecuted()) {
                                            throw e7;
                                        }
                                        this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$10$task$1.4
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                                invoke((BaseSearchSuggestionsCallback) obj4);
                                                return Unit.f48771a;
                                            }

                                            public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                                                Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                                                markExecutedAndRunOnCallback.onError(e7);
                                            }
                                        });
                                    }
                                }
                            }
                        });
                        this$0.searchRequestTask.plusAssign(asyncOperationTaskCreateSearchSuggestionAsync);
                        arrayList.add(asyncOperationTaskCreateSearchSuggestionAsync);
                        baseRequestOptions = baseRequestOptions;
                        baseResponseInfoCreateResponseInfo = baseResponseInfoCreateResponseInfo;
                        i8 = i9;
                    }
                    final BaseResponseInfo baseResponseInfo2 = baseResponseInfoCreateResponseInfo;
                    if (list.isEmpty()) {
                        this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$11
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((BaseSearchSuggestionsCallback) obj2);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                                Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                                markExecutedAndRunOnCallback.onSuggestions(f.k(), baseResponseInfo2);
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            final ArrayList<BaseSearchResult> arrayList2 = new ArrayList();
            for (SearchResult it : list) {
                Intrinsics.i(it, "it");
                BaseSearchResult baseSearchResultCreateSearchResult2 = this$0.searchResultFactory.createSearchResult(BaseRawSearchResultKt.mapToBase(it), baseRequestOptions);
                if (baseSearchResultCreateSearchResult2 != null) {
                    arrayList2.add(baseSearchResultCreateSearchResult2);
                }
            }
            if (arrayList2.size() != list.size()) {
                z6 = false;
            }
            if (!z6) {
                StringBuilder sb = new StringBuilder();
                sb.append("Can't parse some data. Original: ");
                List<SearchResult> list2 = list;
                ArrayList arrayList3 = new ArrayList(g.v(list2, 10));
                for (SearchResult searchResult2 : list2) {
                    arrayList3.add(TuplesKt.a(searchResult2.getId(), searchResult2.getTypes()));
                }
                sb.append(arrayList3);
                sb.append(", parsed: ");
                ArrayList arrayList4 = new ArrayList(g.v(arrayList2, 10));
                for (BaseSearchResult baseSearchResult : arrayList2) {
                    arrayList4.add(TuplesKt.a(baseSearchResult.getId(), baseSearchResult.getTypes()));
                }
                sb.append(arrayList4);
                sb.append(", requestOptions: ");
                sb.append(baseRequestOptions);
                LogKt.logw$default(sb.toString().toString(), null, 2, null);
            }
            this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((BaseSearchSuggestionsCallback) obj2);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                    Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                    ((BaseSearchSelectionCallback) markExecutedAndRunOnCallback).onResults(this.this$0.suggestion, arrayList2, baseResponseInfoCreateResponseInfo);
                }
            });
        } catch (Exception e7) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((AsyncOperationTask) it2.next()).cancel();
            }
            if (this$0.searchRequestTask.isCancelled() || this$0.searchRequestTask.getCallbackActionExecuted()) {
                throw e7;
            }
            this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$13
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((BaseSearchSuggestionsCallback) obj2);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                    Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                    markExecutedAndRunOnCallback.onError(e7);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run$lambda-7$publishResult, reason: not valid java name */
    public static final void m2361run$lambda7$publishResult(final TwoStepsRequestCallbackWrapper twoStepsRequestCallbackWrapper, final BaseSearchResult baseSearchResult, final BaseResponseInfo baseResponseInfo) {
        twoStepsRequestCallbackWrapper.searchRequestTask.markExecutedAndRunOnCallback(twoStepsRequestCallbackWrapper.callbackExecutor, new Function1<BaseSearchSuggestionsCallback, Unit>() { // from class: com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper$run$1$publishResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((BaseSearchSuggestionsCallback) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull BaseSearchSuggestionsCallback markExecutedAndRunOnCallback) {
                Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                ((BaseSearchSelectionCallback) markExecutedAndRunOnCallback).onResult(this.this$0.suggestion, baseSearchResult, baseResponseInfo);
            }
        });
    }

    @Override // com.mapbox.search.internal.bindgen.SearchCallback
    public void run(@NotNull final SearchResponse response) {
        Intrinsics.j(response, "response");
        this.workerExecutor.execute(new Runnable() { // from class: com.mapbox.search.base.engine.c
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                TwoStepsRequestCallbackWrapper.m2360run$lambda7(this.f45584b, response);
            }
        });
    }
}
