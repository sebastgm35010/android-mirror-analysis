package com.mapbox.navigation.ui.voice.api;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/RouteProgressData;", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "legIndex", "", "stepIndex", "stepDurationRemaining", "", "stepDistanceRemaining", "(Lcom/mapbox/api/directions/v5/models/DirectionsRoute;IIDD)V", "getLegIndex", "()I", "getRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getStepDistanceRemaining", "()D", "getStepDurationRemaining", "getStepIndex", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteProgressData {
    private final int legIndex;

    @NotNull
    private final DirectionsRoute route;
    private final double stepDistanceRemaining;
    private final double stepDurationRemaining;
    private final int stepIndex;

    public RouteProgressData(@NotNull DirectionsRoute route, int i7, int i8, double d7, double d8) {
        Intrinsics.j(route, "route");
        this.route = route;
        this.legIndex = i7;
        this.stepIndex = i8;
        this.stepDurationRemaining = d7;
        this.stepDistanceRemaining = d8;
    }

    public static /* synthetic */ RouteProgressData copy$default(RouteProgressData routeProgressData, DirectionsRoute directionsRoute, int i7, int i8, double d7, double d8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            directionsRoute = routeProgressData.route;
        }
        if ((i9 & 2) != 0) {
            i7 = routeProgressData.legIndex;
        }
        int i10 = i7;
        if ((i9 & 4) != 0) {
            i8 = routeProgressData.stepIndex;
        }
        int i11 = i8;
        if ((i9 & 8) != 0) {
            d7 = routeProgressData.stepDurationRemaining;
        }
        double d9 = d7;
        if ((i9 & 16) != 0) {
            d8 = routeProgressData.stepDistanceRemaining;
        }
        return routeProgressData.copy(directionsRoute, i10, i11, d9, d8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLegIndex() {
        return this.legIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStepIndex() {
        return this.stepIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getStepDurationRemaining() {
        return this.stepDurationRemaining;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getStepDistanceRemaining() {
        return this.stepDistanceRemaining;
    }

    @NotNull
    public final RouteProgressData copy(@NotNull DirectionsRoute route, int legIndex, int stepIndex, double stepDurationRemaining, double stepDistanceRemaining) {
        Intrinsics.j(route, "route");
        return new RouteProgressData(route, legIndex, stepIndex, stepDurationRemaining, stepDistanceRemaining);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteProgressData)) {
            return false;
        }
        RouteProgressData routeProgressData = (RouteProgressData) other;
        return Intrinsics.e(this.route, routeProgressData.route) && this.legIndex == routeProgressData.legIndex && this.stepIndex == routeProgressData.stepIndex && Intrinsics.e(Double.valueOf(this.stepDurationRemaining), Double.valueOf(routeProgressData.stepDurationRemaining)) && Intrinsics.e(Double.valueOf(this.stepDistanceRemaining), Double.valueOf(routeProgressData.stepDistanceRemaining));
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    @NotNull
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    public final double getStepDistanceRemaining() {
        return this.stepDistanceRemaining;
    }

    public final double getStepDurationRemaining() {
        return this.stepDurationRemaining;
    }

    public final int getStepIndex() {
        return this.stepIndex;
    }

    public int hashCode() {
        return (((((((this.route.hashCode() * 31) + Integer.hashCode(this.legIndex)) * 31) + Integer.hashCode(this.stepIndex)) * 31) + Double.hashCode(this.stepDurationRemaining)) * 31) + Double.hashCode(this.stepDistanceRemaining);
    }

    @NotNull
    public String toString() {
        return "RouteProgressData(route=" + this.route + ", legIndex=" + this.legIndex + ", stepIndex=" + this.stepIndex + ", stepDurationRemaining=" + this.stepDurationRemaining + ", stepDistanceRemaining=" + this.stepDistanceRemaining + ')';
    }
}
