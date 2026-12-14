package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.geojson.Geometry;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface MatchedPolygonLocationInterface {
    @NonNull
    List<Position> getEntries();

    @NonNull
    List<Position> getExits();

    @NonNull
    Geometry getShape();
}
