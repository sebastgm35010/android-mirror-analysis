package com.mapbox.navigation.base.internal;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouter;
import com.mapbox.navigation.base.route.NavigationRouterRefreshCallback;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH'¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/base/internal/NavigationRouterV2;", "Lcom/mapbox/navigation/base/route/NavigationRouter;", "getRouteRefresh", "", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routeRefreshRequestData", "Lcom/mapbox/navigation/base/internal/RouteRefreshRequestData;", "callback", "Lcom/mapbox/navigation/base/route/NavigationRouterRefreshCallback;", "legIndex", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface NavigationRouterV2 extends NavigationRouter {
    @Override // com.mapbox.navigation.base.route.NavigationRouter
    @Deprecated(message = "Use getRouteRefresh(NavigationRoute, RouteRefreshRequestData, NavigationRouterRefreshCallback)")
    long getRouteRefresh(@NotNull NavigationRoute route, int legIndex, @NotNull NavigationRouterRefreshCallback callback);

    long getRouteRefresh(@NotNull NavigationRoute route, @NotNull RouteRefreshRequestData routeRefreshRequestData, @NotNull NavigationRouterRefreshCallback callback);
}
