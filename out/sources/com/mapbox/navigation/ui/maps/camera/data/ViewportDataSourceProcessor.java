package com.mapbox.navigation.ui.maps.camera.data;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.api.directions.v5.models.BannerText;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.StepIntersection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ScreenBox;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.Size;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteStepProgress;
import com.mapbox.navigation.base.utils.DecodeUtils;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMeasurement;
import com.mapbox.turf.TurfMisc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.collections.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.c;
import kotlin.ranges.d;
import kotlin.text.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011JD\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00130\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J4\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013JR\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00130\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020(2\u0018\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00130\u0013JD\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00130\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\r2\u0006\u0010'\u001a\u00020(2\u0018\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00130\u0013J \u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00130\u00132\u0006\u0010'\u001a\u00020(J\u0018\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\rH\u0002JB\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00130\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00101\u001a\u0002022\u0018\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00130\u0013J\"\u00103\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u00105\u001a\u00020\rJ \u00106\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/ViewportDataSourceProcessor;", "", "()V", "LOG_CATEGORY", "", "getMapAnchoredPaddingFromUserPadding", "Lcom/mapbox/maps/EdgeInsets;", "mapSize", "Lcom/mapbox/maps/Size;", "padding", "focalPoint", "Lcom/mapbox/navigation/ui/maps/camera/data/FollowingFrameOptions$FocalPoint;", "getPitchFallbackFromRouteProgress", "", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "followingFrameOptions", "Lcom/mapbox/navigation/ui/maps/camera/data/FollowingFrameOptions;", "getRemainingPointsOnRoute", "", "Lcom/mapbox/geojson/Point;", "simplifiedCompleteRoutePoints", "pointsToFrameOnCurrentStep", "currentLegProgress", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "currentStepProgress", "Lcom/mapbox/navigation/base/trip/model/RouteStepProgress;", "getScreenBoxForFraming", "Lcom/mapbox/maps/ScreenBox;", "getSmootherBearingForMap", "enabled", "", "bearingDiffMax", "currentMapCameraBearing", "vehicleBearing", "pointsForBearing", "processRouteForPostManeuverFramingGeometry", "distanceToCoalesceCompoundManeuvers", "distanceToFrameAfterManeuver", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "completeRoutePoints", "processRouteIntersections", "minimumMetersForIntersectionDensity", "processRoutePoints", "shortestRotationDiff", "angle", "anchorAngle", "simplifyCompleteRoutePoints", "simplificationFactor", "", "slicePointsAtAngle", "points", "maxAngleDifference", "wrap", "min", "max", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ViewportDataSourceProcessor {

    @NotNull
    public static final ViewportDataSourceProcessor INSTANCE = new ViewportDataSourceProcessor();

    @NotNull
    private static final String LOG_CATEGORY = "ViewportDataSourceProcessor";

    private ViewportDataSourceProcessor() {
    }

    private final double shortestRotationDiff(double angle, double anchorAngle) {
        if (Double.isNaN(angle) || Double.isNaN(anchorAngle)) {
            return 0.0d;
        }
        return wrap(angle - anchorAngle, -180.0d, 180.0d);
    }

    private final double wrap(double angle, double min, double max) {
        double d7 = max - min;
        return ((((angle - min) % d7) + d7) % d7) + min;
    }

    @NotNull
    public final EdgeInsets getMapAnchoredPaddingFromUserPadding(@NotNull Size mapSize, @NotNull EdgeInsets padding, @NotNull FollowingFrameOptions.FocalPoint focalPoint) {
        Intrinsics.j(mapSize, "mapSize");
        Intrinsics.j(padding, "padding");
        Intrinsics.j(focalPoint, "focalPoint");
        ClosedFloatingPointRange closedFloatingPointRangeC = c.c(0.0f, mapSize.getHeight());
        ClosedFloatingPointRange closedFloatingPointRangeC2 = c.c(0.0f, mapSize.getWidth());
        if (d.q(closedFloatingPointRangeC, padding.getTop()) && d.q(closedFloatingPointRangeC, padding.getBottom()) && d.q(closedFloatingPointRangeC2, padding.getLeft()) && d.q(closedFloatingPointRangeC2, padding.getRight()) && padding.getTop() + padding.getBottom() <= mapSize.getHeight() && padding.getLeft() + padding.getRight() <= mapSize.getWidth()) {
            double x6 = focalPoint.getX();
            double y6 = focalPoint.getY();
            double width = (((((double) mapSize.getWidth()) - padding.getLeft()) - padding.getRight()) * x6) + padding.getLeft();
            double height = (((((double) mapSize.getHeight()) - padding.getTop()) - padding.getBottom()) * y6) + padding.getTop();
            return new EdgeInsets(height, width, ((double) mapSize.getHeight()) - height, ((double) mapSize.getWidth()) - width);
        }
        EdgeInsets edgeInsets = new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d);
        LoggerProviderKt.logE(f.h("\n                        |Provided following padding does not fit the map size:\n                        |mapSize: " + mapSize + "\n                        |padding: " + padding + "\n                        |Using an empty fallback padding instead: " + padding + "\n                    ", null, 1, null), LOG_CATEGORY);
        return edgeInsets;
    }

    public final double getPitchFallbackFromRouteProgress(@NotNull RouteProgress routeProgress, @NotNull FollowingFrameOptions followingFrameOptions) {
        BannerText bannerTextPrimary;
        Intrinsics.j(routeProgress, "routeProgress");
        Intrinsics.j(followingFrameOptions, "followingFrameOptions");
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        String strType = null;
        RouteStepProgress currentStepProgress = currentLegProgress == null ? null : currentLegProgress.getCurrentStepProgress();
        BannerInstructions bannerInstructions = routeProgress.getBannerInstructions();
        if (bannerInstructions != null && (bannerTextPrimary = bannerInstructions.primary()) != null) {
            strType = bannerTextPrimary.type();
        }
        if (currentStepProgress == null || strType == null) {
            return followingFrameOptions.getDefaultPitch();
        }
        FollowingFrameOptions.PitchNearManeuvers pitchNearManeuvers = followingFrameOptions.getPitchNearManeuvers();
        if (!pitchNearManeuvers.getEnabled() || pitchNearManeuvers.getExcludedManeuvers().contains(strType) || currentStepProgress.getDistanceRemaining() > pitchNearManeuvers.getTriggerDistanceFromManeuver()) {
            return followingFrameOptions.getDefaultPitch();
        }
        return 0.0d;
    }

    @NotNull
    public final List<Point> getRemainingPointsOnRoute(@NotNull List<? extends List<? extends List<Point>>> simplifiedCompleteRoutePoints, @NotNull List<Point> pointsToFrameOnCurrentStep, @NotNull RouteLegProgress currentLegProgress, @NotNull RouteStepProgress currentStepProgress) {
        Intrinsics.j(simplifiedCompleteRoutePoints, "simplifiedCompleteRoutePoints");
        Intrinsics.j(pointsToFrameOnCurrentStep, "pointsToFrameOnCurrentStep");
        Intrinsics.j(currentLegProgress, "currentLegProgress");
        Intrinsics.j(currentStepProgress, "currentStepProgress");
        List<? extends List<Point>> listK = simplifiedCompleteRoutePoints.isEmpty() ^ true ? simplifiedCompleteRoutePoints.get(currentLegProgress.getLegIndex()) : kotlin.collections.f.k();
        return g.x(kotlin.collections.f.n(pointsToFrameOnCurrentStep, g.x(currentStepProgress.getStepIndex() < listK.size() ? CollectionsKt___CollectionsKt.H0(listK, d.t(currentStepProgress.getStepIndex() + 1, listK.size() - 1)) : kotlin.collections.f.k())));
    }

    @NotNull
    public final ScreenBox getScreenBoxForFraming(@NotNull Size mapSize, @NotNull EdgeInsets padding) {
        Intrinsics.j(mapSize, "mapSize");
        Intrinsics.j(padding, "padding");
        return new ScreenBox(new ScreenCoordinate(padding.getLeft(), padding.getTop()), new ScreenCoordinate(((double) mapSize.getWidth()) - padding.getRight(), ((double) mapSize.getHeight()) - padding.getBottom()));
    }

    public final double getSmootherBearingForMap(boolean enabled, double bearingDiffMax, double currentMapCameraBearing, double vehicleBearing, @NotNull List<Point> pointsForBearing) {
        Intrinsics.j(pointsForBearing, "pointsForBearing");
        if (!enabled) {
            return vehicleBearing;
        }
        if (pointsForBearing.size() > 1) {
            double dBearing = TurfMeasurement.bearing((Point) CollectionsKt___CollectionsKt.g0(pointsForBearing), (Point) CollectionsKt___CollectionsKt.r0(pointsForBearing));
            double dShortestRotationDiff = shortestRotationDiff(dBearing, vehicleBearing);
            if (Math.abs(dShortestRotationDiff) > bearingDiffMax) {
                vehicleBearing += bearingDiffMax * (dShortestRotationDiff < 0.0d ? -1.0d : 1.0d);
            } else {
                vehicleBearing = dBearing;
            }
        }
        return currentMapCameraBearing + shortestRotationDiff(vehicleBearing, currentMapCameraBearing);
    }

    @NotNull
    public final List<List<List<Point>>> processRouteForPostManeuverFramingGeometry(boolean enabled, double distanceToCoalesceCompoundManeuvers, double distanceToFrameAfterManeuver, @NotNull DirectionsRoute route, @NotNull List<? extends List<? extends List<Point>>> completeRoutePoints) {
        ArrayList arrayList;
        List arrayList2;
        Intrinsics.j(route, "route");
        Intrinsics.j(completeRoutePoints, "completeRoutePoints");
        if (!enabled) {
            return kotlin.collections.f.k();
        }
        List<RouteLeg> listLegs = route.legs();
        if (listLegs == null) {
            arrayList = null;
        } else {
            List<RouteLeg> list = listLegs;
            int i7 = 10;
            ArrayList arrayList3 = new ArrayList(g.v(list, 10));
            int i8 = 0;
            for (Object obj : list) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    kotlin.collections.f.u();
                }
                RouteLeg routeLeg = (RouteLeg) obj;
                List<LegStep> listSteps = routeLeg.steps();
                if (listSteps == null) {
                    arrayList2 = null;
                } else {
                    List<LegStep> list2 = listSteps;
                    arrayList2 = new ArrayList(g.v(list2, i7));
                    int i10 = 0;
                    for (Object obj2 : list2) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            kotlin.collections.f.u();
                        }
                        List<LegStep> listSteps2 = routeLeg.steps();
                        if (listSteps2 == null) {
                            listSteps2 = kotlin.collections.f.k();
                        }
                        List<? extends List<Point>> list3 = completeRoutePoints.get(i8);
                        if (listSteps2.size() != list3.size()) {
                            LoggerProviderKt.logE("Unable to calculate geometry after maneuvers. Invalid route.", LOG_CATEGORY);
                            return kotlin.collections.f.k();
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int size = list3.size();
                        if (i11 < size) {
                            int i12 = i10;
                            i10 = i11;
                            while (true) {
                                int i13 = i10 + 1;
                                if (listSteps2.get(i10).distance() > distanceToCoalesceCompoundManeuvers) {
                                    i10 = i12;
                                    break;
                                }
                                arrayList4.addAll(list3.get(i10));
                                if (i13 >= size) {
                                    break;
                                }
                                i12 = i10;
                                i10 = i13;
                            }
                        }
                        List<Point> listK = kotlin.collections.f.k();
                        if (i10 < list3.size() - 1) {
                            listK = TurfMisc.lineSliceAlong(LineString.fromLngLats(list3.get(i10 + 1)), 0.0d, distanceToFrameAfterManeuver, TurfConstants.UNIT_METERS).coordinates();
                            Intrinsics.i(listK, "lineSliceAlong(\n        …          ).coordinates()");
                        }
                        arrayList2.add(CollectionsKt___CollectionsKt.A0(arrayList4, listK));
                        i10 = i11;
                    }
                }
                if (arrayList2 == null) {
                    arrayList2 = kotlin.collections.f.k();
                }
                arrayList3.add(arrayList2);
                i8 = i9;
                i7 = 10;
            }
            arrayList = arrayList3;
        }
        return arrayList == null ? kotlin.collections.f.k() : arrayList;
    }

    @NotNull
    public final List<List<Double>> processRouteIntersections(boolean enabled, double minimumMetersForIntersectionDensity, @NotNull DirectionsRoute route, @NotNull List<? extends List<? extends List<Point>>> completeRoutePoints) {
        List<Double> arrayList;
        List arrayList2;
        double dDoubleValue;
        Intrinsics.j(route, "route");
        Intrinsics.j(completeRoutePoints, "completeRoutePoints");
        if (!enabled) {
            return kotlin.collections.f.k();
        }
        List<RouteLeg> listLegs = route.legs();
        ArrayList arrayList3 = null;
        if (listLegs != null) {
            List<RouteLeg> list = listLegs;
            ArrayList arrayList4 = new ArrayList(g.v(list, 10));
            int i7 = 0;
            for (Object obj : list) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.f.u();
                }
                List<LegStep> listSteps = ((RouteLeg) obj).steps();
                if (listSteps == null) {
                    arrayList = null;
                } else {
                    List<LegStep> list2 = listSteps;
                    arrayList = new ArrayList<>(g.v(list2, 10));
                    int i9 = 0;
                    for (Object obj2 : list2) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            kotlin.collections.f.u();
                        }
                        List<Point> list3 = completeRoutePoints.get(i7).get(i9);
                        List<StepIntersection> listIntersections = ((LegStep) obj2).intersections();
                        if (listIntersections == null) {
                            arrayList2 = null;
                        } else {
                            List<StepIntersection> list4 = listIntersections;
                            arrayList2 = new ArrayList(g.v(list4, 10));
                            Iterator<T> it = list4.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((StepIntersection) it.next()).location());
                            }
                        }
                        if (arrayList2 == null) {
                            arrayList2 = kotlin.collections.f.k();
                        }
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(CollectionsKt___CollectionsKt.g0(list3));
                        arrayList5.addAll(arrayList2);
                        arrayList5.add(CollectionsKt___CollectionsKt.r0(list3));
                        List listU0 = CollectionsKt___CollectionsKt.U0(arrayList5);
                        k.I(arrayList5);
                        ArrayList arrayList6 = new ArrayList(g.v(arrayList5, 10));
                        int i11 = 0;
                        for (Object obj3 : arrayList5) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                kotlin.collections.f.u();
                            }
                            arrayList6.add(Double.valueOf(ViewportDataSourceProcessorKt.kilometersToMeters(TurfMeasurement.distance((Point) obj3, (Point) listU0.get(i11)))));
                            i11 = i12;
                        }
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj4 : arrayList6) {
                            if (((Number) obj4).doubleValue() > minimumMetersForIntersectionDensity) {
                                arrayList7.add(obj4);
                            }
                        }
                        if (!arrayList7.isEmpty()) {
                            Iterator it2 = arrayList7.iterator();
                            if (!it2.hasNext()) {
                                throw new UnsupportedOperationException("Empty collection can't be reduced.");
                            }
                            Object next = it2.next();
                            while (it2.hasNext()) {
                                next = Double.valueOf(((Number) next).doubleValue() + ((Number) it2.next()).doubleValue());
                            }
                            dDoubleValue = ((Number) next).doubleValue() / ((double) arrayList7.size());
                        } else {
                            dDoubleValue = minimumMetersForIntersectionDensity;
                        }
                        arrayList.add(Double.valueOf(dDoubleValue));
                        i9 = i10;
                    }
                }
                if (arrayList == null) {
                    arrayList = kotlin.collections.f.k();
                }
                arrayList4.add(arrayList);
                i7 = i8;
            }
            arrayList3 = arrayList4;
        }
        return arrayList3 == null ? kotlin.collections.f.k() : arrayList3;
    }

    @NotNull
    public final List<List<List<Point>>> processRoutePoints(@NotNull DirectionsRoute route) {
        Intrinsics.j(route, "route");
        return DecodeUtils.stepsGeometryToPoints(route);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<List<List<Point>>> simplifyCompleteRoutePoints(boolean enabled, int simplificationFactor, @NotNull List<? extends List<? extends List<Point>>> completeRoutePoints) {
        Intrinsics.j(completeRoutePoints, "completeRoutePoints");
        if (!enabled) {
            return completeRoutePoints;
        }
        if (simplificationFactor <= 0) {
            LoggerProviderKt.logE("overview simplification factor should be a positive integer", LOG_CATEGORY);
            return completeRoutePoints;
        }
        List<? extends List<? extends List<Point>>> list = completeRoutePoints;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<List> list2 = (List) it.next();
            ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
            for (List list3 : list2) {
                ArrayList arrayList3 = new ArrayList();
                int i7 = 0;
                for (Object obj : list3) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        kotlin.collections.f.u();
                    }
                    if (i7 % simplificationFactor == 0 || i7 == list3.size() - 1) {
                        arrayList3.add(obj);
                    }
                    i7 = i8;
                }
                arrayList2.add(arrayList3);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006d A[LOOP:0: B:7:0x0038->B:18:0x006d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x006f A[EDGE_INSN: B:20:0x006f->B:19:0x006f BREAK  A[LOOP:0: B:7:0x0038->B:18:0x006d], SYNTHETIC] */
    @NotNull
    public final List<Point> slicePointsAtAngle(@NotNull List<Point> points, double maxAngleDifference) {
        Intrinsics.j(points, "points");
        if (points.size() < 2) {
            return points;
        }
        List<Point> listU0 = CollectionsKt___CollectionsKt.U0(kotlin.collections.f.k());
        int i7 = 0;
        double dBearing = TurfMeasurement.bearing(points.get(0), points.get(1));
        listU0.add(points.get(0));
        int size = points.size() - 1;
        if (size >= 0) {
            while (true) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    Point point = Math.abs(INSTANCE.shortestRotationDiff(TurfMeasurement.bearing(points.get(i7 + (-1)), points.get(i7)), dBearing)) < maxAngleDifference ? points.get(i7) : null;
                    if (point == null) {
                        break;
                    }
                    listU0.add(point);
                    if (i8 > size) {
                        break;
                        break;
                    }
                    i7 = i8;
                } else {
                    if (i8 > size) {
                        break;
                    }
                    i7 = i8;
                }
            }
        }
        return listU0;
    }
}
