package com.mapbox.navigation.ui.maps.route.line.model;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.navigation.base.route.NavigationRoute;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/ClosestRouteValue;", "", "navigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;)V", "getNavigationRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getRoute$annotations", "()V", "getRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ClosestRouteValue {

    @NotNull
    private final NavigationRoute navigationRoute;

    @NotNull
    private final DirectionsRoute route;

    public ClosestRouteValue(@NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(navigationRoute, "navigationRoute");
        this.navigationRoute = navigationRoute;
        this.route = navigationRoute.getDirectionsRoute();
    }

    @Deprecated(message = "use #navigationRoute instead", replaceWith = @ReplaceWith(expression = "navigationRoute.directionsRoute", imports = {}))
    public static /* synthetic */ void getRoute$annotations() {
    }

    @NotNull
    public final NavigationRoute getNavigationRoute() {
        return this.navigationRoute;
    }

    @NotNull
    public final DirectionsRoute getRoute() {
        return this.route;
    }
}
