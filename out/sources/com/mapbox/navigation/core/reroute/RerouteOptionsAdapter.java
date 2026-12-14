package com.mapbox.navigation.core.reroute;

import com.mapbox.api.directions.v5.models.RouteOptions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteOptionsAdapter;", "", "onRouteOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routeOptions", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RerouteOptionsAdapter {
    @NotNull
    RouteOptions onRouteOptions(@NotNull RouteOptions routeOptions);
}
