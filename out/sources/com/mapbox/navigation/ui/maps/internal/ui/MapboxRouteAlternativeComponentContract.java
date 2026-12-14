package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.MapboxNavigation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/MapboxRouteAlternativeComponentContract;", "Lcom/mapbox/navigation/ui/maps/internal/ui/RouteAlternativeContract;", "()V", "onAlternativeRoutesUpdated", "", "legIndex", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "updatedRoutes", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRouteAlternativeComponentContract implements RouteAlternativeContract {
    @Override // com.mapbox.navigation.ui.maps.internal.ui.RouteAlternativeContract
    public void onAlternativeRoutesUpdated(int legIndex, @NotNull MapboxNavigation mapboxNavigation, @NotNull List<NavigationRoute> updatedRoutes) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(updatedRoutes, "updatedRoutes");
        MapboxNavigation.setNavigationRoutes$default(mapboxNavigation, updatedRoutes, legIndex, null, 4, null);
    }
}
