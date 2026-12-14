package com.mapbox.navigation.core.replay.route;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import com.mapbox.android.core.location.LocationEngineCallback;
import com.mapbox.android.core.location.LocationEngineProvider;
import com.mapbox.android.core.location.LocationEngineResult;
import com.mapbox.android.core.permissions.PermissionsManager;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.common.LoggingLevel;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.TripSessionResetCallback;
import com.mapbox.navigation.core.directions.session.RoutesObserver;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import com.mapbox.navigation.core.replay.MapboxReplayer;
import com.mapbox.navigation.core.replay.history.ReplayEventBase;
import com.mapbox.navigation.core.replay.history.ReplayEventUpdateLocation;
import com.mapbox.navigation.core.replay.history.ReplayEventsObserver;
import com.mapbox.navigation.core.trip.session.RouteProgressObserver;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.umeng.analytics.pro.f;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\nJ\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u001cH\u0002J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%H\u0003J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\f\u0010'\u001a\u00020\u001c*\u00020\bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteSession;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "()V", "currentRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "lastLocationEvent", "Lcom/mapbox/navigation/core/replay/history/ReplayEventUpdateLocation;", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "options", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSessionOptions;", "polylineDecodeStream", "Lcom/mapbox/navigation/core/replay/route/ReplayPolylineDecodeStream;", "replayEventsObserver", "Lcom/mapbox/navigation/core/replay/history/ReplayEventsObserver;", "replayRouteMapper", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteMapper;", "routeProgressObserver", "Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;", "routesObserver", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "getOptions", "isLastEventPlayed", "", f.ax, "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "onAttached", "", "onDetached", "onRouteChanged", "navigationRoute", "currentIndex", "", "pushMorePoints", "pushRealLocation", "context", "Landroid/content/Context;", "setOptions", "resetReplayLocation", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class ReplayRouteSession implements MapboxNavigationObserver {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "MapboxReplayRouteTripSession";

    @Nullable
    private NavigationRoute currentRoute;

    @Nullable
    private ReplayEventUpdateLocation lastLocationEvent;

    @Nullable
    private MapboxNavigation mapboxNavigation;

    @Nullable
    private ReplayPolylineDecodeStream polylineDecodeStream;
    private ReplayRouteMapper replayRouteMapper;

    @NotNull
    private ReplayRouteSessionOptions options = new ReplayRouteSessionOptions.Builder().build();

    @NotNull
    private final RouteProgressObserver routeProgressObserver = new RouteProgressObserver() { // from class: com.mapbox.navigation.core.replay.route.b
        @Override // com.mapbox.navigation.core.trip.session.RouteProgressObserver
        public final void onRouteProgressChanged(RouteProgress routeProgress) {
            ReplayRouteSession.m2026routeProgressObserver$lambda0(this.f45221a, routeProgress);
        }
    };

    @NotNull
    private final RoutesObserver routesObserver = new RoutesObserver() { // from class: com.mapbox.navigation.core.replay.route.c
        @Override // com.mapbox.navigation.core.directions.session.RoutesObserver
        public final void onRoutesChanged(RoutesUpdatedResult routesUpdatedResult) {
            ReplayRouteSession.m2027routesObserver$lambda1(this.f45222a, routesUpdatedResult);
        }
    };

    @NotNull
    private final ReplayEventsObserver replayEventsObserver = new ReplayEventsObserver() { // from class: com.mapbox.navigation.core.replay.route.d
        @Override // com.mapbox.navigation.core.replay.history.ReplayEventsObserver
        public final void replayEvents(List list) {
            ReplayRouteSession.m2024replayEventsObserver$lambda2(this.f45223a, list);
        }
    };

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/ReplayRouteSession$Companion;", "", "()V", "LOG_CATEGORY", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final boolean isLastEventPlayed(List<? extends ReplayEventBase> events) {
        ReplayEventBase replayEventBasePrevious;
        ListIterator<? extends ReplayEventBase> listIterator = events.listIterator(events.size());
        do {
            if (!listIterator.hasPrevious()) {
                replayEventBasePrevious = null;
                break;
            }
            replayEventBasePrevious = listIterator.previous();
        } while (!(replayEventBasePrevious instanceof ReplayEventUpdateLocation));
        ReplayEventBase replayEventBase = replayEventBasePrevious;
        if (replayEventBase == null) {
            return false;
        }
        ReplayEventUpdateLocation replayEventUpdateLocation = this.lastLocationEvent;
        return replayEventBase.getEventTimestamp() >= (replayEventUpdateLocation == null ? 0.0d : replayEventUpdateLocation.getEventTimestamp());
    }

    private final void onRouteChanged(NavigationRoute navigationRoute, int currentIndex) {
        MapboxNavigation mapboxNavigation = this.mapboxNavigation;
        MapboxReplayer mapboxReplayer = mapboxNavigation == null ? null : mapboxNavigation.getMapboxReplayer();
        if (mapboxReplayer == null) {
            return;
        }
        mapboxReplayer.clearEvents();
        mapboxReplayer.play();
        RouteOptions routeOptions = navigationRoute.getDirectionsRoute().routeOptions();
        Intrinsics.g(routeOptions);
        String strGeometries = routeOptions.geometries();
        Intrinsics.i(strGeometries, "navigationRoute.directio…eOptions()!!.geometries()");
        boolean zN = StringsKt__StringsKt.N(strGeometries, DirectionsCriteria.GEOMETRY_POLYLINE6, false, 2, null);
        String strGeometry = navigationRoute.getDirectionsRoute().geometry();
        if (zN && strGeometry != null && strGeometry.length() != 0) {
            ReplayPolylineDecodeStream replayPolylineDecodeStream = new ReplayPolylineDecodeStream(strGeometry, 6);
            this.polylineDecodeStream = replayPolylineDecodeStream;
            replayPolylineDecodeStream.skip(currentIndex);
            pushMorePoints();
            return;
        }
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.WARNING)) {
            LoggerProviderKt.logW("The NavigationRouteReplay must have geometry encoded with polyline6 " + strGeometries + ' ' + ((Object) strGeometry), LOG_CATEGORY);
        }
    }

    private final void pushMorePoints() {
        ReplayEventBase replayEventBasePrevious;
        MapboxReplayer mapboxReplayer;
        MapboxReplayer mapboxReplayer2;
        ReplayPolylineDecodeStream replayPolylineDecodeStream = this.polylineDecodeStream;
        List<Point> listDecode$default = replayPolylineDecodeStream == null ? null : ReplayPolylineDecodeStream.decode$default(replayPolylineDecodeStream, this.options.getDecodeMinDistance(), null, 2, null);
        if (listDecode$default == null) {
            return;
        }
        ReplayRouteMapper replayRouteMapper = this.replayRouteMapper;
        if (replayRouteMapper == null) {
            Intrinsics.B("replayRouteMapper");
            replayRouteMapper = null;
        }
        List<ReplayEventBase> listMapPointList = replayRouteMapper.mapPointList(listDecode$default);
        ListIterator<ReplayEventBase> listIterator = listMapPointList.listIterator(listMapPointList.size());
        do {
            if (!listIterator.hasPrevious()) {
                replayEventBasePrevious = null;
                break;
            }
            replayEventBasePrevious = listIterator.previous();
        } while (!(replayEventBasePrevious instanceof ReplayEventUpdateLocation));
        this.lastLocationEvent = replayEventBasePrevious instanceof ReplayEventUpdateLocation ? (ReplayEventUpdateLocation) replayEventBasePrevious : null;
        MapboxNavigation mapboxNavigation = this.mapboxNavigation;
        if (mapboxNavigation != null && (mapboxReplayer2 = mapboxNavigation.getMapboxReplayer()) != null) {
            mapboxReplayer2.clearPlayedEvents();
        }
        MapboxNavigation mapboxNavigation2 = this.mapboxNavigation;
        if (mapboxNavigation2 == null || (mapboxReplayer = mapboxNavigation2.getMapboxReplayer()) == null) {
            return;
        }
        mapboxReplayer.pushEvents(listMapPointList);
    }

    @SuppressLint({"MissingPermission"})
    private final void pushRealLocation(Context context) {
        LocationEngineProvider.getBestLocationEngine(context.getApplicationContext()).getLastLocation(new LocationEngineCallback<LocationEngineResult>() { // from class: com.mapbox.navigation.core.replay.route.ReplayRouteSession.pushRealLocation.1
            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onFailure(@NotNull Exception exception) {
                Intrinsics.j(exception, "exception");
            }

            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onSuccess(@Nullable LocationEngineResult result) {
                Location lastLocation;
                MapboxReplayer mapboxReplayer;
                List<NavigationRoute> navigationRoutes;
                MapboxNavigation mapboxNavigation = ReplayRouteSession.this.mapboxNavigation;
                if (!(mapboxNavigation == null || (navigationRoutes = mapboxNavigation.getNavigationRoutes()) == null || !(!navigationRoutes.isEmpty())) || result == null || (lastLocation = result.getLastLocation()) == null) {
                    return;
                }
                ReplayRouteSession replayRouteSession = ReplayRouteSession.this;
                ReplayEventBase replayEventBaseMapToUpdateLocation = ReplayRouteMapper.INSTANCE.mapToUpdateLocation(0.0d, lastLocation);
                MapboxNavigation mapboxNavigation2 = replayRouteSession.mapboxNavigation;
                if (mapboxNavigation2 == null || (mapboxReplayer = mapboxNavigation2.getMapboxReplayer()) == null) {
                    return;
                }
                List<? extends ReplayEventBase> listSingletonList = Collections.singletonList(replayEventBaseMapToUpdateLocation);
                Intrinsics.i(listSingletonList, "singletonList(event)");
                mapboxReplayer.pushEvents(listSingletonList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: replayEventsObserver$lambda-2, reason: not valid java name */
    public static final void m2024replayEventsObserver$lambda2(ReplayRouteSession this$0, List events) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(events, "events");
        if (this$0.currentRoute == null || !this$0.isLastEventPlayed(events)) {
            return;
        }
        this$0.pushMorePoints();
    }

    private final void resetReplayLocation(final MapboxNavigation mapboxNavigation) {
        mapboxNavigation.getMapboxReplayer().clearEvents();
        mapboxNavigation.resetTripSession(new TripSessionResetCallback() { // from class: com.mapbox.navigation.core.replay.route.a
            @Override // com.mapbox.navigation.core.TripSessionResetCallback
            public final void onTripSessionReset() {
                ReplayRouteSession.m2025resetReplayLocation$lambda5(this.f45219a, mapboxNavigation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: resetReplayLocation$lambda-5, reason: not valid java name */
    public static final void m2025resetReplayLocation$lambda5(ReplayRouteSession this$0, MapboxNavigation this_resetReplayLocation) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(this_resetReplayLocation, "$this_resetReplayLocation");
        if (this$0.options.getLocationResetEnabled()) {
            Context applicationContext = this_resetReplayLocation.getNavigationOptions().getApplicationContext();
            if (PermissionsManager.areLocationPermissionsGranted(applicationContext)) {
                this$0.pushRealLocation(applicationContext);
            } else if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.WARNING)) {
                LoggerProviderKt.logW("Location permissions have not been accepted. If this is intentional, disable this warning with ReplayRouteSessionOptions.locationResetEnabled.", LOG_CATEGORY);
            }
        }
        this_resetReplayLocation.getMapboxReplayer().play();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: routeProgressObserver$lambda-0, reason: not valid java name */
    public static final void m2026routeProgressObserver$lambda0(ReplayRouteSession this$0, RouteProgress routeProgress) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(routeProgress, "routeProgress");
        NavigationRoute navigationRoute = this$0.currentRoute;
        if (Intrinsics.e(navigationRoute == null ? null : navigationRoute.getId(), routeProgress.getNavigationRoute().getId())) {
            return;
        }
        this$0.currentRoute = routeProgress.getNavigationRoute();
        this$0.onRouteChanged(routeProgress.getNavigationRoute(), routeProgress.getCurrentRouteGeometryIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: routesObserver$lambda-1, reason: not valid java name */
    public static final void m2027routesObserver$lambda1(ReplayRouteSession this$0, RoutesUpdatedResult result) {
        MapboxReplayer mapboxReplayer;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(result, "result");
        if (result.getNavigationRoutes().isEmpty()) {
            MapboxNavigation mapboxNavigation = this$0.mapboxNavigation;
            if (mapboxNavigation != null) {
                this$0.resetReplayLocation(mapboxNavigation);
            }
            this$0.currentRoute = null;
            this$0.polylineDecodeStream = null;
            return;
        }
        MapboxNavigation mapboxNavigation2 = this$0.mapboxNavigation;
        if (mapboxNavigation2 == null || (mapboxReplayer = mapboxNavigation2.getMapboxReplayer()) == null || !mapboxReplayer.isPlaying$libnavigation_core_release()) {
            this$0.currentRoute = (NavigationRoute) CollectionsKt___CollectionsKt.g0(result.getNavigationRoutes());
            this$0.onRouteChanged((NavigationRoute) CollectionsKt___CollectionsKt.g0(result.getNavigationRoutes()), 0);
        }
    }

    @NotNull
    public final ReplayRouteSessionOptions getOptions() {
        return this.options;
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        this.replayRouteMapper = new ReplayRouteMapper(this.options.getReplayRouteOptions());
        this.mapboxNavigation = mapboxNavigation;
        MapboxNavigation.startReplayTripSession$default(mapboxNavigation, false, 1, null);
        resetReplayLocation(mapboxNavigation);
        mapboxNavigation.registerRouteProgressObserver(this.routeProgressObserver);
        mapboxNavigation.registerRoutesObserver(this.routesObserver);
        mapboxNavigation.getMapboxReplayer().registerObserver(this.replayEventsObserver);
        mapboxNavigation.getMapboxReplayer().play();
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        mapboxNavigation.unregisterRoutesObserver(this.routesObserver);
        mapboxNavigation.unregisterRouteProgressObserver(this.routeProgressObserver);
        mapboxNavigation.getMapboxReplayer().unregisterObserver(this.replayEventsObserver);
        mapboxNavigation.getMapboxReplayer().stop();
        mapboxNavigation.getMapboxReplayer().clearEvents();
        this.mapboxNavigation = null;
        this.currentRoute = null;
    }

    @NotNull
    public final ReplayRouteSession setOptions(@NotNull ReplayRouteSessionOptions options) {
        Intrinsics.j(options, "options");
        this.options = options;
        ReplayRouteMapper replayRouteMapper = this.replayRouteMapper;
        if (replayRouteMapper != null) {
            if (replayRouteMapper == null) {
                Intrinsics.B("replayRouteMapper");
                replayRouteMapper = null;
            }
            replayRouteMapper.setOptions(this.options.getReplayRouteOptions());
        }
        return this;
    }
}
