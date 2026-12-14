package com.mapbox.navigation.core.routerefresh;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010\u000b\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000b\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefresherExecutor;", "", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", MapExtensionsKt.ROUTES_SOURCE, "Lkotlin/Function0;", "", "startCallback", "Lkotlin/Function1;", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefresherExecutorResult;", "finishCallback", "executeRoutesRefresh", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "runQueue", "()V", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresher;", "routeRefresher", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresher;", "", "timeout", "J", "Lkotlinx/coroutines/n0;", "scope", "Lkotlinx/coroutines/n0;", "Lcom/mapbox/navigation/core/routerefresh/QueuedRequest;", "currentRequest", "Lcom/mapbox/navigation/core/routerefresh/QueuedRequest;", "queuedRequest", "<init>", "(Lcom/mapbox/navigation/core/routerefresh/RouteRefresher;JLkotlinx/coroutines/n0;)V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class RouteRefresherExecutor {

    @Nullable
    private QueuedRequest currentRequest;

    @Nullable
    private QueuedRequest queuedRequest;

    @NotNull
    private final RouteRefresher routeRefresher;

    @NotNull
    private final n0 scope;
    private final long timeout;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.RouteRefresherExecutor$runQueue$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.RouteRefresherExecutor$runQueue$1", f = "RouteRefresherExecutor.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ QueuedRequest $localCurrentRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(QueuedRequest queuedRequest, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$localCurrentRequest = queuedRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return RouteRefresherExecutor.this.new AnonymousClass1(this.$localCurrentRequest, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    ResultKt.b(obj);
                    RouteRefresher routeRefresher = RouteRefresherExecutor.this.routeRefresher;
                    List<NavigationRoute> routes = this.$localCurrentRequest.getRoutes();
                    long j7 = RouteRefresherExecutor.this.timeout;
                    this.label = 1;
                    obj = routeRefresher.refresh(routes, j7, this);
                    if (obj == objC) {
                        return objC;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                RoutesRefresherResult routesRefresherResult = (RoutesRefresherResult) obj;
                RouteRefresherExecutor.this.currentRequest = null;
                RouteRefresherExecutor.this.runQueue();
                this.$localCurrentRequest.getFinishCallback().invoke(new RoutesRefresherExecutorResult.Finished(routesRefresherResult));
                return Unit.f48771a;
            } catch (Throwable th) {
                RouteRefresherExecutor.this.currentRequest = null;
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public RouteRefresherExecutor(@NotNull RouteRefresher routeRefresher, long j7, @NotNull n0 scope) {
        Intrinsics.j(routeRefresher, "routeRefresher");
        Intrinsics.j(scope, "scope");
        this.routeRefresher = routeRefresher;
        this.timeout = j7;
        this.scope = scope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeRoutesRefresh(List<NavigationRoute> routes, Function0<Unit> startCallback, Function1<? super RoutesRefresherExecutorResult, Unit> finishCallback) {
        QueuedRequest queuedRequest = this.queuedRequest;
        if (queuedRequest != null) {
            queuedRequest.getFinishCallback().invoke(RoutesRefresherExecutorResult.ReplacedByNewer.INSTANCE);
        }
        this.queuedRequest = new QueuedRequest(routes, startCallback, finishCallback);
        runQueue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runQueue() {
        QueuedRequest queuedRequest;
        if (this.currentRequest != null || (queuedRequest = this.queuedRequest) == null) {
            return;
        }
        Intrinsics.g(queuedRequest);
        this.currentRequest = queuedRequest;
        this.queuedRequest = null;
        queuedRequest.getStartCallback().invoke();
        l.d(this.scope, null, null, new AnonymousClass1(queuedRequest, null), 3, null);
    }

    @Nullable
    public final Object executeRoutesRefresh(@NotNull List<NavigationRoute> list, @NotNull Function0<Unit> function0, @NotNull Continuation<? super RoutesRefresherExecutorResult> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.core.routerefresh.RouteRefresherExecutor$executeRoutesRefresh$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                this.this$0.currentRequest = null;
                this.this$0.queuedRequest = null;
            }
        });
        executeRoutesRefresh(list, function0, new Function1<RoutesRefresherExecutorResult, Unit>() { // from class: com.mapbox.navigation.core.routerefresh.RouteRefresherExecutor$executeRoutesRefresh$2$2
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
                qVar.resumeWith(Result.b(it));
            }
        });
        Object objU = qVar.u();
        if (objU == a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }
}
