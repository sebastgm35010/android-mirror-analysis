package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
public interface TileRegionCallback {
    void run(@NonNull Expected<TileRegionError, TileRegion> expected);
}
