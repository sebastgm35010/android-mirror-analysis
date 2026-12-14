package com.mapbox.navigation.core.replay.route;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\fR\u001a\u0010\u0018\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\fR\u0011\u0010\u001b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteLocation;", "", "routeIndex", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "(Ljava/lang/Integer;Lcom/mapbox/geojson/Point;)V", "bearing", "", "getBearing", "()D", "setBearing", "(D)V", "distance", "getDistance", "setDistance", "getPoint", "()Lcom/mapbox/geojson/Point;", "getRouteIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "speedMps", "getSpeedMps", "setSpeedMps", "timeMillis", "getTimeMillis", "setTimeMillis", "timeSeconds", "getTimeSeconds", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplayRouteLocation {
    private double bearing;
    private double distance;

    @NotNull
    private final Point point;

    @Nullable
    private final Integer routeIndex;
    private double speedMps;
    private double timeMillis;

    public ReplayRouteLocation(@Nullable Integer num, @NotNull Point point) {
        Intrinsics.j(point, "point");
        this.routeIndex = num;
        this.point = point;
    }

    public final double getBearing() {
        return this.bearing;
    }

    public final double getDistance() {
        return this.distance;
    }

    @NotNull
    public final Point getPoint() {
        return this.point;
    }

    @Nullable
    public final Integer getRouteIndex() {
        return this.routeIndex;
    }

    public final double getSpeedMps() {
        return this.speedMps;
    }

    public final double getTimeMillis() {
        return this.timeMillis;
    }

    public final double getTimeSeconds() {
        return this.timeMillis / 1000.0d;
    }

    public final void setBearing(double d7) {
        this.bearing = d7;
    }

    public final void setDistance(double d7) {
        this.distance = d7;
    }

    public final void setSpeedMps(double d7) {
        this.speedMps = d7;
    }

    public final void setTimeMillis(double d7) {
        this.timeMillis = d7;
    }

    @NotNull
    public String toString() {
        return "ReplayRouteLocation(routeIndex=" + this.routeIndex + ", point=" + this.point + ", timeMillis=" + this.timeMillis + ", speedMps=" + this.speedMps + ", bearing=" + this.bearing + ", distance=" + this.distance + ')';
    }
}
