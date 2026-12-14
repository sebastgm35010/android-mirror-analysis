package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class SetRoutesParams implements Serializable {

    @NonNull
    private final List<RouteInterface> alternativeRoutes;
    private final int legIndex;

    @NonNull
    private final RouteInterface primaryRoute;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public SetRoutesParams(@NonNull RouteInterface routeInterface, int i7, @NonNull List<RouteInterface> list) {
        this.primaryRoute = routeInterface;
        this.legIndex = i7;
        this.alternativeRoutes = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SetRoutesParams setRoutesParams = (SetRoutesParams) obj;
        return Objects.equals(this.primaryRoute, setRoutesParams.primaryRoute) && this.legIndex == setRoutesParams.legIndex && Objects.equals(this.alternativeRoutes, setRoutesParams.alternativeRoutes);
    }

    @NonNull
    public List<RouteInterface> getAlternativeRoutes() {
        return this.alternativeRoutes;
    }

    public int getLegIndex() {
        return this.legIndex;
    }

    @NonNull
    public RouteInterface getPrimaryRoute() {
        return this.primaryRoute;
    }

    public int hashCode() {
        return Objects.hash(this.primaryRoute, Integer.valueOf(this.legIndex), this.alternativeRoutes);
    }

    public String toString() {
        return "[primaryRoute: " + RecordUtils.fieldToString(this.primaryRoute) + ", legIndex: " + RecordUtils.fieldToString(Integer.valueOf(this.legIndex)) + ", alternativeRoutes: " + RecordUtils.fieldToString(this.alternativeRoutes) + "]";
    }
}
