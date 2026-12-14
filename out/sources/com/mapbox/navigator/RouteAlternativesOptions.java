package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RouteAlternativesOptions implements Serializable {
    private final double minTimeBeforeManeuverSeconds;
    private final double requestIntervalSeconds;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RouteAlternativesOptions(double d7, double d8) {
        this.requestIntervalSeconds = d7;
        this.minTimeBeforeManeuverSeconds = d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteAlternativesOptions routeAlternativesOptions = (RouteAlternativesOptions) obj;
        return Double.compare(this.requestIntervalSeconds, routeAlternativesOptions.requestIntervalSeconds) == 0 && Double.compare(this.minTimeBeforeManeuverSeconds, routeAlternativesOptions.minTimeBeforeManeuverSeconds) == 0;
    }

    public double getMinTimeBeforeManeuverSeconds() {
        return this.minTimeBeforeManeuverSeconds;
    }

    public double getRequestIntervalSeconds() {
        return this.requestIntervalSeconds;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.requestIntervalSeconds), Double.valueOf(this.minTimeBeforeManeuverSeconds));
    }

    public String toString() {
        return "[requestIntervalSeconds: " + RecordUtils.fieldToString(Double.valueOf(this.requestIntervalSeconds)) + ", minTimeBeforeManeuverSeconds: " + RecordUtils.fieldToString(Double.valueOf(this.minTimeBeforeManeuverSeconds)) + "]";
    }
}
