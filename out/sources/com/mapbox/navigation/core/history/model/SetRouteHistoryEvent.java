package com.mapbox.navigation.core.history.model;

import com.google.android.gms.common.Scopes;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.mapbox.navigation.base.route.NavigationRoute;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.history.model.HistoryEventSetRoute, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001BK\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJ\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020\u0007H\u0016J\b\u0010'\u001a\u00020\nH\u0016R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006("}, d2 = {"Lcom/mapbox/navigation/core/history/model/HistoryEventSetRoute;", "Lcom/mapbox/navigation/core/history/model/HistoryEvent;", "eventTimestamp", "", "navigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routeIndex", "", "legIndex", Scopes.PROFILE, "", "geometries", Constants.RouteResponse.KEY_WAYPOINTS, "", "Lcom/mapbox/navigation/core/history/model/HistoryWaypoint;", "(DLcom/mapbox/navigation/base/route/NavigationRoute;IILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "directionsRoute", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getDirectionsRoute$annotations", "()V", "getDirectionsRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getEventTimestamp", "()D", "getGeometries", "()Ljava/lang/String;", "getLegIndex", "()I", "getNavigationRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "getProfile", "getRouteIndex", "getWaypoints", "()Ljava/util/List;", "equals", "", "other", "", "hashCode", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SetRouteHistoryEvent implements HistoryEvent {

    @Nullable
    private final DirectionsRoute directionsRoute;
    private final double eventTimestamp;

    @NotNull
    private final String geometries;
    private final int legIndex;

    @Nullable
    private final NavigationRoute navigationRoute;

    @NotNull
    private final String profile;
    private final int routeIndex;

    @NotNull
    private final List<ActiveGuidanceOptionsWaypoint> waypoints;

    public SetRouteHistoryEvent(double d7, @Nullable NavigationRoute navigationRoute, int i7, int i8, @DirectionsCriteria.ProfileCriteria @NotNull String profile, @DirectionsCriteria.GeometriesCriteria @NotNull String geometries, @NotNull List<ActiveGuidanceOptionsWaypoint> waypoints) {
        Intrinsics.j(profile, "profile");
        Intrinsics.j(geometries, "geometries");
        Intrinsics.j(waypoints, "waypoints");
        this.eventTimestamp = d7;
        this.navigationRoute = navigationRoute;
        this.routeIndex = i7;
        this.legIndex = i8;
        this.profile = profile;
        this.geometries = geometries;
        this.waypoints = waypoints;
        this.directionsRoute = navigationRoute == null ? null : navigationRoute.getDirectionsRoute();
    }

    @Deprecated(message = "use #navigationRoute instead", replaceWith = @ReplaceWith(expression = "navigationRoute?.directionsRoute", imports = {}))
    public static /* synthetic */ void getDirectionsRoute$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SetRouteHistoryEvent.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.history.model.HistoryEventSetRoute");
        }
        SetRouteHistoryEvent setRouteHistoryEvent = (SetRouteHistoryEvent) other;
        return Intrinsics.e(this.navigationRoute, setRouteHistoryEvent.navigationRoute) && this.routeIndex == setRouteHistoryEvent.routeIndex && this.legIndex == setRouteHistoryEvent.legIndex && Intrinsics.e(this.profile, setRouteHistoryEvent.profile) && Intrinsics.e(this.geometries, setRouteHistoryEvent.geometries) && Intrinsics.e(this.waypoints, setRouteHistoryEvent.waypoints);
    }

    @Nullable
    public final DirectionsRoute getDirectionsRoute() {
        return this.directionsRoute;
    }

    @Override // com.mapbox.navigation.core.history.model.HistoryEvent
    public double getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    public final String getGeometries() {
        return this.geometries;
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    @Nullable
    public final NavigationRoute getNavigationRoute() {
        return this.navigationRoute;
    }

    @NotNull
    public final String getProfile() {
        return this.profile;
    }

    public final int getRouteIndex() {
        return this.routeIndex;
    }

    @NotNull
    public final List<ActiveGuidanceOptionsWaypoint> getWaypoints() {
        return this.waypoints;
    }

    public int hashCode() {
        NavigationRoute navigationRoute = this.navigationRoute;
        return ((((((((((navigationRoute != null ? navigationRoute.hashCode() : 0) * 31) + this.routeIndex) * 31) + this.legIndex) * 31) + this.profile.hashCode()) * 31) + this.geometries.hashCode()) * 31) + this.waypoints.hashCode();
    }

    @NotNull
    public String toString() {
        return "SetRouteHistoryEvent(navigationRoute=" + this.navigationRoute + ", routeIndex=" + this.routeIndex + ", legIndex=" + this.legIndex + ", profile='" + this.profile + "', geometries='" + this.geometries + "', waypoints=" + this.waypoints + ')';
    }
}
