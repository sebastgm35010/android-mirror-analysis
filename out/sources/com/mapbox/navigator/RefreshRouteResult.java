package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RefreshRouteResult implements Serializable {

    @NonNull
    private final List<RouteAlternative> alternatives;

    @NonNull
    private final RouteInterface route;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RefreshRouteResult(@NonNull RouteInterface routeInterface, @NonNull List<RouteAlternative> list) {
        this.route = routeInterface;
        this.alternatives = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RefreshRouteResult refreshRouteResult = (RefreshRouteResult) obj;
        return Objects.equals(this.route, refreshRouteResult.route) && Objects.equals(this.alternatives, refreshRouteResult.alternatives);
    }

    @NonNull
    public List<RouteAlternative> getAlternatives() {
        return this.alternatives;
    }

    @NonNull
    public RouteInterface getRoute() {
        return this.route;
    }

    public int hashCode() {
        return Objects.hash(this.route, this.alternatives);
    }

    public String toString() {
        return "[route: " + RecordUtils.fieldToString(this.route) + ", alternatives: " + RecordUtils.fieldToString(this.alternatives) + "]";
    }
}
