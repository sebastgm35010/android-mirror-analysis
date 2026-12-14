package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class AlternativeRouteInfo implements Serializable {
    private final double distance;
    private final double duration;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public AlternativeRouteInfo(double d7, double d8) {
        this.distance = d7;
        this.duration = d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AlternativeRouteInfo alternativeRouteInfo = (AlternativeRouteInfo) obj;
        return Double.compare(this.distance, alternativeRouteInfo.distance) == 0 && Double.compare(this.duration, alternativeRouteInfo.duration) == 0;
    }

    public double getDistance() {
        return this.distance;
    }

    public double getDuration() {
        return this.duration;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.distance), Double.valueOf(this.duration));
    }

    public String toString() {
        return "[distance: " + RecordUtils.fieldToString(Double.valueOf(this.distance)) + ", duration: " + RecordUtils.fieldToString(Double.valueOf(this.duration)) + "]";
    }
}
