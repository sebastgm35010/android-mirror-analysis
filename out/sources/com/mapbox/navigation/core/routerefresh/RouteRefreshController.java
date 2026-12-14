package com.mapbox.navigation.core.routerefresh;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.RoutesInvalidatedObserver;
import com.mapbox.navigation.core.directions.session.RoutesExtra;
import com.mapbox.navigation.core.directions.session.RoutesObserver;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b1\u00102J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0019\u0010\tJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshController;", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStatesObserver;", "routeRefreshStatesObserver", "", "registerRouteRefreshStateObserver", "(Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStatesObserver;)V", "unregisterRouteRefreshStateObserver", "requestImmediateRouteRefresh", "()V", "pauseRouteRefreshes", "resumeRouteRefreshes", "Lcom/mapbox/navigation/core/RoutesInvalidatedObserver;", "observer", "registerRoutesInvalidatedObserver$libnavigation_core_release", "(Lcom/mapbox/navigation/core/RoutesInvalidatedObserver;)V", "registerRoutesInvalidatedObserver", "unregisterRoutesInvalidatedObserver$libnavigation_core_release", "unregisterRoutesInvalidatedObserver", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshObserver;", "registerRouteRefreshObserver$libnavigation_core_release", "(Lcom/mapbox/navigation/core/routerefresh/RouteRefreshObserver;)V", "registerRouteRefreshObserver", "unregisterRouteRefreshObserver$libnavigation_core_release", "unregisterRouteRefreshObserver", "destroy$libnavigation_core_release", "destroy", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "result", "onRoutesChanged", "(Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;)V", "Lkotlinx/coroutines/z1;", "routeRefreshParentJob", "Lkotlinx/coroutines/z1;", "Lcom/mapbox/navigation/core/routerefresh/PlannedRouteRefreshController;", "plannedRouteRefreshController", "Lcom/mapbox/navigation/core/routerefresh/PlannedRouteRefreshController;", "Lcom/mapbox/navigation/core/routerefresh/ImmediateRouteRefreshController;", "immediateRouteRefreshController", "Lcom/mapbox/navigation/core/routerefresh/ImmediateRouteRefreshController;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;", "stateHolder", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;", "Lcom/mapbox/navigation/core/routerefresh/RefreshObserversManager;", "refreshObserversManager", "Lcom/mapbox/navigation/core/routerefresh/RefreshObserversManager;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResultProcessor;", "routeRefresherResultProcessor", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResultProcessor;", "<init>", "(Lkotlinx/coroutines/z1;Lcom/mapbox/navigation/core/routerefresh/PlannedRouteRefreshController;Lcom/mapbox/navigation/core/routerefresh/ImmediateRouteRefreshController;Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;Lcom/mapbox/navigation/core/routerefresh/RefreshObserversManager;Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResultProcessor;)V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
@ExperimentalPreviewMapboxNavigationAPI
public final class RouteRefreshController implements RoutesObserver {

    @NotNull
    private final ImmediateRouteRefreshController immediateRouteRefreshController;

    @NotNull
    private final PlannedRouteRefreshController plannedRouteRefreshController;

    @NotNull
    private final RefreshObserversManager refreshObserversManager;

    @NotNull
    private final z1 routeRefreshParentJob;

    @NotNull
    private final RouteRefresherResultProcessor routeRefresherResultProcessor;

    @NotNull
    private final RouteRefreshStateHolder stateHolder;

    public RouteRefreshController(@NotNull z1 routeRefreshParentJob, @NotNull PlannedRouteRefreshController plannedRouteRefreshController, @NotNull ImmediateRouteRefreshController immediateRouteRefreshController, @NotNull RouteRefreshStateHolder stateHolder, @NotNull RefreshObserversManager refreshObserversManager, @NotNull RouteRefresherResultProcessor routeRefresherResultProcessor) {
        Intrinsics.j(routeRefreshParentJob, "routeRefreshParentJob");
        Intrinsics.j(plannedRouteRefreshController, "plannedRouteRefreshController");
        Intrinsics.j(immediateRouteRefreshController, "immediateRouteRefreshController");
        Intrinsics.j(stateHolder, "stateHolder");
        Intrinsics.j(refreshObserversManager, "refreshObserversManager");
        Intrinsics.j(routeRefresherResultProcessor, "routeRefresherResultProcessor");
        this.routeRefreshParentJob = routeRefreshParentJob;
        this.plannedRouteRefreshController = plannedRouteRefreshController;
        this.immediateRouteRefreshController = immediateRouteRefreshController;
        this.stateHolder = stateHolder;
        this.refreshObserversManager = refreshObserversManager;
        this.routeRefresherResultProcessor = routeRefresherResultProcessor;
    }

