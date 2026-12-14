package com.mapbox.navigation.route.internal;

import com.google.gson.JsonElement;
import com.mapbox.api.directions.v5.models.DirectionsWaypoint;
import com.mapbox.api.directionsrefresh.v1.models.DirectionsRouteRefresh;
import com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.internal.RouteRefreshRequestData;
import com.mapbox.navigation.base.internal.route.NavigationRouteEx;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouterRefreshCallback;
import com.mapbox.navigation.base.route.RouterFactory;
import com.mapbox.navigation.route.internal.util.DirectionsRouteRefreshUtilsKt;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigator.RouteRefreshOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.route.internal.RouterWrapper$getRouteRefresh$1$2$1", f = "RouterWrapper.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
final class RouterWrapper$getRouteRefresh$1$2$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationRouterRefreshCallback $callback;
    final /* synthetic */ String $it;
    final /* synthetic */ RouteRefreshOptions $refreshOptions;
    final /* synthetic */ long $responseTimeElapsedSeconds;
    final /* synthetic */ NavigationRoute $route;
    final /* synthetic */ RouteRefreshRequestData $routeRefreshRequestData;
    int label;

    /* JADX INFO: renamed from: com.mapbox.navigation.route.internal.RouterWrapper$getRouteRefresh$1$2$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u001e\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u00040\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/bindgen/Expected;", "", "kotlin.jvm.PlatformType", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/bindgen/Expected;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.route.internal.RouterWrapper$getRouteRefresh$1$2$1$1", f = "RouterWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Expected<Throwable, NavigationRoute>>, Object> {
        final /* synthetic */ String $it;
        final /* synthetic */ RouteRefreshOptions $refreshOptions;
        final /* synthetic */ long $responseTimeElapsedSeconds;
        final /* synthetic */ NavigationRoute $route;
        final /* synthetic */ RouteRefreshRequestData $routeRefreshRequestData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, NavigationRoute navigationRoute, RouteRefreshOptions routeRefreshOptions, RouteRefreshRequestData routeRefreshRequestData, long j7, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$it = str;
            this.$route = navigationRoute;
            this.$refreshOptions = routeRefreshOptions;
            this.$routeRefreshRequestData = routeRefreshRequestData;
            this.$responseTimeElapsedSeconds = j7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
        public static final void m2073invokeSuspend$lambda0(NavigationRoute navigationRoute, DirectionsRouteRefresh directionsRouteRefresh) {
            LoggerProviderKt.logD("Parsed route refresh response for route(" + navigationRoute.getId() + ')', "RouterWrapper");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-1, reason: not valid java name */
        public static final void m2074invokeSuspend$lambda1(NavigationRoute navigationRoute, Throwable th) {
            LoggerProviderKt.logD("Failed to parse route refresh response for route(" + navigationRoute.getId() + ')', "RouterWrapper");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-5, reason: not valid java name */
        public static final NavigationRoute m2075invokeSuspend$lambda5(NavigationRoute navigationRoute, RouteRefreshOptions routeRefreshOptions, RouteRefreshRequestData routeRefreshRequestData, long j7, DirectionsRouteRefresh directionsRouteRefresh) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            JsonElement jsonElement;
            WaypointsParser waypointsParser = WaypointsParser.INSTANCE;
            Map<String, JsonElement> unrecognizedJsonProperties = directionsRouteRefresh.getUnrecognizedJsonProperties();
            Integer numValueOf = null;
            List<DirectionsWaypoint> list = waypointsParser.parse(unrecognizedJsonProperties == null ? null : unrecognizedJsonProperties.get(Constants.RouteResponse.KEY_WAYPOINTS));
            int legIndex = routeRefreshOptions.getLegIndex();
            Integer legGeometryIndex = routeRefreshRequestData.getLegGeometryIndex();
            List<RouteLegRefresh> listLegs = directionsRouteRefresh.legs();
            if (listLegs == null) {
                arrayList = null;
            } else {
                List<RouteLegRefresh> list2 = listLegs;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.g.v(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((RouteLegRefresh) it.next()).annotation());
                }
                arrayList = arrayList4;
            }
            List<RouteLegRefresh> listLegs2 = directionsRouteRefresh.legs();
            if (listLegs2 == null) {
                arrayList2 = null;
            } else {
                List<RouteLegRefresh> list3 = listLegs2;
                ArrayList arrayList5 = new ArrayList(kotlin.collections.g.v(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(((RouteLegRefresh) it2.next()).incidents());
                }
                arrayList2 = arrayList5;
            }
            List<RouteLegRefresh> listLegs3 = directionsRouteRefresh.legs();
            if (listLegs3 == null) {
                arrayList3 = null;
            } else {
                List<RouteLegRefresh> list4 = listLegs3;
                ArrayList arrayList6 = new ArrayList(kotlin.collections.g.v(list4, 10));
                Iterator<T> it3 = list4.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(((RouteLegRefresh) it3.next()).closures());
                }
                arrayList3 = arrayList6;
            }
            Map<String, JsonElement> unrecognizedJsonProperties2 = directionsRouteRefresh.getUnrecognizedJsonProperties();
            if (unrecognizedJsonProperties2 != null && (jsonElement = unrecognizedJsonProperties2.get(Constants.RouteResponse.KEY_REFRESH_TTL)) != null) {
                numValueOf = Integer.valueOf(jsonElement.getAsInt());
            }
            return NavigationRouteEx.refreshRoute(navigationRoute, legIndex, legGeometryIndex, arrayList, arrayList2, arrayList3, list, j7, numValueOf);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$it, this.$route, this.$refreshOptions, this.$routeRefreshRequestData, this.$responseTimeElapsedSeconds, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            String it = this.$it;
            Intrinsics.i(it, "it");
            Expected<Throwable, DirectionsRouteRefresh> directionsRouteRefresh = DirectionsRouteRefreshUtilsKt.parseDirectionsRouteRefresh(it);
            final NavigationRoute navigationRoute = this.$route;
            Expected<Throwable, DirectionsRouteRefresh> expectedOnValue = directionsRouteRefresh.onValue(new Expected.Action() { // from class: com.mapbox.navigation.route.internal.k
                @Override // com.mapbox.bindgen.Expected.Action
                public final void run(Object obj2) {
                    RouterWrapper$getRouteRefresh$1$2$1.AnonymousClass1.m2073invokeSuspend$lambda0(navigationRoute, (DirectionsRouteRefresh) obj2);
                }
            });
            final NavigationRoute navigationRoute2 = this.$route;
            Expected<Throwable, DirectionsRouteRefresh> expectedOnError = expectedOnValue.onError(new Expected.Action() { // from class: com.mapbox.navigation.route.internal.l
                @Override // com.mapbox.bindgen.Expected.Action
                public final void run(Object obj2) {
                    RouterWrapper$getRouteRefresh$1$2$1.AnonymousClass1.m2074invokeSuspend$lambda1(navigationRoute2, (Throwable) obj2);
                }
            });
            final NavigationRoute navigationRoute3 = this.$route;
            final RouteRefreshOptions routeRefreshOptions = this.$refreshOptions;
            final RouteRefreshRequestData routeRefreshRequestData = this.$routeRefreshRequestData;
            final long j7 = this.$responseTimeElapsedSeconds;
            return expectedOnError.mapValue(new Expected.Transformer() { // from class: com.mapbox.navigation.route.internal.m
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj2) {
                    return RouterWrapper$getRouteRefresh$1$2$1.AnonymousClass1.m2075invokeSuspend$lambda5(navigationRoute3, routeRefreshOptions, routeRefreshRequestData, j7, (DirectionsRouteRefresh) obj2);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Expected<Throwable, NavigationRoute>> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RouterWrapper$getRouteRefresh$1$2$1(String str, NavigationRoute navigationRoute, RouteRefreshOptions routeRefreshOptions, RouteRefreshRequestData routeRefreshRequestData, long j7, NavigationRouterRefreshCallback navigationRouterRefreshCallback, Continuation<? super RouterWrapper$getRouteRefresh$1$2$1> continuation) {
        super(2, continuation);
        this.$it = str;
        this.$route = navigationRoute;
        this.$refreshOptions = routeRefreshOptions;
        this.$routeRefreshRequestData = routeRefreshRequestData;
        this.$responseTimeElapsedSeconds = j7;
        this.$callback = navigationRouterRefreshCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
    public static final Unit m2071invokeSuspend$lambda0(NavigationRouterRefreshCallback navigationRouterRefreshCallback, String str, Throwable th) {
        navigationRouterRefreshCallback.onFailure(RouterFactory.buildNavigationRouterRefreshError$default(RouterFactory.INSTANCE, Intrinsics.s("failed for response: ", str), th, null, null, 12, null));
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeSuspend$lambda-1, reason: not valid java name */
    public static final Unit m2072invokeSuspend$lambda1(NavigationRouterRefreshCallback navigationRouterRefreshCallback, NavigationRoute it) {
        Intrinsics.i(it, "it");
        navigationRouterRefreshCallback.onRefreshReady(it);
        return Unit.f48771a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RouterWrapper$getRouteRefresh$1$2$1(this.$it, this.$route, this.$refreshOptions, this.$routeRefreshRequestData, this.$responseTimeElapsedSeconds, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            j0 defaultDispatcher = ThreadController.INSTANCE.getDefaultDispatcher();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$it, this.$route, this.$refreshOptions, this.$routeRefreshRequestData, this.$responseTimeElapsedSeconds, null);
            this.label = 1;
            obj = kotlinx.coroutines.j.g(defaultDispatcher, anonymousClass1, this);
            if (obj == objC) {
                return objC;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
        }
        final NavigationRouterRefreshCallback navigationRouterRefreshCallback = this.$callback;
        final String str = this.$it;
        Expected.Transformer transformer = new Expected.Transformer() { // from class: com.mapbox.navigation.route.internal.i
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj2) {
                return RouterWrapper$getRouteRefresh$1$2$1.m2071invokeSuspend$lambda0(navigationRouterRefreshCallback, str, (Throwable) obj2);
            }
        };
        final NavigationRouterRefreshCallback navigationRouterRefreshCallback2 = this.$callback;
        ((Expected) obj).fold(transformer, new Expected.Transformer() { // from class: com.mapbox.navigation.route.internal.j
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj2) {
                return RouterWrapper$getRouteRefresh$1$2$1.m2072invokeSuspend$lambda1(navigationRouterRefreshCallback2, (NavigationRoute) obj2);
            }
        });
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((RouterWrapper$getRouteRefresh$1$2$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
