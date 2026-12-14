package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.common.TileStore;
import com.mapbox.geojson.Point;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface SearchEngineInterface {
    void addOfflineIndexObserver(@NonNull OfflineIndexObserver offlineIndexObserver);

    void addUserLayer(@NonNull UserRecordsLayer userRecordsLayer);

    void cancel(long j7);

    void getAddressesOffline(@NonNull String str, @NonNull Point point, double d7, @NonNull SearchCallback searchCallback);

    long listCategories(@NonNull CategoryOptions categoryOptions, @NonNull CategoriesCallback categoriesCallback);

    void makeFeedbackEvent(@NonNull RequestOptions requestOptions, @Nullable SearchResult searchResult, @NonNull FeedbackEventCallback feedbackEventCallback);

    void onSelected(@NonNull RequestOptions requestOptions, @NonNull SearchResult searchResult);

    void removeOfflineIndexObserver(@NonNull OfflineIndexObserver offlineIndexObserver);

    void removeUserLayer(@NonNull UserRecordsLayer userRecordsLayer);

    long retrieve(@NonNull RequestOptions requestOptions, @NonNull SearchResult searchResult, @NonNull SearchCallback searchCallback);

    long retrieveBucket(@NonNull RequestOptions requestOptions, @NonNull List<SearchResult> list, @NonNull SearchCallback searchCallback);

    long reverseGeocoding(@NonNull ReverseGeoOptions reverseGeoOptions, @NonNull SearchCallback searchCallback);

    void reverseGeocodingOffline(@NonNull ReverseGeoOptions reverseGeoOptions, @NonNull SearchCallback searchCallback);

    long search(@NonNull String str, @NonNull List<String> list, @NonNull SearchOptions searchOptions, @NonNull SearchCallback searchCallback);

    void searchOffline(@NonNull String str, @NonNull List<String> list, @NonNull SearchOptions searchOptions, @NonNull SearchCallback searchCallback);

    void selectTileset(@Nullable String str, @Nullable String str2);

    void sendFeedback(@NonNull FeedbackProperties feedbackProperties, @NonNull SearchResponse searchResponse, @Nullable SearchResult searchResult);

    void setTileStore(@Nullable TileStore tileStore);

    void setTileStore(@Nullable TileStore tileStore, @NonNull VoidCallback voidCallback);
}
