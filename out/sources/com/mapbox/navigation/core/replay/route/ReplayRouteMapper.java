package com.mapbox.navigation.core.replay.route;

import android.location.Location;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.base.common.logger.Logger;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.utils.PolylineUtils;
import com.mapbox.navigation.base.utils.DecodeUtils;
import com.mapbox.navigation.core.replay.history.ReplayEventBase;
import com.mapbox.navigation.core.replay.history.ReplayEventLocation;
import com.mapbox.navigation.core.replay.history.ReplayEventUpdateLocation;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u0015J\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000eJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001a\u001a\u00020\u001bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteMapper;", "", "options", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "logger", "Lcom/mapbox/base/common/logger/Logger;", "(Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;Lcom/mapbox/base/common/logger/Logger;)V", "(Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;)V", "getOptions", "()Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "setOptions", "replayRouteDriver", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteDriver;", "mapDirectionsRouteGeometry", "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "directionsRoute", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "mapDirectionsRouteLegAnnotation", "mapGeometry", "geometry", "", "mapPointList", "points", "Lcom/mapbox/geojson/Point;", "mapRouteLegAnnotation", "routeLeg", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "mapRouteLegGeometry", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplayRouteMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LOG_CATEGORY = "ReplayRouteMapper";
    private static final double REPLAY_ROUTE_ACCURACY_HORIZONTAL = 3.0d;

    @NotNull
    private ReplayRouteOptions options;

    @NotNull
    private final ReplayRouteDriver replayRouteDriver;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bJ\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\rH\u0007J\u0018\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteMapper$Companion;", "", "()V", "LOG_CATEGORY", "", "REPLAY_ROUTE_ACCURACY_HORIZONTAL", "", "mapToUpdateLocation", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", EasyDriveProp.LOC, "Lcom/mapbox/navigation/core/replay/route/ReplayRouteLocation;", "mapToUpdateLocation$libnavigation_core_release", "eventTimestamp", "Landroid/location/Location;", "Lcom/mapbox/navigation/core/replay/history/ReplayEventUpdateLocation;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ReplayEventUpdateLocation mapToUpdateLocation(double eventTimestamp, @NotNull Point point) {
            Intrinsics.j(point, "point");
            return new ReplayEventUpdateLocation(eventTimestamp, new ReplayEventLocation(point.longitude(), point.latitude(), "ReplayRoute", Double.valueOf(eventTimestamp), null, null, null, null));
        }

        @NotNull
        public final ReplayEventBase mapToUpdateLocation$libnavigation_core_release(@NotNull ReplayRouteLocation location) {
            Intrinsics.j(location, "location");
            return new ReplayEventUpdateLocation(location.getTimeSeconds(), new ReplayEventLocation(location.getPoint().longitude(), location.getPoint().latitude(), "ReplayRoute", Double.valueOf(location.getTimeSeconds()), null, Double.valueOf(3.0d), Double.valueOf(location.getBearing()), Double.valueOf(location.getSpeedMps())));
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final ReplayEventBase mapToUpdateLocation(double eventTimestamp, @NotNull Location location) {
            Intrinsics.j(location, "location");
            return new ReplayEventUpdateLocation(eventTimestamp, new ReplayEventLocation(location.getLongitude(), location.getLatitude(), location.getProvider(), Double.valueOf(eventTimestamp), location.hasAltitude() ? Double.valueOf(location.getAltitude()) : null, location.hasAccuracy() ? Double.valueOf(location.getAccuracy()) : null, location.hasBearing() ? Double.valueOf(location.getBearing()) : null, location.hasSpeed() ? Double.valueOf(location.getSpeed()) : null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ReplayRouteMapper() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @JvmStatic
    @NotNull
    public static final ReplayEventBase mapToUpdateLocation(double d7, @NotNull Location location) {
        return INSTANCE.mapToUpdateLocation(d7, location);
    }

    @NotNull
    public final ReplayRouteOptions getOptions() {
        return this.options;
    }

    @NotNull
    public final List<ReplayEventBase> mapDirectionsRouteGeometry(@NotNull DirectionsRoute directionsRoute) {
        Intrinsics.j(directionsRoute, "directionsRoute");
        RouteOptions routeOptions = directionsRoute.routeOptions();
        String strGeometries = routeOptions == null ? null : routeOptions.geometries();
        if (strGeometries == null || !StringsKt__StringsKt.N(strGeometries, DirectionsCriteria.GEOMETRY_POLYLINE6, false, 2, null)) {
            LoggerProviderKt.logW("Make sure that the route's geometry is encoded with polyline6'", LOG_CATEGORY);
        }
        return directionsRoute.geometry() == null ? f.k() : mapPointList(DecodeUtils.completeGeometryToPoints(directionsRoute));
    }

    @NotNull
    public final List<ReplayEventBase> mapDirectionsRouteLegAnnotation(@NotNull DirectionsRoute directionsRoute) {
        ArrayList arrayList;
        Intrinsics.j(directionsRoute, "directionsRoute");
        List<RouteLeg> listLegs = directionsRoute.legs();
        if (listLegs == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (RouteLeg routeLeg : listLegs) {
                Intrinsics.i(routeLeg, "routeLeg");
                k.A(arrayList2, mapRouteLegAnnotation(routeLeg));
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? f.k() : arrayList;
    }

    @NotNull
    public final List<ReplayEventBase> mapGeometry(@NotNull String geometry) {
        Intrinsics.j(geometry, "geometry");
        List<Point> listDecode = PolylineUtils.decode(geometry, 6);
        Intrinsics.i(listDecode, "decode(geometry, 6)");
        return mapPointList(listDecode);
    }

    @NotNull
    public final List<ReplayEventBase> mapPointList(@NotNull List<Point> points) {
        Intrinsics.j(points, "points");
        List<ReplayRouteLocation> listDrivePointList = this.replayRouteDriver.drivePointList(this.options, points);
        ArrayList arrayList = new ArrayList(g.v(listDrivePointList, 10));
        Iterator<T> it = listDrivePointList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.mapToUpdateLocation$libnavigation_core_release((ReplayRouteLocation) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public final List<ReplayEventBase> mapRouteLegAnnotation(@NotNull RouteLeg routeLeg) {
        Intrinsics.j(routeLeg, "routeLeg");
        List<ReplayRouteLocation> listDriveRouteLeg = this.replayRouteDriver.driveRouteLeg(routeLeg);
        ArrayList arrayList = new ArrayList(g.v(listDriveRouteLeg, 10));
        Iterator<T> it = listDriveRouteLeg.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.mapToUpdateLocation$libnavigation_core_release((ReplayRouteLocation) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public final List<ReplayEventBase> mapRouteLegGeometry(@NotNull RouteLeg routeLeg) {
        Intrinsics.j(routeLeg, "routeLeg");
        ArrayList arrayList = new ArrayList();
        List<LegStep> listSteps = routeLeg.steps();
        if (listSteps != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listSteps.iterator();
            while (it.hasNext()) {
                String strGeometry = ((LegStep) it.next()).geometry();
                if (strGeometry == null) {
                    return f.k();
                }
                List<Point> listDecode = PolylineUtils.decode(strGeometry, 6);
                Intrinsics.i(listDecode, "decode(geometry, 6)");
                k.A(arrayList2, listDecode);
            }
            List<ReplayRouteLocation> listDrivePointList = this.replayRouteDriver.drivePointList(getOptions(), arrayList2);
            ArrayList arrayList3 = new ArrayList(g.v(listDrivePointList, 10));
            Iterator<T> it2 = listDrivePointList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(INSTANCE.mapToUpdateLocation$libnavigation_core_release((ReplayRouteLocation) it2.next()));
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList.add((ReplayEventBase) it3.next());
            }
        }
        return arrayList;
    }

    public final void setOptions(@NotNull ReplayRouteOptions replayRouteOptions) {
        Intrinsics.j(replayRouteOptions, "<set-?>");
        this.options = replayRouteOptions;
    }

    @JvmOverloads
    public ReplayRouteMapper(@NotNull ReplayRouteOptions options) {
        Intrinsics.j(options, "options");
        this.options = options;
        this.replayRouteDriver = new ReplayRouteDriver();
    }

    @JvmStatic
    @NotNull
    public static final ReplayEventUpdateLocation mapToUpdateLocation(double d7, @NotNull Point point) {
        return INSTANCE.mapToUpdateLocation(d7, point);
    }

    public /* synthetic */ ReplayRouteMapper(ReplayRouteOptions replayRouteOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new ReplayRouteOptions.Builder().build() : replayRouteOptions);
    }

    public /* synthetic */ ReplayRouteMapper(ReplayRouteOptions replayRouteOptions, Logger logger, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new ReplayRouteOptions.Builder().build() : replayRouteOptions, logger);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Setting a Logger has no effect, logging is handled internally.")
    public ReplayRouteMapper(@NotNull ReplayRouteOptions options, @NotNull Logger logger) {
        this(options);
        Intrinsics.j(options, "options");
        Intrinsics.j(logger, "logger");
    }
}