    public final void destroy$libnavigation_core_release() {
        this.refreshObserversManager.unregisterAllObservers();
        this.stateHolder.unregisterAllRouteRefreshStateObservers();
        z1.a.a(this.routeRefreshParentJob, null, 1, null);
    }

    @Override // com.mapbox.navigation.core.directions.session.RoutesObserver
    public void onRoutesChanged(@NotNull RoutesUpdatedResult result) {
        Intrinsics.j(result, "result");
        if (Intrinsics.e(result.getReason(), RoutesExtra.ROUTES_UPDATE_REASON_REFRESH)) {
            return;
        }
        this.routeRefresherResultProcessor.reset();
        this.immediateRouteRefreshController.cancel();
        this.plannedRouteRefreshController.startRoutesRefreshing(result.getNavigationRoutes());
    }

    public final void pauseRouteRefreshes() {
        this.plannedRouteRefreshController.pause();
    }

    public final void registerRouteRefreshObserver$libnavigation_core_release(@NotNull RouteRefreshObserver observer) {
        Intrinsics.j(observer, "observer");
        this.refreshObserversManager.registerRefreshObserver(observer);
    }

    public final void registerRouteRefreshStateObserver(@NotNull RouteRefreshStatesObserver routeRefreshStatesObserver) {
        Intrinsics.j(routeRefreshStatesObserver, "routeRefreshStatesObserver");
        this.stateHolder.registerRouteRefreshStateObserver(routeRefreshStatesObserver);
    }

    public final void registerRoutesInvalidatedObserver$libnavigation_core_release(@NotNull RoutesInvalidatedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.refreshObserversManager.registerInvalidatedObserver(observer);
    }

    public final void requestImmediateRouteRefresh() {
        List<NavigationRoute> routesToRefresh = this.plannedRouteRefreshController.getRoutesToRefresh();
        List<NavigationRoute> list = routesToRefresh;
        if (list != null && !list.isEmpty()) {
            this.plannedRouteRefreshController.pause();
            this.immediateRouteRefreshController.requestRoutesRefresh(routesToRefresh, new Function1<RoutesRefresherExecutorResult, Unit>() { // from class: com.mapbox.navigation.core.routerefresh.RouteRefreshController.requestImmediateRouteRefresh.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((RoutesRefresherExecutorResult) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull RoutesRefresherExecutorResult it) {
                    Intrinsics.j(it, "it");
                    if (it instanceof RoutesRefresherExecutorResult.Finished) {
                        RouteRefreshController.this.plannedRouteRefreshController.resume();
                    }
                }
            });
        } else {
            LoggerProviderKt.logI("No routes to refresh", RouteRefreshLog.LOG_CATEGORY);
            this.stateHolder.onStarted();
            this.stateHolder.onFailure("No routes to refresh");
        }
    }

    public final void resumeRouteRefreshes() {
        this.plannedRouteRefreshController.resume();
    }

    public final void unregisterRouteRefreshObserver$libnavigation_core_release(@NotNull RouteRefreshObserver observer) {
        Intrinsics.j(observer, "observer");
        this.refreshObserversManager.unregisterRefreshObserver(observer);
    }

    public final void unregisterRouteRefreshStateObserver(@NotNull RouteRefreshStatesObserver routeRefreshStatesObserver) {
        Intrinsics.j(routeRefreshStatesObserver, "routeRefreshStatesObserver");
        this.stateHolder.unregisterRouteRefreshStateObserver(routeRefreshStatesObserver);
    }

    public final void unregisterRoutesInvalidatedObserver$libnavigation_core_release(@NotNull RoutesInvalidatedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.refreshObserversManager.unregisterInvalidatedObserver(observer);
    }
}
