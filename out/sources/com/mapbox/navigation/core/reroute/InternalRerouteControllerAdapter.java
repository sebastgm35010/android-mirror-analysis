package com.mapbox.navigation.core.reroute;

import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\t\u0010\t\u001a\u00020\nH\u0096\u0001J\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0001J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0011\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0012H\u0096\u0001J\u0011\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0096\u0001J\u0011\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0001R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/core/reroute/InternalRerouteControllerAdapter;", "Lcom/mapbox/navigation/core/reroute/InternalRerouteController;", "Lcom/mapbox/navigation/core/reroute/NavigationRerouteController;", "originalController", "(Lcom/mapbox/navigation/core/reroute/NavigationRerouteController;)V", "state", "Lcom/mapbox/navigation/core/reroute/RerouteState;", "getState", "()Lcom/mapbox/navigation/core/reroute/RerouteState;", "interrupt", "", "registerRerouteStateObserver", "", "rerouteStateObserver", "Lcom/mapbox/navigation/core/reroute/RerouteController$RerouteStateObserver;", FeedbackEvent.REROUTE, "callback", "Lcom/mapbox/navigation/core/reroute/InternalRerouteController$RoutesCallback;", "Lcom/mapbox/navigation/core/reroute/NavigationRerouteController$RoutesCallback;", "routesCallback", "Lcom/mapbox/navigation/core/reroute/RerouteController$RoutesCallback;", "unregisterRerouteStateObserver", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InternalRerouteControllerAdapter implements InternalRerouteController, NavigationRerouteController {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "MapboxRerouteController";

    @NotNull
    private final NavigationRerouteController originalController;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/reroute/InternalRerouteControllerAdapter$Companion;", "", "()V", "LOG_CATEGORY", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public InternalRerouteControllerAdapter(@NotNull NavigationRerouteController originalController) {
        Intrinsics.j(originalController, "originalController");
        this.originalController = originalController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reroute$lambda-0, reason: not valid java name */
    public static final void m2028reroute$lambda0(InternalRerouteController.RoutesCallback callback, List routes, RouterOrigin routerOrigin) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(routes, "routes");
        Intrinsics.j(routerOrigin, "routerOrigin");
        callback.onNewRoutes(new RerouteResult(routes, 0, routerOrigin));
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    @NotNull
    public RerouteState getState() {
        return this.originalController.getState();
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public void interrupt() {
        this.originalController.interrupt();
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public boolean registerRerouteStateObserver(@NotNull RerouteController.RerouteStateObserver rerouteStateObserver) {
        Intrinsics.j(rerouteStateObserver, "rerouteStateObserver");
        return this.originalController.registerRerouteStateObserver(rerouteStateObserver);
    }

    @Override // com.mapbox.navigation.core.reroute.NavigationRerouteController
    public void reroute(@NotNull NavigationRerouteController.RoutesCallback callback) {
        Intrinsics.j(callback, "callback");
        this.originalController.reroute(callback);
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public boolean unregisterRerouteStateObserver(@NotNull RerouteController.RerouteStateObserver rerouteStateObserver) {
        Intrinsics.j(rerouteStateObserver, "rerouteStateObserver");
        return this.originalController.unregisterRerouteStateObserver(rerouteStateObserver);
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public void reroute(@NotNull RerouteController.RoutesCallback routesCallback) {
        Intrinsics.j(routesCallback, "routesCallback");
        this.originalController.reroute(routesCallback);
    }

    @Override // com.mapbox.navigation.core.reroute.InternalRerouteController
    public void reroute(@NotNull final InternalRerouteController.RoutesCallback callback) {
        Intrinsics.j(callback, "callback");
        LoggerProviderKt.logW("Reroute is handled by custom reroute controller with legacy interface. Using 0 for leg index as a fallback. Consider using default reroute controller.", LOG_CATEGORY);
        reroute(new NavigationRerouteController.RoutesCallback() { // from class: com.mapbox.navigation.core.reroute.a
            @Override // com.mapbox.navigation.core.reroute.NavigationRerouteController.RoutesCallback
            public final void onNewRoutes(List list, RouterOrigin routerOrigin) {
                InternalRerouteControllerAdapter.m2028reroute$lambda0(callback, list, routerOrigin);
            }
        });
    }
}
