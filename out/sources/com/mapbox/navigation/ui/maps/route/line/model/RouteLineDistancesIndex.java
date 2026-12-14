package com.mapbox.navigation.ui.maps.route.line.model;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "distanceRemaining", "", "(Lcom/mapbox/geojson/Point;D)V", "getDistanceRemaining", "()D", "getPoint", "()Lcom/mapbox/geojson/Point;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteLineDistancesIndex {
    private final double distanceRemaining;

    @NotNull
    private final Point point;

    public RouteLineDistancesIndex(@NotNull Point point, double d7) {
        Intrinsics.j(point, "point");
        this.point = point;
        this.distanceRemaining = d7;
    }

    public static /* synthetic */ RouteLineDistancesIndex copy$default(RouteLineDistancesIndex routeLineDistancesIndex, Point point, double d7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            point = routeLineDistancesIndex.point;
        }
        if ((i7 & 2) != 0) {
            d7 = routeLineDistancesIndex.distanceRemaining;
        }
        return routeLineDistancesIndex.copy(point, d7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Point getPoint() {
        return this.point;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getDistanceRemaining() {
        return this.distanceRemaining;
    }

    @NotNull
    public final RouteLineDistancesIndex copy(@NotNull Point point, double distanceRemaining) {
        Intrinsics.j(point, "point");
        return new RouteLineDistancesIndex(point, distanceRemaining);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteLineDistancesIndex)) {
            return false;
        }
        RouteLineDistancesIndex routeLineDistancesIndex = (RouteLineDistancesIndex) other;
        return Intrinsics.e(this.point, routeLineDistancesIndex.point) && Intrinsics.e(Double.valueOf(this.distanceRemaining), Double.valueOf(routeLineDistancesIndex.distanceRemaining));
    }

    public final double getDistanceRemaining() {
        return this.distanceRemaining;
    }

    @NotNull
    public final Point getPoint() {
        return this.point;
    }

    public int hashCode() {
        return (this.point.hashCode() * 31) + Double.hashCode(this.distanceRemaining);
    }

    @NotNull
    public String toString() {
        return "RouteLineDistancesIndex(point=" + this.point + ", distanceRemaining=" + this.distanceRemaining + ')';
    }
}
