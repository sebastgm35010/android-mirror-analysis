package com.mapbox.navigation.core.reroute;

import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\t\u0010\t\u001a\u00020\nH\u0096\u0001J\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0001J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0011\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096\u0001J\u0011\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0001R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/reroute/LegacyRerouteControllerAdapter;", "Lcom/mapbox/navigation/core/reroute/NavigationRerouteController;", "Lcom/mapbox/navigation/core/reroute/RerouteController;", "legacyRerouteController", "(Lcom/mapbox/navigation/core/reroute/RerouteController;)V", "state", "Lcom/mapbox/navigation/core/reroute/RerouteState;", "getState", "()Lcom/mapbox/navigation/core/reroute/RerouteState;", "interrupt", "", "registerRerouteStateObserver", "", "rerouteStateObserver", "Lcom/mapbox/navigation/core/reroute/RerouteController$RerouteStateObserver;", FeedbackEvent.REROUTE, "callback", "Lcom/mapbox/navigation/core/reroute/NavigationRerouteController$RoutesCallback;", "routesCallback", "Lcom/mapbox/navigation/core/reroute/RerouteController$RoutesCallback;", "unregisterRerouteStateObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LegacyRerouteControllerAdapter implements NavigationRerouteController, RerouteController {

    @NotNull
    private final RerouteController legacyRerouteController;

    public LegacyRerouteControllerAdapter(@NotNull RerouteController legacyRerouteController) {
        Intrinsics.j(legacyRerouteController, "legacyRerouteController");
        this.legacyRerouteController = legacyRerouteController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reroute$lambda-0, reason: not valid java name */
    public static final void m2029reroute$lambda0(NavigationRerouteController.RoutesCallback callback, List routes) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(routes, "routes");
        callback.onNewRoutes(NavigationRouteEx.toNavigationRoutes(routes), new RouterOrigin.Custom());
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    @NotNull
    public RerouteState getState() {
        return this.legacyRerouteController.getState();
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public void interrupt() {
        this.legacyRerouteController.interrupt();
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public boolean registerRerouteStateObserver(@NotNull RerouteController.RerouteStateObserver rerouteStateObserver) {
        Intrinsics.j(rerouteStateObserver, "rerouteStateObserver");
        return this.legacyRerouteController.registerRerouteStateObserver(rerouteStateObserver);
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public void reroute(@NotNull RerouteController.RoutesCallback routesCallback) {
        Intrinsics.j(routesCallback, "routesCallback");
        this.legacyRerouteController.reroute(routesCallback);
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public boolean unregisterRerouteStateObserver(@NotNull RerouteController.RerouteStateObserver rerouteStateObserver) {
        Intrinsics.j(rerouteStateObserver, "rerouteStateObserver");
        return this.legacyRerouteController.unregisterRerouteStateObserver(rerouteStateObserver);
    }

    @Override // com.mapbox.navigation.core.reroute.NavigationRerouteController
    public void reroute(@NotNull final NavigationRerouteController.RoutesCallback callback) {
        Intrinsics.j(callback, "callback");
        this.legacyRerouteController.reroute(new RerouteController.RoutesCallback() { // from class: com.mapbox.navigation.core.reroute.b
            @Override // com.mapbox.navigation.core.reroute.RerouteController.RoutesCallback
            public final void onNewRoutes(List list) {
                LegacyRerouteControllerAdapter.m2029reroute$lambda0(callback, list);
            }
        });
    }
}
