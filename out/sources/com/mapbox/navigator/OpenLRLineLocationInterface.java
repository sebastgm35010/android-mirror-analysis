package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.geojson.Geometry;

/* JADX INFO: loaded from: classes5.dex */
public interface OpenLRLineLocationInterface {
    @NonNull
    GraphPath getPath();

    @NonNull
    Geometry getShape();
}
