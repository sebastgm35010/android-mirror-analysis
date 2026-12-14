package com.mapbox.navigation.core.directions.session;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.navigation.base.internal.RouteRefreshRequestData;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouterRefreshCallback;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/directions/session/RouteRefresh;", "", "cancelRouteRefreshRequest", "", "requestId", "", "requestRouteRefresh", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routeRefreshRequestData", "Lcom/mapbox/navigation/base/internal/RouteRefreshRequestData;", "callback", "Lcom/mapbox/navigation/base/route/NavigationRouterRefreshCallback;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RouteRefresh {
    void cancelRouteRefreshRequest(long requestId);

    long requestRouteRefresh(@NotNull NavigationRoute route, @NotNull RouteRefreshRequestData routeRefreshRequestData, @NotNull NavigationRouterRefreshCallback callback);
}
