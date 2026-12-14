package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.geojson.Point;
import com.mapbox.navigator.match.openlr.Orientation;
import com.mapbox.navigator.match.openlr.SideOfRoad;

/* JADX INFO: loaded from: classes5.dex */
public interface OpenLRPointAlongLineLocationInterface {
    @NonNull
    Point getCoordinate();

    @NonNull
    Orientation getOrientation();

    @NonNull
    GraphPosition getPosition();

    @NonNull
    SideOfRoad getSideOfRoad();
}
