package com.mapbox.search.base.engine;

import androidx.collection.SparseArrayCompat;
import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.BaseResponseInfo;
import com.mapbox.search.base.BaseSearchCallback;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.result.BaseRawSearchResult;
import com.mapbox.search.base.result.BaseRawSearchResultKt;
import com.mapbox.search.base.result.BaseSearchResponseKt;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.SearchRequestContext;
import com.mapbox.search.base.result.SearchResultFactory;
import com.mapbox.search.base.task.ExtendedAsyncOperationTask;
import com.mapbox.search.base.utils.extension.SearchResponseErrorKt;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.SearchCancellationException;
import com.mapbox.search.internal.bindgen.Error;
import com.mapbox.search.internal.bindgen.RequestOptions;
import com.mapbox.search.internal.bindgen.SearchCallback;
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
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B=\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/base/engine/OneStepRequestCallbackWrapper;", "Lcom/mapbox/search/internal/bindgen/SearchCallback;", "Lcom/mapbox/search/base/core/CoreSearchCallback;", "searchResultFactory", "Lcom/mapbox/search/base/result/SearchResultFactory;", "callbackExecutor", "Ljava/util/concurrent/Executor;", "workerExecutor", "searchRequestTask", "Lcom/mapbox/search/base/task/ExtendedAsyncOperationTask;", "Lcom/mapbox/search/base/BaseSearchCallback;", "searchRequestContext", "Lcom/mapbox/search/base/result/SearchRequestContext;", "isOffline", "", "(Lcom/mapbox/search/base/result/SearchResultFactory;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lcom/mapbox/search/base/task/ExtendedAsyncOperationTask;Lcom/mapbox/search/base/result/SearchRequestContext;Z)V", "run", "", "response", "Lcom/mapbox/search/internal/bindgen/SearchResponse;", "Lcom/mapbox/search/base/core/CoreSearchResponse;", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OneStepRequestCallbackWrapper implements SearchCallback {

    @NotNull
    private final Executor callbackExecutor;
    private final boolean isOffline;

    @NotNull
    private final SearchRequestContext searchRequestContext;

    @NotNull
    private final ExtendedAsyncOperationTask<? extends BaseSearchCallback> searchRequestTask;

    @NotNull
    private final SearchResultFactory searchResultFactory;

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

    public OneStepRequestCallbackWrapper(@NotNull SearchResultFactory searchResultFactory, @NotNull Executor callbackExecutor, @NotNull Executor workerExecutor, @NotNull ExtendedAsyncOperationTask<? extends BaseSearchCallback> searchRequestTask, @NotNull SearchRequestContext searchRequestContext, boolean z6) {
        Intrinsics.j(searchResultFactory, "searchResultFactory");
        Intrinsics.j(callbackExecutor, "callbackExecutor");
        Intrinsics.j(workerExecutor, "workerExecutor");
        Intrinsics.j(searchRequestTask, "searchRequestTask");
        Intrinsics.j(searchRequestContext, "searchRequestContext");
        this.searchResultFactory = searchResultFactory;
        this.callbackExecutor = callbackExecutor;
        this.workerExecutor = workerExecutor;
        this.searchRequestTask = searchRequestTask;
        this.searchRequestContext = searchRequestContext;
        this.isOffline = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run$lambda-6, reason: not valid java name */
    public static final void m2355run$lambda6(final OneStepRequestCallbackWrapper this$0, SearchResponse response) throws Exception {
        Object objB;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(response, "$response");
        if (this$0.searchRequestTask.isCompleted()) {
            return;
        }
        SearchRequestContext searchRequestContextCopy$default = SearchRequestContext.copy$default(this$0.searchRequestContext, null, null, null, response.getResponseUUID(), 7, null);
        ArrayList arrayList = new ArrayList();
        try {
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
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchCallback, Unit>() { // from class: com.mapbox.search.base.engine.OneStepRequestCallbackWrapper$run$1$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(illegalStateException);
                        }
                    });
                    return;
                }
                if (i7 == 1) {
                    final IOException iOException = new IOException(Intrinsics.s("Unable to perform search request: ", error.getConnectionError().getMessage()));
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchCallback, Unit>() { // from class: com.mapbox.search.base.engine.OneStepRequestCallbackWrapper$run$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(iOException);
                        }
                    });
                    return;
                }
                if (i7 == 2) {
                    final Exception platformHttpException = SearchResponseErrorKt.toPlatformHttpException(error);
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchCallback, Unit>() { // from class: com.mapbox.search.base.engine.OneStepRequestCallbackWrapper$run$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(platformHttpException);
                        }
                    });
                    return;
                } else if (i7 == 3) {
                    final Exception exc = new Exception(Intrinsics.s("Unable to perform search request: ", error.getInternalError().getMessage()));
                    this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchCallback, Unit>() { // from class: com.mapbox.search.base.engine.OneStepRequestCallbackWrapper$run$1$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchCallback markExecutedAndRunOnCallback) {
                            Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                            markExecutedAndRunOnCallback.onError(exc);
                        }
                    });
                    return;
                } else {
                    if (i7 != 4) {
                        return;
                    }
                    this$0.searchRequestTask.markCancelledAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchCallback, Unit>() { // from class: com.mapbox.search.base.engine.OneStepRequestCallbackWrapper$run$1$5
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((BaseSearchCallback) obj);
                            return Unit.f48771a;
                        }

                        public final void invoke(@NotNull BaseSearchCallback markCancelledAndRunOnCallback) {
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
            final int i8 = 0;
            final BaseResponseInfo baseResponseInfo = new BaseResponseInfo(baseRequestOptions, BaseSearchResponseKt.mapToBase(response), !this$0.isOffline);
            final SparseArrayCompat sparseArrayCompat = new SparseArrayCompat();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i9 = i8 + 1;
                if (i8 < 0) {
                    f.u();
                }
                SearchResult coreSearchResult = (SearchResult) next;
                Intrinsics.i(coreSearchResult, "coreSearchResult");
                BaseRawSearchResult baseRawSearchResultMapToBase = BaseRawSearchResultKt.mapToBase(coreSearchResult);
                if (this$0.searchResultFactory.isResolvedSearchResult(baseRawSearchResultMapToBase)) {
                    BaseSearchResult baseSearchResultCreateSearchResult = this$0.searchResultFactory.createSearchResult(baseRawSearchResultMapToBase, baseRequestOptions);
                    if (baseSearchResultCreateSearchResult != null) {
                        objB = Result.b(baseSearchResultCreateSearchResult);
                    } else {
                        Result.Companion companion = Result.INSTANCE;
                        objB = Result.b(ResultKt.a(new Exception(Intrinsics.s("Can't resolve search result: ", baseRawSearchResultMapToBase))));
                    }
                    sparseArrayCompat.append(i8, Result.a(objB));
                } else if (this$0.searchResultFactory.isUserRecord(baseRawSearchResultMapToBase)) {
                    AsyncOperationTask asyncOperationTaskResolveIndexableRecordSearchResultAsync = this$0.searchResultFactory.resolveIndexableRecordSearchResultAsync(baseRawSearchResultMapToBase, this$0.workerExecutor, baseRequestOptions, new Function1<Result<? extends BaseSearchResult>, Unit>() { // from class: com.mapbox.search.base.engine.OneStepRequestCallbackWrapper$run$1$7$task$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
                            m2357invoke(((Result) obj).getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String());
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m2357invoke(@NotNull Object obj) throws Throwable {
                            SparseArrayCompat<Result<BaseSearchResult>> sparseArrayCompat2 = sparseArrayCompat;
                            int i10 = i8;
                            List<SearchResult> list2 = list;
                            OneStepRequestCallbackWrapper oneStepRequestCallbackWrapper = this$0;
                            BaseResponseInfo baseResponseInfo2 = baseResponseInfo;
                            sparseArrayCompat2.append(i10, Result.a(obj));
                            OneStepRequestCallbackWrapper.m2356run$lambda6$notifyCallbackIfNeeded(sparseArrayCompat2, list2, oneStepRequestCallbackWrapper, baseResponseInfo2);
                        }
                    });
                    this$0.searchRequestTask.plusAssign(asyncOperationTaskResolveIndexableRecordSearchResultAsync);
                    arrayList.add(asyncOperationTaskResolveIndexableRecordSearchResultAsync);
                } else {
                    Result.Companion companion2 = Result.INSTANCE;
                    sparseArrayCompat.append(i8, Result.a(Result.b(ResultKt.a(new Exception(Intrinsics.s("Can't resolve search result ", baseRawSearchResultMapToBase))))));
                }
                m2356run$lambda6$notifyCallbackIfNeeded(sparseArrayCompat, list, this$0, baseResponseInfo);
                it = it;
                i8 = i9;
            }
            if (list.isEmpty()) {
                this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchCallback, Unit>() { // from class: com.mapbox.search.base.engine.OneStepRequestCallbackWrapper$run$1$8
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((BaseSearchCallback) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull BaseSearchCallback markExecutedAndRunOnCallback) {
                        Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                        markExecutedAndRunOnCallback.onResults(f.k(), baseResponseInfo);
                    }
                });
            }
        } catch (Exception e7) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((AsyncOperationTask) it2.next()).cancel();
            }
            if (this$0.searchRequestTask.getCallbackActionExecuted() || this$0.searchRequestTask.isCancelled()) {
                throw e7;
            }
            this$0.searchRequestTask.markExecutedAndRunOnCallback(this$0.callbackExecutor, new Function1<BaseSearchCallback, Unit>() { // from class: com.mapbox.search.base.engine.OneStepRequestCallbackWrapper$run$1$10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((BaseSearchCallback) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull BaseSearchCallback markExecutedAndRunOnCallback) {
                    Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                    markExecutedAndRunOnCallback.onError(e7);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run$lambda-6$notifyCallbackIfNeeded, reason: not valid java name */
    public static final void m2356run$lambda6$notifyCallbackIfNeeded(SparseArrayCompat<Result<BaseSearchResult>> sparseArrayCompat, List<SearchResult> list, OneStepRequestCallbackWrapper oneStepRequestCallbackWrapper, final BaseResponseInfo baseResponseInfo) throws Throwable {
        if (sparseArrayCompat.size() == list.size()) {
            final ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = f.l(list).iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                Result<BaseSearchResult> result = sparseArrayCompat.get(iNextInt);
                if (result == null || !Result.g(result.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String())) {
                    Throwable thD = result == null ? null : Result.d(result.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String());
                    StringBuilder sb = new StringBuilder();
                    sb.append("Can't parse data from backend: ");
                    sb.append(list.get(iNextInt));
                    sb.append(": ");
                    sb.append((Object) (thD == null ? null : thD.getMessage()));
                    new IllegalStateException(sb.toString().toString(), thD);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Can't parse data from backend: ");
                    sb2.append(list.get(iNextInt));
                    sb2.append(": ");
                    sb2.append((Object) (thD == null ? null : thD.getMessage()));
                    LogKt.loge$default(sb2.toString().toString(), null, 2, null);
                } else {
                    Object obj = result.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
                    ResultKt.b(obj);
                    arrayList.add(obj);
                }
            }
            oneStepRequestCallbackWrapper.searchRequestTask.markExecutedAndRunOnCallback(oneStepRequestCallbackWrapper.callbackExecutor, new Function1<BaseSearchCallback, Unit>() { // from class: com.mapbox.search.base.engine.OneStepRequestCallbackWrapper$run$1$notifyCallbackIfNeeded$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((BaseSearchCallback) obj2);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull BaseSearchCallback markExecutedAndRunOnCallback) {
                    Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                    markExecutedAndRunOnCallback.onResults(arrayList, baseResponseInfo);
                }
            });
        }
    }

    @Override // com.mapbox.search.internal.bindgen.SearchCallback
    public void run(@NotNull final SearchResponse response) {
        Intrinsics.j(response, "response");
        this.workerExecutor.execute(new Runnable() { // from class: com.mapbox.search.base.engine.a
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                OneStepRequestCallbackWrapper.m2355run$lambda6(this.f45580b, response);
            }
        });
    }
}
