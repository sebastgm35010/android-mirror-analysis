package com.mapbox.navigation.core.directions.session;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouterCallback;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\b\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0018\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020!H&J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$H&J\b\u0010%\u001a\u00020\u0010H&J\b\u0010&\u001a\u00020\u0010H&J\u0010\u0010'\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006)"}, d2 = {"Lcom/mapbox/navigation/core/directions/session/DirectionsSession;", "Lcom/mapbox/navigation/core/directions/session/RouteRefresh;", "initialLegIndex", "", "getInitialLegIndex", "()I", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "getRoutes", "()Ljava/util/List;", "routesUpdatedResult", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "getRoutesUpdatedResult", "()Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "cancelAll", "", "cancelRouteRequest", "requestId", "", "getPrimaryRouteOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "registerSetNavigationRoutesFinishedObserver", "routesObserver", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "registerSetNavigationRoutesStartedObserver", "observer", "Lcom/mapbox/navigation/core/directions/session/SetNavigationRoutesStartedObserver;", "requestRoutes", "routeOptions", "routerCallback", "Lcom/mapbox/navigation/base/route/NavigationRouterCallback;", "setNavigationRoutesFinished", "Lcom/mapbox/navigation/core/directions/session/DirectionsSessionRoutes;", "setNavigationRoutesStarted", "params", "Lcom/mapbox/navigation/core/directions/session/RoutesSetStartedParams;", "shutdown", "unregisterAllSetNavigationRoutesFinishedObserver", "unregisterSetNavigationRoutesFinishedObserver", "unregisterSetNavigationRoutesStartedObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface DirectionsSession extends RouteRefresh {
    void cancelAll();

    void cancelRouteRequest(long requestId);

    int getInitialLegIndex();

    @Nullable
    RouteOptions getPrimaryRouteOptions();

    @NotNull
    List<NavigationRoute> getRoutes();

    @Nullable
    RoutesUpdatedResult getRoutesUpdatedResult();

    void registerSetNavigationRoutesFinishedObserver(@NotNull RoutesObserver routesObserver);

    void registerSetNavigationRoutesStartedObserver(@NotNull SetNavigationRoutesStartedObserver observer);

    long requestRoutes(@NotNull RouteOptions routeOptions, @NotNull NavigationRouterCallback routerCallback);

    void setNavigationRoutesFinished(@NotNull DirectionsSessionRoutes routes);

    void setNavigationRoutesStarted(@NotNull RoutesSetStartedParams params);

    void shutdown();

    void unregisterAllSetNavigationRoutesFinishedObserver();

    void unregisterSetNavigationRoutesFinishedObserver(@NotNull RoutesObserver routesObserver);

    void unregisterSetNavigationRoutesStartedObserver(@NotNull SetNavigationRoutesStartedObserver observer);
}
