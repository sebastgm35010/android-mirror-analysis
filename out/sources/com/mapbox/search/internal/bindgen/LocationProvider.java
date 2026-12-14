package com.mapbox.search.internal.bindgen;

import androidx.annotation.Nullable;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes7.dex */
public interface LocationProvider {
    @Nullable
    Point getLocation();

    @Nullable
    LonLatBBox getViewport();
}
