package com.mapbox.navigation.core.reroute;

import android.location.Location;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.internal.extensions.RouteProgressExKt;
import com.mapbox.navigation.base.internal.trip.model.RouteIndices;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.options.RerouteOptions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.NavigationRouterCallback;
import com.mapbox.navigation.base.route.RouterFailure;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.directions.session.DirectionsSession;
import com.mapbox.navigation.core.ev.EVDynamicDataHolder;
import com.mapbox.navigation.core.routeoptions.RouteOptionsUpdater;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.core.trip.session.TripSession;
import com.mapbox.navigation.utils.internal.JobControl;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.navigation.utils.internal.ThreadController;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.q;
import kotlinx.coroutines.z1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 H2\u00020\u0001:\u0001HB9\b\u0007\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010.\u001a\u00020-¢\u0006\u0004\bC\u0010DB9\b\u0016\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bC\u0010GJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0010\u0010\u0013J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010 \u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u0016008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R*\u0010;\u001a\u0002092\u0006\u0010:\u001a\u0002098\u0016@RX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006I"}, d2 = {"Lcom/mapbox/navigation/core/reroute/MapboxRerouteController;", "Lcom/mapbox/navigation/core/reroute/InternalRerouteController;", "Lcom/mapbox/navigation/core/reroute/InternalRerouteController$RoutesCallback;", "callback", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routeOptions", "", "request", "(Lcom/mapbox/navigation/core/reroute/InternalRerouteController$RoutesCallback;Lcom/mapbox/api/directions/v5/models/RouteOptions;)V", "onRequestInterrupted", "()V", "Lcom/mapbox/navigation/core/reroute/RouteRequestResult;", "requestAsync", "(Lcom/mapbox/api/directions/v5/models/RouteOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/navigation/core/reroute/RerouteController$RoutesCallback;", "routesCallback", FeedbackEvent.REROUTE, "(Lcom/mapbox/navigation/core/reroute/RerouteController$RoutesCallback;)V", "Lcom/mapbox/navigation/core/reroute/NavigationRerouteController$RoutesCallback;", "(Lcom/mapbox/navigation/core/reroute/NavigationRerouteController$RoutesCallback;)V", "(Lcom/mapbox/navigation/core/reroute/InternalRerouteController$RoutesCallback;)V", "interrupt", "Lcom/mapbox/navigation/core/reroute/RerouteController$RerouteStateObserver;", "rerouteStateObserver", "", "registerRerouteStateObserver", "(Lcom/mapbox/navigation/core/reroute/RerouteController$RerouteStateObserver;)Z", "unregisterRerouteStateObserver", "Lcom/mapbox/navigation/core/reroute/RerouteOptionsAdapter;", "rerouteOptionsAdapter", "setRerouteOptionsAdapter$libnavigation_core_release", "(Lcom/mapbox/navigation/core/reroute/RerouteOptionsAdapter;)V", "setRerouteOptionsAdapter", "Lcom/mapbox/navigation/core/directions/session/DirectionsSession;", "directionsSession", "Lcom/mapbox/navigation/core/directions/session/DirectionsSession;", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "tripSession", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater;", "routeOptionsUpdater", "Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater;", "Lcom/mapbox/navigation/base/options/RerouteOptions;", "rerouteOptions", "Lcom/mapbox/navigation/base/options/RerouteOptions;", "Lcom/mapbox/navigation/core/reroute/MapboxRerouteOptionsAdapter;", "compositeRerouteOptionsAdapter", "Lcom/mapbox/navigation/core/reroute/MapboxRerouteOptionsAdapter;", "Ljava/util/concurrent/CopyOnWriteArraySet;", "observers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "Lkotlinx/coroutines/z1;", "rerouteJob", "Lkotlinx/coroutines/z1;", "Lcom/mapbox/navigation/core/reroute/RerouteState;", EasyDriveProp.VALUE, "state", "Lcom/mapbox/navigation/core/reroute/RerouteState;", "getState", "()Lcom/mapbox/navigation/core/reroute/RerouteState;", "setState", "(Lcom/mapbox/navigation/core/reroute/RerouteState;)V", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "threadController", "<init>", "(Lcom/mapbox/navigation/core/directions/session/DirectionsSession;Lcom/mapbox/navigation/core/trip/session/TripSession;Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater;Lcom/mapbox/navigation/base/options/RerouteOptions;Lcom/mapbox/navigation/utils/internal/ThreadController;Lcom/mapbox/navigation/core/reroute/MapboxRerouteOptionsAdapter;)V", "Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "evDynamicDataHolder", "(Lcom/mapbox/navigation/core/directions/session/DirectionsSession;Lcom/mapbox/navigation/core/trip/session/TripSession;Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater;Lcom/mapbox/navigation/base/options/RerouteOptions;Lcom/mapbox/navigation/utils/internal/ThreadController;Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;)V", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxRerouteController implements InternalRerouteController {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "MapboxRerouteController";

    @NotNull
    private final MapboxRerouteOptionsAdapter compositeRerouteOptionsAdapter;

    @NotNull
    private final DirectionsSession directionsSession;

    @NotNull
    private final JobControl mainJobController;

    @NotNull
    private final CopyOnWriteArraySet<RerouteController.RerouteStateObserver> observers;

    @Nullable
    private z1 rerouteJob;

    @NotNull
    private final RerouteOptions rerouteOptions;

    @NotNull
    private final RouteOptionsUpdater routeOptionsUpdater;

    @NotNull
    private RerouteState state;

    @NotNull
    private final TripSession tripSession;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J'\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/core/reroute/MapboxRerouteController$Companion;", "", "()V", "LOG_CATEGORY", "", "applyRerouteOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "rerouteOptions", "Lcom/mapbox/navigation/base/options/RerouteOptions;", DirectionsCriteria.ANNOTATION_SPEED, "", "(Lcom/mapbox/api/directions/v5/models/RouteOptions;Lcom/mapbox/navigation/base/options/RerouteOptions;Ljava/lang/Float;)Lcom/mapbox/api/directions/v5/models/RouteOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RouteOptions applyRerouteOptions(RouteOptions routeOptions, RerouteOptions rerouteOptions, Float f7) {
            return (routeOptions == null || f7 == null) ? routeOptions : MapboxRerouteControllerKt.applyAvoidManeuvers(routeOptions, rerouteOptions.getAvoidManeuverSeconds(), f7.floatValue());
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.reroute.MapboxRerouteController$registerRerouteStateObserver$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.reroute.MapboxRerouteController$registerRerouteStateObserver$1", f = "MapboxRerouteController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RerouteController.RerouteStateObserver $rerouteStateObserver;
        int label;
        final /* synthetic */ MapboxRerouteController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RerouteController.RerouteStateObserver rerouteStateObserver, MapboxRerouteController mapboxRerouteController, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$rerouteStateObserver = rerouteStateObserver;
            this.this$0 = mapboxRerouteController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$rerouteStateObserver, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            this.$rerouteStateObserver.onRerouteStateChanged(this.this$0.getState());
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.reroute.MapboxRerouteController$request$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.reroute.MapboxRerouteController$request$1", f = "MapboxRerouteController.kt", i = {}, l = {197}, m = "invokeSuspend", n = {}, s = {})
    static final class C07731 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InternalRerouteController.RoutesCallback $callback;
        final /* synthetic */ RouteOptions $routeOptions;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07731(RouteOptions routeOptions, InternalRerouteController.RoutesCallback routesCallback, Continuation<? super C07731> continuation) {
            super(2, continuation);
            this.$routeOptions = routeOptions;
            this.$callback = routesCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxRerouteController.this.new C07731(this.$routeOptions, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                MapboxRerouteController mapboxRerouteController = MapboxRerouteController.this;
                RouteOptions routeOptions = this.$routeOptions;
                this.label = 1;
                obj = mapboxRerouteController.requestAsync(routeOptions, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            RouteRequestResult routeRequestResult = (RouteRequestResult) obj;
            if (routeRequestResult instanceof RouteRequestResult.Success) {
                RouteRequestResult.Success success = (RouteRequestResult.Success) routeRequestResult;
                MapboxRerouteController.this.setState(new RerouteState.RouteFetched(success.getRouterOrigin()));
                MapboxRerouteController.this.setState(RerouteState.Idle.INSTANCE);
                this.$callback.onNewRoutes(new RerouteResult(success.getRoutes(), 0, success.getRouterOrigin()));
            } else if (routeRequestResult instanceof RouteRequestResult.Failure) {
                MapboxRerouteController.this.setState(new RerouteState.Failed("Route request failed", null, ((RouteRequestResult.Failure) routeRequestResult).getReasons(), 2, null));
                MapboxRerouteController.this.setState(RerouteState.Idle.INSTANCE);
            } else if (routeRequestResult instanceof RouteRequestResult.Cancellation) {
                if (Intrinsics.e(MapboxRerouteController.this.getState(), RerouteState.FetchingRoute.INSTANCE)) {
                    LoggerProviderKt.logI$default("Request canceled via router", (String) null, 2, (Object) null);
                }
                MapboxRerouteController.this.onRequestInterrupted();
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07731) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    @VisibleForTesting
    public MapboxRerouteController(@NotNull DirectionsSession directionsSession, @NotNull TripSession tripSession, @NotNull RouteOptionsUpdater routeOptionsUpdater, @NotNull RerouteOptions rerouteOptions, @NotNull ThreadController threadController, @NotNull MapboxRerouteOptionsAdapter compositeRerouteOptionsAdapter) {
        Intrinsics.j(directionsSession, "directionsSession");
        Intrinsics.j(tripSession, "tripSession");
        Intrinsics.j(routeOptionsUpdater, "routeOptionsUpdater");
        Intrinsics.j(rerouteOptions, "rerouteOptions");
        Intrinsics.j(threadController, "threadController");
        Intrinsics.j(compositeRerouteOptionsAdapter, "compositeRerouteOptionsAdapter");
        this.directionsSession = directionsSession;
        this.tripSession = tripSession;
        this.routeOptionsUpdater = routeOptionsUpdater;
        this.rerouteOptions = rerouteOptions;
        this.compositeRerouteOptionsAdapter = compositeRerouteOptionsAdapter;
        this.observers = new CopyOnWriteArraySet<>();
        this.mainJobController = threadController.getMainScopeAndRootJob();
        this.state = RerouteState.Idle.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRequestInterrupted() {
        if (Intrinsics.e(getState(), RerouteState.FetchingRoute.INSTANCE)) {
            setState(RerouteState.Interrupted.INSTANCE);
            setState(RerouteState.Idle.INSTANCE);
        }
    }

    private final void request(InternalRerouteController.RoutesCallback callback, RouteOptions routeOptions) {
        this.rerouteJob = l.d(this.mainJobController.getScope(), null, null, new C07731(routeOptions, callback, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object requestAsync(RouteOptions routeOptions, Continuation<? super RouteRequestResult> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final long jRequestRoutes = this.directionsSession.requestRoutes(routeOptions, new NavigationRouterCallback() { // from class: com.mapbox.navigation.core.reroute.MapboxRerouteController$requestAsync$2$requestId$1
            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onCanceled(@NotNull RouteOptions routeOptions2, @NotNull RouterOrigin routerOrigin) {
                Intrinsics.j(routeOptions2, "routeOptions");
                Intrinsics.j(routerOrigin, "routerOrigin");
                if (qVar.isActive()) {
                    qVar.resumeWith(Result.b(RouteRequestResult.Cancellation.INSTANCE));
                }
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onFailure(@NotNull List<RouterFailure> reasons, @NotNull RouteOptions routeOptions2) {
                Intrinsics.j(reasons, "reasons");
                Intrinsics.j(routeOptions2, "routeOptions");
                if (qVar.isActive()) {
                    qVar.resumeWith(Result.b(new RouteRequestResult.Failure(reasons)));
                }
            }

            @Override // com.mapbox.navigation.base.route.NavigationRouterCallback
            public void onRoutesReady(@NotNull List<NavigationRoute> routes, @NotNull RouterOrigin routerOrigin) {
                Intrinsics.j(routes, "routes");
                Intrinsics.j(routerOrigin, "routerOrigin");
                if (qVar.isActive()) {
                    qVar.resumeWith(Result.b(new RouteRequestResult.Success(routes, routerOrigin)));
                }
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.core.reroute.MapboxRerouteController$requestAsync$2$1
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
                this.this$0.directionsSession.cancelRouteRequest(jRequestRoutes);
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reroute$lambda-1, reason: not valid java name */
    public static final void m2030reroute$lambda1(RerouteController.RoutesCallback routesCallback, RerouteResult result) {
        Intrinsics.j(routesCallback, "$routesCallback");
        Intrinsics.j(result, "result");
        routesCallback.onNewRoutes(NavigationRouteEx.toDirectionsRoutes(result.getRoutes()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reroute$lambda-2, reason: not valid java name */
    public static final void m2031reroute$lambda2(NavigationRerouteController.RoutesCallback callback, RerouteResult result) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(result, "result");
        callback.onNewRoutes(result.getRoutes(), result.getOrigin());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(RerouteState rerouteState) {
        if (Intrinsics.e(this.state, rerouteState)) {
            return;
        }
        this.state = rerouteState;
        Iterator<T> it = this.observers.iterator();
        while (it.hasNext()) {
            ((RerouteController.RerouteStateObserver) it.next()).onRerouteStateChanged(this.state);
        }
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    @NotNull
    public RerouteState getState() {
        return this.state;
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    @MainThread
    public void interrupt() {
        z1 z1Var = this.rerouteJob;
        if (z1Var != null) {
            z1.a.a(z1Var, null, 1, null);
        }
        this.rerouteJob = null;
        if (Intrinsics.e(getState(), RerouteState.FetchingRoute.INSTANCE) && LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
            LoggerProviderKt.logI("Request interrupted via controller", LOG_CATEGORY);
        }
        onRequestInterrupted();
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public boolean registerRerouteStateObserver(@NotNull RerouteController.RerouteStateObserver rerouteStateObserver) {
        Intrinsics.j(rerouteStateObserver, "rerouteStateObserver");
        l.d(this.mainJobController.getScope(), null, null, new AnonymousClass1(rerouteStateObserver, this, null), 3, null);
        return this.observers.add(rerouteStateObserver);
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public void reroute(@NotNull final RerouteController.RoutesCallback routesCallback) throws Exception {
        Intrinsics.j(routesCallback, "routesCallback");
        reroute(new InternalRerouteController.RoutesCallback() { // from class: com.mapbox.navigation.core.reroute.c
            @Override // com.mapbox.navigation.core.reroute.InternalRerouteController.RoutesCallback
            public final void onNewRoutes(RerouteResult rerouteResult) {
                MapboxRerouteController.m2030reroute$lambda1(routesCallback, rerouteResult);
            }
        });
    }

    public final void setRerouteOptionsAdapter$libnavigation_core_release(@Nullable RerouteOptionsAdapter rerouteOptionsAdapter) {
        this.compositeRerouteOptionsAdapter.setExternalOptionsAdapter(rerouteOptionsAdapter);
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteController
    public boolean unregisterRerouteStateObserver(@NotNull RerouteController.RerouteStateObserver rerouteStateObserver) {
        Intrinsics.j(rerouteStateObserver, "rerouteStateObserver");
        return this.observers.remove(rerouteStateObserver);
    }

    @Override // com.mapbox.navigation.core.reroute.NavigationRerouteController
    public void reroute(@NotNull final NavigationRerouteController.RoutesCallback callback) throws Exception {
        Intrinsics.j(callback, "callback");
        reroute(new InternalRerouteController.RoutesCallback() { // from class: com.mapbox.navigation.core.reroute.d
            @Override // com.mapbox.navigation.core.reroute.InternalRerouteController.RoutesCallback
            public final void onNewRoutes(RerouteResult rerouteResult) {
                MapboxRerouteController.m2031reroute$lambda2(callback, rerouteResult);
            }
        });
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.mapbox.navigation.core.reroute.InternalRerouteController
    public void reroute(@NotNull InternalRerouteController.RoutesCallback callback) throws Exception {
        Location enhancedLocation;
        Object next;
        Map<String, RouteIndices> mapInternalAlternativeRouteIndices;
        RouteIndices routeIndices;
        Intrinsics.j(callback, "callback");
        interrupt();
        setState(RerouteState.FetchingRoute.INSTANCE);
        LoggerProviderKt.logD("Fetching route", LOG_CATEGORY);
        List<NavigationRoute> routes = this.directionsSession.getRoutes();
        RouteProgress routeProgress = this.tripSession.getRouteProgress();
        RouteOptions routeOptionsApplyRerouteOptions = null;
        fValueOf = null;
        Float fValueOf = null;
        String routeAlternativeId = routeProgress == null ? null : routeProgress.getRouteAlternativeId();
        if (routes != null && routeAlternativeId != null) {
            Iterator<T> it = routes.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((NavigationRoute) next).getId(), routeAlternativeId));
            NavigationRoute navigationRoute = (NavigationRoute) next;
            if (navigationRoute != null) {
                RouteProgress routeProgress2 = this.tripSession.getRouteProgress();
                int legIndex = (routeProgress2 == null || (mapInternalAlternativeRouteIndices = RouteProgressExKt.internalAlternativeRouteIndices(routeProgress2)) == null || (routeIndices = mapInternalAlternativeRouteIndices.get(routeAlternativeId)) == null) ? 0 : routeIndices.getLegIndex();
                List listU0 = CollectionsKt___CollectionsKt.U0(routes);
                listU0.remove(navigationRoute);
                listU0.add(0, navigationRoute);
                LoggerProviderKt.logD("Reroute switch to alternative", LOG_CATEGORY);
                RouterOrigin routerOriginMapToSdkRouteOrigin = RouterExKt.mapToSdkRouteOrigin(com.mapbox.navigation.base.internal.route.NavigationRouteEx.getRouterOrigin(navigationRoute));
                setState(new RerouteState.RouteFetched(routerOriginMapToSdkRouteOrigin));
                callback.onNewRoutes(new RerouteResult(listU0, legIndex, routerOriginMapToSdkRouteOrigin));
                setState(RerouteState.Idle.INSTANCE);
                return;
            }
        }
        RouteOptions primaryRouteOptions = this.directionsSession.getPrimaryRouteOptions();
        if (primaryRouteOptions != null) {
            Companion companion = Companion;
            RerouteOptions rerouteOptions = this.rerouteOptions;
            LocationMatcherResult locationMatcherResult = this.tripSession.getLocationMatcherResult();
            if (locationMatcherResult != null && (enhancedLocation = locationMatcherResult.getEnhancedLocation()) != null) {
                fValueOf = Float.valueOf(enhancedLocation.getSpeed());
            }
            routeOptionsApplyRerouteOptions = companion.applyRerouteOptions(primaryRouteOptions, rerouteOptions, fValueOf);
        }
        RouteOptionsUpdater.RouteOptionsResult routeOptionsResultUpdate = this.routeOptionsUpdater.update(routeOptionsApplyRerouteOptions, this.tripSession.getRouteProgress(), this.tripSession.getLocationMatcherResult());
        if (routeOptionsResultUpdate instanceof RouteOptionsUpdater.RouteOptionsResult.Success) {
            request(callback, this.compositeRerouteOptionsAdapter.onRouteOptions(((RouteOptionsUpdater.RouteOptionsResult.Success) routeOptionsResultUpdate).getRouteOptions()));
        } else if (routeOptionsResultUpdate instanceof RouteOptionsUpdater.RouteOptionsResult.Error) {
            setState(new RerouteState.Failed("Cannot combine route options", ((RouteOptionsUpdater.RouteOptionsResult.Error) routeOptionsResultUpdate).getError(), null, 4, null));
            setState(RerouteState.Idle.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxRerouteController(@NotNull DirectionsSession directionsSession, @NotNull TripSession tripSession, @NotNull RouteOptionsUpdater routeOptionsUpdater, @NotNull RerouteOptions rerouteOptions, @NotNull ThreadController threadController, @NotNull EVDynamicDataHolder evDynamicDataHolder) {
        this(directionsSession, tripSession, routeOptionsUpdater, rerouteOptions, threadController, new MapboxRerouteOptionsAdapter(evDynamicDataHolder));
        Intrinsics.j(directionsSession, "directionsSession");
        Intrinsics.j(tripSession, "tripSession");
        Intrinsics.j(routeOptionsUpdater, "routeOptionsUpdater");
        Intrinsics.j(rerouteOptions, "rerouteOptions");
        Intrinsics.j(threadController, "threadController");
        Intrinsics.j(evDynamicDataHolder, "evDynamicDataHolder");
    }
}
