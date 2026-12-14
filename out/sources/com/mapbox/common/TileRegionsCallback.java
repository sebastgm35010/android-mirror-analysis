package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface TileRegionsCallback {
    void run(@NonNull Expected<TileRegionError, List<TileRegion>> expected);
}
