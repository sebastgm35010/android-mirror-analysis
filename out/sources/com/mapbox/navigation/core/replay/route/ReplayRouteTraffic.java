package com.mapbox.navigation.core.replay.route;

import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.utils.PolylineUtils;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMeasurement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0014\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J6\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteTraffic;", "", "()V", "replayRouteSmoother", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSmoother;", "findTrafficLocations", "", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteLocation;", "points", "Lcom/mapbox/geojson/Point;", "distances", "", "speeds", "isTrafficLocation", "", "segmentDistance", "trafficDistance", "mapToDistinctRoutePoints", "routeLeg", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "stepDistance", "index", "", "trafficLocations", "distinctRoutePoints", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplayRouteTraffic {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final double LOCATION_DISTANCE_THRESHOLD = 0.2d;

    @NotNull
    private final ReplayRouteSmoother replayRouteSmoother = new ReplayRouteSmoother();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteTraffic$Companion;", "", "()V", "LOCATION_DISTANCE_THRESHOLD", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final List<ReplayRouteLocation> findTrafficLocations(List<Point> points, List<Double> distances, List<Double> speeds) {
        ArrayList arrayList = new ArrayList();
        int iM = f.m(points);
        int i7 = 1;
        if (1 <= iM) {
            int i8 = 0;
            double dStepDistance = 0.0d;
            while (true) {
                int i9 = i7 + 1;
                dStepDistance += stepDistance(points, i7);
                double dDoubleValue = distances.get(i8).doubleValue();
                if (isTrafficLocation(dStepDistance, dDoubleValue)) {
                    double dDoubleValue2 = speeds.get(i8).doubleValue();
                    ReplayRouteLocation replayRouteLocation = new ReplayRouteLocation(Integer.valueOf(i7), points.get(i7));
                    replayRouteLocation.setSpeedMps(dDoubleValue2);
                    replayRouteLocation.setDistance(dDoubleValue);
                    arrayList.add(replayRouteLocation);
                    i8++;
                    dStepDistance = 0.0d;
                }
                if (i7 == iM) {
                    break;
                }
                i7 = i9;
            }
        }
        return arrayList;
    }

    private final boolean isTrafficLocation(double segmentDistance, double trafficDistance) {
        return Math.abs(segmentDistance - trafficDistance) < 0.2d;
    }

    private final double stepDistance(List<Point> points, int index) {
        return TurfMeasurement.distance(points.get(index - 1), points.get(index), TurfConstants.UNIT_METERS);
    }

    @NotNull
    public final List<Point> mapToDistinctRoutePoints(@NotNull RouteLeg routeLeg) {
        Intrinsics.j(routeLeg, "routeLeg");
        List<LegStep> listSteps = routeLeg.steps();
        if (listSteps == null) {
            return f.k();
        }
        List<LegStep> list = listSteps;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String strGeometry = ((LegStep) it.next()).geometry();
            if (strGeometry == null) {
                strGeometry = "";
            }
            arrayList.add(strGeometry);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            List<Point> listDecode = PolylineUtils.decode((String) it2.next(), 6);
            Intrinsics.i(listDecode, "decode(geometry, 6)");
            k.A(arrayList2, listDecode);
        }
        return this.replayRouteSmoother.distinctPoints(arrayList2);
    }

    @NotNull
    public final List<ReplayRouteLocation> trafficLocations(@NotNull List<Point> distinctRoutePoints, @NotNull List<Double> distances, @NotNull List<Double> speeds) {
        Intrinsics.j(distinctRoutePoints, "distinctRoutePoints");
        Intrinsics.j(distances, "distances");
        Intrinsics.j(speeds, "speeds");
        return findTrafficLocations(distinctRoutePoints, distances, speeds);
    }
}
