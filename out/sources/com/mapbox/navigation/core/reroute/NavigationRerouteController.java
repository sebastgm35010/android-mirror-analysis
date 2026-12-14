package com.mapbox.navigation.core.reroute;

import androidx.annotation.UiThread;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/reroute/NavigationRerouteController;", "Lcom/mapbox/navigation/core/reroute/RerouteController;", FeedbackEvent.REROUTE, "", "callback", "Lcom/mapbox/navigation/core/reroute/NavigationRerouteController$RoutesCallback;", "RoutesCallback", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public interface NavigationRerouteController extends RerouteController {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/reroute/NavigationRerouteController$RoutesCallback;", "", "onNewRoutes", "", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @UiThread
    public interface RoutesCallback {
        void onNewRoutes(@NotNull List<NavigationRoute> routes, @NotNull RouterOrigin routerOrigin);
    }

    void reroute(@NotNull RoutesCallback callback);
}
