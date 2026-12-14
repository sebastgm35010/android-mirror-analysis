package com.mapbox.search;

import com.google.android.gms.actions.SearchIntents;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.adapter.BaseSearchCallbackAdapter;
import com.mapbox.search.adapter.BaseSearchMultipleSelectionCallbackAdapter;
import com.mapbox.search.adapter.BaseSearchSelectionCallbackAdapter;
import com.mapbox.search.adapter.BaseSearchSuggestionsCallbackAdapter;
import com.mapbox.search.adapter.SearchResultCallbackAdapter;
import com.mapbox.search.analytics.AnalyticsService;
import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.BaseSearchMultipleSelectionCallback;
import com.mapbox.search.base.BaseSearchSuggestionsCallback;
import com.mapbox.search.base.SearchRequestContextProvider;
import com.mapbox.search.base.engine.BaseSearchEngine;
import com.mapbox.search.base.engine.OneStepRequestCallbackWrapper;
import com.mapbox.search.base.engine.TwoStepsBatchRequestCallbackWrapper;
import com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.record.SearchHistoryService;
import com.mapbox.search.base.result.BaseGeocodingCompatSearchSuggestion;
import com.mapbox.search.base.result.BaseIndexableRecordSearchResultImpl;
import com.mapbox.search.base.result.BaseIndexableRecordSearchSuggestion;
import com.mapbox.search.base.result.BaseRawSearchResultKt;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.base.result.BaseServerSearchResultImpl;
import com.mapbox.search.base.result.BaseServerSearchSuggestion;
import com.mapbox.search.base.result.SearchRequestContext;
import com.mapbox.search.base.result.SearchResultFactory;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.internal.bindgen.SearchEngineInterface;
import com.mapbox.search.internal.bindgen.SearchResult;
import com.mapbox.search.internal.bindgen.UserActivityReporterInterface;
import com.mapbox.search.record.IndexableDataProvider;
import com.mapbox.search.record.IndexableRecord;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchSuggestion;
import com.mapbox.search.utils.search.RetrieveUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001@B[\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\u0010\t\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J6\u0010\u001f\u001a\u00020 \"\b\b\u0000\u0010!*\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H!0$2\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016J \u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020-H\u0016J \u0010.\u001a\u00020 2\u0006\u0010/\u001a\u0002002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u000201H\u0016J(\u0010.\u001a\u00020 2\u0006\u00102\u001a\u00020,2\u0006\u0010/\u001a\u0002032\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u000201H\u0016J(\u0010.\u001a\u00020 2\u0006\u00104\u001a\u00020,2\u0006\u0010/\u001a\u0002052\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u000206H\u0016J(\u00107\u001a\u00020 2\u0006\u00108\u001a\u0002092\u0006\u0010/\u001a\u00020:2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020;H\u0016J&\u00107\u001a\u00020 2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002090=2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020>H\u0016J6\u0010?\u001a\u00020 \"\b\b\u0000\u0010!*\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H!0$2\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0012\u0010\t\u001a\u00060\nj\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006A"}, d2 = {"Lcom/mapbox/search/SearchEngineImpl;", "Lcom/mapbox/search/base/engine/BaseSearchEngine;", "Lcom/mapbox/search/SearchEngine;", "apiType", "Lcom/mapbox/search/ApiType;", "settings", "Lcom/mapbox/search/SearchEngineSettings;", "analyticsService", "Lcom/mapbox/search/analytics/AnalyticsService;", "coreEngine", "Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;", "Lcom/mapbox/search/base/core/CoreSearchEngineInterface;", "activityReporter", "Lcom/mapbox/search/internal/bindgen/UserActivityReporterInterface;", "historyService", "Lcom/mapbox/search/base/record/SearchHistoryService;", "requestContextProvider", "Lcom/mapbox/search/base/SearchRequestContextProvider;", "searchResultFactory", "Lcom/mapbox/search/base/result/SearchResultFactory;", "engineExecutorService", "Ljava/util/concurrent/ExecutorService;", "indexableDataProvidersRegistry", "Lcom/mapbox/search/IndexableDataProvidersRegistry;", "(Lcom/mapbox/search/ApiType;Lcom/mapbox/search/SearchEngineSettings;Lcom/mapbox/search/analytics/AnalyticsService;Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;Lcom/mapbox/search/internal/bindgen/UserActivityReporterInterface;Lcom/mapbox/search/base/record/SearchHistoryService;Lcom/mapbox/search/base/SearchRequestContextProvider;Lcom/mapbox/search/base/result/SearchResultFactory;Ljava/util/concurrent/ExecutorService;Lcom/mapbox/search/IndexableDataProvidersRegistry;)V", "getAnalyticsService", "()Lcom/mapbox/search/analytics/AnalyticsService;", "getApiType", "()Lcom/mapbox/search/ApiType;", "getSettings", "()Lcom/mapbox/search/SearchEngineSettings;", "registerDataProvider", "Lcom/mapbox/search/common/AsyncOperationTask;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "dataProvider", "Lcom/mapbox/search/record/IndexableDataProvider;", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "", "retrieve", "mapboxId", "", "Lcom/mapbox/search/SearchResultCallback;", "search", "options", "Lcom/mapbox/search/ReverseGeoOptions;", "Lcom/mapbox/search/SearchCallback;", "categoryName", "Lcom/mapbox/search/CategorySearchOptions;", SearchIntents.EXTRA_QUERY, "Lcom/mapbox/search/SearchOptions;", "Lcom/mapbox/search/SearchSuggestionsCallback;", "select", "suggestion", "Lcom/mapbox/search/result/SearchSuggestion;", "Lcom/mapbox/search/SelectOptions;", "Lcom/mapbox/search/SearchSelectionCallback;", "suggestions", "", "Lcom/mapbox/search/SearchMultipleSelectionCallback;", "unregisterDataProvider", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchEngineImpl extends BaseSearchEngine implements SearchEngine {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final ExecutorService DEFAULT_EXECUTOR;

    @NotNull
    private final UserActivityReporterInterface activityReporter;

    @NotNull
    private final AnalyticsService analyticsService;

    @NotNull
    private final ApiType apiType;

    @NotNull
    private final SearchEngineInterface coreEngine;

    @NotNull
    private final ExecutorService engineExecutorService;

    @NotNull
    private final SearchHistoryService historyService;

    @NotNull
    private final IndexableDataProvidersRegistry indexableDataProvidersRegistry;

    @NotNull
    private final SearchRequestContextProvider requestContextProvider;

    @NotNull
    private final SearchResultFactory searchResultFactory;

    @NotNull
    private final SearchEngineSettings settings;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/SearchEngineImpl$Companion;", "", "()V", "DEFAULT_EXECUTOR", "Ljava/util/concurrent/ExecutorService;", "getDEFAULT_EXECUTOR", "()Ljava/util/concurrent/ExecutorService;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ExecutorService getDEFAULT_EXECUTOR() {
            return SearchEngineImpl.DEFAULT_EXECUTOR;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.SearchEngineImpl$retrieve$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/adapter/SearchResultCallbackAdapter;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<AsyncOperationTaskImpl<SearchResultCallbackAdapter>, Unit> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ SearchResult $searchResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SearchResult searchResult, Executor executor) {
            super(1);
            this.$searchResult = searchResult;
            this.$executor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2323invoke$lambda0(SearchEngineImpl this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<SearchResultCallbackAdapter>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<SearchResultCallbackAdapter> task) {
            Intrinsics.j(task, "task");
            final long jRetrieve = SearchEngineImpl.this.coreEngine.retrieve(RetrieveUtils.INSTANCE.getEMPTY_REQUEST_OPTIONS(), this.$searchResult, new OneStepRequestCallbackWrapper(SearchEngineImpl.this.searchResultFactory, this.$executor, SearchEngineImpl.this.engineExecutorService, task, new SearchRequestContext(ApiTypeKt.mapToCore(SearchEngineImpl.this.getApiType()), null, null, null, 14, null), false));
            final SearchEngineImpl searchEngineImpl = SearchEngineImpl.this;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.o
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    SearchEngineImpl.AnonymousClass1.m2323invoke$lambda0(searchEngineImpl, jRetrieve);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.SearchEngineImpl$search$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/base/BaseSearchSuggestionsCallback;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C08391 extends Lambda implements Function1<AsyncOperationTaskImpl<BaseSearchSuggestionsCallback>, Unit> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ SearchOptions $options;
        final /* synthetic */ String $query;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08391(String str, SearchOptions searchOptions, Executor executor) {
            super(1);
            this.$query = str;
            this.$options = searchOptions;
            this.$executor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2324invoke$lambda0(SearchEngineImpl this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<BaseSearchSuggestionsCallback>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<BaseSearchSuggestionsCallback> task) {
            Intrinsics.j(task, "task");
            final long jSearch = SearchEngineImpl.this.coreEngine.search(this.$query, kotlin.collections.f.k(), SearchOptionsKt.mapToCore(this.$options), new TwoStepsRequestCallbackWrapper(ApiTypeKt.mapToCore(SearchEngineImpl.this.getApiType()), SearchEngineImpl.this.coreEngine, SearchEngineImpl.this.historyService, SearchEngineImpl.this.searchResultFactory, this.$executor, SearchEngineImpl.this.engineExecutorService, task, SearchEngineImpl.this.requestContextProvider.provide(ApiTypeKt.mapToCore(SearchEngineImpl.this.getApiType())), null, false));
            final SearchEngineImpl searchEngineImpl = SearchEngineImpl.this;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.p
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    SearchEngineImpl.C08391.m2324invoke$lambda0(searchEngineImpl, jSearch);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.SearchEngineImpl$search$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/adapter/BaseSearchCallbackAdapter;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass2 extends Lambda implements Function1<AsyncOperationTaskImpl<BaseSearchCallbackAdapter>, Unit> {
        final /* synthetic */ String $categoryName;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ CategorySearchOptions $options;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, CategorySearchOptions categorySearchOptions, Executor executor) {
            super(1);
            this.$categoryName = str;
            this.$options = categorySearchOptions;
            this.$executor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2325invoke$lambda0(SearchEngineImpl this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<BaseSearchCallbackAdapter>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<BaseSearchCallbackAdapter> task) {
            Intrinsics.j(task, "task");
            final long jSearch = SearchEngineImpl.this.coreEngine.search("", kotlin.collections.e.e(this.$categoryName), CategorySearchOptionsKt.mapToCoreCategory(this.$options), new OneStepRequestCallbackWrapper(SearchEngineImpl.this.searchResultFactory, this.$executor, SearchEngineImpl.this.engineExecutorService, task, SearchEngineImpl.this.requestContextProvider.provide(ApiTypeKt.mapToCore(SearchEngineImpl.this.getApiType())), false));
            final SearchEngineImpl searchEngineImpl = SearchEngineImpl.this;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.q
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    SearchEngineImpl.AnonymousClass2.m2325invoke$lambda0(searchEngineImpl, jSearch);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.SearchEngineImpl$search$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/adapter/BaseSearchCallbackAdapter;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass3 extends Lambda implements Function1<AsyncOperationTaskImpl<BaseSearchCallbackAdapter>, Unit> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ ReverseGeoOptions $options;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ReverseGeoOptions reverseGeoOptions, Executor executor) {
            super(1);
            this.$options = reverseGeoOptions;
            this.$executor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2326invoke$lambda0(SearchEngineImpl this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<BaseSearchCallbackAdapter>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<BaseSearchCallbackAdapter> task) {
            Intrinsics.j(task, "task");
            final long jReverseGeocoding = SearchEngineImpl.this.coreEngine.reverseGeocoding(ReverseGeoOptionsKt.mapToCore(this.$options), new OneStepRequestCallbackWrapper(SearchEngineImpl.this.searchResultFactory, this.$executor, SearchEngineImpl.this.engineExecutorService, task, SearchEngineImpl.this.requestContextProvider.provide(ApiTypeKt.mapToCore(SearchEngineImpl.this.getApiType())), false));
            final SearchEngineImpl searchEngineImpl = SearchEngineImpl.this;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.s
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    SearchEngineImpl.AnonymousClass3.m2326invoke$lambda0(searchEngineImpl, jReverseGeocoding);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.SearchEngineImpl$select$7, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/base/BaseSearchMultipleSelectionCallback;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass7 extends Lambda implements Function1<AsyncOperationTaskImpl<BaseSearchMultipleSelectionCallback>, Unit> {
        final /* synthetic */ List<SearchResult> $coreSearchResults;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ List<SearchSuggestion> $filtered;
        final /* synthetic */ Function1<List<? extends BaseSearchResult>, List<BaseSearchResult>> $resultingFunction;
        final /* synthetic */ ArrayList<BaseSearchSuggestion> $toResolve;
        final /* synthetic */ SearchEngineImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass7(ArrayList<BaseSearchSuggestion> arrayList, SearchEngineImpl searchEngineImpl, List<? extends SearchResult> list, List<SearchSuggestion> list2, Executor executor, Function1<? super List<? extends BaseSearchResult>, ? extends List<? extends BaseSearchResult>> function1) {
            super(1);
            this.$toResolve = arrayList;
            this.this$0 = searchEngineImpl;
            this.$coreSearchResults = list;
            this.$filtered = list2;
            this.$executor = executor;
            this.$resultingFunction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-1, reason: not valid java name */
        public static final void m2327invoke$lambda1(SearchEngineImpl this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<BaseSearchMultipleSelectionCallback>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<BaseSearchMultipleSelectionCallback> task) {
            Intrinsics.j(task, "task");
            BaseRequestOptions requestOptions = ((BaseSearchSuggestion) CollectionsKt___CollectionsKt.g0(this.$toResolve)).getRequestOptions();
            SearchRequestContext requestContext = requestOptions.getRequestContext();
            SearchEngineInterface searchEngineInterface = this.this$0.coreEngine;
            com.mapbox.search.internal.bindgen.RequestOptions core = requestOptions.getCore();
            List<SearchResult> list = this.$coreSearchResults;
            List<SearchSuggestion> list2 = this.$filtered;
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((SearchSuggestion) it.next()).getBase());
            }
            final long jRetrieveBucket = searchEngineInterface.retrieveBucket(core, list, new TwoStepsBatchRequestCallbackWrapper(arrayList, this.this$0.searchResultFactory, this.$executor, this.this$0.engineExecutorService, task, this.$resultingFunction, requestContext));
            final SearchEngineImpl searchEngineImpl = this.this$0;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.t
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    SearchEngineImpl.AnonymousClass7.m2327invoke$lambda1(searchEngineImpl, jRetrieveBucket);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.SearchEngineImpl$select$8, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/base/BaseSearchSuggestionsCallback;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass8 extends Lambda implements Function1<AsyncOperationTaskImpl<BaseSearchSuggestionsCallback>, Unit> {
        final /* synthetic */ BaseSearchSuggestion $base;
        final /* synthetic */ com.mapbox.search.internal.bindgen.RequestOptions $coreRequestOptions;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ SelectOptions $options;
        final /* synthetic */ SearchSuggestion $suggestion;
        final /* synthetic */ SearchEngineImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(SearchSuggestion searchSuggestion, SearchEngineImpl searchEngineImpl, com.mapbox.search.internal.bindgen.RequestOptions requestOptions, BaseSearchSuggestion baseSearchSuggestion, Executor executor, SelectOptions selectOptions) {
            super(1);
            this.$suggestion = searchSuggestion;
            this.this$0 = searchEngineImpl;
            this.$coreRequestOptions = requestOptions;
            this.$base = baseSearchSuggestion;
            this.$executor = executor;
            this.$options = selectOptions;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2328invoke$lambda0(SearchEngineImpl this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<BaseSearchSuggestionsCallback>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<BaseSearchSuggestionsCallback> task) {
            Intrinsics.j(task, "task");
            final long jRetrieve = this.this$0.coreEngine.retrieve(this.$coreRequestOptions, BaseRawSearchResultKt.mapToCore(this.$base.getRawSearchResult()), new TwoStepsRequestCallbackWrapper(ApiTypeKt.mapToCore(this.this$0.getApiType()), this.this$0.coreEngine, this.this$0.historyService, this.this$0.searchResultFactory, this.$executor, this.this$0.engineExecutorService, task, this.$suggestion.getRequestOptions().getRequestContext(), this.$suggestion.getBase(), this.$options.getAddResultToHistory()));
            final SearchEngineImpl searchEngineImpl = this.this$0;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.u
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    SearchEngineImpl.AnonymousClass8.m2328invoke$lambda0(searchEngineImpl, jRetrieve);
                }
            });
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mapbox.search.k
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return SearchEngineImpl.m2319DEFAULT_EXECUTOR$lambda10(runnable);
            }
        });
        Intrinsics.i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor …gine executor\")\n        }");
        DEFAULT_EXECUTOR = executorServiceNewSingleThreadExecutor;
    }

    public /* synthetic */ SearchEngineImpl(ApiType apiType, SearchEngineSettings searchEngineSettings, AnalyticsService analyticsService, SearchEngineInterface searchEngineInterface, UserActivityReporterInterface userActivityReporterInterface, SearchHistoryService searchHistoryService, SearchRequestContextProvider searchRequestContextProvider, SearchResultFactory searchResultFactory, ExecutorService executorService, IndexableDataProvidersRegistry indexableDataProvidersRegistry, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(apiType, searchEngineSettings, analyticsService, searchEngineInterface, userActivityReporterInterface, searchHistoryService, searchRequestContextProvider, searchResultFactory, (i7 & 256) != 0 ? DEFAULT_EXECUTOR : executorService, indexableDataProvidersRegistry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: DEFAULT_EXECUTOR$lambda-10, reason: not valid java name */
    public static final Thread m2319DEFAULT_EXECUTOR$lambda10(Runnable runnable) {
        return new Thread(runnable, "SearchEngine executor");
    }

    private static final AsyncOperationTask select$completeSearchResultSelection(SearchSelectionCallback searchSelectionCallback, SearchEngineImpl searchEngineImpl, com.mapbox.search.internal.bindgen.RequestOptions requestOptions, SelectOptions selectOptions, final Executor executor, final SearchSuggestion searchSuggestion, final com.mapbox.search.result.SearchResult searchResult) {
        final AsyncOperationTaskImpl asyncOperationTaskImpl = new AsyncOperationTaskImpl(searchSelectionCallback);
        searchEngineImpl.coreEngine.onSelected(requestOptions, BaseRawSearchResultKt.mapToCore(searchSuggestion.getBase().getRawSearchResult()));
        final ResponseInfo responseInfo = new ResponseInfo(searchSuggestion.getRequestOptions(), null, false);
        if (!selectOptions.getAddResultToHistory()) {
            asyncOperationTaskImpl.markExecutedAndRunOnCallback(executor, new Function1<SearchSelectionCallback, Unit>() { // from class: com.mapbox.search.SearchEngineImpl$select$completeSearchResultSelection$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SearchSelectionCallback) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull SearchSelectionCallback markExecutedAndRunOnCallback) {
                    Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                    markExecutedAndRunOnCallback.onResult(searchSuggestion, searchResult, responseInfo);
                }
            });
            return asyncOperationTaskImpl;
        }
        if (!asyncOperationTaskImpl.isCompleted()) {
            asyncOperationTaskImpl.plusAssign(SearchHistoryService.DefaultImpls.addToHistoryIfNeeded$default(searchEngineImpl.historyService, searchResult.getBase(), null, new Function1<Result<? extends Boolean>, Unit>() { // from class: com.mapbox.search.SearchEngineImpl$select$completeSearchResultSelection$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m2329invoke(((Result) obj).getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String());
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2329invoke(@NotNull Object obj) {
                    AsyncOperationTaskImpl<SearchSelectionCallback> asyncOperationTaskImpl2 = asyncOperationTaskImpl;
                    Executor executor2 = executor;
                    final SearchSuggestion searchSuggestion2 = searchSuggestion;
                    final com.mapbox.search.result.SearchResult searchResult2 = searchResult;
                    final ResponseInfo responseInfo2 = responseInfo;
                    if (Result.g(obj)) {
                        ((Boolean) obj).booleanValue();
                        asyncOperationTaskImpl2.markExecutedAndRunOnCallback(executor2, new Function1<SearchSelectionCallback, Unit>() { // from class: com.mapbox.search.SearchEngineImpl$select$completeSearchResultSelection$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((SearchSelectionCallback) obj2);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull SearchSelectionCallback markExecutedAndRunOnCallback) {
                                Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                                markExecutedAndRunOnCallback.onResult(searchSuggestion2, searchResult2, responseInfo2);
                            }
                        });
                    }
                    AsyncOperationTaskImpl<SearchSelectionCallback> asyncOperationTaskImpl3 = asyncOperationTaskImpl;
                    Executor executor3 = executor;
                    final Throwable thD = Result.d(obj);
                    if (thD != null) {
                        asyncOperationTaskImpl3.markExecutedAndRunOnCallback(executor3, new Function1<SearchSelectionCallback, Unit>() { // from class: com.mapbox.search.SearchEngineImpl$select$completeSearchResultSelection$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((SearchSelectionCallback) obj2);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull SearchSelectionCallback markExecutedAndRunOnCallback) {
                                Intrinsics.j(markExecutedAndRunOnCallback, "$this$markExecutedAndRunOnCallback");
                                Throwable th = thD;
                                Exception exc = th instanceof Exception ? (Exception) th : null;
                                if (exc == null) {
                                    exc = new Exception(thD);
                                }
                                markExecutedAndRunOnCallback.onError(exc);
                            }
                        });
                    }
                }
            }, 2, null));
        }
        return asyncOperationTaskImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: select$lambda-2, reason: not valid java name */
    public static final void m2320select$lambda2(SearchMultipleSelectionCallback callback) {
        Intrinsics.j(callback, "$callback");
        callback.onError(new IllegalArgumentException("All provided suggestions must originate from the same search result!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: select$lambda-4, reason: not valid java name */
    public static final void m2321select$lambda4(SearchMultipleSelectionCallback callback, List filtered, ResponseInfo searchResponseInfo) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(filtered, "$filtered");
        Intrinsics.j(searchResponseInfo, "$searchResponseInfo");
        callback.onResult(filtered, kotlin.collections.f.k(), searchResponseInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: select$lambda-8, reason: not valid java name */
    public static final void m2322select$lambda8(SearchMultipleSelectionCallback callback, List filtered, List result, ResponseInfo searchResponseInfo) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(filtered, "$filtered");
        Intrinsics.j(result, "$result");
        Intrinsics.j(searchResponseInfo, "$searchResponseInfo");
        callback.onResult(filtered, result, searchResponseInfo);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public ApiType getApiType() {
        return this.apiType;
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public SearchEngineSettings getSettings() {
        return this.settings;
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public <R extends IndexableRecord> AsyncOperationTask registerDataProvider(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull CompletionCallback<Unit> completionCallback) {
        return SearchEngine.DefaultImpls.registerDataProvider(this, indexableDataProvider, completionCallback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask retrieve(@NotNull String str, @NotNull SearchResultCallback searchResultCallback) {
        return SearchEngine.DefaultImpls.retrieve(this, str, searchResultCallback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask search(@NotNull ReverseGeoOptions reverseGeoOptions, @NotNull SearchCallback searchCallback) {
        return SearchEngine.DefaultImpls.search(this, reverseGeoOptions, searchCallback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask select(@NotNull SearchSuggestion searchSuggestion, @NotNull SearchSelectionCallback searchSelectionCallback) {
        return SearchEngine.DefaultImpls.select(this, searchSuggestion, searchSelectionCallback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public <R extends IndexableRecord> AsyncOperationTask unregisterDataProvider(@NotNull IndexableDataProvider<R> indexableDataProvider, @NotNull CompletionCallback<Unit> completionCallback) {
        return SearchEngine.DefaultImpls.unregisterDataProvider(this, indexableDataProvider, completionCallback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public <R extends IndexableRecord> AsyncOperationTask registerDataProvider(@NotNull IndexableDataProvider<R> dataProvider, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback) {
        Intrinsics.j(dataProvider, "dataProvider");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        return this.indexableDataProvidersRegistry.register(dataProvider, this.coreEngine, executor, callback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask retrieve(@NotNull String mapboxId, @NotNull Executor executor, @NotNull SearchResultCallback callback) {
        Intrinsics.j(mapboxId, "mapboxId");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        return makeRequest(new SearchResultCallbackAdapter(callback), new AnonymousClass1(RetrieveUtils.INSTANCE.createSearchResultForRetrieve(getApiType(), mapboxId), executor));
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask search(@NotNull String str, @NotNull CategorySearchOptions categorySearchOptions, @NotNull SearchCallback searchCallback) {
        return SearchEngine.DefaultImpls.search(this, str, categorySearchOptions, searchCallback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask select(@NotNull SearchSuggestion searchSuggestion, @NotNull SelectOptions selectOptions, @NotNull SearchSelectionCallback searchSelectionCallback) {
        return SearchEngine.DefaultImpls.select(this, searchSuggestion, selectOptions, searchSelectionCallback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public <R extends IndexableRecord> AsyncOperationTask unregisterDataProvider(@NotNull IndexableDataProvider<R> dataProvider, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback) {
        Intrinsics.j(dataProvider, "dataProvider");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        return this.indexableDataProvidersRegistry.unregister(dataProvider, this.coreEngine, executor, callback);
    }

    public SearchEngineImpl(@NotNull ApiType apiType, @NotNull SearchEngineSettings settings, @NotNull AnalyticsService analyticsService, @NotNull SearchEngineInterface coreEngine, @NotNull UserActivityReporterInterface activityReporter, @NotNull SearchHistoryService historyService, @NotNull SearchRequestContextProvider requestContextProvider, @NotNull SearchResultFactory searchResultFactory, @NotNull ExecutorService engineExecutorService, @NotNull IndexableDataProvidersRegistry indexableDataProvidersRegistry) {
        Intrinsics.j(apiType, "apiType");
        Intrinsics.j(settings, "settings");
        Intrinsics.j(analyticsService, "analyticsService");
        Intrinsics.j(coreEngine, "coreEngine");
        Intrinsics.j(activityReporter, "activityReporter");
        Intrinsics.j(historyService, "historyService");
        Intrinsics.j(requestContextProvider, "requestContextProvider");
        Intrinsics.j(searchResultFactory, "searchResultFactory");
        Intrinsics.j(engineExecutorService, "engineExecutorService");
        Intrinsics.j(indexableDataProvidersRegistry, "indexableDataProvidersRegistry");
        this.apiType = apiType;
        this.settings = settings;
        this.analyticsService = analyticsService;
        this.coreEngine = coreEngine;
        this.activityReporter = activityReporter;
        this.historyService = historyService;
        this.requestContextProvider = requestContextProvider;
        this.searchResultFactory = searchResultFactory;
        this.engineExecutorService = engineExecutorService;
        this.indexableDataProvidersRegistry = indexableDataProvidersRegistry;
        BaseMapboxInitializer.INSTANCE.init(MapboxSearchSdkInitializerImpl.class);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask search(@NotNull String str, @NotNull SearchOptions searchOptions, @NotNull SearchSuggestionsCallback searchSuggestionsCallback) {
        return SearchEngine.DefaultImpls.search(this, str, searchOptions, searchSuggestionsCallback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask select(@NotNull List<SearchSuggestion> list, @NotNull SearchMultipleSelectionCallback searchMultipleSelectionCallback) {
        return SearchEngine.DefaultImpls.select(this, list, searchMultipleSelectionCallback);
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask search(@NotNull String query, @NotNull SearchOptions options, @NotNull Executor executor, @NotNull SearchSuggestionsCallback callback) {
        Intrinsics.j(query, "query");
        Intrinsics.j(options, "options");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        this.activityReporter.reportActivity("search-engine-forward-geocoding-suggestions");
        LogKt.logd$default("search(" + query + SearchAddress.SEPARATOR + options + ") called", null, 2, null);
        return makeRequest(new BaseSearchSuggestionsCallbackAdapter(callback), new C08391(query, options, executor));
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask select(@NotNull List<SearchSuggestion> suggestions, @NotNull Executor executor, @NotNull final SearchMultipleSelectionCallback callback) {
        Intrinsics.j(suggestions, "suggestions");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        this.activityReporter.reportActivity("search-engine-forward-geocoding-selection");
        if (!suggestions.isEmpty()) {
            List<SearchSuggestion> list = suggestions;
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(((SearchSuggestion) obj).getRequestOptions())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != 1) {
                executor.execute(new Runnable() { // from class: com.mapbox.search.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchEngineImpl.m2320select$lambda2(callback);
                    }
                });
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            }
            LogKt.logd$default("batch select(" + suggestions + ") called", null, 2, null);
            int i7 = 0;
            final ResponseInfo responseInfo = new ResponseInfo(((SearchSuggestion) CollectionsKt___CollectionsKt.g0(suggestions)).getRequestOptions(), null, false);
            final ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((SearchSuggestion) obj2).getIsBatchResolveSupported()) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                executor.execute(new Runnable() { // from class: com.mapbox.search.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchEngineImpl.m2321select$lambda4(callback, arrayList2, responseInfo);
                    }
                });
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            }
            LogKt.logd$default("Batch retrieve. " + suggestions.size() + " requested, " + arrayList2.size() + " took for processing", null, 2, null);
            final HashMap map = new HashMap(arrayList2.size());
            final ArrayList arrayList3 = new ArrayList(arrayList2.size());
            for (Object obj3 : arrayList2) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.f.u();
                }
                BaseSearchSuggestion base = ((SearchSuggestion) obj3).getBase();
                if (base instanceof BaseGeocodingCompatSearchSuggestion) {
                    map.put(Integer.valueOf(i7), new BaseServerSearchResultImpl(kotlin.collections.e.e(((BaseGeocodingCompatSearchSuggestion) base).getSearchResultType()), base.getRawSearchResult(), base.getRequestOptions()));
                } else if (base instanceof BaseIndexableRecordSearchSuggestion) {
                    map.put(Integer.valueOf(i7), new BaseIndexableRecordSearchResultImpl(((BaseIndexableRecordSearchSuggestion) base).getRecord(), base.getRawSearchResult(), base.getRequestOptions()));
                } else if (base instanceof BaseServerSearchSuggestion) {
                    arrayList3.add(base);
                }
                i7 = i8;
            }
            if (map.size() == arrayList2.size()) {
                IntRange intRangeL = kotlin.collections.f.l(arrayList2);
                final ArrayList arrayList4 = new ArrayList();
                Iterator<Integer> it = intRangeL.iterator();
                while (it.hasNext()) {
                    BaseSearchResult baseSearchResult = (BaseSearchResult) map.get(Integer.valueOf(((IntIterator) it).nextInt()));
                    com.mapbox.search.result.SearchResult searchResult = baseSearchResult == null ? null : new com.mapbox.search.result.SearchResult(baseSearchResult);
                    if (searchResult != null) {
                        arrayList4.add(searchResult);
                    }
                }
                executor.execute(new Runnable() { // from class: com.mapbox.search.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchEngineImpl.m2322select$lambda8(callback, arrayList2, arrayList4, responseInfo);
                    }
                });
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            }
            ArrayList arrayList5 = new ArrayList(kotlin.collections.g.v(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList5.add(BaseRawSearchResultKt.mapToCore(((BaseSearchSuggestion) it2.next()).getRawSearchResult()));
            }
            return makeRequest(new BaseSearchMultipleSelectionCallbackAdapter(callback), new AnonymousClass7(arrayList3, this, arrayList5, arrayList2, executor, new Function1<List<? extends BaseSearchResult>, List<? extends BaseSearchResult>>() { // from class: com.mapbox.search.SearchEngineImpl$select$resultingFunction$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final List<BaseSearchResult> invoke(@NotNull List<? extends BaseSearchResult> remoteResults) {
                    BaseSearchResult baseSearchResult2;
                    Intrinsics.j(remoteResults, "remoteResults");
                    int i9 = 0;
                    boolean z6 = remoteResults.size() == arrayList3.size();
                    ArrayList<BaseSearchSuggestion> arrayList6 = arrayList3;
                    if (!z6) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Not all items have been resolved. To resolve: ");
                        ArrayList arrayList7 = new ArrayList(kotlin.collections.g.v(arrayList6, 10));
                        for (BaseSearchSuggestion baseSearchSuggestion : arrayList6) {
                            arrayList7.add(TuplesKt.a(baseSearchSuggestion.getId(), baseSearchSuggestion.getType()));
                        }
                        sb.append(arrayList7);
                        sb.append(", actual: ");
                        List<? extends BaseSearchResult> list2 = remoteResults;
                        ArrayList arrayList8 = new ArrayList(kotlin.collections.g.v(list2, 10));
                        for (BaseSearchResult baseSearchResult3 : list2) {
                            arrayList8.add(TuplesKt.a(baseSearchResult3.getId(), baseSearchResult3.getTypes()));
                        }
                        sb.append(arrayList8);
                        LogKt.logw$default(sb.toString().toString(), null, 2, null);
                    }
                    if (remoteResults.size() != arrayList3.size()) {
                        Collection<BaseSearchResult> collectionValues = map.values();
                        Intrinsics.i(collectionValues, "alreadyResolved.values");
                        return CollectionsKt___CollectionsKt.A0(collectionValues, remoteResults);
                    }
                    int size = map.size() + remoteResults.size();
                    ArrayList arrayList9 = new ArrayList(size);
                    IntRange intRangeT = kotlin.ranges.d.t(0, size);
                    HashMap<Integer, BaseSearchResult> map2 = map;
                    ArrayList arrayList10 = new ArrayList(kotlin.collections.g.v(intRangeT, 10));
                    Iterator<Integer> it3 = intRangeT.iterator();
                    while (it3.hasNext()) {
                        int iNextInt = ((IntIterator) it3).nextInt();
                        if (map2.get(Integer.valueOf(iNextInt)) != null) {
                            BaseSearchResult baseSearchResult4 = map2.get(Integer.valueOf(iNextInt));
                            Intrinsics.g(baseSearchResult4);
                            baseSearchResult2 = baseSearchResult4;
                        } else {
                            baseSearchResult2 = remoteResults.get(i9);
                            i9++;
                        }
                        Intrinsics.i(baseSearchResult2, "if (alreadyResolved[inde…                        }");
                        arrayList10.add(Boolean.valueOf(arrayList9.add(baseSearchResult2)));
                    }
                    return arrayList9;
                }
            }));
        }
        throw new IllegalArgumentException("No suggestions were provided! Please, provide at least 1 suggestion.".toString());
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask search(@NotNull String categoryName, @NotNull CategorySearchOptions options, @NotNull Executor executor, @NotNull SearchCallback callback) {
        Intrinsics.j(categoryName, "categoryName");
        Intrinsics.j(options, "options");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        this.activityReporter.reportActivity("search-engine-category-search");
        return makeRequest(new BaseSearchCallbackAdapter(callback), new AnonymousClass2(categoryName, options, executor));
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask search(@NotNull ReverseGeoOptions options, @NotNull Executor executor, @NotNull SearchCallback callback) {
        Intrinsics.j(options, "options");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        this.activityReporter.reportActivity("search-engine-reverse-geocoding");
        return makeRequest(new BaseSearchCallbackAdapter(callback), new AnonymousClass3(options, executor));
    }

    @Override // com.mapbox.search.SearchEngine
    @NotNull
    public AsyncOperationTask select(@NotNull SearchSuggestion suggestion, @NotNull SelectOptions options, @NotNull Executor executor, @NotNull SearchSelectionCallback callback) {
        Intrinsics.j(suggestion, "suggestion");
        Intrinsics.j(options, "options");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        this.activityReporter.reportActivity("search-engine-forward-geocoding-selection");
        LogKt.logd$default("select(" + suggestion + SearchAddress.SEPARATOR + options + ") called", null, 2, null);
        com.mapbox.search.internal.bindgen.RequestOptions requestOptionsMapToCore = RequestOptionsKt.mapToCore(suggestion.getRequestOptions());
        BaseSearchSuggestion base = suggestion.getBase();
        if (base instanceof BaseGeocodingCompatSearchSuggestion) {
            return select$completeSearchResultSelection(callback, this, requestOptionsMapToCore, options, executor, suggestion, new com.mapbox.search.result.SearchResult(new BaseServerSearchResultImpl(kotlin.collections.e.e(((BaseGeocodingCompatSearchSuggestion) base).getSearchResultType()), base.getRawSearchResult(), RequestOptionsKt.mapToBase(suggestion.getRequestOptions()))));
        }
        if (base instanceof BaseServerSearchSuggestion) {
            return makeRequest(new BaseSearchSelectionCallbackAdapter(callback), new AnonymousClass8(suggestion, this, requestOptionsMapToCore, base, executor, options));
        }
        if (base instanceof BaseIndexableRecordSearchSuggestion) {
            return select$completeSearchResultSelection(callback, this, requestOptionsMapToCore, options, executor, suggestion, new com.mapbox.search.result.SearchResult(new BaseIndexableRecordSearchResultImpl(((BaseIndexableRecordSearchSuggestion) base).getRecord(), base.getRawSearchResult(), RequestOptionsKt.mapToBase(suggestion.getRequestOptions()))));
        }
        throw new NoWhenBranchMatchedException();
    }
}
