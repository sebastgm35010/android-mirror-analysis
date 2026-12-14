package com.mapbox.navigation.base.internal.extensions;

import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.route.NavigationRoute;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getDestination", "Lcom/mapbox/geojson/Point;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class NavigationRouteExKt {
    @Nullable
    public static final Point getDestination(@NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(navigationRoute, "<this>");
        List<Point> listCoordinatesList = navigationRoute.getRouteOptions().coordinatesList();
        Intrinsics.i(listCoordinatesList, "routeOptions.coordinatesList()");
        return (Point) CollectionsKt___CollectionsKt.t0(listCoordinatesList);
    }
}
