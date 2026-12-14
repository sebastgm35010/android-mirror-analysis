package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.TileStore;
import com.mapbox.common.TilesetDescriptor;
import com.mapbox.geojson.Point;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SearchEngine implements SearchEngineInterface {
    protected long peer;

    private static class SearchEnginePeerCleaner implements Runnable {
        private long peer;

        public SearchEnginePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchEngine.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public SearchEngine(@NonNull EngineOptions engineOptions, @Nullable LocationProvider locationProvider) {
        initialize(engineOptions, locationProvider);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native TilesetDescriptor createPlacesTilesetDescriptor(@NonNull String str, @NonNull String str2);

    @NonNull
    public static native TilesetDescriptor createTilesetDescriptor(@NonNull String str, @NonNull String str2);

    @NonNull
    public static native UserRecordsLayer createUserLayer(@NonNull String str, int i7);

    @NonNull
    public static native String formatAddress(@NonNull SearchAddress searchAddress);

    @NonNull
    public static native List<Integer> getHighlights(@NonNull String str, @NonNull String str2);

    private native void initialize(@NonNull EngineOptions engineOptions, @Nullable LocationProvider locationProvider);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new SearchEnginePeerCleaner(j7));
    }

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void addOfflineIndexObserver(@NonNull OfflineIndexObserver offlineIndexObserver);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void addUserLayer(@NonNull UserRecordsLayer userRecordsLayer);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void cancel(long j7);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void getAddressesOffline(@NonNull String str, @NonNull Point point, double d7, @NonNull SearchCallback searchCallback);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native long listCategories(@NonNull CategoryOptions categoryOptions, @NonNull CategoriesCallback categoriesCallback);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void makeFeedbackEvent(@NonNull RequestOptions requestOptions, @Nullable SearchResult searchResult, @NonNull FeedbackEventCallback feedbackEventCallback);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void onSelected(@NonNull RequestOptions requestOptions, @NonNull SearchResult searchResult);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void removeOfflineIndexObserver(@NonNull OfflineIndexObserver offlineIndexObserver);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void removeUserLayer(@NonNull UserRecordsLayer userRecordsLayer);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native long retrieve(@NonNull RequestOptions requestOptions, @NonNull SearchResult searchResult, @NonNull SearchCallback searchCallback);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native long retrieveBucket(@NonNull RequestOptions requestOptions, @NonNull List<SearchResult> list, @NonNull SearchCallback searchCallback);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native long reverseGeocoding(@NonNull ReverseGeoOptions reverseGeoOptions, @NonNull SearchCallback searchCallback);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void reverseGeocodingOffline(@NonNull ReverseGeoOptions reverseGeoOptions, @NonNull SearchCallback searchCallback);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native long search(@NonNull String str, @NonNull List<String> list, @NonNull SearchOptions searchOptions, @NonNull SearchCallback searchCallback);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void searchOffline(@NonNull String str, @NonNull List<String> list, @NonNull SearchOptions searchOptions, @NonNull SearchCallback searchCallback);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void selectTileset(@Nullable String str, @Nullable String str2);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void sendFeedback(@NonNull FeedbackProperties feedbackProperties, @NonNull SearchResponse searchResponse, @Nullable SearchResult searchResult);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void setTileStore(@Nullable TileStore tileStore);

    @Override // com.mapbox.search.internal.bindgen.SearchEngineInterface
    public native void setTileStore(@Nullable TileStore tileStore, @NonNull VoidCallback voidCallback);

    protected SearchEngine(long j7) {
        setPeer(j7);
    }
}
