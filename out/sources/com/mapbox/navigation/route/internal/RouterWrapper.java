package com.mapbox.navigation.route.internal;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.internal.NavigationRouterV2;
import com.mapbox.navigation.base.internal.RouteRefreshRequestData;
import com.mapbox.navigation.base.internal.route.InternalRouter;
import com.mapbox.navigation.base.internal.utils.RouteParsingManager;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.NavigationRouterCallback;
import com.mapbox.navigation.base.route.NavigationRouterRefreshCallback;
import com.mapbox.navigation.base.route.NavigationRouterRefreshError;
import com.mapbox.navigation.base.route.RouteRefreshCallback;
import com.mapbox.navigation.base.route.RouteRefreshError;
import com.mapbox.navigation.base.route.RouterCallback;
import com.mapbox.navigation.base.route.RouterFactory;
import com.mapbox.navigation.base.route.RouterFailure;
import com.mapbox.navigation.navigator.internal.RouterMapperKt;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import com.mapbox.navigation.utils.internal.JobControl;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigation.utils.internal.Time;
import com.mapbox.navigator.GetRouteOptions;
import com.mapbox.navigator.RouteRefreshOptions;
import com.mapbox.navigator.RouterDataRefCallback;
import com.mapbox.navigator.RouterError;
import com.mapbox.navigator.RouterInterface;
import com.mapbox.navigator.RouterOrigin;
import com.mapbox.navigator.RouterRefreshCallback;
import com.mapbox.navigator.RoutingProfile;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020#H\u0016J \u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020'H\u0016J \u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020$2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/mapbox/navigation/route/internal/RouterWrapper;", "Lcom/mapbox/navigation/base/internal/NavigationRouterV2;", "Lcom/mapbox/navigation/base/internal/route/InternalRouter;", "accessToken", "", "router", "Lcom/mapbox/navigator/RouterInterface;", "threadController", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "routeParsingManager", "Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "(Ljava/lang/String;Lcom/mapbox/navigator/RouterInterface;Lcom/mapbox/navigation/utils/internal/ThreadController;Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;)V", "mainJobControl", "Lcom/mapbox/navigation/utils/internal/JobControl;", "getMainJobControl", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobControl$delegate", "Lkotlin/Lazy;", "cancelAll", "", "cancelRouteRefreshRequest", "requestId", "", "cancelRouteRequest", "getRoute", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "callback", "Lcom/mapbox/navigation/base/route/NavigationRouterCallback;", "Lcom/mapbox/navigation/base/route/RouterCallback;", "getRouteRefresh", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "legIndex", "", "Lcom/mapbox/navigation/base/route/RouteRefreshCallback;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "routeRefreshRequestData", "Lcom/mapbox/navigation/base/internal/RouteRefreshRequestData;", "Lcom/mapbox/navigation/base/route/NavigationRouterRefreshCallback;", "shutdown", "Companion", "libnavigation-router_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouterWrapper implements NavigationRouterV2, InternalRouter {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "RouterWrapper";

    @Deprecated
    private static final long REQUEST_FAILURE = -1;

    @NotNull
    private final String accessToken;

    /* JADX INFO: renamed from: mainJobControl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mainJobControl;

    @NotNull
    private final RouteParsingManager routeParsingManager;

    @NotNull
    private final RouterInterface router;

    @NotNull
    private final ThreadController threadController;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/route/internal/RouterWrapper$Companion;", "", "()V", "LOG_CATEGORY", "", "REQUEST_FAILURE", "", "libnavigation-router_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public RouterWrapper(@NotNull String accessToken, @NotNull RouterInterface router, @NotNull ThreadController threadController, @NotNull RouteParsingManager routeParsingManager) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(router, "router");
        Intrinsics.j(threadController, "threadController");
        Intrinsics.j(routeParsingManager, "routeParsingManager");
        this.accessToken = accessToken;
        this.router = router;
        this.threadController = threadController;
        this.routeParsingManager = routeParsingManager;
        this.mainJobControl = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.route.internal.RouterWrapper$mainJobControl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return this.this$0.threadController.getMainScopeAndRootJob();
            }
        });
    }

    private final JobControl getMainJobControl() {
        return (JobControl) this.mainJobControl.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRoute$lambda-4, reason: not valid java name */
    public static final void m2063getRoute$lambda4(final URL urlWithoutToken, final RouterWrapper this$0, final RouteOptions routeOptions, final NavigationRouterCallback callback, final String routeUrl, Expected result, final RouterOrigin origin) {
        Intrinsics.j(urlWithoutToken, "$urlWithoutToken");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(routeOptions, "$routeOptions");
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(routeUrl, "$routeUrl");
        Intrinsics.j(result, "result");
        Intrinsics.j(origin, "origin");
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            LoggerProviderKt.logD("received result from router.getRoute for " + urlWithoutToken + "; origin: " + origin, LOG_CATEGORY);
        }
        result.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.route.internal.b
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return RouterWrapper.m2064getRoute$lambda4$lambda2(this.f45263a, routeOptions, origin, callback, urlWithoutToken, (RouterError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.route.internal.c
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return RouterWrapper.m2065getRoute$lambda4$lambda3(this.f45268a, urlWithoutToken, routeUrl, origin, callback, routeOptions, (DataRef) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRoute$lambda-4$lambda-2, reason: not valid java name */
    public static final Unit m2064getRoute$lambda4$lambda2(RouterWrapper this$0, RouteOptions routeOptions, RouterOrigin origin, NavigationRouterCallback callback, URL urlWithoutToken, RouterError it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(routeOptions, "$routeOptions");
        Intrinsics.j(origin, "$origin");
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(urlWithoutToken, "$urlWithoutToken");
        Intrinsics.j(it, "it");
        kotlinx.coroutines.l.d(this$0.getMainJobControl().getScope(), null, null, new RouterWrapper$getRoute$2$2$1(it, routeOptions, origin, callback, urlWithoutToken, null), 3, null);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRoute$lambda-4$lambda-3, reason: not valid java name */
    public static final Unit m2065getRoute$lambda4$lambda3(RouterWrapper this$0, URL urlWithoutToken, String routeUrl, RouterOrigin origin, NavigationRouterCallback callback, RouteOptions routeOptions, DataRef responseBody) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(urlWithoutToken, "$urlWithoutToken");
        Intrinsics.j(routeUrl, "$routeUrl");
        Intrinsics.j(origin, "$origin");
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(routeOptions, "$routeOptions");
        Intrinsics.j(responseBody, "responseBody");
        kotlinx.coroutines.l.d(this$0.getMainJobControl().getScope(), null, null, new RouterWrapper$getRoute$2$3$1(urlWithoutToken, responseBody, this$0, routeUrl, origin, callback, routeOptions, null), 3, null);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRouteRefresh$lambda-7, reason: not valid java name */
    public static final void m2066getRouteRefresh$lambda7(final NavigationRoute route, final RouterWrapper this$0, final RouteRefreshRequestData routeRefreshRequestData, final NavigationRouterRefreshCallback callback, final RouteRefreshOptions refreshOptions, Expected result, RouterOrigin noName_1, HashMap noName_2) {
        Intrinsics.j(route, "$route");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(routeRefreshRequestData, "$routeRefreshRequestData");
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(refreshOptions, "$refreshOptions");
        Intrinsics.j(result, "result");
        Intrinsics.j(noName_1, "$noName_1");
        Intrinsics.j(noName_2, "$noName_2");
        LoggerProviderKt.logI(Intrinsics.s("Received result from router.getRouteRefresh for ", route.getId()), LOG_CATEGORY);
        final long jSeconds = Time.SystemClockImpl.INSTANCE.seconds();
        result.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.route.internal.e
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return RouterWrapper.m2067getRouteRefresh$lambda7$lambda5(this.f45279a, routeRefreshRequestData, callback, route, jSeconds, (RouterError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.route.internal.f
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return RouterWrapper.m2068getRouteRefresh$lambda7$lambda6(this.f45284a, route, refreshOptions, routeRefreshRequestData, jSeconds, callback, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRouteRefresh$lambda-7$lambda-5, reason: not valid java name */
    public static final Unit m2067getRouteRefresh$lambda7$lambda5(RouterWrapper this$0, RouteRefreshRequestData routeRefreshRequestData, NavigationRouterRefreshCallback callback, NavigationRoute route, long j7, RouterError it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(routeRefreshRequestData, "$routeRefreshRequestData");
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(route, "$route");
        Intrinsics.j(it, "it");
        kotlinx.coroutines.l.d(this$0.getMainJobControl().getScope(), null, null, new RouterWrapper$getRouteRefresh$1$1$1(it, routeRefreshRequestData, callback, route, j7, null), 3, null);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRouteRefresh$lambda-7$lambda-6, reason: not valid java name */
    public static final Unit m2068getRouteRefresh$lambda7$lambda6(RouterWrapper this$0, NavigationRoute route, RouteRefreshOptions refreshOptions, RouteRefreshRequestData routeRefreshRequestData, long j7, NavigationRouterRefreshCallback callback, String it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(route, "$route");
        Intrinsics.j(refreshOptions, "$refreshOptions");
        Intrinsics.j(routeRefreshRequestData, "$routeRefreshRequestData");
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(it, "it");
        kotlinx.coroutines.l.d(this$0.getMainJobControl().getScope(), null, null, new RouterWrapper$getRouteRefresh$1$2$1(it, route, refreshOptions, routeRefreshRequestData, j7, callback, null), 3, null);
        return Unit.f48771a;
    }

    @Override // com.mapbox.navigation.base.route.Router
    public void cancelAll() {
        this.router.cancelAll();
    }

    @Override // com.mapbox.navigation.base.route.Router
    public void cancelRouteRefreshRequest(long requestId) {
        this.router.cancelRouteRefreshRequest(requestId);
    }

    @Override // com.mapbox.navigation.base.route.Router
    public void cancelRouteRequest(long requestId) {
        this.router.cancelRouteRequest(requestId);
    }

    @Override // com.mapbox.navigation.base.route.NavigationRouter
    public long getRoute(@NotNull final RouteOptions routeOptions, @NotNull final NavigationRouterCallback callback) {
        Intrinsics.j(routeOptions, "routeOptions");
        Intrinsics.j(callback, "callback");
        final String string = routeOptions.toUrl(this.accessToken).toString();
        Intrinsics.i(string, "routeOptions.toUrl(accessToken).toString()");
        GetRouteOptions getRouteOptions = new GetRouteOptions(null);
        final URL url = new URL(HttpUrlExKt.redactQueryParam(string, HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM));
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            LoggerProviderKt.logD(Intrinsics.s("requesting route for ", url), LOG_CATEGORY);
        }
        return this.router.getRoute(string, getRouteOptions, new RouterDataRefCallback() { // from class: com.mapbox.navigation.route.internal.a
            @Override // com.mapbox.navigator.RouterDataRefCallback
            public final void run(Expected expected, RouterOrigin routerOrigin) {
                RouterWrapper.m2063getRoute$lambda4(url, this, routeOptions, callback, string, expected, routerOrigin);
            }
        });
    }

    @Override // com.mapbox.navigation.base.internal.NavigationRouterV2, com.mapbox.navigation.base.route.NavigationRouter
    public long getRouteRefresh(@NotNull NavigationRoute route, int legIndex, @NotNull NavigationRouterRefreshCallback callback) {
        Intrinsics.j(route, "route");
        Intrinsics.j(callback, "callback");
        return getRouteRefresh(route, new RouteRefreshRequestData(legIndex, 0, null, t.i()), callback);
    }

    @Override // com.mapbox.navigation.base.route.Router
    public void shutdown() {
        this.router.cancelAll();
    }

    @Override // com.mapbox.navigation.base.internal.NavigationRouterV2
    public long getRouteRefresh(@NotNull final NavigationRoute route, @NotNull final RouteRefreshRequestData routeRefreshRequestData, @NotNull final NavigationRouterRefreshCallback callback) {
        Intrinsics.j(route, "route");
        Intrinsics.j(routeRefreshRequestData, "routeRefreshRequestData");
        Intrinsics.j(callback, "callback");
        RouteOptions routeOptions = route.getRouteOptions();
        String strUuid = route.getDirectionsResponse().uuid();
        int routeIndex = route.getRouteIndex();
        if (strUuid != null && !StringsKt__StringsKt.c0(strUuid)) {
            int legIndex = routeRefreshRequestData.getLegIndex();
            String strProfile = routeOptions.profile();
            Intrinsics.i(strProfile, "routeOptions.profile()");
            final RouteRefreshOptions routeRefreshOptions = new RouteRefreshOptions(strUuid, routeIndex, legIndex, new RoutingProfile(RouterMapperKt.mapToRoutingMode(strProfile), routeOptions.user()), routeOptions.baseUrl(), this.accessToken, Integer.valueOf(routeRefreshRequestData.getRouteGeometryIndex()), new HashMap(routeRefreshRequestData.getExperimentalProperties()));
            return this.router.getRouteRefresh(routeRefreshOptions, new RouterRefreshCallback() { // from class: com.mapbox.navigation.route.internal.d
                @Override // com.mapbox.navigator.RouterRefreshCallback
                public final void run(Expected expected, RouterOrigin routerOrigin, HashMap map) {
                    RouterWrapper.m2066getRouteRefresh$lambda7(route, this, routeRefreshRequestData, callback, routeRefreshOptions, expected, routerOrigin, map);
                }
            });
        }
        String strF = kotlin.text.f.f("\n                   Route refresh failed because of a empty or null param:\n                   requestUuid = " + ((Object) strUuid) + "\n                ");
        LoggerProviderKt.logW(strF, LOG_CATEGORY);
        callback.onFailure(RouterFactory.buildNavigationRouterRefreshError$default(RouterFactory.INSTANCE, "Route refresh failed", new Exception(strF), null, null, 12, null));
        return -1L;
    }

    @Override // com.mapbox.navigation.base.route.Router
    public long getRoute(@NotNull RouteOptions routeOptions, @NotNull final RouterCallback callback) {
        Intrinsics.j(routeOptions, "routeOptions");
        Intrinsics.j(callback, "callback");
        return getRoute(routeOptions, new NavigationRouterCallback() { // from class: com.mapbox.navigation.route.internal.RouterWrapper.getRoute.3
            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onCanceled(@NotNull RouteOptions routeOptions2, @NotNull com.mapbox.navigation.base.route.RouterOrigin routerOrigin) {
                Intrinsics.j(routeOptions2, "routeOptions");
                Intrinsics.j(routerOrigin, "routerOrigin");
                callback.onCanceled(routeOptions2, routerOrigin);
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onFailure(@NotNull List<RouterFailure> reasons, @NotNull RouteOptions routeOptions2) {
                Intrinsics.j(reasons, "reasons");
                Intrinsics.j(routeOptions2, "routeOptions");
                callback.onFailure(reasons, routeOptions2);
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onRoutesReady(@NotNull List<NavigationRoute> routes, @NotNull com.mapbox.navigation.base.route.RouterOrigin routerOrigin) {
                Intrinsics.j(routes, "routes");
                Intrinsics.j(routerOrigin, "routerOrigin");
                callback.onRoutesReady(NavigationRouteEx.toDirectionsRoutes(routes), routerOrigin);
            }
        });
    }

    @Override // com.mapbox.navigation.base.route.Router
    public long getRouteRefresh(@NotNull DirectionsRoute route, int legIndex, @NotNull final RouteRefreshCallback callback) {
        Intrinsics.j(route, "route");
        Intrinsics.j(callback, "callback");
        return getRouteRefresh(NavigationRouteEx.toNavigationRoute(route), legIndex, new NavigationRouterRefreshCallback() { // from class: com.mapbox.navigation.route.internal.RouterWrapper.getRouteRefresh.2
            @Override // com.mapbox.navigation.base.route.NavigationRouterRefreshCallback
            public void onFailure(@NotNull NavigationRouterRefreshError error) {
                Intrinsics.j(error, "error");
                callback.onError(new RouteRefreshError(error.getMessage(), error.getThrowable()));
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterRefreshCallback
            public void onRefreshReady(@NotNull NavigationRoute route2) {
                Intrinsics.j(route2, "route");
                callback.onRefresh(route2.getDirectionsRoute());
            }
        });
    }
}
