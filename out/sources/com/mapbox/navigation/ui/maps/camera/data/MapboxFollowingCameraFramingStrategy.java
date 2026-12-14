package com.mapbox.navigation.ui.maps.camera.data;

import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteStepProgress;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.turf.TurfException;
import com.mapbox.turf.TurfMisc;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b0\bH\u0016J@\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b0\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J2\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\b0\bH\u0016JB\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00062\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\b0\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/MapboxFollowingCameraFramingStrategy;", "Lcom/mapbox/navigation/ui/maps/camera/data/FollowingCameraFramingStrategy;", "()V", "LOG_CATEGORY", "", "maxAngleDifferenceForGeometrySlicing", "", "getPointsToFrameAfterCurrentManeuver", "", "Lcom/mapbox/geojson/Point;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "followingFrameOptions", "Lcom/mapbox/navigation/ui/maps/camera/data/FollowingFrameOptions;", "postManeuverFramingPoints", "frameGeometryAfterManeuverEnabled", "", "generatedPostManeuverFramingPoints", "currentLegProgress", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "currentStepProgress", "Lcom/mapbox/navigation/base/trip/model/RouteStepProgress;", "getPointsToFrameOnCurrentStep", "averageIntersectionDistancesOnRoute", "intersectionDensityCalculationEnabled", "intersectionDensityAverageDistanceMultiplier", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxFollowingCameraFramingStrategy implements FollowingCameraFramingStrategy {

    @NotNull
    public static final MapboxFollowingCameraFramingStrategy INSTANCE = new MapboxFollowingCameraFramingStrategy();

    @NotNull
    private static final String LOG_CATEGORY = "MapboxFollowingFrameProcessor";
    private static final double maxAngleDifferenceForGeometrySlicing = 100.0d;

    private MapboxFollowingCameraFramingStrategy() {
    }

    @Override // com.mapbox.navigation.ui.maps.camera.data.FollowingCameraFramingStrategy
    @NotNull
    public List<Point> getPointsToFrameAfterCurrentManeuver(@NotNull RouteProgress routeProgress, @NotNull FollowingFrameOptions followingFrameOptions, @NotNull List<? extends List<? extends List<Point>>> postManeuverFramingPoints) {
        Intrinsics.j(routeProgress, "routeProgress");
        Intrinsics.j(followingFrameOptions, "followingFrameOptions");
        Intrinsics.j(postManeuverFramingPoints, "postManeuverFramingPoints");
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        RouteLegProgress currentLegProgress2 = routeProgress.getCurrentLegProgress();
        List<Point> pointsToFrameAfterCurrentManeuver = null;
        RouteStepProgress currentStepProgress = currentLegProgress2 == null ? null : currentLegProgress2.getCurrentStepProgress();
        if (currentLegProgress != null && currentStepProgress != null) {
            pointsToFrameAfterCurrentManeuver = INSTANCE.getPointsToFrameAfterCurrentManeuver(followingFrameOptions.getFrameGeometryAfterManeuver().getEnabled(), postManeuverFramingPoints, currentLegProgress, currentStepProgress);
        }
        return pointsToFrameAfterCurrentManeuver == null ? f.k() : pointsToFrameAfterCurrentManeuver;
    }

    @Override // com.mapbox.navigation.ui.maps.camera.data.FollowingCameraFramingStrategy
    @NotNull
    public List<Point> getPointsToFrameOnCurrentStep(@NotNull RouteProgress routeProgress, @NotNull FollowingFrameOptions followingFrameOptions, @NotNull List<? extends List<Double>> averageIntersectionDistancesOnRoute) {
        Intrinsics.j(routeProgress, "routeProgress");
        Intrinsics.j(followingFrameOptions, "followingFrameOptions");
        Intrinsics.j(averageIntersectionDistancesOnRoute, "averageIntersectionDistancesOnRoute");
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        RouteLegProgress currentLegProgress2 = routeProgress.getCurrentLegProgress();
        List<Point> pointsToFrameOnCurrentStep = null;
        RouteStepProgress currentStepProgress = currentLegProgress2 == null ? null : currentLegProgress2.getCurrentStepProgress();
        if (currentLegProgress != null && currentStepProgress != null) {
            FollowingFrameOptions.IntersectionDensityCalculation intersectionDensityCalculation = followingFrameOptions.getIntersectionDensityCalculation();
            pointsToFrameOnCurrentStep = INSTANCE.getPointsToFrameOnCurrentStep(intersectionDensityCalculation.getEnabled(), intersectionDensityCalculation.getAverageDistanceMultiplier(), averageIntersectionDistancesOnRoute, currentLegProgress, currentStepProgress);
        }
        return pointsToFrameOnCurrentStep == null ? f.k() : pointsToFrameOnCurrentStep;
    }

    private final List<Point> getPointsToFrameAfterCurrentManeuver(boolean frameGeometryAfterManeuverEnabled, List<? extends List<? extends List<Point>>> generatedPostManeuverFramingPoints, RouteLegProgress currentLegProgress, RouteStepProgress currentStepProgress) {
        if (!frameGeometryAfterManeuverEnabled || !(!generatedPostManeuverFramingPoints.isEmpty())) {
            return f.k();
        }
        return generatedPostManeuverFramingPoints.get(currentLegProgress.getLegIndex()).get(currentStepProgress.getStepIndex());
    }

    private final List<Point> getPointsToFrameOnCurrentStep(boolean intersectionDensityCalculationEnabled, double intersectionDensityAverageDistanceMultiplier, List<? extends List<Double>> averageIntersectionDistancesOnRoute, RouteLegProgress currentLegProgress, RouteStepProgress currentStepProgress) {
        double d7 = d.d(ViewportDataSourceProcessorKt.metersToKilometers(currentStepProgress.getDistanceTraveled()), 0.0d);
        double d8 = d.d(ViewportDataSourceProcessorKt.metersToKilometers(currentStepProgress.getDistanceRemaining() + currentStepProgress.getDistanceTraveled()), 0.0d);
        if (d7 > d8) {
            d7 = 0.0d;
        }
        if (intersectionDensityCalculationEnabled && (!averageIntersectionDistancesOnRoute.isEmpty())) {
            d8 = d7 + (ViewportDataSourceProcessorKt.metersToKilometers(averageIntersectionDistancesOnRoute.get(currentLegProgress.getLegIndex()).get(currentStepProgress.getStepIndex()).doubleValue()) * intersectionDensityAverageDistanceMultiplier);
        }
        double d9 = d8;
        try {
            List<Point> stepPoints = currentStepProgress.getStepPoints();
            if (stepPoints == null) {
                stepPoints = f.k();
            }
            List<Point> listCoordinates = TurfMisc.lineSliceAlong(LineString.fromLngLats(stepPoints), d7, d9, "kilometers").coordinates();
            Intrinsics.i(listCoordinates, "lineSliceAlong(\n        …          ).coordinates()");
            return ViewportDataSourceProcessor.INSTANCE.slicePointsAtAngle(listCoordinates, 100.0d);
        } catch (TurfException e7) {
            LoggerProviderKt.logE(String.valueOf(e7.getMessage()), LOG_CATEGORY);
            return f.k();
        }
    }
}
