package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RouteAlternative implements Serializable {

    @NonNull
    private final RouteIntersection alternativeRouteFork;
    private final int id;

    @NonNull
    private final AlternativeRouteInfo infoFromFork;

    @NonNull
    private final AlternativeRouteInfo infoFromStart;
    private final boolean isNew;

    @NonNull
    private final RouteIntersection mainRouteFork;

    @NonNull
    private final RouteInterface route;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RouteAlternative(int i7, @NonNull RouteInterface routeInterface, @NonNull RouteIntersection routeIntersection, @NonNull RouteIntersection routeIntersection2, @NonNull AlternativeRouteInfo alternativeRouteInfo, @NonNull AlternativeRouteInfo alternativeRouteInfo2, boolean z6) {
        this.id = i7;
        this.route = routeInterface;
        this.mainRouteFork = routeIntersection;
        this.alternativeRouteFork = routeIntersection2;
        this.infoFromFork = alternativeRouteInfo;
        this.infoFromStart = alternativeRouteInfo2;
        this.isNew = z6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteAlternative routeAlternative = (RouteAlternative) obj;
        return this.id == routeAlternative.id && Objects.equals(this.route, routeAlternative.route) && Objects.equals(this.mainRouteFork, routeAlternative.mainRouteFork) && Objects.equals(this.alternativeRouteFork, routeAlternative.alternativeRouteFork) && Objects.equals(this.infoFromFork, routeAlternative.infoFromFork) && Objects.equals(this.infoFromStart, routeAlternative.infoFromStart) && this.isNew == routeAlternative.isNew;
    }

    @NonNull
    public RouteIntersection getAlternativeRouteFork() {
        return this.alternativeRouteFork;
    }

    public int getId() {
        return this.id;
    }

    @NonNull
    public AlternativeRouteInfo getInfoFromFork() {
        return this.infoFromFork;
    }

    @NonNull
    public AlternativeRouteInfo getInfoFromStart() {
        return this.infoFromStart;
    }

    public boolean getIsNew() {
        return this.isNew;
    }

    @NonNull
    public RouteIntersection getMainRouteFork() {
        return this.mainRouteFork;
    }

    @NonNull
    public RouteInterface getRoute() {
        return this.route;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.id), this.route, this.mainRouteFork, this.alternativeRouteFork, this.infoFromFork, this.infoFromStart, Boolean.valueOf(this.isNew));
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(Integer.valueOf(this.id)) + ", route: " + RecordUtils.fieldToString(this.route) + ", mainRouteFork: " + RecordUtils.fieldToString(this.mainRouteFork) + ", alternativeRouteFork: " + RecordUtils.fieldToString(this.alternativeRouteFork) + ", infoFromFork: " + RecordUtils.fieldToString(this.infoFromFork) + ", infoFromStart: " + RecordUtils.fieldToString(this.infoFromStart) + ", isNew: " + RecordUtils.fieldToString(Boolean.valueOf(this.isNew)) + "]";
    }
}
