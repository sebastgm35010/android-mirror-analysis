package com.mapbox.navigation.core.routerefresh;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\t\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/ImmediateRouteRefreshController;", "", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", MapExtensionsKt.ROUTES_SOURCE, "Lkotlin/Function1;", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefresherExecutorResult;", "", "callback", "requestRoutesRefresh", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "cancel", "()V", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherExecutor;", "routeRefresherExecutor", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherExecutor;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;", "stateHolder", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;", "Lkotlinx/coroutines/n0;", "scope", "Lkotlinx/coroutines/n0;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherListener;", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefreshAttemptListener;", "attemptListener", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefreshAttemptListener;", "<init>", "(Lcom/mapbox/navigation/core/routerefresh/RouteRefresherExecutor;Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;Lkotlinx/coroutines/n0;Lcom/mapbox/navigation/core/routerefresh/RouteRefresherListener;Lcom/mapbox/navigation/core/routerefresh/RoutesRefreshAttemptListener;)V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class ImmediateRouteRefreshController {

    @NotNull
    private final RoutesRefreshAttemptListener attemptListener;

    @NotNull
    private final RouteRefresherListener listener;

    @NotNull
    private final RouteRefresherExecutor routeRefresherExecutor;

    @NotNull
    private final n0 scope;

    @NotNull
    private final RouteRefreshStateHolder stateHolder;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.ImmediateRouteRefreshController$requestRoutesRefresh$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.ImmediateRouteRefreshController$requestRoutesRefresh$1", f = "ImmediateRouteRefreshController.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<RoutesRefresherExecutorResult, Unit> $callback;
        final /* synthetic */ List<NavigationRoute> $routes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<NavigationRoute> list, Function1<? super RoutesRefresherExecutorResult, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$routes = list;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ImmediateRouteRefreshController.this.new AnonymousClass1(this.$routes, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    ResultKt.b(obj);
                    RouteRefresherExecutor routeRefresherExecutor = ImmediateRouteRefreshController.this.routeRefresherExecutor;
                    List<NavigationRoute> list = this.$routes;
                    final ImmediateRouteRefreshController immediateRouteRefreshController = ImmediateRouteRefreshController.this;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.routerefresh.ImmediateRouteRefreshController$requestRoutesRefresh$1$result$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m2036invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m2036invoke() {
                            immediateRouteRefreshController.stateHolder.onStarted();
                        }
                    };
                    this.label = 1;
                    obj = routeRefresherExecutor.executeRoutesRefresh(list, function0, this);
                    if (obj == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                RoutesRefresherExecutorResult routesRefresherExecutorResult = (RoutesRefresherExecutorResult) obj;
                this.$callback.invoke(routesRefresherExecutorResult);
                if (routesRefresherExecutorResult instanceof RoutesRefresherExecutorResult.ReplacedByNewer) {
                    LoggerProviderKt.logW("Route refresh on-demand error: request is skipped as a newer one is available", RouteRefreshLog.LOG_CATEGORY);
                } else if (routesRefresherExecutorResult instanceof RoutesRefresherExecutorResult.Finished) {
                    RoutesRefresherExecutorResult.Finished finished = (RoutesRefresherExecutorResult.Finished) routesRefresherExecutorResult;
                    ImmediateRouteRefreshController.this.attemptListener.onRoutesRefreshAttemptFinished(finished.getValue());
                    if (finished.getValue().anySuccess()) {
                        ImmediateRouteRefreshController.this.stateHolder.onSuccess();
                    } else {
                        ImmediateRouteRefreshController.this.stateHolder.onFailure(null);
                    }
                    ImmediateRouteRefreshController.this.listener.onRoutesRefreshed(finished.getValue());
                }
                return Unit.f48771a;
            } catch (CancellationException e7) {
                ImmediateRouteRefreshController.this.stateHolder.onCancel();
                throw e7;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public ImmediateRouteRefreshController(@NotNull RouteRefresherExecutor routeRefresherExecutor, @NotNull RouteRefreshStateHolder stateHolder, @NotNull n0 scope, @NotNull RouteRefresherListener listener, @NotNull RoutesRefreshAttemptListener attemptListener) {
        Intrinsics.j(routeRefresherExecutor, "routeRefresherExecutor");
        Intrinsics.j(stateHolder, "stateHolder");
        Intrinsics.j(scope, "scope");
        Intrinsics.j(listener, "listener");
        Intrinsics.j(attemptListener, "attemptListener");
        this.routeRefresherExecutor = routeRefresherExecutor;
        this.stateHolder = stateHolder;
        this.scope = scope;
        this.listener = listener;
        this.attemptListener = attemptListener;
    }

    public final void cancel() {
        f2.f(d2.k(this.scope.getCoroutineContext()), null, 1, null);
    }

    public final void requestRoutesRefresh(@NotNull List<NavigationRoute> routes, @NotNull Function1<? super RoutesRefresherExecutorResult, Unit> callback) throws IllegalArgumentException {
        Intrinsics.j(routes, "routes");
        Intrinsics.j(callback, "callback");
        if (routes.isEmpty()) {
            throw new IllegalArgumentException("Routes to refresh should not be empty");
        }
        l.d(this.scope, null, null, new AnonymousClass1(routes, callback, null), 3, null);
    }
}
