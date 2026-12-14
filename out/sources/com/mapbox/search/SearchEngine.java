package com.mapbox.search;

import com.google.android.gms.actions.SearchIntents;
import com.mapbox.search.analytics.AnalyticsService;
import com.mapbox.search.base.StubCompletionCallback;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.common.concurrent.SearchSdkMainThreadWorker;
import com.mapbox.search.record.IndexableDataProvider;
import com.mapbox.search.record.IndexableRecord;
import com.mapbox.search.result.SearchSuggestion;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 /2\u00020\u0001:\u0001/J.\u0010\u000e\u001a\u00020\u000f\"\b\b\u0000\u0010\u0010*\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J6\u0010\u000e\u001a\u00020\u000f\"\b\b\u0000\u0010\u0010*\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00132\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J\u0018\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001cH\u0016J \u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u001cH&J\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020 H\u0016J \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020 H&J \u0010\u001d\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020 H\u0016J(\u0010\u001d\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020 H&J \u0010\u001d\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020%H\u0016J(\u0010\u001d\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020%H&J\u0018\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020)H\u0016J \u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020)H\u0016J(\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020)H&J\u001e\u0010&\u001a\u00020\u000f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020(0,2\u0006\u0010\u0014\u001a\u00020-H\u0016J&\u0010&\u001a\u00020\u000f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020(0,2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020-H&J.\u0010.\u001a\u00020\u000f\"\b\b\u0000\u0010\u0010*\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J6\u0010.\u001a\u00020\u000f\"\b\b\u0000\u0010\u0010*\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00132\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u00060"}, d2 = {"Lcom/mapbox/search/SearchEngine;", "", "analyticsService", "Lcom/mapbox/search/analytics/AnalyticsService;", "getAnalyticsService", "()Lcom/mapbox/search/analytics/AnalyticsService;", "apiType", "Lcom/mapbox/search/ApiType;", "getApiType", "()Lcom/mapbox/search/ApiType;", "settings", "Lcom/mapbox/search/SearchEngineSettings;", "getSettings", "()Lcom/mapbox/search/SearchEngineSettings;", "registerDataProvider", "Lcom/mapbox/search/common/AsyncOperationTask;", "R", "Lcom/mapbox/search/record/IndexableRecord;", "dataProvider", "Lcom/mapbox/search/record/IndexableDataProvider;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "", "executor", "Ljava/util/concurrent/Executor;", "retrieve", "mapboxId", "", "Lcom/mapbox/search/SearchResultCallback;", "search", "options", "Lcom/mapbox/search/ReverseGeoOptions;", "Lcom/mapbox/search/SearchCallback;", "categoryName", "Lcom/mapbox/search/CategorySearchOptions;", SearchIntents.EXTRA_QUERY, "Lcom/mapbox/search/SearchOptions;", "Lcom/mapbox/search/SearchSuggestionsCallback;", "select", "suggestion", "Lcom/mapbox/search/result/SearchSuggestion;", "Lcom/mapbox/search/SearchSelectionCallback;", "Lcom/mapbox/search/SelectOptions;", "suggestions", "", "Lcom/mapbox/search/SearchMultipleSelectionCallback;", "unregisterDataProvider", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SearchEngine {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J2\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007J*\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¨\u0006\u000f"}, d2 = {"Lcom/mapbox/search/SearchEngine$Companion;", "", "()V", "createSearchEngine", "Lcom/mapbox/search/SearchEngine;", "apiType", "Lcom/mapbox/search/ApiType;", "settings", "Lcom/mapbox/search/SearchEngineSettings;", "createSearchEngineWithBuiltInDataProviders", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SearchEngine createSearchEngineWithBuiltInDataProviders$default(Companion companion, SearchEngineSettings searchEngineSettings, Executor executor, CompletionCallback completionCallback, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                executor = SearchSdkMainThreadWorker.INSTANCE.getMainExecutor();
            }
            if ((i7 & 4) != 0) {
                completionCallback = new StubCompletionCallback();
            }
            return companion.createSearchEngineWithBuiltInDataProviders(searchEngineSettings, executor, (CompletionCallback<Unit>) completionCallback);
        }

        @JvmStatic
        @NotNull
        public final SearchEngine createSearchEngine(@NotNull SearchEngineSettings settings) {
            Intrinsics.j(settings, "settings");
            return createSearchEngine(ApiType.GEOCODING, settings);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull ApiType apiType, @NotNull SearchEngineSettings settings) {
            Intrinsics.j(apiType, "apiType");
            Intrinsics.j(settings, "settings");
            return createSearchEngineWithBuiltInDataProviders$default(this, apiType, settings, null, null, 12, null);
        }

        @JvmStatic
        @NotNull
        public final SearchEngine createSearchEngine(@NotNull ApiType apiType, @NotNull SearchEngineSettings settings) {
            Intrinsics.j(apiType, "apiType");
            Intrinsics.j(settings, "settings");
            return SearchEngineFactory.createSearchEngine$default(new SearchEngineFactory(), apiType, settings, null, null, 12, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull ApiType apiType, @NotNull SearchEngineSettings settings, @NotNull Executor executor) {
            Intrinsics.j(apiType, "apiType");
            Intrinsics.j(settings, "settings");
            Intrinsics.j(executor, "executor");
            return createSearchEngineWithBuiltInDataProviders$default(this, apiType, settings, executor, null, 8, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull SearchEngineSettings settings) {
            Intrinsics.j(settings, "settings");
            return createSearchEngineWithBuiltInDataProviders$default(this, settings, null, null, 6, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SearchEngine createSearchEngineWithBuiltInDataProviders$default(Companion companion, ApiType apiType, SearchEngineSettings searchEngineSettings, Executor executor, CompletionCallback completionCallback, int i7, Object obj) {
            if ((i7 & 4) != 0) {
                executor = SearchSdkMainThreadWorker.INSTANCE.getMainExecutor();
            }
            if ((i7 & 8) != 0) {
                completionCallback = new StubCompletionCallback();
            }
            return companion.createSearchEngineWithBuiltInDataProviders(apiType, searchEngineSettings, executor, completionCallback);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull SearchEngineSettings settings, @NotNull Executor executor) {
            Intrinsics.j(settings, "settings");
            Intrinsics.j(executor, "executor");
            return createSearchEngineWithBuiltInDataProviders$default(this, settings, executor, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull SearchEngineSettings settings, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(settings, "settings");
            Intrinsics.j(executor, "executor");
            Intrinsics.j(callback, "callback");
            return createSearchEngineWithBuiltInDataProviders(ApiType.GEOCODING, settings, executor, callback);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull ApiType apiType, @NotNull SearchEngineSettings settings, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(apiType, "apiType");
            Intrinsics.j(settings, "settings");
            Intrinsics.j(executor, "executor");
            Intrinsics.j(callback, "callback");
            return new SearchEngineFactory().createSearchEngineWithBuiltInDataProviders(apiType, settings, executor, callback);
        }
    }

    @JvmStatic
    @NotNull
    static SearchEngine createSearchEngine(@NotNull ApiType apiType, @NotNull SearchEngineSettings searchEngineSettings) {
        return INSTANCE.createSearchEngine(apiType, searchEngineSettings);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull ApiType apiType, @NotNull SearchEngineSettings searchEngineSettings) {
        return INSTANCE.createSearchEngineWithBuiltInDataProviders(apiType, searchEngineSettings);
    }

    @NotNull
    AnalyticsService getAnalyticsService();

    @NotNull
    ApiType getApiType();

    @NotNull
    SearchEngineSettings getSettings();

    @NotNull
    <R extends IndexableRecord> AsyncOperationTask registerDataProvider(@NotNull IndexableDataProvider<R> dataProvider, @NotNull CompletionCallback<Unit> callback);

    @NotNull
    <R extends IndexableRecord> AsyncOperationTask registerDataProvider(@NotNull IndexableDataProvider<R> dataProvider, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback);

    @NotNull
    AsyncOperationTask retrieve(@NotNull String mapboxId, @NotNull SearchResultCallback callback);

    @NotNull
    AsyncOperationTask retrieve(@NotNull String mapboxId, @NotNull Executor executor, @NotNull SearchResultCallback callback);

    @NotNull
    AsyncOperationTask search(@NotNull ReverseGeoOptions options, @NotNull SearchCallback callback);

    @NotNull
    AsyncOperationTask search(@NotNull ReverseGeoOptions options, @NotNull Executor executor, @NotNull SearchCallback callback);

    @NotNull
    AsyncOperationTask search(@NotNull String categoryName, @NotNull CategorySearchOptions options, @NotNull SearchCallback callback);

    @NotNull
    AsyncOperationTask search(@NotNull String categoryName, @NotNull CategorySearchOptions options, @NotNull Executor executor, @NotNull SearchCallback callback);

    @NotNull
    AsyncOperationTask search(@NotNull String query, @NotNull SearchOptions options, @NotNull SearchSuggestionsCallback callback);

    @NotNull
    AsyncOperationTask search(@NotNull String query, @NotNull SearchOptions options, @NotNull Executor executor, @NotNull SearchSuggestionsCallback callback);

    @NotNull
    AsyncOperationTask select(@NotNull SearchSuggestion suggestion, @NotNull SearchSelectionCallback callback);

    @NotNull
    AsyncOperationTask select(@NotNull SearchSuggestion suggestion, @NotNull SelectOptions options, @NotNull SearchSelectionCallback callback);

    @NotNull
    AsyncOperationTask select(@NotNull SearchSuggestion suggestion, @NotNull SelectOptions options, @NotNull Executor executor, @NotNull SearchSelectionCallback callback);

    @NotNull
    AsyncOperationTask select(@NotNull List<SearchSuggestion> suggestions, @NotNull SearchMultipleSelectionCallback callback);

    @NotNull
    AsyncOperationTask select(@NotNull List<SearchSuggestion> suggestions, @NotNull Executor executor, @NotNull SearchMultipleSelectionCallback callback);

    @NotNull
    <R extends IndexableRecord> AsyncOperationTask unregisterDataProvider(@NotNull IndexableDataProvider<R> dataProvider, @NotNull CompletionCallback<Unit> callback);

    @NotNull
    <R extends IndexableRecord> AsyncOperationTask unregisterDataProvider(@NotNull IndexableDataProvider<R> dataProvider, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback);

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask registerDataProvider(@NotNull SearchEngine searchEngine, @NotNull IndexableDataProvider<R> dataProvider, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(searchEngine, "this");
            Intrinsics.j(dataProvider, "dataProvider");
            Intrinsics.j(callback, "callback");
            return searchEngine.registerDataProvider(dataProvider, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask retrieve(@NotNull SearchEngine searchEngine, @NotNull String mapboxId, @NotNull SearchResultCallback callback) {
            Intrinsics.j(searchEngine, "this");
            Intrinsics.j(mapboxId, "mapboxId");
            Intrinsics.j(callback, "callback");
            return searchEngine.retrieve(mapboxId, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask search(@NotNull SearchEngine searchEngine, @NotNull String query, @NotNull SearchOptions options, @NotNull SearchSuggestionsCallback callback) {
            Intrinsics.j(searchEngine, "this");
            Intrinsics.j(query, "query");
            Intrinsics.j(options, "options");
            Intrinsics.j(callback, "callback");
            return searchEngine.search(query, options, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask select(@NotNull SearchEngine searchEngine, @NotNull SearchSuggestion suggestion, @NotNull SearchSelectionCallback callback) {
            Intrinsics.j(searchEngine, "this");
            Intrinsics.j(suggestion, "suggestion");
            Intrinsics.j(callback, "callback");
            return searchEngine.select(suggestion, new SelectOptions(false, 1, null), SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static <R extends IndexableRecord> AsyncOperationTask unregisterDataProvider(@NotNull SearchEngine searchEngine, @NotNull IndexableDataProvider<R> dataProvider, @NotNull CompletionCallback<Unit> callback) {
            Intrinsics.j(searchEngine, "this");
            Intrinsics.j(dataProvider, "dataProvider");
            Intrinsics.j(callback, "callback");
            return searchEngine.unregisterDataProvider(dataProvider, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask search(@NotNull SearchEngine searchEngine, @NotNull String categoryName, @NotNull CategorySearchOptions options, @NotNull SearchCallback callback) {
            Intrinsics.j(searchEngine, "this");
            Intrinsics.j(categoryName, "categoryName");
            Intrinsics.j(options, "options");
            Intrinsics.j(callback, "callback");
            return searchEngine.search(categoryName, options, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask select(@NotNull SearchEngine searchEngine, @NotNull SearchSuggestion suggestion, @NotNull SelectOptions options, @NotNull SearchSelectionCallback callback) {
            Intrinsics.j(searchEngine, "this");
            Intrinsics.j(suggestion, "suggestion");
            Intrinsics.j(options, "options");
            Intrinsics.j(callback, "callback");
            return searchEngine.select(suggestion, options, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask search(@NotNull SearchEngine searchEngine, @NotNull ReverseGeoOptions options, @NotNull SearchCallback callback) {
            Intrinsics.j(searchEngine, "this");
            Intrinsics.j(options, "options");
            Intrinsics.j(callback, "callback");
            return searchEngine.search(options, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask select(@NotNull SearchEngine searchEngine, @NotNull List<SearchSuggestion> suggestions, @NotNull SearchMultipleSelectionCallback callback) {
            Intrinsics.j(searchEngine, "this");
            Intrinsics.j(suggestions, "suggestions");
            Intrinsics.j(callback, "callback");
            return searchEngine.select(suggestions, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }
    }

    @JvmStatic
    @NotNull
    static SearchEngine createSearchEngine(@NotNull SearchEngineSettings searchEngineSettings) {
        return INSTANCE.createSearchEngine(searchEngineSettings);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull ApiType apiType, @NotNull SearchEngineSettings searchEngineSettings, @NotNull Executor executor) {
        return INSTANCE.createSearchEngineWithBuiltInDataProviders(apiType, searchEngineSettings, executor);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull ApiType apiType, @NotNull SearchEngineSettings searchEngineSettings, @NotNull Executor executor, @NotNull CompletionCallback<Unit> completionCallback) {
        return INSTANCE.createSearchEngineWithBuiltInDataProviders(apiType, searchEngineSettings, executor, completionCallback);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull SearchEngineSettings searchEngineSettings) {
        return INSTANCE.createSearchEngineWithBuiltInDataProviders(searchEngineSettings);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull SearchEngineSettings searchEngineSettings, @NotNull Executor executor) {
        return INSTANCE.createSearchEngineWithBuiltInDataProviders(searchEngineSettings, executor);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull SearchEngineSettings searchEngineSettings, @NotNull Executor executor, @NotNull CompletionCallback<Unit> completionCallback) {
        return INSTANCE.createSearchEngineWithBuiltInDataProviders(searchEngineSettings, executor, completionCallback);
    }
}
