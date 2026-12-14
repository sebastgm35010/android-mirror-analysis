package com.mapbox.navigation.base.route;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteOptions;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\f\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/base/route/RouterCallback;", "", "onCanceled", "", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "onFailure", "reasons", "", "Lcom/mapbox/navigation/base/route/RouterFailure;", "onRoutesReady", MapExtensionsKt.ROUTES_SOURCE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RouterCallback {
    void onCanceled(@NotNull RouteOptions routeOptions, @NotNull RouterOrigin routerOrigin);

    void onFailure(@NotNull List<RouterFailure> reasons, @NotNull RouteOptions routeOptions);

    void onRoutesReady(@NotNull List<? extends DirectionsRoute> routes, @NotNull RouterOrigin routerOrigin);
}
