package com.mapbox.navigation.core.replay.route;

import androidx.annotation.UiThread;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.replay.MapboxReplayer;
import com.mapbox.navigation.core.replay.history.ReplayEventBase;
import com.mapbox.navigation.core.replay.history.ReplayEventUpdateLocation;
import com.mapbox.navigation.core.trip.session.RouteProgressObserver;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMeasurement;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019H\u0007R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayProgressObserver;", "Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;", "mapboxReplayer", "Lcom/mapbox/navigation/core/replay/MapboxReplayer;", "replayRouteMapper", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteMapper;", "(Lcom/mapbox/navigation/core/replay/MapboxReplayer;Lcom/mapbox/navigation/core/replay/route/ReplayRouteMapper;)V", "currentLegIdentifier", "Lcom/mapbox/navigation/core/replay/route/RouteLegIdentifier;", "indexAlong", "", f.ax, "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "distanceTraveled", "", "onRouteLegChanged", "", "routeProgressRouteLeg", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "onRouteProgressChanged", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "updateOptions", "options", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplayProgressObserver implements RouteProgressObserver {

    @Nullable
    private RouteLegIdentifier currentLegIdentifier;

    @NotNull
    private final MapboxReplayer mapboxReplayer;

    @NotNull
    private final ReplayRouteMapper replayRouteMapper;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ReplayProgressObserver(@NotNull MapboxReplayer mapboxReplayer) {
        this(mapboxReplayer, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(mapboxReplayer, "mapboxReplayer");
    }

    private final int indexAlong(List<? extends ReplayEventBase> events, float distanceTraveled) {
        double dDistance = 0.0d;
        int i7 = -1;
        Point point = null;
        for (ReplayEventBase replayEventBase : events) {
            if (replayEventBase instanceof ReplayEventUpdateLocation) {
                ReplayEventUpdateLocation replayEventUpdateLocation = (ReplayEventUpdateLocation) replayEventBase;
                Point pointFromLngLat = Point.fromLngLat(replayEventUpdateLocation.getLocation().getLon(), replayEventUpdateLocation.getLocation().getLat());
                if (point != null) {
                    dDistance += TurfMeasurement.distance(point, pointFromLngLat, TurfConstants.UNIT_METERS);
                }
                point = pointFromLngLat;
            }
            i7++;
            if (dDistance >= distanceTraveled) {
                break;
            }
        }
        return i7;
    }

    private final void onRouteLegChanged(RouteLeg routeProgressRouteLeg, float distanceTraveled) {
        if (routeProgressRouteLeg == null) {
            return;
        }
        List<ReplayEventBase> listMapRouteLegGeometry = this.replayRouteMapper.mapRouteLegGeometry(routeProgressRouteLeg);
        if (listMapRouteLegGeometry.isEmpty()) {
            return;
        }
        int iIndexAlong = indexAlong(listMapRouteLegGeometry, distanceTraveled);
        this.mapboxReplayer.pushEvents(listMapRouteLegGeometry);
        this.mapboxReplayer.seekTo(listMapRouteLegGeometry.get(iIndexAlong));
    }

    @Override // com.mapbox.navigation.core.trip.session.RouteProgressObserver
    public void onRouteProgressChanged(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        RouteLeg routeLeg = currentLegProgress == null ? null : currentLegProgress.getRouteLeg();
        RouteLegIdentifier currentRouteLegIdentifier = ReplayProgressObserverKt.getCurrentRouteLegIdentifier(routeProgress);
        if (Intrinsics.e(this.currentLegIdentifier, currentRouteLegIdentifier) || currentLegProgress == null) {
            return;
        }
        this.currentLegIdentifier = currentRouteLegIdentifier;
        onRouteLegChanged(routeLeg, currentLegProgress.getDistanceTraveled());
    }

    @UiThread
    @NotNull
    public final ReplayProgressObserver updateOptions(@NotNull ReplayRouteOptions options) {
        Intrinsics.j(options, "options");
        this.replayRouteMapper.setOptions(options);
        return this;
    }

    @JvmOverloads
    public ReplayProgressObserver(@NotNull MapboxReplayer mapboxReplayer, @NotNull ReplayRouteMapper replayRouteMapper) {
        Intrinsics.j(mapboxReplayer, "mapboxReplayer");
        Intrinsics.j(replayRouteMapper, "replayRouteMapper");
        this.mapboxReplayer = mapboxReplayer;
        this.replayRouteMapper = replayRouteMapper;
    }

    public /* synthetic */ ReplayProgressObserver(MapboxReplayer mapboxReplayer, ReplayRouteMapper replayRouteMapper, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxReplayer, (i7 & 2) != 0 ? new ReplayRouteMapper(null, 1, null) : replayRouteMapper);
    }
}
