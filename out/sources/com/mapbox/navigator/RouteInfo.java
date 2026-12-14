package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RouteInfo implements Serializable {

    @NonNull
    private final List<UpcomingRouteAlert> alerts;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RouteInfo(@NonNull List<UpcomingRouteAlert> list) {
        this.alerts = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.alerts, ((RouteInfo) obj).alerts);
    }

    @NonNull
    public List<UpcomingRouteAlert> getAlerts() {
        return this.alerts;
    }

    public int hashCode() {
        return Objects.hash(this.alerts);
    }

    public String toString() {
        return "[alerts: " + RecordUtils.fieldToString(this.alerts) + "]";
    }
}
