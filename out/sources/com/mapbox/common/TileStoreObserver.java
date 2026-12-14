package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Geometry;

/* JADX INFO: loaded from: classes5.dex */
public interface TileStoreObserver {
    void onRegionGeometryChanged(@NonNull String str, @NonNull Geometry geometry);

    void onRegionLoadFinished(@NonNull String str, @NonNull Expected<TileRegionError, TileRegion> expected);

    void onRegionLoadProgress(@NonNull String str, @NonNull TileRegionLoadProgress tileRegionLoadProgress);

    void onRegionMetadataChanged(@NonNull String str, @NonNull Value value);

    void onRegionRemoved(@NonNull String str);
}
