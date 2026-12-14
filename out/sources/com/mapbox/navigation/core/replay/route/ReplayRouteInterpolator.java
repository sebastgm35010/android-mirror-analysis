package com.mapbox.navigation.core.replay.route;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.turf.TurfMeasurement;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u001e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010J&\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ(\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0002J\u001e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J8\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J0\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J(\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteInterpolator;", "", "()V", "routeSmoother", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSmoother;", "calculateSegmentSpeedAndDistances", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSegment;", "options", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "startSpeed", "", "endSpeed", "distance", "createBearingProfile", "", "replayRouteLocations", "", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteLocation;", "createSpeedForTurns", "smoothLocations", "createSpeedProfile", "distinctPoints", "Lcom/mapbox/geojson/Point;", "interpolateSpeed", "newtonDistance", bc.aO, "r0", "v0", bc.aB, "reduceSpeedForDistances", "addAcceleratingSteps", "", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteStep;", "frequency", "addCruisingSteps", DirectionsCriteria.ANNOTATION_SPEED, "clampLastStep", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplayRouteInterpolator {

    @Deprecated
    private static final double SMOOTH_THRESHOLD_METERS = 1.5d;

    @Deprecated
    private static final double ZERO_METERS_EPSILON = 0.001d;

    @NotNull
    private final ReplayRouteSmoother routeSmoother = new ReplayRouteSmoother();

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final ClosedRange<Double> maxSpeedBearingRange = kotlin.ranges.c.b(0.0d, 20.0d);

    @Deprecated
    @NotNull
    private static final ClosedRange<Double> uTurnBearingRange = kotlin.ranges.c.b(150.0d, 200.0d);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\t\u001a\u00020\u0004*\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteInterpolator$Companion;", "", "()V", "SMOOTH_THRESHOLD_METERS", "", "ZERO_METERS_EPSILON", "maxSpeedBearingRange", "Lkotlin/ranges/ClosedRange;", "uTurnBearingRange", "removeZeroError", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double removeZeroError(double d7) {
            if (Math.abs(d7) < ReplayRouteInterpolator.ZERO_METERS_EPSILON) {
                return 0.0d;
            }
            return d7;
        }

        private Companion() {
        }
    }

    private final List<ReplayRouteStep> addAcceleratingSteps(List<ReplayRouteStep> list, double d7, double d8, double d9, double d10) {
        double d11 = d8;
        if (d10 == 0.0d) {
            return list;
        }
        ReplayRouteStep replayRouteStep = (ReplayRouteStep) CollectionsKt___CollectionsKt.t0(list);
        double positionMeters = replayRouteStep == null ? 0.0d : replayRouteStep.getPositionMeters();
        ReplayRouteStep replayRouteStep2 = (ReplayRouteStep) CollectionsKt___CollectionsKt.t0(list);
        double timeSeconds = replayRouteStep2 == null ? 0.0d : replayRouteStep2.getTimeSeconds();
        if (positionMeters > 0.0d) {
            k.J(list);
        }
        double dPow = (Math.pow(d9, 2.0d) - Math.pow(d11, 2.0d)) / (((double) 2) * d10);
        double d12 = (d9 - d11) / dPow;
        double dCeil = Math.ceil(d12) * d7;
        double d13 = d12 / dCeil;
        int i7 = (int) dCeil;
        if (i7 >= 0) {
            int i8 = 0;
            while (true) {
                int i9 = i8 + 1;
                double d14 = ((double) i8) * d13;
                double d15 = d11 + (dPow * d14);
                int i10 = i7;
                int i11 = i8;
                list.add(new ReplayRouteStep(timeSeconds + d14, dPow, d15, newtonDistance(d14, positionMeters, d8, dPow)));
                if (i11 == i10) {
                    break;
                }
                i7 = i10;
                i8 = i9;
                d11 = d8;
            }
        }
        return list;
    }

    private final List<ReplayRouteStep> addCruisingSteps(List<ReplayRouteStep> list, double d7, double d8, double d9) {
        if (d9 == 0.0d) {
            return list;
        }
        ReplayRouteStep replayRouteStep = (ReplayRouteStep) CollectionsKt___CollectionsKt.t0(list);
        double positionMeters = replayRouteStep == null ? 0.0d : replayRouteStep.getPositionMeters();
        ReplayRouteStep replayRouteStep2 = (ReplayRouteStep) CollectionsKt___CollectionsKt.t0(list);
        double timeSeconds = replayRouteStep2 == null ? 0.0d : replayRouteStep2.getTimeSeconds();
        if (positionMeters > 0.0d) {
            k.J(list);
        }
        double d10 = d9 / d8;
        double dCeil = Math.ceil(d10) * d7;
        double d11 = d10 / dCeil;
        int i7 = (int) dCeil;
        if (i7 >= 0) {
            int i8 = 0;
            while (true) {
                int i9 = i8 + 1;
                double d12 = ((double) i8) * d11;
                double d13 = positionMeters + (d12 * d8);
                double d14 = positionMeters;
                int i10 = i7;
                int i11 = i8;
                list.add(new ReplayRouteStep(timeSeconds + d12, 0.0d, d8, d13));
                if (i11 == i10) {
                    break;
                }
                i7 = i10;
                i8 = i9;
                positionMeters = d14;
            }
        }
        return list;
    }

    private final ReplayRouteSegment calculateSegmentSpeedAndDistances(ReplayRouteOptions options, double startSpeed, double endSpeed, double distance) {
        double maxAcceleration = (1.0d / options.getMaxAcceleration()) - (1.0d / options.getMinAcceleration());
        double dMax = Math.max(Math.max(startSpeed, endSpeed), Math.min(options.getMaxSpeedMps(), Math.sqrt(((-4.0d) * maxAcceleration) * ((((-Math.pow(startSpeed, 2.0d)) / options.getMaxAcceleration()) + (Math.pow(endSpeed, 2.0d) / options.getMinAcceleration())) - (distance * 2.0d))) / (maxAcceleration * 2.0d)));
        double dNewtonDistance = newtonDistance((dMax - startSpeed) / options.getMaxAcceleration(), 0.0d, startSpeed, options.getMaxAcceleration());
        double dNewtonDistance2 = dMax > endSpeed ? newtonDistance((endSpeed - dMax) / options.getMinAcceleration(), 0.0d, dMax, options.getMinAcceleration()) : 0.0d;
        return new ReplayRouteSegment(startSpeed, dMax, endSpeed, distance, dNewtonDistance, Companion.removeZeroError(distance - (dNewtonDistance + dNewtonDistance2)), dNewtonDistance2, f.k());
    }

    private final List<ReplayRouteStep> clampLastStep(List<ReplayRouteStep> list, double d7, double d8) {
        ReplayRouteStep replayRouteStep = (ReplayRouteStep) CollectionsKt___CollectionsKt.r0(list);
        list.set(f.m(list), replayRouteStep.copy((3 & 1) != 0 ? replayRouteStep.timeSeconds : 0.0d, (3 & 2) != 0 ? replayRouteStep.acceleration : 0.0d, (3 & 4) != 0 ? replayRouteStep.speedMps : d7, (3 & 8) != 0 ? replayRouteStep.positionMeters : d8));
        return list;
    }

    private final void createSpeedForTurns(ReplayRouteOptions options, List<ReplayRouteLocation> smoothLocations) {
        double dPow;
        int iM = f.m(smoothLocations);
        int i7 = 1;
        if (1 >= iM) {
            return;
        }
        while (true) {
            int i8 = i7 + 1;
            double dAbs = Math.abs(smoothLocations.get(i7 - 1).getBearing() - smoothLocations.get(i7).getBearing());
            if (maxSpeedBearingRange.contains(Double.valueOf(dAbs))) {
                dPow = options.getMaxSpeedMps();
            } else if (uTurnBearingRange.contains(Double.valueOf(dAbs))) {
                dPow = options.getUTurnSpeedMps();
            } else {
                dPow = (Math.pow(1.0d - Math.min(1.0d, dAbs / 90.0d), 2.0d) * (options.getMaxSpeedMps() - options.getTurnSpeedMps())) + options.getTurnSpeedMps();
            }
            smoothLocations.get(i7).setSpeedMps(dPow);
            if (i8 >= iM) {
                return;
            } else {
                i7 = i8;
            }
        }
    }

    private final double newtonDistance(double t6, double r6, double v6, double a7) {
        return Companion.removeZeroError(r6 + (v6 * t6) + (a7 * 0.5d * Math.pow(t6, 2.0d)));
    }

    private final void reduceSpeedForDistances(ReplayRouteOptions options, List<ReplayRouteLocation> smoothLocations) {
        int iMax = 1;
        while (iMax <= f.m(smoothLocations)) {
            int i7 = iMax - 1;
            double speedMps = smoothLocations.get(i7).getSpeedMps();
            double speedMps2 = smoothLocations.get(iMax).getSpeedMps();
            double distance = smoothLocations.get(i7).getDistance();
            boolean z6 = speedMps - speedMps2 > 0.0d;
            double minAcceleration = z6 ? options.getMinAcceleration() : options.getMaxAcceleration();
            int i8 = iMax;
            if (Companion.removeZeroError(distance - ((Math.pow(speedMps2, 2.0d) - Math.pow(speedMps, 2.0d)) / (minAcceleration * 2.0d))) >= 0.0d) {
                iMax = i8 + 1;
            } else if (z6) {
                smoothLocations.get(i7).setSpeedMps(Math.sqrt((-(distance * 2.0d * minAcceleration)) + Math.pow(speedMps2, 2.0d)));
                iMax = Math.max(i7, 1);
            } else {
                smoothLocations.get(i8).setSpeedMps(Math.sqrt((distance * 2.0d * minAcceleration) + Math.pow(speedMps, 2.0d)));
                iMax = i8;
            }
        }
    }

    public final void createBearingProfile(@NotNull List<ReplayRouteLocation> replayRouteLocations) {
        Intrinsics.j(replayRouteLocations, "replayRouteLocations");
        if (replayRouteLocations.size() < 2) {
            return;
        }
        int i7 = 0;
        double dBearing = TurfMeasurement.bearing(replayRouteLocations.get(0).getPoint(), replayRouteLocations.get(1).getPoint());
        for (Object obj : replayRouteLocations) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            ReplayRouteLocation replayRouteLocation = (ReplayRouteLocation) obj;
            int iMin = Math.min(i7 + 2, f.m(replayRouteLocations));
            if (i7 < iMin) {
                dBearing = TurfMeasurement.bearing(replayRouteLocation.getPoint(), replayRouteLocations.get(iMin).getPoint());
            }
            replayRouteLocation.setBearing(dBearing);
            i7 = i8;
        }
    }

    @NotNull
    public final List<ReplayRouteLocation> createSpeedProfile(@NotNull ReplayRouteOptions options, @NotNull List<Point> distinctPoints) {
        Intrinsics.j(options, "options");
        Intrinsics.j(distinctPoints, "distinctPoints");
        List<ReplayRouteLocation> listSmoothRoute = this.routeSmoother.smoothRoute(distinctPoints, 1.5d);
        ((ReplayRouteLocation) CollectionsKt___CollectionsKt.g0(listSmoothRoute)).setSpeedMps(0.0d);
        ((ReplayRouteLocation) CollectionsKt___CollectionsKt.r0(listSmoothRoute)).setSpeedMps(0.0d);
        createSpeedForTurns(options, listSmoothRoute);
        reduceSpeedForDistances(options, listSmoothRoute);
        return listSmoothRoute;
    }

    @NotNull
    public final ReplayRouteSegment interpolateSpeed(@NotNull ReplayRouteOptions options, double startSpeed, double endSpeed, double distance) {
        Intrinsics.j(options, "options");
        ReplayRouteSegment replayRouteSegmentCalculateSegmentSpeedAndDistances = calculateSegmentSpeedAndDistances(options, startSpeed, endSpeed, distance);
        return replayRouteSegmentCalculateSegmentSpeedAndDistances.copy((127 & 1) != 0 ? replayRouteSegmentCalculateSegmentSpeedAndDistances.startSpeedMps : 0.0d, (127 & 2) != 0 ? replayRouteSegmentCalculateSegmentSpeedAndDistances.maxSpeedMps : 0.0d, (127 & 4) != 0 ? replayRouteSegmentCalculateSegmentSpeedAndDistances.endSpeedMps : 0.0d, (127 & 8) != 0 ? replayRouteSegmentCalculateSegmentSpeedAndDistances.totalDistance : 0.0d, (127 & 16) != 0 ? replayRouteSegmentCalculateSegmentSpeedAndDistances.speedUpDistance : 0.0d, (127 & 32) != 0 ? replayRouteSegmentCalculateSegmentSpeedAndDistances.cruiseDistance : 0.0d, (127 & 64) != 0 ? replayRouteSegmentCalculateSegmentSpeedAndDistances.slowDownDistance : 0.0d, (127 & 128) != 0 ? replayRouteSegmentCalculateSegmentSpeedAndDistances.steps : clampLastStep(addAcceleratingSteps(addCruisingSteps(addAcceleratingSteps(new ArrayList(), options.getFrequency(), startSpeed, replayRouteSegmentCalculateSegmentSpeedAndDistances.getMaxSpeedMps(), replayRouteSegmentCalculateSegmentSpeedAndDistances.getSpeedUpDistance()), options.getFrequency(), replayRouteSegmentCalculateSegmentSpeedAndDistances.getMaxSpeedMps(), replayRouteSegmentCalculateSegmentSpeedAndDistances.getCruiseDistance()), options.getFrequency(), replayRouteSegmentCalculateSegmentSpeedAndDistances.getMaxSpeedMps(), endSpeed, replayRouteSegmentCalculateSegmentSpeedAndDistances.getSlowDownDistance()), endSpeed, distance));
    }
}
