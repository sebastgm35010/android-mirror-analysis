package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class UpcomingRouteAlert implements Serializable {
    private final double distanceToStart;

    @NonNull
    private final RoadObject roadObject;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public UpcomingRouteAlert(@NonNull RoadObject roadObject, double d7) {
        this.roadObject = roadObject;
        this.distanceToStart = d7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpcomingRouteAlert upcomingRouteAlert = (UpcomingRouteAlert) obj;
        return Objects.equals(this.roadObject, upcomingRouteAlert.roadObject) && Double.compare(this.distanceToStart, upcomingRouteAlert.distanceToStart) == 0;
    }

    public double getDistanceToStart() {
        return this.distanceToStart;
    }

    @NonNull
    public RoadObject getRoadObject() {
        return this.roadObject;
    }

    public int hashCode() {
        return Objects.hash(this.roadObject, Double.valueOf(this.distanceToStart));
    }

    public String toString() {
        return "[roadObject: " + RecordUtils.fieldToString(this.roadObject) + ", distanceToStart: " + RecordUtils.fieldToString(Double.valueOf(this.distanceToStart)) + "]";
    }
}
