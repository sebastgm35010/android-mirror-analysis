package com.mapbox.search;

import com.mapbox.geojson.BoundingBox;
import com.mapbox.search.analytics.AnalyticsService;
import com.mapbox.search.base.BaseSearchSdkInitializerImpl;
import com.mapbox.search.base.StubCompletionCallback;
import com.mapbox.search.base.core.UserActivityReporterKt;
import com.mapbox.search.base.location.LocationEngineAdapter;
import com.mapbox.search.base.location.WrapperLocationProvider;
import com.mapbox.search.base.record.SearchHistoryService;
import com.mapbox.search.base.utils.UserAgentProvider;
import com.mapbox.search.base.utils.extension.BoundingBoxKt;
import com.mapbox.search.common.CompletionCallback;
import com.mapbox.search.common.concurrent.SearchSdkMainThreadWorker;
import com.mapbox.search.internal.bindgen.EngineOptions;
import com.mapbox.search.internal.bindgen.LocationProvider;
import com.mapbox.search.internal.bindgen.LonLatBBox;
import com.mapbox.search.internal.bindgen.SearchEngineInterface;
import com.mapbox.search.internal.bindgen.UserActivityReporter;
import com.mapbox.search.utils.CompoundCompletionCallback;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\b\u0002\u0010\f\u001a\u00060\u0004j\u0002`\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eJ2\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007J*\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/SearchEngineFactory;", "", "()V", "createCoreEngineByApiType", "Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;", "Lcom/mapbox/search/base/core/CoreSearchEngineInterface;", "apiType", "Lcom/mapbox/search/ApiType;", "settings", "Lcom/mapbox/search/SearchEngineSettings;", "createSearchEngine", "Lcom/mapbox/search/SearchEngine;", "coreEngine", "analyticsService", "Lcom/mapbox/search/analytics/AnalyticsService;", "createSearchEngineWithBuiltInDataProviders", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lcom/mapbox/search/common/CompletionCallback;", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchEngineFactory {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiType.values().length];
            iArr[ApiType.GEOCODING.ordinal()] = 1;
            iArr[ApiType.SBS.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final SearchEngineInterface createCoreEngineByApiType(ApiType apiType, final SearchEngineSettings settings) {
        String geocodingEndpointBaseUrl;
        int i7 = WhenMappings.$EnumSwitchMapping$0[apiType.ordinal()];
        if (i7 == 1) {
            geocodingEndpointBaseUrl = settings.getGeocodingEndpointBaseUrl();
        } else {
            if (i7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            geocodingEndpointBaseUrl = settings.getSingleBoxSearchBaseUrl();
        }
        return new com.mapbox.search.internal.bindgen.SearchEngine(new EngineOptions(settings.getAccessToken(), geocodingEndpointBaseUrl, ApiTypeKt.mapToCore(apiType), UserAgentProvider.INSTANCE.getUserAgent(), null), settings.getLocationEngine() instanceof LocationProvider ? (LocationProvider) settings.getLocationEngine() : new WrapperLocationProvider(new LocationEngineAdapter(BaseSearchSdkInitializerImpl.INSTANCE.getApp(), settings.getLocationEngine(), null, null, 12, null), new Function0<LonLatBBox>() { // from class: com.mapbox.search.SearchEngineFactory$createCoreEngineByApiType$coreLocationProvider$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final LonLatBBox invoke() {
                BoundingBox viewport;
                ViewportProvider viewportProvider = settings.getViewportProvider();
                if (viewportProvider == null || (viewport = viewportProvider.getViewport()) == null) {
                    return null;
                }
                return BoundingBoxKt.mapToCore(viewport);
            }
        }));
    }

    public static /* synthetic */ SearchEngine createSearchEngine$default(SearchEngineFactory searchEngineFactory, ApiType apiType, SearchEngineSettings searchEngineSettings, SearchEngineInterface searchEngineInterface, AnalyticsService analyticsService, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            searchEngineInterface = searchEngineFactory.createCoreEngineByApiType(apiType, searchEngineSettings);
        }
        if ((i7 & 8) != 0) {
            analyticsService = MapboxSearchSdk.INSTANCE.createAnalyticsService(searchEngineSettings, searchEngineInterface);
        }
        return searchEngineFactory.createSearchEngine(apiType, searchEngineSettings, searchEngineInterface, analyticsService);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchEngine createSearchEngineWithBuiltInDataProviders$default(SearchEngineFactory searchEngineFactory, SearchEngineSettings searchEngineSettings, Executor executor, CompletionCallback completionCallback, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            executor = SearchSdkMainThreadWorker.INSTANCE.getMainExecutor();
        }
        if ((i7 & 4) != 0) {
            completionCallback = new StubCompletionCallback();
        }
        return searchEngineFactory.createSearchEngineWithBuiltInDataProviders(searchEngineSettings, executor, (CompletionCallback<Unit>) completionCallback);
    }

    @NotNull
    public final SearchEngine createSearchEngine(@NotNull ApiType apiType, @NotNull SearchEngineSettings settings, @NotNull SearchEngineInterface coreEngine, @NotNull AnalyticsService analyticsService) {
        Intrinsics.j(apiType, "apiType");
        Intrinsics.j(settings, "settings");
        Intrinsics.j(coreEngine, "coreEngine");
        Intrinsics.j(analyticsService, "analyticsService");
        UserActivityReporter userActivityReporter$default = UserActivityReporterKt.getUserActivityReporter$default(settings.getAccessToken(), null, null, 6, null);
        SearchHistoryService searchHistoryServiceHistoryService = ServiceProvider.INSTANCE.getINTERNAL_INSTANCE$mapbox_search_android_ndk27_release().historyService();
        MapboxSearchSdk mapboxSearchSdk = MapboxSearchSdk.INSTANCE;
        return new SearchEngineImpl(apiType, settings, analyticsService, coreEngine, userActivityReporter$default, searchHistoryServiceHistoryService, mapboxSearchSdk.getSearchRequestContextProvider(), mapboxSearchSdk.getSearchResultFactory(), null, mapboxSearchSdk.getIndexableDataProvidersRegistry(), 256, null);
    }

    @JvmOverloads
    @NotNull
    public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull ApiType apiType, @NotNull SearchEngineSettings settings) {
        Intrinsics.j(apiType, "apiType");
        Intrinsics.j(settings, "settings");
        return createSearchEngineWithBuiltInDataProviders$default(this, apiType, settings, null, null, 12, null);
    }

    @JvmOverloads
    @NotNull
    public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull ApiType apiType, @NotNull SearchEngineSettings settings, @NotNull Executor executor) {
        Intrinsics.j(apiType, "apiType");
        Intrinsics.j(settings, "settings");
        Intrinsics.j(executor, "executor");
        return createSearchEngineWithBuiltInDataProviders$default(this, apiType, settings, executor, null, 8, null);
    }

    @JvmOverloads
    @NotNull
    public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull SearchEngineSettings settings) {
        Intrinsics.j(settings, "settings");
        return createSearchEngineWithBuiltInDataProviders$default(this, settings, null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchEngine createSearchEngineWithBuiltInDataProviders$default(SearchEngineFactory searchEngineFactory, ApiType apiType, SearchEngineSettings searchEngineSettings, Executor executor, CompletionCallback completionCallback, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            executor = SearchSdkMainThreadWorker.INSTANCE.getMainExecutor();
        }
        if ((i7 & 8) != 0) {
            completionCallback = new StubCompletionCallback();
        }
        return searchEngineFactory.createSearchEngineWithBuiltInDataProviders(apiType, searchEngineSettings, executor, completionCallback);
    }

    @JvmOverloads
    @NotNull
    public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull SearchEngineSettings settings, @NotNull Executor executor) {
        Intrinsics.j(settings, "settings");
        Intrinsics.j(executor, "executor");
        return createSearchEngineWithBuiltInDataProviders$default(this, settings, executor, null, 4, null);
    }

    @JvmOverloads
    @NotNull
    public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull SearchEngineSettings settings, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback) {
        Intrinsics.j(settings, "settings");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        return createSearchEngineWithBuiltInDataProviders(ApiType.GEOCODING, settings, executor, callback);
    }

    @JvmOverloads
    @NotNull
    public final SearchEngine createSearchEngineWithBuiltInDataProviders(@NotNull ApiType apiType, @NotNull SearchEngineSettings settings, @NotNull Executor executor, @NotNull CompletionCallback<Unit> callback) {
        Intrinsics.j(apiType, "apiType");
        Intrinsics.j(settings, "settings");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        SearchEngineInterface searchEngineInterfaceCreateCoreEngineByApiType = createCoreEngineByApiType(apiType, settings);
        SearchEngine searchEngineCreateSearchEngine = createSearchEngine(apiType, settings, searchEngineInterfaceCreateCoreEngineByApiType, MapboxSearchSdk.INSTANCE.createAnalyticsService(settings, searchEngineInterfaceCreateCoreEngineByApiType));
        CompoundCompletionCallback compoundCompletionCallback = new CompoundCompletionCallback(2, executor, callback);
        ServiceProvider.Companion companion = ServiceProvider.INSTANCE;
        compoundCompletionCallback.addInnerTask(searchEngineCreateSearchEngine.registerDataProvider(companion.getInstance().historyDataProvider(), executor, compoundCompletionCallback));
        compoundCompletionCallback.addInnerTask(searchEngineCreateSearchEngine.registerDataProvider(companion.getInstance().getFavoritesDataProvider(), executor, compoundCompletionCallback));
        return searchEngineCreateSearchEngine;
    }
}
