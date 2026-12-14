package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RouteIntersection implements Serializable {
    private final int geometryIndex;
    private final int legIndex;

    @NonNull
    private final Point location;
    private final int segmentIndex;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RouteIntersection(@NonNull Point point, int i7, int i8, int i9) {
        this.location = point;
        this.geometryIndex = i7;
        this.segmentIndex = i8;
        this.legIndex = i9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteIntersection routeIntersection = (RouteIntersection) obj;
        return Objects.equals(this.location, routeIntersection.location) && this.geometryIndex == routeIntersection.geometryIndex && this.segmentIndex == routeIntersection.segmentIndex && this.legIndex == routeIntersection.legIndex;
    }

    public int getGeometryIndex() {
        return this.geometryIndex;
    }

    public int getLegIndex() {
        return this.legIndex;
    }

    @NonNull
    public Point getLocation() {
        return this.location;
    }

    public int getSegmentIndex() {
        return this.segmentIndex;
    }

    public int hashCode() {
        return Objects.hash(this.location, Integer.valueOf(this.geometryIndex), Integer.valueOf(this.segmentIndex), Integer.valueOf(this.legIndex));
    }

    public String toString() {
        return "[location: " + RecordUtils.fieldToString(this.location) + ", geometryIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.geometryIndex)) + ", segmentIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.segmentIndex)) + ", legIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.legIndex)) + "]";
    }
}
