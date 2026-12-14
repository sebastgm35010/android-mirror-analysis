package com.mapbox.navigation.ui.maps.route.line.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.b;
import kotlin.collections.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00050\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ \u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00050\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013JZ\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00050\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R%\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00050\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineGranularDistances;", "", "completeDistance", "", "routeDistances", "", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;", "legsDistances", "stepsDistances", "(D[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;[[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;[[[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;)V", "getCompleteDistance", "()D", "getLegsDistances", "()[[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;", "[[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;", "getRouteDistances", "()[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;", "[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;", "getStepsDistances", "()[[[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;", "[[[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;", "component1", "component2", "component3", "component4", "copy", "(D[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;[[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;[[[Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDistancesIndex;)Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineGranularDistances;", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteLineGranularDistances {
    private final double completeDistance;

    @NotNull
    private final RouteLineDistancesIndex[][] legsDistances;

    @NotNull
    private final RouteLineDistancesIndex[] routeDistances;

    @NotNull
    private final RouteLineDistancesIndex[][][] stepsDistances;

    public RouteLineGranularDistances(double d7, @NotNull RouteLineDistancesIndex[] routeDistances, @NotNull RouteLineDistancesIndex[][] legsDistances, @NotNull RouteLineDistancesIndex[][][] stepsDistances) {
        Intrinsics.j(routeDistances, "routeDistances");
        Intrinsics.j(legsDistances, "legsDistances");
        Intrinsics.j(stepsDistances, "stepsDistances");
        this.completeDistance = d7;
        this.routeDistances = routeDistances;
        this.legsDistances = legsDistances;
        this.stepsDistances = stepsDistances;
    }

    public static /* synthetic */ RouteLineGranularDistances copy$default(RouteLineGranularDistances routeLineGranularDistances, double d7, RouteLineDistancesIndex[] routeLineDistancesIndexArr, RouteLineDistancesIndex[][] routeLineDistancesIndexArr2, RouteLineDistancesIndex[][][] routeLineDistancesIndexArr3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = routeLineGranularDistances.completeDistance;
        }
        double d8 = d7;
        if ((i7 & 2) != 0) {
            routeLineDistancesIndexArr = routeLineGranularDistances.routeDistances;
        }
        RouteLineDistancesIndex[] routeLineDistancesIndexArr4 = routeLineDistancesIndexArr;
        if ((i7 & 4) != 0) {
            routeLineDistancesIndexArr2 = routeLineGranularDistances.legsDistances;
        }
        RouteLineDistancesIndex[][] routeLineDistancesIndexArr5 = routeLineDistancesIndexArr2;
        if ((i7 & 8) != 0) {
            routeLineDistancesIndexArr3 = routeLineGranularDistances.stepsDistances;
        }
        return routeLineGranularDistances.copy(d8, routeLineDistancesIndexArr4, routeLineDistancesIndexArr5, routeLineDistancesIndexArr3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getCompleteDistance() {
        return this.completeDistance;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RouteLineDistancesIndex[] getRouteDistances() {
        return this.routeDistances;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RouteLineDistancesIndex[][] getLegsDistances() {
        return this.legsDistances;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RouteLineDistancesIndex[][][] getStepsDistances() {
        return this.stepsDistances;
    }

    @NotNull
    public final RouteLineGranularDistances copy(double completeDistance, @NotNull RouteLineDistancesIndex[] routeDistances, @NotNull RouteLineDistancesIndex[][] legsDistances, @NotNull RouteLineDistancesIndex[][][] stepsDistances) {
        Intrinsics.j(routeDistances, "routeDistances");
        Intrinsics.j(legsDistances, "legsDistances");
        Intrinsics.j(stepsDistances, "stepsDistances");
        return new RouteLineGranularDistances(completeDistance, routeDistances, legsDistances, stepsDistances);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteLineGranularDistances.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.line.model.RouteLineGranularDistances");
        }
        RouteLineGranularDistances routeLineGranularDistances = (RouteLineGranularDistances) other;
        return this.completeDistance == routeLineGranularDistances.completeDistance && Arrays.equals(this.routeDistances, routeLineGranularDistances.routeDistances) && c.d(this.legsDistances, routeLineGranularDistances.legsDistances) && c.d(this.stepsDistances, routeLineGranularDistances.stepsDistances);
    }

    public final double getCompleteDistance() {
        return this.completeDistance;
    }

    @NotNull
    public final RouteLineDistancesIndex[][] getLegsDistances() {
        return this.legsDistances;
    }

    @NotNull
    public final RouteLineDistancesIndex[] getRouteDistances() {
        return this.routeDistances;
    }

    @NotNull
    public final RouteLineDistancesIndex[][][] getStepsDistances() {
        return this.stepsDistances;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.completeDistance) * 31) + Arrays.hashCode(this.routeDistances)) * 31) + b.b(this.legsDistances)) * 31) + b.b(this.stepsDistances);
    }

    @NotNull
    public String toString() {
        return "RouteLineGranularDistances(completeDistance=" + this.completeDistance + ", routeDistances=" + Arrays.toString(this.routeDistances) + ", legsDistances=" + Arrays.toString(this.legsDistances) + ", stepsDistances=" + Arrays.toString(this.stepsDistances) + ')';
    }
}
