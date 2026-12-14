package com.mapbox.navigation.core.routealternatives;

import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/NavigationRouteAlternativesRequestCallback;", "", "onRouteAlternativeRequestFinished", "", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "alternatives", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "onRouteAlternativesRequestError", "error", "Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesError;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface NavigationRouteAlternativesRequestCallback {
    void onRouteAlternativeRequestFinished(@NotNull RouteProgress routeProgress, @NotNull List<NavigationRoute> alternatives, @NotNull RouterOrigin routerOrigin);

    void onRouteAlternativesRequestError(@NotNull RouteAlternativesError error);
}
