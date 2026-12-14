package com.mapbox.navigation.core.telemetry;

import com.mapbox.geojson.Point;
import com.mapbox.navigation.core.telemetry.events.AppMetadata;
import com.mapbox.navigation.core.telemetry.events.MetricsDirectionsRoute;
import com.mapbox.navigation.core.telemetry.events.MetricsRouteProgress;
import com.mapbox.navigation.core.telemetry.events.NavigationEvent;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u009d\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"populate", "", "Lcom/mapbox/navigation/core/telemetry/events/NavigationEvent;", "sdkIdentifier", "", "originalRoute", "Lcom/mapbox/navigation/core/telemetry/events/MetricsDirectionsRoute;", "routeProgress", "Lcom/mapbox/navigation/core/telemetry/events/MetricsRouteProgress;", "lastLocation", "Lcom/mapbox/geojson/Point;", "locationEngineNameExternal", "percentTimeInPortrait", "", "percentTimeInForeground", "navigatorSessionIdentifier", "driverModeId", "driverMode", "driverModeStartTime", "rerouteCount", "distanceTraveled", "eventVersion", "appMetadata", "Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;", "(Lcom/mapbox/navigation/core/telemetry/events/NavigationEvent;Ljava/lang/String;Lcom/mapbox/navigation/core/telemetry/events/MetricsDirectionsRoute;Lcom/mapbox/navigation/core/telemetry/events/MetricsRouteProgress;Lcom/mapbox/geojson/Point;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IILcom/mapbox/navigation/core/telemetry/events/AppMetadata;)V", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class NavEventsPopulateUtilKt {
    public static final void populate(@NotNull NavigationEvent navigationEvent, @NotNull String sdkIdentifier, @NotNull MetricsDirectionsRoute originalRoute, @NotNull MetricsRouteProgress routeProgress, @Nullable Point point, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num3, int i7, int i8, @Nullable AppMetadata appMetadata) {
        Intrinsics.j(navigationEvent, "<this>");
        Intrinsics.j(sdkIdentifier, "sdkIdentifier");
        Intrinsics.j(originalRoute, "originalRoute");
        Intrinsics.j(routeProgress, "routeProgress");
        LoggerProviderKt.logD("populateNavigationEvent", MapboxNavigationTelemetry.LOG_CATEGORY);
        navigationEvent.setSdkIdentifier(sdkIdentifier);
        navigationEvent.setStepIndex(routeProgress.getStepIndex());
        navigationEvent.setDistanceRemaining(routeProgress.getDistanceRemaining());
        navigationEvent.setDurationRemaining(routeProgress.getDurationRemaining());
        navigationEvent.setDistanceCompleted(i7);
        navigationEvent.setGeometry(routeProgress.getDirectionsRouteGeometry());
        navigationEvent.setProfile(routeProgress.getDirectionsRouteProfile());
        navigationEvent.setRequestIdentifier(routeProgress.getDirectionsRouteRequestIdentifier());
        navigationEvent.setStepCount(routeProgress.getDirectionsRouteStepCount());
        navigationEvent.setLegIndex(routeProgress.getDirectionsRouteIndex());
        navigationEvent.setLegCount(routeProgress.getLegCount());
        navigationEvent.setAbsoluteDistanceToDestination(NavTelemetryUtilsKt.obtainAbsoluteDistance(point, routeProgress.getDirectionsRouteDestination()));
        navigationEvent.setEstimatedDistance(routeProgress.getDirectionsRouteDistance());
        navigationEvent.setEstimatedDuration(routeProgress.getDirectionsRouteDuration());
        navigationEvent.setTotalStepCount(routeProgress.getDirectionsRouteStepCount());
        navigationEvent.setOriginalStepCount(originalRoute.getStepCount());
        navigationEvent.setOriginalEstimatedDistance(originalRoute.getDistance());
        navigationEvent.setOriginalEstimatedDuration(originalRoute.getDuration());
        navigationEvent.setOriginalRequestIdentifier(originalRoute.getRequestIdentifier());
        navigationEvent.setOriginalGeometry(originalRoute.getGeometry());
        navigationEvent.setLocationEngine(str);
        navigationEvent.setTripIdentifier(NavTelemetryUtilsKt.navObtainUniversalTelemetryTripId());
        navigationEvent.setLat(point == null ? 0.0d : point.latitude());
        navigationEvent.setLng(point != null ? point.longitude() : 0.0d);
        navigationEvent.setSimulation(Intrinsics.e(str, MapboxNavigationTelemetry.MOCK_PROVIDER));
        navigationEvent.setPercentTimeInPortrait(num == null ? 100 : num.intValue());
        navigationEvent.setPercentTimeInForeground(num2 != null ? num2.intValue() : 100);
        navigationEvent.setNavigatorSessionIdentifier(str2);
        navigationEvent.setSessionIdentifier(str3);
        navigationEvent.setStartTimestamp(str5);
        navigationEvent.setDriverMode(str4);
        if (num3 != null) {
            navigationEvent.setRerouteCount(num3.intValue());
        }
        navigationEvent.setEventVersion(i8);
        navigationEvent.setAppMetadata(appMetadata);
    }
}
