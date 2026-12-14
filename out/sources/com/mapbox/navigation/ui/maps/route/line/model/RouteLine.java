package com.mapbox.navigation.ui.maps.route.line.model;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLine;", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "identifier", "", "(Lcom/mapbox/api/directions/v5/models/DirectionsRoute;Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "getRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteLine {

    @Nullable
    private final String identifier;

    @NotNull
    private final DirectionsRoute route;

    public RouteLine(@NotNull DirectionsRoute route, @Nullable String str) {
        Intrinsics.j(route, "route");
        this.route = route;
        this.identifier = str;
    }

    public static /* synthetic */ RouteLine copy$default(RouteLine routeLine, DirectionsRoute directionsRoute, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            directionsRoute = routeLine.route;
        }
        if ((i7 & 2) != 0) {
            str = routeLine.identifier;
        }
        return routeLine.copy(directionsRoute, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final RouteLine copy(@NotNull DirectionsRoute route, @Nullable String identifier) {
        Intrinsics.j(route, "route");
        return new RouteLine(route, identifier);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteLine)) {
            return false;
        }
        RouteLine routeLine = (RouteLine) other;
        return Intrinsics.e(this.route, routeLine.route) && Intrinsics.e(this.identifier, routeLine.identifier);
    }

    @Nullable
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final DirectionsRoute getRoute() {
        return this.route;
    }

    public int hashCode() {
        int iHashCode = this.route.hashCode() * 31;
        String str = this.identifier;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "RouteLine(route=" + this.route + ", identifier=" + ((Object) this.identifier) + ')';
    }
}
