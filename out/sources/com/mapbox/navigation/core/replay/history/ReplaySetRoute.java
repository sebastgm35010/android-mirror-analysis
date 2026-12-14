package com.mapbox.navigation.core.replay.history;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "use ReplaySetNavigationRoute instead")
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplaySetRoute;", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "eventTimestamp", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "(DLcom/mapbox/api/directions/v5/models/DirectionsRoute;)V", "getEventTimestamp", "()D", "getRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ReplaySetRoute implements ReplayEventBase {

    @SerializedName("event_timestamp")
    private final double eventTimestamp;

    @SerializedName(PlaceTypes.ROUTE)
    @Nullable
    private final DirectionsRoute route;

    public ReplaySetRoute(double d7, @Nullable DirectionsRoute directionsRoute) {
        this.eventTimestamp = d7;
        this.route = directionsRoute;
    }

    public static /* synthetic */ ReplaySetRoute copy$default(ReplaySetRoute replaySetRoute, double d7, DirectionsRoute directionsRoute, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = replaySetRoute.getEventTimestamp();
        }
        if ((i7 & 2) != 0) {
            directionsRoute = replaySetRoute.route;
        }
        return replaySetRoute.copy(d7, directionsRoute);
    }

    public final double component1() {
        return getEventTimestamp();
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    @NotNull
    public final ReplaySetRoute copy(double eventTimestamp, @Nullable DirectionsRoute route) {
        return new ReplaySetRoute(eventTimestamp, route);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplaySetRoute)) {
            return false;
        }
        ReplaySetRoute replaySetRoute = (ReplaySetRoute) other;
        return Intrinsics.e(Double.valueOf(getEventTimestamp()), Double.valueOf(replaySetRoute.getEventTimestamp())) && Intrinsics.e(this.route, replaySetRoute.route);
    }

    @Override // com.mapbox.navigation.core.replay.history.ReplayEventBase
    public double getEventTimestamp() {
        return this.eventTimestamp;
    }

    @Nullable
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(getEventTimestamp()) * 31;
        DirectionsRoute directionsRoute = this.route;
        return iHashCode + (directionsRoute == null ? 0 : directionsRoute.hashCode());
    }

    @NotNull
    public String toString() {
        return "ReplaySetRoute(eventTimestamp=" + getEventTimestamp() + ", route=" + this.route + ')';
    }
}
