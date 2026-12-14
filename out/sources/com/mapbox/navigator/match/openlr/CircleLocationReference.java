package com.mapbox.navigator.match.openlr;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.navigator.MapboxNavigationNativeInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class CircleLocationReference implements Serializable {

    @NonNull
    private final Point coord;
    private final int radiusMeters;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public CircleLocationReference(@NonNull Point point, int i7) {
        this.coord = point;
        this.radiusMeters = i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CircleLocationReference circleLocationReference = (CircleLocationReference) obj;
        return Objects.equals(this.coord, circleLocationReference.coord) && this.radiusMeters == circleLocationReference.radiusMeters;
    }

    @NonNull
    public Point getCoord() {
        return this.coord;
    }

    public int getRadiusMeters() {
        return this.radiusMeters;
    }

    public int hashCode() {
        return Objects.hash(this.coord, Integer.valueOf(this.radiusMeters));
    }

    public String toString() {
        return "[coord: " + RecordUtils.fieldToString(this.coord) + ", radiusMeters: " + RecordUtils.fieldToString(Integer.valueOf(this.radiusMeters)) + "]";
    }
}
