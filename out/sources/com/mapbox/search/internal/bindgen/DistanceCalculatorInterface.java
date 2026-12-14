package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes7.dex */
public interface DistanceCalculatorInterface {
    double distance(@NonNull Point point, @NonNull Point point2);
}
