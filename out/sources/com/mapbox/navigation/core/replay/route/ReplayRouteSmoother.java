package com.mapbox.navigation.core.replay.route;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMeasurement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002J%\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0002\u0010\u000fJ\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J*\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eJ\"\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\"\u001a\u00020\u000bJ,\u0010#\u001a\u00020$2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\f\u0010%\u001a\b\u0012\u0004\u0012\u00020!0\u00112\u0006\u0010&\u001a\u00020\u000bH\u0002J$\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\"\u001a\u00020\u000bH\u0002J&\u0010(\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\f\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020!H\u0002J\u0018\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0004H\u0002¨\u0006-"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteSmoother;", "", "()V", "cartesian", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "crossProduct", "lhs", "rhs", "distanceToSegment", "", "segmentStart", "middlePoint", "segmentEnd", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/Point;)Ljava/lang/Double;", "distinctPoints", "", "points", "dotProduct", "lhsVector3", "rhsVector3", "gravity", "vector3", "isNaN", "", "magnitude", "normalize", "segmentRoute", "startIndex", "", "endIndex", "smoothRoute", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteLocation;", "thresholdMeters", "smoothRouteBearingDistance", "", "smoothLocations", "startBearing", "smoothRouteIndices", "smoothSegmentBearingDistance", "vector", "fromPoint3", "toPoint3", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplayRouteSmoother {

    @Deprecated
    private static final double DISTINCT_POINT_METERS = 1.0E-4d;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final double[] EARTH_CENTER = {0.0d, 0.0d, 0.0d};

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0013\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteSmoother$Companion;", "", "()V", "DISTINCT_POINT_METERS", "", "EARTH_CENTER", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final double[] cartesian(Point point) {
        double radians = Math.toRadians(point.latitude());
        double radians2 = Math.toRadians(point.longitude());
        return new double[]{TurfMeasurement.EARTH_RADIUS * Math.cos(radians) * Math.cos(radians2), TurfMeasurement.EARTH_RADIUS * Math.cos(radians) * Math.sin(radians2), TurfMeasurement.EARTH_RADIUS * Math.sin(radians)};
    }

    private final double[] crossProduct(double[] lhs, double[] rhs) {
        double d7 = lhs[1];
        double d8 = rhs[2];
        double d9 = lhs[2];
        double d10 = rhs[1];
        double d11 = rhs[0];
        double d12 = lhs[0];
        return new double[]{(d7 * d8) - (d9 * d10), (d9 * d11) - (d8 * d12), (d12 * d10) - (d7 * d11)};
    }

    private final double dotProduct(double[] lhsVector3, double[] rhsVector3) {
        return (lhsVector3[0] * rhsVector3[0]) + (lhsVector3[1] * rhsVector3[1]) + (lhsVector3[2] * rhsVector3[2]);
    }

    private final double[] gravity(double[] vector3) {
        return normalize(vector(EARTH_CENTER, vector3));
    }

    private final boolean isNaN(double[] vector3) {
        return Double.isNaN(vector3[0]) || Double.isNaN(vector3[1]) || Double.isNaN(vector3[2]);
    }

    private final double magnitude(double[] vector3) {
        return Math.sqrt(dotProduct(vector3, vector3));
    }

    private final double[] normalize(double[] vector3) {
        double dMagnitude = magnitude(vector3);
        return new double[]{vector3[0] / dMagnitude, vector3[1] / dMagnitude, vector3[2] / dMagnitude};
    }

    private final void smoothRouteBearingDistance(List<Point> distinctPoints, List<ReplayRouteLocation> smoothLocations, double startBearing) {
        double dSmoothSegmentBearingDistance;
        int iM = f.m(smoothLocations);
        int i7 = 1;
        if (1 < iM) {
            while (true) {
                int i8 = i7 + 1;
                dSmoothSegmentBearingDistance = smoothSegmentBearingDistance(distinctPoints, smoothLocations.get(i7), smoothLocations.get(i8));
                if (i8 >= iM) {
                    break;
                } else {
                    i7 = i8;
                }
            }
            startBearing = dSmoothSegmentBearingDistance;
        }
        ReplayRouteLocation replayRouteLocation = (ReplayRouteLocation) CollectionsKt___CollectionsKt.r0(smoothLocations);
        replayRouteLocation.setBearing(startBearing);
        replayRouteLocation.setDistance(0.0d);
    }

    private final List<Integer> smoothRouteIndices(List<Point> points, double thresholdMeters) {
        ArrayList arrayList = new ArrayList();
        if (points.size() <= 3) {
            int size = points.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i7 = 0; i7 < size; i7++) {
                arrayList2.add(Integer.valueOf(i7));
            }
            return arrayList2;
        }
        arrayList.add(0);
        int iM = f.m(points);
        int i8 = 1;
        if (1 < iM) {
            double dAbs = 0.0d;
            while (true) {
                int i9 = i8 + 1;
                Double dDistanceToSegment = distanceToSegment(points.get(i8 - 1), points.get(i8), points.get(i9));
                dAbs += Math.abs(dDistanceToSegment == null ? 0.0d : dDistanceToSegment.doubleValue());
                if (dDistanceToSegment == null || dAbs > thresholdMeters) {
                    arrayList.add(Integer.valueOf(i8));
                    dAbs = 0.0d;
                }
                if (i9 >= iM) {
                    break;
                }
                i8 = i9;
            }
        }
        arrayList.add(Integer.valueOf(f.m(points)));
        return arrayList;
    }

    private final double smoothSegmentBearingDistance(List<Point> distinctPoints, ReplayRouteLocation segmentStart, ReplayRouteLocation segmentEnd) {
        Integer routeIndex = segmentStart.getRouteIndex();
        Intrinsics.g(routeIndex);
        int iIntValue = routeIndex.intValue();
        Integer routeIndex2 = segmentEnd.getRouteIndex();
        Intrinsics.g(routeIndex2);
        double length = TurfMeasurement.length(segmentRoute(distinctPoints, iIntValue, routeIndex2.intValue()), TurfConstants.UNIT_METERS);
        double dBearing = (TurfMeasurement.bearing(segmentStart.getPoint(), segmentEnd.getPoint()) + 360.0d) % 360.0d;
        segmentStart.setBearing(dBearing);
        segmentStart.setDistance(length);
        return dBearing;
    }

    private final double[] vector(double[] fromPoint3, double[] toPoint3) {
        return new double[]{toPoint3[0] - fromPoint3[0], toPoint3[1] - fromPoint3[1], toPoint3[2] - fromPoint3[2]};
    }

    @Nullable
    public final Double distanceToSegment(@NotNull Point segmentStart, @NotNull Point middlePoint, @NotNull Point segmentEnd) {
        Intrinsics.j(segmentStart, "segmentStart");
        Intrinsics.j(middlePoint, "middlePoint");
        Intrinsics.j(segmentEnd, "segmentEnd");
        double[] dArrCartesian = cartesian(segmentStart);
        double[] dArrCartesian2 = cartesian(segmentEnd);
        double[] dArrCartesian3 = cartesian(middlePoint);
        double[] dArrNormalize = normalize(vector(dArrCartesian, dArrCartesian2));
        double dDotProduct = dotProduct(gravity(dArrCartesian), crossProduct(dArrNormalize, vector(dArrCartesian, dArrCartesian3)));
        if (isNaN(dArrNormalize) || dotProduct(dArrNormalize, vector(dArrCartesian3, dArrCartesian2)) < 0.0d) {
            return null;
        }
        return Double.valueOf(dDotProduct);
    }

    @NotNull
    public final List<Point> distinctPoints(@NotNull List<Point> points) {
        Intrinsics.j(points, "points");
        Point point = (Point) CollectionsKt___CollectionsKt.i0(points);
        if (point == null) {
            return points;
        }
        List<Point> listQ = f.q(point);
        int iM = f.m(points);
        int i7 = 1;
        if (1 <= iM) {
            while (true) {
                int i8 = i7 + 1;
                if (TurfMeasurement.distance(point, points.get(i7), TurfConstants.UNIT_METERS) >= DISTINCT_POINT_METERS) {
                    listQ.add(points.get(i7));
                    point = points.get(i7);
                }
                if (i7 == iM) {
                    break;
                }
                i7 = i8;
            }
        }
        return listQ;
    }

    @NotNull
    public final List<Point> segmentRoute(@NotNull List<Point> points, int startIndex, int endIndex) {
        Intrinsics.j(points, "points");
        return points.subList(startIndex, endIndex + 1);
    }

    @NotNull
    public final List<ReplayRouteLocation> smoothRoute(@NotNull List<Point> distinctPoints, double thresholdMeters) {
        Intrinsics.j(distinctPoints, "distinctPoints");
        List<Integer> listSmoothRouteIndices = smoothRouteIndices(distinctPoints, thresholdMeters);
        ArrayList arrayList = new ArrayList(g.v(listSmoothRouteIndices, 10));
        Iterator<T> it = listSmoothRouteIndices.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList.add(new ReplayRouteLocation(Integer.valueOf(iIntValue), distinctPoints.get(iIntValue)));
        }
        smoothRouteBearingDistance(distinctPoints, arrayList, smoothSegmentBearingDistance(distinctPoints, arrayList.get(0), arrayList.get(1)));
        return arrayList;
    }
}
