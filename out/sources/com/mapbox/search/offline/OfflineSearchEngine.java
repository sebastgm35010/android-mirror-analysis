package com.mapbox.search.offline;

import android.app.Application;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.bindgen.Value;
import com.mapbox.common.TileDataDomain;
import com.mapbox.common.TileStore;
import com.mapbox.common.TileStoreOptions;
import com.mapbox.common.TilesetDescriptor;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.BaseSearchSdkInitializerImpl;
import com.mapbox.search.base.SearchRequestContextProvider;
import com.mapbox.search.base.core.UserActivityReporterKt;
import com.mapbox.search.base.location.LocationEngineAdapter;
import com.mapbox.search.base.location.WrapperLocationProvider;
import com.mapbox.search.base.record.IndexableRecordResolver;
import com.mapbox.search.base.result.SearchResultFactory;
import com.mapbox.search.base.utils.AndroidKeyboardLocaleProvider;
import com.mapbox.search.base.utils.UserAgentProvider;
import com.mapbox.search.base.utils.orientation.AndroidScreenOrientationProvider;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.concurrent.SearchSdkMainThreadWorker;
import com.mapbox.search.internal.bindgen.ApiType;
import com.mapbox.search.internal.bindgen.EngineOptions;
import com.mapbox.search.internal.bindgen.SearchEngine;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\bf\u0018\u0000 *2\u00020\u0001:\u0003*+,J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0015H\u0016J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0015H&J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0019H\u0016J \u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0019H&J \u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0019H\u0016J(\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0019H&J(\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u0019H\u0016J0\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0019H&J.\u0010$\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020!0&2\u0006\u0010\b\u001a\u00020\u0019H\u0016J6\u0010$\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020!0&2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0019H&J\u001c\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u001c2\b\u0010)\u001a\u0004\u0018\u00010\u001cH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006-"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngine;", "", "settings", "Lcom/mapbox/search/offline/OfflineSearchEngineSettings;", "getSettings", "()Lcom/mapbox/search/offline/OfflineSearchEngineSettings;", "addEngineReadyCallback", "", "callback", "Lcom/mapbox/search/offline/OfflineSearchEngine$EngineReadyCallback;", "executor", "Ljava/util/concurrent/Executor;", "addOnIndexChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/search/offline/OfflineSearchEngine$OnIndexChangeListener;", "removeEngineReadyCallback", "removeOnIndexChangeListener", "retrieve", "Lcom/mapbox/search/common/AsyncOperationTask;", "feature", "Lcom/mapbox/geojson/Feature;", "Lcom/mapbox/search/offline/OfflineSearchResultCallback;", "reverseGeocoding", "options", "Lcom/mapbox/search/offline/OfflineReverseGeoOptions;", "Lcom/mapbox/search/offline/OfflineSearchCallback;", "search", SearchIntents.EXTRA_QUERY, "", "Lcom/mapbox/search/offline/OfflineSearchOptions;", "searchAddressesNearby", V6FeatureType.STREET, "proximity", "Lcom/mapbox/geojson/Point;", "radiusMeters", "", "searchAlongRoute", PlaceTypes.ROUTE, "", "selectTileset", "dataset", WiseOpenHianalyticsData.UNION_VERSION, "Companion", "EngineReadyCallback", "OnIndexChangeListener", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface OfflineSearchEngine {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u001c\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007J\u001c\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¨\u0006\r"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngine$Companion;", "", "()V", "create", "Lcom/mapbox/search/offline/OfflineSearchEngine;", "settings", "Lcom/mapbox/search/offline/OfflineSearchEngineSettings;", "createPlacesTilesetDescriptor", "Lcom/mapbox/common/TilesetDescriptor;", "dataset", "", WiseOpenHianalyticsData.UNION_VERSION, "createTilesetDescriptor", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static /* synthetic */ TilesetDescriptor createPlacesTilesetDescriptor$default(Companion companion, String str, String str2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = OfflineSearchEngineSettings.DEFAULT_DATASET;
            }
            if ((i7 & 2) != 0) {
                str2 = "";
            }
            return companion.createPlacesTilesetDescriptor(str, str2);
        }

        public static /* synthetic */ TilesetDescriptor createTilesetDescriptor$default(Companion companion, String str, String str2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = OfflineSearchEngineSettings.DEFAULT_DATASET;
            }
            if ((i7 & 2) != 0) {
                str2 = "";
            }
            return companion.createTilesetDescriptor(str, str2);
        }

        @JvmStatic
        @NotNull
        public final OfflineSearchEngine create(@NotNull OfflineSearchEngineSettings settings) {
            Intrinsics.j(settings, "settings");
            Application application = (Application) BaseSearchSdkInitializerImpl.INSTANCE.getAppContext();
            TileStore tileStore = settings.getTileStore();
            TileDataDomain tileDataDomain = TileDataDomain.SEARCH;
            tileStore.setOption(TileStoreOptions.MAPBOX_APIURL, tileDataDomain, Value.valueOf(settings.getTilesBaseUri().toString()));
            settings.getTileStore().setOption(TileStoreOptions.MAPBOX_ACCESS_TOKEN, tileDataDomain, Value.valueOf(settings.getAccessToken()));
            return new OfflineSearchEngineImpl(settings, new SearchEngine(new EngineOptions(settings.getAccessToken(), null, ApiType.SBS, UserAgentProvider.INSTANCE.getUserAgent(), null), new WrapperLocationProvider(new LocationEngineAdapter(application, settings.getLocationEngine(), null, null, 12, null), null)), UserActivityReporterKt.getUserActivityReporter$default(settings.getAccessToken(), null, null, 6, null), new SearchRequestContextProvider(new AndroidKeyboardLocaleProvider(application), new AndroidScreenOrientationProvider(application)), new SearchResultFactory(IndexableRecordResolver.INSTANCE.getEMPTY()), null, 32, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final TilesetDescriptor createPlacesTilesetDescriptor() {
            return createPlacesTilesetDescriptor$default(this, null, null, 3, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final TilesetDescriptor createTilesetDescriptor() {
            return createTilesetDescriptor$default(this, null, null, 3, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final TilesetDescriptor createPlacesTilesetDescriptor(@NotNull String dataset) {
            Intrinsics.j(dataset, "dataset");
            return createPlacesTilesetDescriptor$default(this, dataset, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final TilesetDescriptor createTilesetDescriptor(@NotNull String dataset) {
            Intrinsics.j(dataset, "dataset");
            return createTilesetDescriptor$default(this, dataset, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final TilesetDescriptor createPlacesTilesetDescriptor(@NotNull String dataset, @NotNull String version) {
            Intrinsics.j(dataset, "dataset");
            Intrinsics.j(version, "version");
            TilesetDescriptor tilesetDescriptorCreatePlacesTilesetDescriptor = SearchEngine.createPlacesTilesetDescriptor(dataset, version);
            Intrinsics.i(tilesetDescriptorCreatePlacesTilesetDescriptor, "createPlacesTilesetDescriptor(dataset, version)");
            return tilesetDescriptorCreatePlacesTilesetDescriptor;
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final TilesetDescriptor createTilesetDescriptor(@NotNull String dataset, @NotNull String version) {
            Intrinsics.j(dataset, "dataset");
            Intrinsics.j(version, "version");
            TilesetDescriptor tilesetDescriptorCreateTilesetDescriptor = SearchEngine.createTilesetDescriptor(dataset, version);
            Intrinsics.i(tilesetDescriptorCreateTilesetDescriptor, "createTilesetDescriptor(dataset, version)");
            return tilesetDescriptorCreateTilesetDescriptor;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void addEngineReadyCallback(@NotNull OfflineSearchEngine offlineSearchEngine, @NotNull EngineReadyCallback callback) {
            Intrinsics.j(offlineSearchEngine, "this");
            Intrinsics.j(callback, "callback");
            offlineSearchEngine.addEngineReadyCallback(SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        public static void addOnIndexChangeListener(@NotNull OfflineSearchEngine offlineSearchEngine, @NotNull OnIndexChangeListener listener) {
            Intrinsics.j(offlineSearchEngine, "this");
            Intrinsics.j(listener, "listener");
            offlineSearchEngine.addOnIndexChangeListener(SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), listener);
        }

        @NotNull
        public static AsyncOperationTask retrieve(@NotNull OfflineSearchEngine offlineSearchEngine, @NotNull Feature feature, @NotNull OfflineSearchResultCallback callback) {
            Intrinsics.j(offlineSearchEngine, "this");
            Intrinsics.j(feature, "feature");
            Intrinsics.j(callback, "callback");
            return offlineSearchEngine.retrieve(feature, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask reverseGeocoding(@NotNull OfflineSearchEngine offlineSearchEngine, @NotNull OfflineReverseGeoOptions options, @NotNull OfflineSearchCallback callback) {
            Intrinsics.j(offlineSearchEngine, "this");
            Intrinsics.j(options, "options");
            Intrinsics.j(callback, "callback");
            return offlineSearchEngine.reverseGeocoding(options, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask search(@NotNull OfflineSearchEngine offlineSearchEngine, @NotNull String query, @NotNull OfflineSearchOptions options, @NotNull OfflineSearchCallback callback) {
            Intrinsics.j(offlineSearchEngine, "this");
            Intrinsics.j(query, "query");
            Intrinsics.j(options, "options");
            Intrinsics.j(callback, "callback");
            return offlineSearchEngine.search(query, options, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask searchAddressesNearby(@NotNull OfflineSearchEngine offlineSearchEngine, @NotNull String street, @NotNull Point proximity, double d7, @NotNull OfflineSearchCallback callback) {
            Intrinsics.j(offlineSearchEngine, "this");
            Intrinsics.j(street, "street");
            Intrinsics.j(proximity, "proximity");
            Intrinsics.j(callback, "callback");
            return offlineSearchEngine.searchAddressesNearby(street, proximity, d7, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }

        @NotNull
        public static AsyncOperationTask searchAlongRoute(@NotNull OfflineSearchEngine offlineSearchEngine, @NotNull String query, @NotNull Point proximity, @NotNull List<Point> route, @NotNull OfflineSearchCallback callback) {
            Intrinsics.j(offlineSearchEngine, "this");
            Intrinsics.j(query, "query");
            Intrinsics.j(proximity, "proximity");
            Intrinsics.j(route, "route");
            Intrinsics.j(callback, "callback");
            return offlineSearchEngine.searchAlongRoute(query, proximity, route, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), callback);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngine$EngineReadyCallback;", "", "onEngineReady", "", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface EngineReadyCallback {
        void onEngineReady();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngine$OnIndexChangeListener;", "", "onError", "", NotificationCompat.CATEGORY_EVENT, "Lcom/mapbox/search/offline/OfflineIndexErrorEvent;", "onIndexChange", "Lcom/mapbox/search/offline/OfflineIndexChangeEvent;", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnIndexChangeListener {
        void onError(@NotNull OfflineIndexError event);

        void onIndexChange(@NotNull OfflineIndexChangeEvent event);
    }

    @JvmStatic
    @NotNull
    static OfflineSearchEngine create(@NotNull OfflineSearchEngineSettings offlineSearchEngineSettings) {
        return INSTANCE.create(offlineSearchEngineSettings);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static TilesetDescriptor createPlacesTilesetDescriptor() {
        return INSTANCE.createPlacesTilesetDescriptor();
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static TilesetDescriptor createTilesetDescriptor() {
        return INSTANCE.createTilesetDescriptor();
    }

    void addEngineReadyCallback(@NotNull EngineReadyCallback callback);

    void addEngineReadyCallback(@NotNull Executor executor, @NotNull EngineReadyCallback callback);

    void addOnIndexChangeListener(@NotNull OnIndexChangeListener listener);

    void addOnIndexChangeListener(@NotNull Executor executor, @NotNull OnIndexChangeListener listener);

    @NotNull
    OfflineSearchEngineSettings getSettings();

    void removeEngineReadyCallback(@NotNull EngineReadyCallback callback);

    void removeOnIndexChangeListener(@NotNull OnIndexChangeListener listener);

    @NotNull
    AsyncOperationTask retrieve(@NotNull Feature feature, @NotNull OfflineSearchResultCallback callback);

    @NotNull
    AsyncOperationTask retrieve(@NotNull Feature feature, @NotNull Executor executor, @NotNull OfflineSearchResultCallback callback);

    @NotNull
    AsyncOperationTask reverseGeocoding(@NotNull OfflineReverseGeoOptions options, @NotNull OfflineSearchCallback callback);

    @NotNull
    AsyncOperationTask reverseGeocoding(@NotNull OfflineReverseGeoOptions options, @NotNull Executor executor, @NotNull OfflineSearchCallback callback);

    @NotNull
    AsyncOperationTask search(@NotNull String query, @NotNull OfflineSearchOptions options, @NotNull OfflineSearchCallback callback);

    @NotNull
    AsyncOperationTask search(@NotNull String query, @NotNull OfflineSearchOptions options, @NotNull Executor executor, @NotNull OfflineSearchCallback callback);

    @NotNull
    AsyncOperationTask searchAddressesNearby(@NotNull String street, @NotNull Point proximity, double radiusMeters, @NotNull OfflineSearchCallback callback);

    @NotNull
    AsyncOperationTask searchAddressesNearby(@NotNull String street, @NotNull Point proximity, double radiusMeters, @NotNull Executor executor, @NotNull OfflineSearchCallback callback);

    @NotNull
    AsyncOperationTask searchAlongRoute(@NotNull String query, @NotNull Point proximity, @NotNull List<Point> route, @NotNull OfflineSearchCallback callback);

    @NotNull
    AsyncOperationTask searchAlongRoute(@NotNull String query, @NotNull Point proximity, @NotNull List<Point> route, @NotNull Executor executor, @NotNull OfflineSearchCallback callback);

    void selectTileset(@Nullable String dataset, @Nullable String version);

    @JvmStatic
    @JvmOverloads
    @NotNull
    static TilesetDescriptor createPlacesTilesetDescriptor(@NotNull String str) {
        return INSTANCE.createPlacesTilesetDescriptor(str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static TilesetDescriptor createTilesetDescriptor(@NotNull String str) {
        return INSTANCE.createTilesetDescriptor(str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static TilesetDescriptor createPlacesTilesetDescriptor(@NotNull String str, @NotNull String str2) {
        return INSTANCE.createPlacesTilesetDescriptor(str, str2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    static TilesetDescriptor createTilesetDescriptor(@NotNull String str, @NotNull String str2) {
        return INSTANCE.createTilesetDescriptor(str, str2);
    }
}
