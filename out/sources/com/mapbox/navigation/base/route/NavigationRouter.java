package com.mapbox.navigation.base.route;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.RouteOptions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/base/route/NavigationRouter;", "Lcom/mapbox/navigation/base/route/Router;", "getRoute", "", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "callback", "Lcom/mapbox/navigation/base/route/NavigationRouterCallback;", "getRouteRefresh", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "legIndex", "", "Lcom/mapbox/navigation/base/route/NavigationRouterRefreshCallback;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface NavigationRouter extends Router {
    long getRoute(@NotNull RouteOptions routeOptions, @NotNull NavigationRouterCallback callback);

    long getRouteRefresh(@NotNull NavigationRoute route, int legIndex, @NotNull NavigationRouterRefreshCallback callback);
}
