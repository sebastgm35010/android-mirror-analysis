package com.mapbox.navigator.match.openlr;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.navigator.MapboxNavigationNativeInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class PolygonLocationReference implements Serializable {

    @NonNull
    private final List<Point> corners;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public PolygonLocationReference(@NonNull List<Point> list) {
        this.corners = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.corners, ((PolygonLocationReference) obj).corners);
    }

    @NonNull
    public List<Point> getCorners() {
        return this.corners;
    }

    public int hashCode() {
        return Objects.hash(this.corners);
    }

    public String toString() {
        return "[corners: " + RecordUtils.fieldToString(this.corners) + "]";
    }
}
