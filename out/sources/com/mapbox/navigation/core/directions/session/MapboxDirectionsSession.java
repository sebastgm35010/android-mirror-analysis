package com.mapbox.navigation.core.directions.session;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.base.internal.NavigationRouterV2;
import com.mapbox.navigation.base.internal.RouteRefreshRequestData;
import com.mapbox.navigation.base.internal.route.RouteCompatibilityCache;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouterCallback;
import com.mapbox.navigation.base.route.NavigationRouterRefreshCallback;
import com.mapbox.navigation.core.internal.utils.SetRoutesExKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 92\u00020\u0001:\u00019B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\n\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\fH\u0016J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u000eH\u0016J \u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\u0018\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u001b2\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u001bH\u0016J\b\u00106\u001a\u00020\u001bH\u0016J\u0010\u00107\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\fH\u0016J\u0010\u00108\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u000eH\u0016R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006:"}, d2 = {"Lcom/mapbox/navigation/core/directions/session/MapboxDirectionsSession;", "Lcom/mapbox/navigation/core/directions/session/DirectionsSession;", "router", "Lcom/mapbox/navigation/base/internal/NavigationRouterV2;", "(Lcom/mapbox/navigation/base/internal/NavigationRouterV2;)V", "<set-?>", "", "initialLegIndex", "getInitialLegIndex", "()I", "onSetNavigationRoutesFinishedObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "onSetNavigationRoutesStartedObservers", "Lcom/mapbox/navigation/core/directions/session/SetNavigationRoutesStartedObserver;", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "getRoutes", "()Ljava/util/List;", "routesUpdatedResult", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "getRoutesUpdatedResult", "()Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "setRoutesUpdatedResult", "(Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;)V", "cancelAll", "", "cancelRouteRefreshRequest", "requestId", "", "cancelRouteRequest", "getPrimaryRouteOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "registerSetNavigationRoutesFinishedObserver", "routesObserver", "registerSetNavigationRoutesStartedObserver", "observer", "requestRouteRefresh", PlaceTypes.ROUTE, "routeRefreshRequestData", "Lcom/mapbox/navigation/base/internal/RouteRefreshRequestData;", "callback", "Lcom/mapbox/navigation/base/route/NavigationRouterRefreshCallback;", "requestRoutes", "routeOptions", "routerCallback", "Lcom/mapbox/navigation/base/route/NavigationRouterCallback;", "setNavigationRoutesFinished", "Lcom/mapbox/navigation/core/directions/session/DirectionsSessionRoutes;", "setNavigationRoutesStarted", "params", "Lcom/mapbox/navigation/core/directions/session/RoutesSetStartedParams;", "shutdown", "unregisterAllSetNavigationRoutesFinishedObserver", "unregisterSetNavigationRoutesFinishedObserver", "unregisterSetNavigationRoutesStartedObserver", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxDirectionsSession implements DirectionsSession {
    public static final int DEFAULT_INITIAL_LEG_INDEX = 0;
    private int initialLegIndex;

    @NotNull
    private final CopyOnWriteArraySet<RoutesObserver> onSetNavigationRoutesFinishedObservers;

    @NotNull
    private final CopyOnWriteArraySet<SetNavigationRoutesStartedObserver> onSetNavigationRoutesStartedObservers;

    @NotNull
    private final NavigationRouterV2 router;

    @Nullable
    private RoutesUpdatedResult routesUpdatedResult;

    public MapboxDirectionsSession(@NotNull NavigationRouterV2 router) {
        Intrinsics.j(router, "router");
        this.router = router;
        this.onSetNavigationRoutesFinishedObservers = new CopyOnWriteArraySet<>();
        this.onSetNavigationRoutesStartedObservers = new CopyOnWriteArraySet<>();
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void cancelAll() {
        this.router.cancelAll();
    }

    @Override // com.mapbox.navigation.core.directions.session.RouteRefresh
    public void cancelRouteRefreshRequest(long requestId) {
        this.router.cancelRouteRefreshRequest(requestId);
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void cancelRouteRequest(long requestId) {
        this.router.cancelRouteRequest(requestId);
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public int getInitialLegIndex() {
        return this.initialLegIndex;
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    @Nullable
    public RouteOptions getPrimaryRouteOptions() {
        List<NavigationRoute> navigationRoutes;
        NavigationRoute navigationRoute;
        RoutesUpdatedResult routesUpdatedResult = getRoutesUpdatedResult();
        if (routesUpdatedResult == null || (navigationRoutes = routesUpdatedResult.getNavigationRoutes()) == null || (navigationRoute = (NavigationRoute) CollectionsKt___CollectionsKt.i0(navigationRoutes)) == null) {
            return null;
        }
        return navigationRoute.getRouteOptions();
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    @NotNull
    public List<NavigationRoute> getRoutes() {
        RoutesUpdatedResult routesUpdatedResult = getRoutesUpdatedResult();
        List<NavigationRoute> navigationRoutes = routesUpdatedResult == null ? null : routesUpdatedResult.getNavigationRoutes();
        return navigationRoutes == null ? f.k() : navigationRoutes;
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    @Nullable
    public RoutesUpdatedResult getRoutesUpdatedResult() {
        return this.routesUpdatedResult;
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void registerSetNavigationRoutesFinishedObserver(@NotNull RoutesObserver routesObserver) {
        Intrinsics.j(routesObserver, "routesObserver");
        this.onSetNavigationRoutesFinishedObservers.add(routesObserver);
        RoutesUpdatedResult routesUpdatedResult = getRoutesUpdatedResult();
        if (routesUpdatedResult == null) {
            return;
        }
        routesObserver.onRoutesChanged(routesUpdatedResult);
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void registerSetNavigationRoutesStartedObserver(@NotNull SetNavigationRoutesStartedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.onSetNavigationRoutesStartedObservers.add(observer);
    }

    @Override // com.mapbox.navigation.core.directions.session.RouteRefresh
    public long requestRouteRefresh(@NotNull NavigationRoute route, @NotNull RouteRefreshRequestData routeRefreshRequestData, @NotNull NavigationRouterRefreshCallback callback) {
        Intrinsics.j(route, "route");
        Intrinsics.j(routeRefreshRequestData, "routeRefreshRequestData");
        Intrinsics.j(callback, "callback");
        return this.router.getRouteRefresh(route, routeRefreshRequestData, callback);
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public long requestRoutes(@NotNull RouteOptions routeOptions, @NotNull NavigationRouterCallback routerCallback) {
        Intrinsics.j(routeOptions, "routeOptions");
        Intrinsics.j(routerCallback, "routerCallback");
        return this.router.getRoute(routeOptions, routerCallback);
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void setNavigationRoutesFinished(@NotNull DirectionsSessionRoutes routes) {
        List<NavigationRoute> navigationRoutes;
        Intrinsics.j(routes, "routes");
        this.initialLegIndex = SetRoutesExKt.initialLegIndex(routes.getSetRoutesInfo());
        RoutesUpdatedResult routesUpdatedResult = getRoutesUpdatedResult();
        if (routesUpdatedResult != null && (navigationRoutes = routesUpdatedResult.getNavigationRoutes()) != null && navigationRoutes.isEmpty() && routes.getAcceptedRoutes().isEmpty()) {
            return;
        }
        RouteCompatibilityCache.INSTANCE.setDirectionsSessionResult(routes.getAcceptedRoutes());
        RoutesUpdatedResult routesUpdatedResult2 = routes.toRoutesUpdatedResult();
        setRoutesUpdatedResult(routesUpdatedResult2);
        Iterator<T> it = this.onSetNavigationRoutesFinishedObservers.iterator();
        while (it.hasNext()) {
            ((RoutesObserver) it.next()).onRoutesChanged(routesUpdatedResult2);
        }
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void setNavigationRoutesStarted(@NotNull RoutesSetStartedParams params) {
        Intrinsics.j(params, "params");
        Iterator<T> it = this.onSetNavigationRoutesStartedObservers.iterator();
        while (it.hasNext()) {
            ((SetNavigationRoutesStartedObserver) it.next()).onRoutesSetStarted(params);
        }
    }

    public void setRoutesUpdatedResult(@Nullable RoutesUpdatedResult routesUpdatedResult) {
        this.routesUpdatedResult = routesUpdatedResult;
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void shutdown() {
        this.router.shutdown();
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void unregisterAllSetNavigationRoutesFinishedObserver() {
        this.onSetNavigationRoutesFinishedObservers.clear();
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void unregisterSetNavigationRoutesFinishedObserver(@NotNull RoutesObserver routesObserver) {
        Intrinsics.j(routesObserver, "routesObserver");
        this.onSetNavigationRoutesFinishedObservers.remove(routesObserver);
    }

    @Override // com.mapbox.navigation.core.directions.session.DirectionsSession
    public void unregisterSetNavigationRoutesStartedObserver(@NotNull SetNavigationRoutesStartedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.onSetNavigationRoutesStartedObservers.remove(observer);
    }
}
