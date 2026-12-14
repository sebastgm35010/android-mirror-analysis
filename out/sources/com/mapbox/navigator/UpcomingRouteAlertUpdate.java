package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class UpcomingRouteAlertUpdate implements Serializable {
    private final double distanceToStart;

    @NonNull
    private final String id;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public UpcomingRouteAlertUpdate(@NonNull String str, double d7) {
        this.id = str;
        this.distanceToStart = d7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UpcomingRouteAlertUpdate upcomingRouteAlertUpdate = (UpcomingRouteAlertUpdate) obj;
        return Objects.equals(this.id, upcomingRouteAlertUpdate.id) && Double.compare(this.distanceToStart, upcomingRouteAlertUpdate.distanceToStart) == 0;
    }

    public double getDistanceToStart() {
        return this.distanceToStart;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return Objects.hash(this.id, Double.valueOf(this.distanceToStart));
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", distanceToStart: " + RecordUtils.fieldToString(Double.valueOf(this.distanceToStart)) + "]";
    }
}
