package com.mapbox.navigation.core.routerefresh;

import com.mapbox.navigation.base.route.RouteRefreshOptions;
import com.mapbox.navigation.core.RoutesProgressDataProvider;
import com.mapbox.navigation.core.RoutesRefreshDataProvider;
import com.mapbox.navigation.core.directions.session.DirectionsSession;
import com.mapbox.navigation.core.ev.EVDynamicDataHolder;
import com.mapbox.navigation.core.ev.EVRefreshDataProvider;
import com.mapbox.navigation.core.internal.utils.CoroutineUtils;
import com.mapbox.navigation.utils.internal.Time;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.x2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshControllerProvider;", "", "Lkotlinx/coroutines/j0;", "dispatcher", "immediateDispatcher", "Lcom/mapbox/navigation/base/route/RouteRefreshOptions;", "routeRefreshOptions", "Lcom/mapbox/navigation/core/directions/session/DirectionsSession;", "directionsSession", "Lcom/mapbox/navigation/core/RoutesProgressDataProvider;", "routesProgressDataProvider", "Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "evDynamicDataHolder", "Lcom/mapbox/navigation/utils/internal/Time;", "timeProvider", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshController;", "createRouteRefreshController", "(Lkotlinx/coroutines/j0;Lkotlinx/coroutines/j0;Lcom/mapbox/navigation/base/route/RouteRefreshOptions;Lcom/mapbox/navigation/core/directions/session/DirectionsSession;Lcom/mapbox/navigation/core/RoutesProgressDataProvider;Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;Lcom/mapbox/navigation/utils/internal/Time;)Lcom/mapbox/navigation/core/routerefresh/RouteRefreshController;", "<init>", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class RouteRefreshControllerProvider {

    @NotNull
    public static final RouteRefreshControllerProvider INSTANCE = new RouteRefreshControllerProvider();

    private RouteRefreshControllerProvider() {
    }

    @NotNull
    public final RouteRefreshController createRouteRefreshController(@NotNull j0 dispatcher, @NotNull j0 immediateDispatcher, @NotNull RouteRefreshOptions routeRefreshOptions, @NotNull DirectionsSession directionsSession, @NotNull RoutesProgressDataProvider routesProgressDataProvider, @NotNull EVDynamicDataHolder evDynamicDataHolder, @NotNull Time timeProvider) {
        Intrinsics.j(dispatcher, "dispatcher");
        Intrinsics.j(immediateDispatcher, "immediateDispatcher");
        Intrinsics.j(routeRefreshOptions, "routeRefreshOptions");
        Intrinsics.j(directionsSession, "directionsSession");
        Intrinsics.j(routesProgressDataProvider, "routesProgressDataProvider");
        Intrinsics.j(evDynamicDataHolder, "evDynamicDataHolder");
        Intrinsics.j(timeProvider, "timeProvider");
        RouteRefresher routeRefresher = new RouteRefresher(new RoutesRefreshDataProvider(routesProgressDataProvider), new EVRefreshDataProvider(evDynamicDataHolder), new DirectionsRouteDiffProvider(), directionsSession);
        b0 b0VarB = x2.b(null, 1, null);
        long intervalMillis = routeRefreshOptions.getIntervalMillis();
        CoroutineUtils coroutineUtils = CoroutineUtils.INSTANCE;
        RouteRefresherExecutor routeRefresherExecutor = new RouteRefresherExecutor(routeRefresher, intervalMillis, coroutineUtils.createScope(b0VarB, dispatcher));
        RouteRefreshStateHolder routeRefreshStateHolder = new RouteRefreshStateHolder();
        RefreshObserversManager refreshObserversManager = new RefreshObserversManager();
        RouteRefresherResultProcessor routeRefresherResultProcessor = new RouteRefresherResultProcessor(routeRefreshStateHolder, refreshObserversManager, new ExpiringDataRemover(new Function0<Date>() { // from class: com.mapbox.navigation.core.routerefresh.RouteRefreshControllerProvider$createRouteRefreshController$routeRefresherResultProcessor$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Date invoke() {
                return new Date();
            }
        }), timeProvider, routeRefreshOptions.getIntervalMillis() * ((long) 3));
        RoutesRefreshAttemptProcessor routesRefreshAttemptProcessor = new RoutesRefreshAttemptProcessor(refreshObserversManager);
        return new RouteRefreshController(b0VarB, new PlannedRouteRefreshController(routeRefresherExecutor, routeRefreshOptions, routeRefreshStateHolder, coroutineUtils.createScope(b0VarB, immediateDispatcher), routeRefresherResultProcessor, routesRefreshAttemptProcessor, timeProvider), new ImmediateRouteRefreshController(routeRefresherExecutor, routeRefreshStateHolder, coroutineUtils.createScope(b0VarB, dispatcher), routeRefresherResultProcessor, routesRefreshAttemptProcessor), routeRefreshStateHolder, refreshObserversManager, routeRefresherResultProcessor);
    }
}
