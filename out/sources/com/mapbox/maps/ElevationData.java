package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes3.dex */
public interface ElevationData {
    @Nullable
    Double getElevation(@NonNull Point point);

    double getTerrainExaggeration();
}
