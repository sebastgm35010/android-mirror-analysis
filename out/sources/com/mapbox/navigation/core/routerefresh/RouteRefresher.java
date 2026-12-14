package com.mapbox.navigation.core.routerefresh;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.navigation.base.internal.RouteRefreshRequestData;
import com.mapbox.navigation.base.internal.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouterRefreshCallback;
import com.mapbox.navigation.base.route.NavigationRouterRefreshError;
import com.mapbox.navigation.core.RoutesRefreshData;
import com.mapbox.navigation.core.RoutesRefreshDataProvider;
import com.mapbox.navigation.core.directions.session.RouteRefresh;
import com.mapbox.navigation.core.ev.EVRefreshDataProvider;
import com.mapbox.navigation.core.internal.RouteProgressData;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.q;
import kotlinx.coroutines.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001)B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J'\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J)\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ/\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a0\u00152\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010#J!\u0010$\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefresher;", "", "routesRefreshDataProvider", "Lcom/mapbox/navigation/core/RoutesRefreshDataProvider;", "evRefreshDataProvider", "Lcom/mapbox/navigation/core/ev/EVRefreshDataProvider;", "routeDiffProvider", "Lcom/mapbox/navigation/core/routerefresh/DirectionsRouteDiffProvider;", "routeRefresh", "Lcom/mapbox/navigation/core/directions/session/RouteRefresh;", "(Lcom/mapbox/navigation/core/RoutesRefreshDataProvider;Lcom/mapbox/navigation/core/ev/EVRefreshDataProvider;Lcom/mapbox/navigation/core/routerefresh/DirectionsRouteDiffProvider;Lcom/mapbox/navigation/core/directions/session/RouteRefresh;)V", "logRoutesDiff", "", "newRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "oldRoute", "currentLegIndex", "", "refresh", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefresherResult;", MapExtensionsKt.ROUTES_SOURCE, "", "routeRefreshTimeout", "", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshRoute", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", PlaceTypes.ROUTE, "routeProgressData", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/navigation/core/internal/RouteProgressData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshRoutes", "routesData", "Lcom/mapbox/navigation/core/RoutesRefreshData;", "timeout", "(Lcom/mapbox/navigation/core/RoutesRefreshData;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestRouteRefresh", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresher$RouteRefreshResult;", "routeRefreshRequestData", "Lcom/mapbox/navigation/base/internal/RouteRefreshRequestData;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/navigation/base/internal/RouteRefreshRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RouteRefreshResult", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteRefresher {

    @NotNull
    private final EVRefreshDataProvider evRefreshDataProvider;

    @NotNull
    private final DirectionsRouteDiffProvider routeDiffProvider;

    @NotNull
    private final RouteRefresh routeRefresh;

    @NotNull
    private final RoutesRefreshDataProvider routesRefreshDataProvider;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefresher$RouteRefreshResult;", "", "()V", "Fail", "Success", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresher$RouteRefreshResult$Success;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresher$RouteRefreshResult$Fail;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static abstract class RouteRefreshResult {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefresher$RouteRefreshResult$Fail;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresher$RouteRefreshResult;", "error", "Lcom/mapbox/navigation/base/route/NavigationRouterRefreshError;", "(Lcom/mapbox/navigation/base/route/NavigationRouterRefreshError;)V", "getError", "()Lcom/mapbox/navigation/base/route/NavigationRouterRefreshError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Fail extends RouteRefreshResult {

            @NotNull
            private final NavigationRouterRefreshError error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Fail(@NotNull NavigationRouterRefreshError error) {
                super(null);
                Intrinsics.j(error, "error");
                this.error = error;
            }

            public static /* synthetic */ Fail copy$default(Fail fail, NavigationRouterRefreshError navigationRouterRefreshError, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    navigationRouterRefreshError = fail.error;
                }
                return fail.copy(navigationRouterRefreshError);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final NavigationRouterRefreshError getError() {
                return this.error;
            }

            @NotNull
            public final Fail copy(@NotNull NavigationRouterRefreshError error) {
                Intrinsics.j(error, "error");
                return new Fail(error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Fail) && Intrinsics.e(this.error, ((Fail) other).error);
            }

            @NotNull
            public final NavigationRouterRefreshError getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            @NotNull
            public String toString() {
                return "Fail(error=" + this.error + ')';
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefresher$RouteRefreshResult$Success;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresher$RouteRefreshResult;", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;)V", "getRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends RouteRefreshResult {

            @NotNull
            private final NavigationRoute route;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull NavigationRoute route) {
                super(null);
                Intrinsics.j(route, "route");
                this.route = route;
            }

            public static /* synthetic */ Success copy$default(Success success, NavigationRoute navigationRoute, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    navigationRoute = success.route;
                }
                return success.copy(navigationRoute);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final NavigationRoute getRoute() {
                return this.route;
            }

            @NotNull
            public final Success copy(@NotNull NavigationRoute route) {
                Intrinsics.j(route, "route");
                return new Success(route);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.e(this.route, ((Success) other).route);
            }

            @NotNull
            public final NavigationRoute getRoute() {
                return this.route;
            }

            public int hashCode() {
                return this.route.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(route=" + this.route + ')';
            }
        }

        public /* synthetic */ RouteRefreshResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private RouteRefreshResult() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.RouteRefresher$refresh$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.RouteRefresher", f = "RouteRefresher.kt", i = {0, 0, 0, 1, 1}, l = {68, 69}, m = "refresh", n = {"this", MapExtensionsKt.ROUTES_SOURCE, "routeRefreshTimeout", MapExtensionsKt.ROUTES_SOURCE, "routesRefreshData"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteRefresher.this.refresh(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.RouteRefresher$refreshRoute$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.RouteRefresher", f = "RouteRefresher.kt", i = {0, 0, 0, 0}, l = {157}, m = "refreshRoute", n = {"this", PlaceTypes.ROUTE, "routeProgressData", "routeRefreshRequestData"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C07781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C07781(Continuation<? super C07781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteRefresher.this.refreshRoute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.RouteRefresher$refreshRoutes$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.RouteRefresher", f = "RouteRefresher.kt", i = {}, l = {101, 129}, m = "refreshRoutes", n = {}, s = {})
    static final class C07791 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C07791(Continuation<? super C07791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteRefresher.this.refreshRoutes(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.RouteRefresher$refreshRoutes$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lkotlinx/coroutines/u0;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.RouteRefresher$refreshRoutes$2", f = "RouteRefresher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super List<? extends u0>>, Object> {
        final /* synthetic */ RoutesRefreshData $routesData;
        final /* synthetic */ long $timeout;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RouteRefresher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RoutesRefreshData routesRefreshData, long j7, RouteRefresher routeRefresher, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$routesData = routesRefreshData;
            this.$timeout = j7;
            this.this$0 = routeRefresher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$routesData, this.$timeout, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            List<Pair<NavigationRoute, RouteProgressData>> allRoutesRefreshData = this.$routesData.getAllRoutesRefreshData();
            long j7 = this.$timeout;
            RouteRefresher routeRefresher = this.this$0;
            ArrayList arrayList = new ArrayList(g.v(allRoutesRefreshData, 10));
            Iterator<T> it = allRoutesRefreshData.iterator();
            while (it.hasNext()) {
                arrayList.add(l.b(n0Var, null, null, new RouteRefresher$refreshRoutes$2$1$1((Pair) it.next(), j7, routeRefresher, null), 3, null));
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<? extends u0>> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public RouteRefresher(@NotNull RoutesRefreshDataProvider routesRefreshDataProvider, @NotNull EVRefreshDataProvider evRefreshDataProvider, @NotNull DirectionsRouteDiffProvider routeDiffProvider, @NotNull RouteRefresh routeRefresh) {
        Intrinsics.j(routesRefreshDataProvider, "routesRefreshDataProvider");
        Intrinsics.j(evRefreshDataProvider, "evRefreshDataProvider");
        Intrinsics.j(routeDiffProvider, "routeDiffProvider");
        Intrinsics.j(routeRefresh, "routeRefresh");
        this.routesRefreshDataProvider = routesRefreshDataProvider;
        this.evRefreshDataProvider = evRefreshDataProvider;
        this.routeDiffProvider = routeDiffProvider;
        this.routeRefresh = routeRefresh;
    }

    private final void logRoutesDiff(NavigationRoute newRoute, NavigationRoute oldRoute, int currentLegIndex) {
        List<String> listBuildRouteDiffs = this.routeDiffProvider.buildRouteDiffs(oldRoute, newRoute, currentLegIndex);
        if (listBuildRouteDiffs.isEmpty()) {
            LoggerProviderKt.logI(Intrinsics.s("No changes in annotations for route ", newRoute.getId()), RouteRefreshLog.LOG_CATEGORY);
            return;
        }
        Iterator<String> it = listBuildRouteDiffs.iterator();
        while (it.hasNext()) {
            LoggerProviderKt.logI(it.next(), RouteRefreshLog.LOG_CATEGORY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object refreshRoute(NavigationRoute navigationRoute, RouteProgressData routeProgressData, Continuation<? super RouteRefresherResult<RouteProgressData>> continuation) throws Throwable {
        C07781 c07781;
        RouteRefreshRequestData routeRefreshRequestData;
        Object objRequestRouteRefresh;
        RouteRefresher routeRefresher;
        if (continuation instanceof C07781) {
            c07781 = (C07781) continuation;
            int i7 = c07781.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c07781.label = i7 - Integer.MIN_VALUE;
            } else {
                c07781 = new C07781(continuation);
            }
        } else {
            c07781 = new C07781(continuation);
        }
        Object obj = c07781.result;
        Object objC = a.c();
        int i8 = c07781.label;
        if (i8 == 0) {
            ResultKt.b(obj);
            RouteRefreshValidator.RouteValidationResult routeValidationResultValidateRoute = RouteRefreshValidator.INSTANCE.validateRoute(navigationRoute);
            if (routeValidationResultValidateRoute instanceof RouteRefreshValidator.RouteValidationResult.Invalid) {
                LoggerProviderKt.logI("route " + navigationRoute.getId() + " can't be refreshed because " + ((RouteRefreshValidator.RouteValidationResult.Invalid) routeValidationResultValidateRoute).getReason(), RouteRefreshLog.LOG_CATEGORY);
                return new RouteRefresherResult(navigationRoute, routeProgressData, RouteRefresherStatus.INVALID);
            }
            if (NavigationRouteEx.isExpired(navigationRoute)) {
                LoggerProviderKt.logI("route " + navigationRoute.getId() + " will not be refreshed because it is invalidated", RouteRefreshLog.LOG_CATEGORY);
                return new RouteRefresherResult(navigationRoute, routeProgressData, RouteRefresherStatus.INVALIDATED);
            }
            routeRefreshRequestData = new RouteRefreshRequestData(routeProgressData.getLegIndex(), routeProgressData.getRouteGeometryIndex(), routeProgressData.getLegGeometryIndex(), this.evRefreshDataProvider.get(navigationRoute.getRouteOptions()));
            c07781.L$0 = this;
            c07781.L$1 = navigationRoute;
            c07781.L$2 = routeProgressData;
            c07781.L$3 = routeRefreshRequestData;
            c07781.label = 1;
            objRequestRouteRefresh = requestRouteRefresh(navigationRoute, routeRefreshRequestData, c07781);
            if (objRequestRouteRefresh == objC) {
                return objC;
            }
            routeRefresher = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RouteRefreshRequestData routeRefreshRequestData2 = (RouteRefreshRequestData) c07781.L$3;
            routeProgressData = (RouteProgressData) c07781.L$2;
            NavigationRoute navigationRoute2 = (NavigationRoute) c07781.L$1;
            RouteRefresher routeRefresher2 = (RouteRefresher) c07781.L$0;
            ResultKt.b(obj);
            routeRefreshRequestData = routeRefreshRequestData2;
            navigationRoute = navigationRoute2;
            routeRefresher = routeRefresher2;
            objRequestRouteRefresh = obj;
        }
        RouteRefreshResult routeRefreshResult = (RouteRefreshResult) objRequestRouteRefresh;
        if (!(routeRefreshResult instanceof RouteRefreshResult.Fail)) {
            if (!(routeRefreshResult instanceof RouteRefreshResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            RouteRefreshResult.Success success = (RouteRefreshResult.Success) routeRefreshResult;
            LoggerProviderKt.logI(Intrinsics.s("Received refreshed route ", success.getRoute().getId()), RouteRefreshLog.LOG_CATEGORY);
            routeRefresher.logRoutesDiff(success.getRoute(), navigationRoute, routeRefreshRequestData.getLegIndex());
            return new RouteRefresherResult(success.getRoute(), routeProgressData, RouteRefresherStatus.SUCCESS);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Route refresh error: ");
        RouteRefreshResult.Fail fail = (RouteRefreshResult.Fail) routeRefreshResult;
        sb.append((Object) fail.getError().getMessage());
        sb.append(" throwable=");
        sb.append(fail.getError().getThrowable());
        LoggerProviderKt.logE(sb.toString(), RouteRefreshLog.LOG_CATEGORY);
        Integer refreshTtl = fail.getError().getRefreshTtl();
        return new RouteRefresherResult(navigationRoute, routeProgressData, (refreshTtl != null && refreshTtl.intValue() == 0) ? RouteRefresherStatus.INVALIDATED : RouteRefresherStatus.FAILURE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object refreshRoutes(RoutesRefreshData routesRefreshData, long j7, Continuation<? super List<RouteRefresherResult<RouteProgressData>>> continuation) throws Throwable {
        C07791 c07791;
        if (continuation instanceof C07791) {
            c07791 = (C07791) continuation;
            int i7 = c07791.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c07791.label = i7 - Integer.MIN_VALUE;
            } else {
                c07791 = new C07791(continuation);
            }
        } else {
            c07791 = new C07791(continuation);
        }
        Object objE = c07791.result;
        Object objC = a.c();
        int i8 = c07791.label;
        if (i8 != 0) {
            if (i8 == 1) {
                ResultKt.b(objE);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(objE);
            }
        }
        ResultKt.b(objE);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(routesRefreshData, j7, this, null);
        c07791.label = 1;
        objE = o0.e(anonymousClass2, c07791);
        if (objE == objC) {
            return objC;
        }
        c07791.label = 2;
        objE = f.a((Collection) objE, c07791);
        return objE == objC ? objC : objE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object requestRouteRefresh(final NavigationRoute navigationRoute, RouteRefreshRequestData routeRefreshRequestData, Continuation<? super RouteRefreshResult> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final long jRequestRouteRefresh = this.routeRefresh.requestRouteRefresh(navigationRoute, routeRefreshRequestData, new NavigationRouterRefreshCallback() { // from class: com.mapbox.navigation.core.routerefresh.RouteRefresher$requestRouteRefresh$2$requestId$1
            @Override // com.mapbox.navigation.base.route.NavigationRouterRefreshCallback
            public void onFailure(@NotNull NavigationRouterRefreshError error) {
                Intrinsics.j(error, "error");
                qVar.resumeWith(Result.b(new RouteRefresher.RouteRefreshResult.Fail(error)));
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterRefreshCallback
            public void onRefreshReady(@NotNull NavigationRoute route) {
                Intrinsics.j(route, "route");
                qVar.resumeWith(Result.b(new RouteRefresher.RouteRefreshResult.Success(route)));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.core.routerefresh.RouteRefresher$requestRouteRefresh$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                LoggerProviderKt.logI("Route refresh for route " + navigationRoute.getId() + " was cancelled after timeout", RouteRefreshLog.LOG_CATEGORY);
                this.routeRefresh.cancelRouteRefreshRequest(jRequestRouteRefresh);
            }
        });
        Object objU = qVar.u();
        if (objU == a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object refresh(@NotNull List<NavigationRoute> list, long j7, @NotNull Continuation<? super RoutesRefresherResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        RouteRefresher routeRefresher;
        List<NavigationRoute> list2;
        RoutesRefreshData routesRefreshData;
        List list3;
        NavigationRoute route;
        ArrayList arrayList;
        int i7;
        int i8;
        NavigationRoute route2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i9 = anonymousClass1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i9 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object routesRefreshData2 = anonymousClass1.result;
        Object objC = a.c();
        int i10 = anonymousClass1.label;
        if (i10 != 0) {
            if (i10 == 1) {
                j7 = anonymousClass1.J$0;
                list = (List) anonymousClass1.L$1;
                routeRefresher = (RouteRefresher) anonymousClass1.L$0;
                ResultKt.b(routesRefreshData2);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                routesRefreshData = (RoutesRefreshData) anonymousClass1.L$1;
                list2 = (List) anonymousClass1.L$0;
                ResultKt.b(routesRefreshData2);
            }
            list3 = (List) routesRefreshData2;
            if (((RouteRefresherResult) CollectionsKt___CollectionsKt.g0(list3)).isSuccess()) {
                route = ((RouteRefresherResult) CollectionsKt___CollectionsKt.g0(list3)).getRoute();
            } else {
                route = (NavigationRoute) CollectionsKt___CollectionsKt.g0(list2);
            }
            List<Pair<NavigationRoute, RouteProgressData>> alternativeRoutesProgressData = routesRefreshData.getAlternativeRoutesProgressData();
            arrayList = new ArrayList(g.v(alternativeRoutesProgressData, 10));
            i7 = 0;
            for (Object obj : alternativeRoutesProgressData) {
                i8 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.f.u();
                }
                Pair pair = (Pair) obj;
                if (((RouteRefresherResult) list3.get(i8)).isSuccess()) {
                    route2 = ((RouteRefresherResult) list3.get(i8)).getRoute();
                } else {
                    route2 = list2.get(i8);
                }
                arrayList.add(new RouteRefresherResult(route2, pair.i(), ((RouteRefresherResult) list3.get(i8)).getStatus()));
                i7 = i8;
            }
            return new RoutesRefresherResult(new RouteRefresherResult(route, routesRefreshData.getPrimaryRouteProgressData(), ((RouteRefresherResult) CollectionsKt___CollectionsKt.g0(list3)).getStatus()), arrayList);
        }
        ResultKt.b(routesRefreshData2);
        RoutesRefreshDataProvider routesRefreshDataProvider = this.routesRefreshDataProvider;
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = list;
        anonymousClass1.J$0 = j7;
        anonymousClass1.label = 1;
        routesRefreshData2 = routesRefreshDataProvider.getRoutesRefreshData(list, anonymousClass1);
        if (routesRefreshData2 == objC) {
            return objC;
        }
        routeRefresher = this;
        RoutesRefreshData routesRefreshData3 = (RoutesRefreshData) routesRefreshData2;
        anonymousClass1.L$0 = list;
        anonymousClass1.L$1 = routesRefreshData3;
        anonymousClass1.label = 2;
        Object objRefreshRoutes = routeRefresher.refreshRoutes(routesRefreshData3, j7, anonymousClass1);
        if (objRefreshRoutes == objC) {
            return objC;
        }
        list2 = list;
        routesRefreshData = routesRefreshData3;
        routesRefreshData2 = objRefreshRoutes;
        list3 = (List) routesRefreshData2;
        if (((RouteRefresherResult) CollectionsKt___CollectionsKt.g0(list3)).isSuccess()) {
            route = ((RouteRefresherResult) CollectionsKt___CollectionsKt.g0(list3)).getRoute();
        } else {
            route = (NavigationRoute) CollectionsKt___CollectionsKt.g0(list2);
        }
        List<Pair<NavigationRoute, RouteProgressData>> alternativeRoutesProgressData2 = routesRefreshData.getAlternativeRoutesProgressData();
        arrayList = new ArrayList(g.v(alternativeRoutesProgressData2, 10));
        i7 = 0;
        while (r0.hasNext()) {
            i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            Pair pair2 = (Pair) obj;
            if (((RouteRefresherResult) list3.get(i8)).isSuccess()) {
                route2 = ((RouteRefresherResult) list3.get(i8)).getRoute();
            } else {
                route2 = list2.get(i8);
            }
            arrayList.add(new RouteRefresherResult(route2, pair2.i(), ((RouteRefresherResult) list3.get(i8)).getStatus()));
            i7 = i8;
        }
        return new RoutesRefresherResult(new RouteRefresherResult(route, routesRefreshData.getPrimaryRouteProgressData(), ((RouteRefresherResult) CollectionsKt___CollectionsKt.g0(list3)).getStatus()), arrayList);
    }
}
