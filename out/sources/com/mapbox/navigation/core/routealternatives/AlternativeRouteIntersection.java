package com.mapbox.navigation.core.routealternatives;

import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteIntersection;", "", EasyDriveProp.LOC, "Lcom/mapbox/geojson/Point;", "geometryIndexInRoute", "", "geometryIndexInLeg", "legIndex", "(Lcom/mapbox/geojson/Point;III)V", "getGeometryIndexInLeg", "()I", "getGeometryIndexInRoute", "getLegIndex", "getLocation", "()Lcom/mapbox/geojson/Point;", "equals", "", "other", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AlternativeRouteIntersection {
    private final int geometryIndexInLeg;
    private final int geometryIndexInRoute;
    private final int legIndex;

    @NotNull
    private final Point location;

    public AlternativeRouteIntersection(@NotNull Point location, int i7, int i8, int i9) {
        Intrinsics.j(location, "location");
        this.location = location;
        this.geometryIndexInRoute = i7;
        this.geometryIndexInLeg = i8;
        this.legIndex = i9;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AlternativeRouteIntersection.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.routealternatives.AlternativeRouteIntersection");
        }
        AlternativeRouteIntersection alternativeRouteIntersection = (AlternativeRouteIntersection) other;
        return Intrinsics.e(this.location, alternativeRouteIntersection.location) && this.geometryIndexInRoute == alternativeRouteIntersection.geometryIndexInRoute && this.geometryIndexInLeg == alternativeRouteIntersection.geometryIndexInLeg && this.legIndex == alternativeRouteIntersection.legIndex;
    }

    public final int getGeometryIndexInLeg() {
        return this.geometryIndexInLeg;
    }

    public final int getGeometryIndexInRoute() {
        return this.geometryIndexInRoute;
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    @NotNull
    public final Point getLocation() {
        return this.location;
    }

    public int hashCode() {
        return (((((this.location.hashCode() * 31) + this.geometryIndexInRoute) * 31) + this.geometryIndexInLeg) * 31) + this.legIndex;
    }

    @NotNull
    public String toString() {
        return "AlternativeRouteIntersection(location=" + this.location + ", geometryIndexInRoute=" + this.geometryIndexInRoute + ", geometryIndexInLeg=" + this.geometryIndexInLeg + ", legIndex=" + this.legIndex + ')';
    }
}
