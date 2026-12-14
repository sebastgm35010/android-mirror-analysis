package com.mapbox.navigation.ui.maps.internal.ui;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.MapboxNavigation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/MapboxRouteLineComponentContract;", "Lcom/mapbox/navigation/ui/maps/internal/ui/RouteLineComponentContract;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", MapExtensionsKt.ROUTES_SOURCE, "", "initialLegIndex", "", "setRoutes", "(Lcom/mapbox/navigation/core/MapboxNavigation;Ljava/util/List;Ljava/lang/Integer;)V", "Lkotlinx/coroutines/flow/e;", "getRouteInPreview", "()Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/geojson/Point;", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "onMapClicked", "(Lcom/mapbox/geojson/Point;)V", "<init>", "()V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxRouteLineComponentContract implements RouteLineComponentContract {
    @Override // com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponentContract
    @NotNull
    public kotlinx.coroutines.flow.e getRouteInPreview() {
        return kotlinx.coroutines.flow.g.v(null);
    }

    @Override // com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponentContract
    public void onMapClicked(@NotNull Point point) {
        Intrinsics.j(point, "point");
    }

    @Override // com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponentContract
    public void setRoutes(@NotNull MapboxNavigation mapboxNavigation, @NotNull List<NavigationRoute> routes, @Nullable Integer initialLegIndex) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(routes, "routes");
        if (initialLegIndex != null) {
            MapboxNavigation.setNavigationRoutes$default(mapboxNavigation, routes, initialLegIndex.intValue(), null, 4, null);
        } else {
            MapboxNavigation.setNavigationRoutes$default(mapboxNavigation, routes, 0, null, 6, null);
        }
    }
}
