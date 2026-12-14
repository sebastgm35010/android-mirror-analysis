package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class PredictiveLocationTrackerOptions implements Serializable {
    private final int currentLocationRadius;
    private final int destinationLocationRadius;
    private final int routeBufferRadius;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public PredictiveLocationTrackerOptions(int i7, int i8, int i9) {
        this.currentLocationRadius = i7;
        this.routeBufferRadius = i8;
        this.destinationLocationRadius = i9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PredictiveLocationTrackerOptions predictiveLocationTrackerOptions = (PredictiveLocationTrackerOptions) obj;
        return this.currentLocationRadius == predictiveLocationTrackerOptions.currentLocationRadius && this.routeBufferRadius == predictiveLocationTrackerOptions.routeBufferRadius && this.destinationLocationRadius == predictiveLocationTrackerOptions.destinationLocationRadius;
    }

    public int getCurrentLocationRadius() {
        return this.currentLocationRadius;
    }

    public int getDestinationLocationRadius() {
        return this.destinationLocationRadius;
    }

    public int getRouteBufferRadius() {
        return this.routeBufferRadius;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.currentLocationRadius), Integer.valueOf(this.routeBufferRadius), Integer.valueOf(this.destinationLocationRadius));
    }

    public String toString() {
        return "[currentLocationRadius: " + RecordUtils.fieldToString(Integer.valueOf(this.currentLocationRadius)) + ", routeBufferRadius: " + RecordUtils.fieldToString(Integer.valueOf(this.routeBufferRadius)) + ", destinationLocationRadius: " + RecordUtils.fieldToString(Integer.valueOf(this.destinationLocationRadius)) + "]";
    }
}
