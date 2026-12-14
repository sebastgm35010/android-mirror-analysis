package com.mapbox.navigation.navigator.internal.router;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouter;
import com.mapbox.navigation.base.route.NavigationRouterCallback;
import com.mapbox.navigation.base.route.NavigationRouterRefreshCallback;
import com.mapbox.navigation.base.route.NavigationRouterRefreshError;
import com.mapbox.navigation.base.route.RouterFailure;
import com.mapbox.navigation.navigator.internal.RouterMapperKt;
import com.mapbox.navigator.GetRouteOptions;
import com.mapbox.navigator.RouteRefreshOptions;
import com.mapbox.navigator.RouterCallback;
import com.mapbox.navigator.RouterDataRefCallback;
import com.mapbox.navigator.RouterError;
import com.mapbox.navigator.RouterErrorType;
import com.mapbox.navigator.RouterInterface;
import com.mapbox.navigator.RouterOrigin;
import com.mapbox.navigator.RouterRefreshCallback;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J$\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016H\u0016J \u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J$\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00072\n\u0010\u0014\u001a\u00060\u001cj\u0002`\u001dH\u0002J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u001cH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/navigator/internal/router/RouterInterfaceAdapter;", "Lcom/mapbox/navigator/RouterInterface;", "router", "Lcom/mapbox/navigation/base/route/NavigationRouter;", "getCurrentRoutesFun", "Lkotlin/Function0;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Lcom/mapbox/navigation/base/route/NavigationRouter;Lkotlin/jvm/functions/Function0;)V", "cancelAll", "", "cancelRouteRefreshRequest", "token", "", "cancelRouteRequest", "getRoute", "directionsUri", "", "options", "Lcom/mapbox/navigator/GetRouteOptions;", "callback", "Lcom/mapbox/navigator/RouterCallback;", "Lcom/mapbox/navigation/navigator/internal/router/NativeRouterCallback;", "callbackDataRef", "Lcom/mapbox/navigator/RouterDataRefCallback;", "getRouteRefresh", "Lcom/mapbox/navigator/RouteRefreshOptions;", PlaceTypes.ROUTE, "Lcom/mapbox/navigator/RouterRefreshCallback;", "Lcom/mapbox/navigation/navigator/internal/router/NativeRouterRefreshCallback;", "Companion", "libnavigator_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouterInterfaceAdapter implements RouterInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int ROUTE_REFRESH_FAILED_DEFAULT_CODE = -1;

    @NotNull
    private static final String ROUTE_REFRESH_FAILED_DEFAULT_MESSAGE = "Route refresh failed";
    private static final int ROUTE_REQUEST_FAILED_DEFAULT_CODE = -1;

    @NotNull
    private static final String ROUTE_REQUEST_FAILED_DEFAULT_MESSAGE = "Route request failed";

    @NotNull
    private static final String ROUTE_REQUEST_FAILED_EMPTY_ROUTES_LIST = "Route request failed. Empty routes list";

    @NotNull
    private final Function0<List<NavigationRoute>> getCurrentRoutesFun;

    @NotNull
    private final NavigationRouter router;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0081\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00060\fj\u0002`\r*\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u001a\u0010\u0010\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/navigator/internal/router/RouterInterfaceAdapter$Companion;", "", "()V", "ROUTE_REFRESH_FAILED_DEFAULT_CODE", "", "getROUTE_REFRESH_FAILED_DEFAULT_CODE$libnavigator_release$annotations", "ROUTE_REFRESH_FAILED_DEFAULT_MESSAGE", "", "ROUTE_REQUEST_FAILED_DEFAULT_CODE", "ROUTE_REQUEST_FAILED_DEFAULT_MESSAGE", "ROUTE_REQUEST_FAILED_EMPTY_ROUTES_LIST", "fetchAndMapRouterOrigin", "Lcom/mapbox/navigator/RouterOrigin;", "Lcom/mapbox/navigation/navigator/internal/router/NativeRouterOrigin;", "", "Lcom/mapbox/navigation/base/route/RouterFailure;", "mapToNativeRouteError", "Lcom/mapbox/navigator/RouterError;", "requestId", "", "libnavigator_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @VisibleForTesting
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RouterOrigin fetchAndMapRouterOrigin(List<RouterFailure> list) {
            com.mapbox.navigation.base.route.RouterOrigin routerOrigin;
            RouterFailure routerFailure = (RouterFailure) CollectionsKt___CollectionsKt.t0(list);
            RouterOrigin routerOriginMapToNativeRouteOrigin = null;
            if (routerFailure != null && (routerOrigin = routerFailure.getRouterOrigin()) != null) {
                routerOriginMapToNativeRouteOrigin = RouterExKt.mapToNativeRouteOrigin(routerOrigin);
            }
            return routerOriginMapToNativeRouteOrigin == null ? RouterOrigin.CUSTOM : routerOriginMapToNativeRouteOrigin;
        }

        @VisibleForTesting
        public static /* synthetic */ void getROUTE_REFRESH_FAILED_DEFAULT_CODE$libnavigator_release$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RouterError mapToNativeRouteError(List<RouterFailure> list, long j7) {
            String message;
            Integer code;
            RouterFailure routerFailure = (RouterFailure) CollectionsKt___CollectionsKt.t0(list);
            if (routerFailure == null || (message = routerFailure.getMessage()) == null) {
                message = RouterInterfaceAdapter.ROUTE_REQUEST_FAILED_DEFAULT_MESSAGE;
            }
            return new RouterError(message, (routerFailure == null || (code = routerFailure.getCode()) == null) ? -1 : code.intValue(), RouterErrorType.UNKNOWN, j7, null);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RouterInterfaceAdapter(@NotNull NavigationRouter router, @NotNull Function0<? extends List<NavigationRoute>> getCurrentRoutesFun) {
        Intrinsics.j(router, "router");
        Intrinsics.j(getCurrentRoutesFun, "getCurrentRoutesFun");
        this.router = router;
        this.getCurrentRoutesFun = getCurrentRoutesFun;
    }

    @Override // com.mapbox.navigator.RouterInterface
    public void cancelAll() {
        this.router.cancelAll();
    }

    @Override // com.mapbox.navigator.RouterInterface
    public void cancelRouteRefreshRequest(long token) {
        this.router.cancelRouteRefreshRequest(token);
    }

    @Override // com.mapbox.navigator.RouterInterface
    public void cancelRouteRequest(long token) {
        this.router.cancelRouteRequest(token);
    }

    @Override // com.mapbox.navigator.RouterInterface
    public long getRoute(@NotNull String directionsUri, @NotNull GetRouteOptions options, @NotNull final RouterCallback callback) {
        Intrinsics.j(directionsUri, "directionsUri");
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.f49118b = -1L;
        NavigationRouter navigationRouter = this.router;
        RouteOptions routeOptionsFromUrl = RouteOptions.fromUrl(new URL(directionsUri));
        Intrinsics.i(routeOptionsFromUrl, "fromUrl(URL(directionsUri))");
        long route = navigationRouter.getRoute(routeOptionsFromUrl, new NavigationRouterCallback() { // from class: com.mapbox.navigation.navigator.internal.router.RouterInterfaceAdapter.getRoute.1
            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onCanceled(@NotNull RouteOptions routeOptions, @NotNull com.mapbox.navigation.base.route.RouterOrigin routerOrigin) {
                Intrinsics.j(routeOptions, "routeOptions");
                Intrinsics.j(routerOrigin, "routerOrigin");
                callback.run(ExpectedFactory.createError(new RouterError("Route request is canceled", -1, RouterErrorType.REQUEST_CANCELLED, longRef.f49118b, null)), RouterExKt.mapToNativeRouteOrigin(routerOrigin));
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onFailure(@NotNull List<RouterFailure> reasons, @NotNull RouteOptions routeOptions) {
                Intrinsics.j(reasons, "reasons");
                Intrinsics.j(routeOptions, "routeOptions");
                RouterCallback routerCallback = callback;
                Companion companion = RouterInterfaceAdapter.INSTANCE;
                routerCallback.run(ExpectedFactory.createError(companion.mapToNativeRouteError(reasons, longRef.f49118b)), companion.fetchAndMapRouterOrigin(reasons));
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onRoutesReady(@NotNull List<NavigationRoute> routes, @NotNull com.mapbox.navigation.base.route.RouterOrigin routerOrigin) {
                Expected<RouterError, String> expectedCreateError;
                Intrinsics.j(routes, "routes");
                Intrinsics.j(routerOrigin, "routerOrigin");
                if (!routes.isEmpty()) {
                    expectedCreateError = ExpectedFactory.createValue(RouterMapperKt.mapToDirectionsResponse(routes).toJson());
                    Intrinsics.i(expectedCreateError, "{\n                      …                        }");
                } else {
                    expectedCreateError = ExpectedFactory.createError(new RouterError(RouterInterfaceAdapter.ROUTE_REQUEST_FAILED_EMPTY_ROUTES_LIST, -1, RouterErrorType.UNKNOWN, longRef.f49118b, null));
                    Intrinsics.i(expectedCreateError, "{\n                      …                        }");
                }
                callback.run(expectedCreateError, RouterExKt.mapToNativeRouteOrigin(routerOrigin));
            }
        });
        longRef.f49118b = route;
        return route;
    }

    @Override // com.mapbox.navigator.RouterInterface
    public long getRouteRefresh(@NotNull RouteRefreshOptions options, @NotNull RouterRefreshCallback callback) {
        Object next;
        Intrinsics.j(options, "options");
        Intrinsics.j(callback, "callback");
        Iterator it = ((Iterable) this.getCurrentRoutesFun.invoke()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            NavigationRoute navigationRoute = (NavigationRoute) next;
            if (Intrinsics.e(navigationRoute.getDirectionsResponse().uuid(), options.getRequestId()) && navigationRoute.getRouteIndex() == options.getRouteIndex()) {
                break;
            }
        }
        NavigationRoute navigationRoute2 = (NavigationRoute) next;
        if (navigationRoute2 != null) {
            return getRouteRefresh(options, navigationRoute2, callback);
        }
        callback.run(ExpectedFactory.createError(new RouterError("There is no route that matches " + options + ", nothing to refresh.", -1, RouterErrorType.UNKNOWN, -1L, null)), RouterOrigin.CUSTOM, new HashMap<>());
        return -1L;
    }

    @Override // com.mapbox.navigator.RouterInterface
    public long getRoute(@NotNull String directionsUri, @NotNull GetRouteOptions options, @NotNull RouterDataRefCallback callbackDataRef) {
        Intrinsics.j(directionsUri, "directionsUri");
        Intrinsics.j(options, "options");
        Intrinsics.j(callbackDataRef, "callbackDataRef");
        callbackDataRef.run(ExpectedFactory.createError(new RouterError("Not supported yet", 0, RouterErrorType.UNKNOWN, 0L, null)), RouterOrigin.ONBOARD);
        return 0L;
    }

    private final long getRouteRefresh(RouteRefreshOptions options, NavigationRoute route, final RouterRefreshCallback callback) {
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.f49118b = -1L;
        long routeRefresh = this.router.getRouteRefresh(route, options.getLegIndex(), new NavigationRouterRefreshCallback() { // from class: com.mapbox.navigation.navigator.internal.router.RouterInterfaceAdapter.getRouteRefresh.1
            /* JADX WARN: Code duplicated, block: B:10:0x001f A[PHI: r1
  0x001f: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v6 java.lang.String) binds: [B:3:0x000d, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.mapbox.navigation.base.route.NavigationRouterRefreshCallback
            public void onFailure(@NotNull NavigationRouterRefreshError error) {
                String str;
                Intrinsics.j(error, "error");
                RouterRefreshCallback routerRefreshCallback = callback;
                String message = error.getMessage();
                if (message == null) {
                    Throwable throwable = error.getThrowable();
                    str = RouterInterfaceAdapter.ROUTE_REFRESH_FAILED_DEFAULT_MESSAGE;
                    if (throwable != null && (message = throwable.getMessage()) != null) {
                        str = message;
                    }
                } else {
                    str = message;
                }
                routerRefreshCallback.run(ExpectedFactory.createError(new RouterError(str, -1, RouterErrorType.UNKNOWN, longRef.f49118b, error.getRefreshTtl())), RouterOrigin.CUSTOM, new HashMap<>());
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterRefreshCallback
            public void onRefreshReady(@NotNull NavigationRoute route2) {
                Intrinsics.j(route2, "route");
                callback.run(ExpectedFactory.createValue(route2.getDirectionsResponse().toJson()), RouterOrigin.CUSTOM, new HashMap<>());
            }
        });
        longRef.f49118b = routeRefresh;
        return routeRefresh;
    }
}
