package com.mapbox.navigation.base.internal.factory;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import com.mapbox.navigation.base.internal.trip.model.RouteIndices;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteProgressState;
import com.mapbox.navigation.base.trip.model.roadobject.UpcomingRoadObject;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J¸\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00132\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020%0$¨\u0006&"}, d2 = {"Lcom/mapbox/navigation/base/internal/factory/RouteProgressFactory;", "", "()V", "buildRouteProgressObject", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "bannerInstructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "voiceInstructions", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "currentState", "Lcom/mapbox/navigation/base/trip/model/RouteProgressState;", "currentLegProgress", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "upcomingStepPoints", "", "Lcom/mapbox/geojson/Point;", "inTunnel", "", "distanceRemaining", "", "distanceTraveled", "durationRemaining", "", "fractionTraveled", "remainingWaypoints", "", "upcomingRoadObjects", "Lcom/mapbox/navigation/base/trip/model/roadobject/UpcomingRoadObject;", "stale", "alternativeRouteId", "", "currentRouteGeometryIndex", "inParkingAisle", "alternativeRoutesIndices", "", "Lcom/mapbox/navigation/base/internal/trip/model/RouteIndices;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteProgressFactory {

    @NotNull
    public static final RouteProgressFactory INSTANCE = new RouteProgressFactory();

    private RouteProgressFactory() {
    }

    @NotNull
    public final RouteProgress buildRouteProgressObject(@NotNull NavigationRoute route, @Nullable BannerInstructions bannerInstructions, @Nullable VoiceInstructions voiceInstructions, @NotNull RouteProgressState currentState, @Nullable RouteLegProgress currentLegProgress, @Nullable List<Point> upcomingStepPoints, boolean inTunnel, float distanceRemaining, float distanceTraveled, double durationRemaining, float fractionTraveled, int remainingWaypoints, @NotNull List<UpcomingRoadObject> upcomingRoadObjects, boolean stale, @Nullable String alternativeRouteId, int currentRouteGeometryIndex, boolean inParkingAisle, @NotNull Map<String, RouteIndices> alternativeRoutesIndices) {
        Intrinsics.j(route, "route");
        Intrinsics.j(currentState, "currentState");
        Intrinsics.j(upcomingRoadObjects, "upcomingRoadObjects");
        Intrinsics.j(alternativeRoutesIndices, "alternativeRoutesIndices");
        return new RouteProgress(route, bannerInstructions, voiceInstructions, currentState, currentLegProgress, upcomingStepPoints, inTunnel, distanceRemaining, distanceTraveled, durationRemaining, fractionTraveled, remainingWaypoints, upcomingRoadObjects, stale, alternativeRouteId, currentRouteGeometryIndex, inParkingAisle, alternativeRoutesIndices);
    }
}
