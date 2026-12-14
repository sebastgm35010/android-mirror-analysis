package com.mapbox.navigation.core.replay.route;

import com.mapbox.api.directions.v5.models.LegAnnotation;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.geojson.Point;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMeasurement;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.collections.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\fJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\u0014J2\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J2\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J8\u0010\u001b\u001a\u00020\u001c*\b\u0012\u0004\u0012\u00020\r0\u001d2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteDriver;", "", "()V", "replayRouteTraffic", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteTraffic;", "routeInterpolator", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteInterpolator;", "routeSmoother", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSmoother;", "timeMillis", "", "drivePointList", "", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteLocation;", "options", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "points", "Lcom/mapbox/geojson/Point;", "driveRouteLeg", "routeLeg", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "driveTraffic", "routePoints", "trafficLocations", "interpolateLocations", "distinctPoints", "smoothLocations", "addInterpolatedLocations", "", "", "segmentRoute", "segmentStart", "segmentEnd", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplayRouteDriver {
    private double timeMillis;

    @NotNull
    private final ReplayRouteSmoother routeSmoother = new ReplayRouteSmoother();

    @NotNull
    private final ReplayRouteInterpolator routeInterpolator = new ReplayRouteInterpolator();

    @NotNull
    private final ReplayRouteTraffic replayRouteTraffic = new ReplayRouteTraffic();

    private final void addInterpolatedLocations(List<ReplayRouteLocation> list, ReplayRouteOptions replayRouteOptions, List<Point> list2, ReplayRouteLocation replayRouteLocation, ReplayRouteLocation replayRouteLocation2) {
        ReplayRouteSegment replayRouteSegmentInterpolateSpeed = this.routeInterpolator.interpolateSpeed(replayRouteOptions, replayRouteLocation.getSpeedMps(), replayRouteLocation2.getSpeedMps(), TurfMeasurement.length(list2, TurfConstants.UNIT_METERS));
        if (!list.isEmpty()) {
            k.J(list);
        }
        int iM = f.m(replayRouteSegmentInterpolateSpeed.getSteps());
        if (iM >= 0) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                ReplayRouteStep replayRouteStep = replayRouteSegmentInterpolateSpeed.getSteps().get(i7);
                Point point = TurfMeasurement.along(list2, replayRouteStep.getPositionMeters(), TurfConstants.UNIT_METERS);
                Intrinsics.i(point, "point");
                ReplayRouteLocation replayRouteLocation3 = new ReplayRouteLocation(null, point);
                replayRouteLocation3.setDistance(replayRouteStep.getPositionMeters());
                replayRouteLocation3.setSpeedMps(replayRouteStep.getSpeedMps());
                replayRouteLocation3.setTimeMillis(this.timeMillis + (replayRouteStep.getTimeSeconds() * 1000.0d));
                list.add(replayRouteLocation3);
                if (i7 == iM) {
                    break;
                } else {
                    i7 = i8;
                }
            }
        }
        ReplayRouteLocation replayRouteLocation4 = (ReplayRouteLocation) CollectionsKt___CollectionsKt.t0(list);
        Double dValueOf = replayRouteLocation4 != null ? Double.valueOf(replayRouteLocation4.getTimeMillis()) : null;
        this.timeMillis = dValueOf == null ? this.timeMillis : dValueOf.doubleValue();
    }

    private final List<ReplayRouteLocation> driveTraffic(ReplayRouteOptions options, List<Point> routePoints, List<ReplayRouteLocation> trafficLocations) {
        ArrayList arrayList = new ArrayList();
        ReplayRouteLocation replayRouteLocation = new ReplayRouteLocation(0, routePoints.get(0));
        replayRouteLocation.setSpeedMps(0.0d);
        int iM = f.m(trafficLocations);
        if (iM >= 0) {
            ReplayRouteLocation replayRouteLocation2 = replayRouteLocation;
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                ReplayRouteLocation replayRouteLocation3 = trafficLocations.get(i7);
                ReplayRouteSmoother replayRouteSmoother = this.routeSmoother;
                Integer routeIndex = replayRouteLocation2.getRouteIndex();
                Intrinsics.g(routeIndex);
                int iIntValue = routeIndex.intValue();
                Integer routeIndex2 = replayRouteLocation3.getRouteIndex();
                Intrinsics.g(routeIndex2);
                addInterpolatedLocations(arrayList, options.toBuilder().maxSpeedMps(Math.min(replayRouteLocation3.getSpeedMps(), options.getMaxSpeedMps())).build(), replayRouteSmoother.segmentRoute(routePoints, iIntValue, routeIndex2.intValue()), replayRouteLocation2, replayRouteLocation3);
                if (i7 == iM) {
                    break;
                }
                i7 = i8;
                replayRouteLocation2 = replayRouteLocation3;
            }
        }
        return arrayList;
    }

    private final List<ReplayRouteLocation> interpolateLocations(ReplayRouteOptions options, List<Point> distinctPoints, List<ReplayRouteLocation> smoothLocations) {
        ArrayList arrayList = new ArrayList();
        int iM = f.m(smoothLocations);
        if (iM > 0) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                ReplayRouteLocation replayRouteLocation = smoothLocations.get(i7);
                ReplayRouteLocation replayRouteLocation2 = smoothLocations.get(i8);
                ReplayRouteSmoother replayRouteSmoother = this.routeSmoother;
                Integer routeIndex = replayRouteLocation.getRouteIndex();
                Intrinsics.g(routeIndex);
                int iIntValue = routeIndex.intValue();
                Integer routeIndex2 = replayRouteLocation2.getRouteIndex();
                Intrinsics.g(routeIndex2);
                addInterpolatedLocations(arrayList, options, replayRouteSmoother.segmentRoute(distinctPoints, iIntValue, routeIndex2.intValue()), replayRouteLocation, replayRouteLocation2);
                if (i8 >= iM) {
                    break;
                }
                i7 = i8;
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<ReplayRouteLocation> drivePointList(@NotNull ReplayRouteOptions options, @NotNull List<Point> points) {
        Intrinsics.j(options, "options");
        Intrinsics.j(points, "points");
        List<Point> listDistinctPoints = this.routeSmoother.distinctPoints(points);
        if (listDistinctPoints.isEmpty()) {
            return f.k();
        }
        if (listDistinctPoints.size() == 1) {
            ReplayRouteLocation replayRouteLocation = new ReplayRouteLocation(null, listDistinctPoints.get(0));
            replayRouteLocation.setTimeMillis(this.timeMillis);
            this.timeMillis += 1000.0d / options.getFrequency();
            return e.e(replayRouteLocation);
        }
        List<ReplayRouteLocation> listInterpolateLocations = interpolateLocations(options, listDistinctPoints, this.routeInterpolator.createSpeedProfile(options, listDistinctPoints));
        this.routeInterpolator.createBearingProfile(listInterpolateLocations);
        this.timeMillis += 1000.0d / options.getFrequency();
        return listInterpolateLocations;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @NotNull
    public final List<ReplayRouteLocation> driveRouteLeg(@NotNull RouteLeg routeLeg) {
        boolean z6;
        List<Double> listDistance;
        List<Double> listSpeed;
        Intrinsics.j(routeLeg, "routeLeg");
        LegAnnotation legAnnotationAnnotation = routeLeg.annotation();
        if (legAnnotationAnnotation != null && (listDistance = legAnnotationAnnotation.distance()) != null) {
            z6 = (listDistance.isEmpty() ^ true) && (listSpeed = legAnnotationAnnotation.speed()) != null && (listSpeed.isEmpty() ^ true);
        }
        if (!z6) {
            throw new IllegalStateException("Directions request should include annotations DirectionsCriteria.ANNOTATION_SPEED and DirectionsCriteria.ANNOTATION_DISTANCE".toString());
        }
        ReplayRouteOptions replayRouteOptionsBuild = new ReplayRouteOptions.Builder().build();
        List<Point> listMapToDistinctRoutePoints = this.replayRouteTraffic.mapToDistinctRoutePoints(routeLeg);
        ReplayRouteTraffic replayRouteTraffic = this.replayRouteTraffic;
        List<Double> listDistance2 = legAnnotationAnnotation.distance();
        Intrinsics.g(listDistance2);
        Intrinsics.i(listDistance2, "legAnnotation.distance()!!");
        List<Double> listSpeed2 = legAnnotationAnnotation.speed();
        Intrinsics.g(listSpeed2);
        Intrinsics.i(listSpeed2, "legAnnotation.speed()!!");
        List<ReplayRouteLocation> listDriveTraffic = driveTraffic(replayRouteOptionsBuild, listMapToDistinctRoutePoints, replayRouteTraffic.trafficLocations(listMapToDistinctRoutePoints, listDistance2, listSpeed2));
        this.routeInterpolator.createBearingProfile(listDriveTraffic);
        this.timeMillis += 1000.0d / replayRouteOptionsBuild.getFrequency();
        return listDriveTraffic;
    }
}
