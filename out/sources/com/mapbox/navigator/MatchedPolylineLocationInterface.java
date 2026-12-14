package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.geojson.Geometry;

/* JADX INFO: loaded from: classes5.dex */
public interface MatchedPolylineLocationInterface {
    @Nullable
    MatchedPolylinePart getMatchedPart();

    @NonNull
    GraphPath getPath();

    @NonNull
    Geometry getShape();
}
