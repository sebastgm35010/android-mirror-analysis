package com.mapbox.navigation.core.routerefresh;

import androidx.annotation.VisibleForTesting;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouteRefreshOptions;
import com.mapbox.navigation.core.internal.RouteProgressData;
import com.mapbox.navigation.core.internal.utils.CoroutineUtils;
import com.mapbox.navigation.core.utils.Delayer;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.Time;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 :2\u00020\u0001:\u0001:BA\b\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b3\u00104BA\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u00108\u001a\u000207¢\u0006\u0004\b3\u00109J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ8\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)R4\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006;"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/PlannedRouteRefreshController;", "", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", MapExtensionsKt.ROUTES_SOURCE, "", "shouldResume", "", "scheduleNewUpdate", "(Ljava/util/List;Z)V", "shouldNotifyOnStart", "scheduleUpdateRetry", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "attemptBlock", "postAttempt", "(ZLkotlin/jvm/functions/Function1;)V", "executePlannedRefresh", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startRoutesRefreshing", "(Ljava/util/List;)V", "pause", "()V", "resume", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherExecutor;", "routeRefresherExecutor", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherExecutor;", "Lcom/mapbox/navigation/core/utils/Delayer;", "delayer", "Lcom/mapbox/navigation/core/utils/Delayer;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;", "stateHolder", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherListener;", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefreshAttemptListener;", "attemptListener", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefreshAttemptListener;", "Lkotlinx/coroutines/n0;", "parentScope", "Lkotlinx/coroutines/n0;", "Lcom/mapbox/navigation/core/routerefresh/RetryRouteRefreshStrategy;", "retryStrategy", "Lcom/mapbox/navigation/core/routerefresh/RetryRouteRefreshStrategy;", "plannedRefreshScope", "<set-?>", "routesToRefresh", "Ljava/util/List;", "getRoutesToRefresh", "()Ljava/util/List;", "<init>", "(Lcom/mapbox/navigation/core/routerefresh/RouteRefresherExecutor;Lcom/mapbox/navigation/core/utils/Delayer;Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;Lcom/mapbox/navigation/core/routerefresh/RouteRefresherListener;Lcom/mapbox/navigation/core/routerefresh/RoutesRefreshAttemptListener;Lkotlinx/coroutines/n0;Lcom/mapbox/navigation/core/routerefresh/RetryRouteRefreshStrategy;)V", "Lcom/mapbox/navigation/base/route/RouteRefreshOptions;", "routeRefreshOptions", "Lcom/mapbox/navigation/utils/internal/Time;", "timeProvider", "(Lcom/mapbox/navigation/core/routerefresh/RouteRefresherExecutor;Lcom/mapbox/navigation/base/route/RouteRefreshOptions;Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;Lkotlinx/coroutines/n0;Lcom/mapbox/navigation/core/routerefresh/RouteRefresherListener;Lcom/mapbox/navigation/core/routerefresh/RoutesRefreshAttemptListener;Lcom/mapbox/navigation/utils/internal/Time;)V", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class PlannedRouteRefreshController {
    public static final int MAX_RETRY_COUNT = 2;

    @NotNull
    private final RoutesRefreshAttemptListener attemptListener;

    @NotNull
    private final Delayer delayer;

    @NotNull
    private final RouteRefresherListener listener;

    @NotNull
    private final n0 parentScope;

    @Nullable
    private n0 plannedRefreshScope;

    @NotNull
    private final RetryRouteRefreshStrategy retryStrategy;

    @NotNull
    private final RouteRefresherExecutor routeRefresherExecutor;

    @Nullable
    private List<NavigationRoute> routesToRefresh;

    @NotNull
    private final RouteRefreshStateHolder stateHolder;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.PlannedRouteRefreshController$executePlannedRefresh$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.PlannedRouteRefreshController", f = "PlannedRouteRefreshController.kt", i = {0, 0}, l = {139}, m = "executePlannedRefresh", n = {"this", MapExtensionsKt.ROUTES_SOURCE}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return PlannedRouteRefreshController.this.executePlannedRefresh(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.PlannedRouteRefreshController$postAttempt$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.PlannedRouteRefreshController$postAttempt$1", f = "PlannedRouteRefreshController.kt", i = {}, l = {123, 125, 127}, m = "invokeSuspend", n = {}, s = {})
    static final class C07751 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $attemptBlock;
        final /* synthetic */ boolean $shouldResume;
        int label;
        final /* synthetic */ PlannedRouteRefreshController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C07751(boolean z6, PlannedRouteRefreshController plannedRouteRefreshController, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C07751> continuation) {
            super(2, continuation);
            this.$shouldResume = z6;
            this.this$0 = plannedRouteRefreshController;
            this.$attemptBlock = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07751(this.$shouldResume, this.this$0, this.$attemptBlock, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            try {
                if (i7 != 0) {
                    if (i7 == 1 || i7 == 2) {
                        ResultKt.b(obj);
                    } else {
                        if (i7 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                    return Unit.f48771a;
                }
                ResultKt.b(obj);
                if (this.$shouldResume) {
                    Delayer delayer = this.this$0.delayer;
                    this.label = 1;
                    if (delayer.resumeDelay(this) == objC) {
                        return objC;
                    }
                } else {
                    Delayer delayer2 = this.this$0.delayer;
                    this.label = 2;
                    if (delayer2.delay(this) == objC) {
                        return objC;
                    }
                }
                Function1<Continuation<? super Unit>, Object> function1 = this.$attemptBlock;
                this.label = 3;
                if (function1.invoke(this) == objC) {
                    return objC;
                }
                return Unit.f48771a;
            } catch (CancellationException e7) {
                this.this$0.stateHolder.onCancel();
                throw e7;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C07751) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.PlannedRouteRefreshController$scheduleNewUpdate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.PlannedRouteRefreshController$scheduleNewUpdate$1", f = "PlannedRouteRefreshController.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    static final class C07761 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ List<NavigationRoute> $routes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07761(List<NavigationRoute> list, Continuation<? super C07761> continuation) {
            super(1, continuation);
            this.$routes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PlannedRouteRefreshController.this.new C07761(this.$routes, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                PlannedRouteRefreshController plannedRouteRefreshController = PlannedRouteRefreshController.this;
                List<NavigationRoute> list = this.$routes;
                this.label = 1;
                if (plannedRouteRefreshController.executePlannedRefresh(list, true, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            return ((C07761) create(continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.PlannedRouteRefreshController$scheduleUpdateRetry$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.PlannedRouteRefreshController$scheduleUpdateRetry$1", f = "PlannedRouteRefreshController.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
    static final class C07771 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ List<NavigationRoute> $routes;
        final /* synthetic */ boolean $shouldNotifyOnStart;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07771(List<NavigationRoute> list, boolean z6, Continuation<? super C07771> continuation) {
            super(1, continuation);
            this.$routes = list;
            this.$shouldNotifyOnStart = z6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PlannedRouteRefreshController.this.new C07771(this.$routes, this.$shouldNotifyOnStart, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                PlannedRouteRefreshController.this.retryStrategy.onNextAttempt();
                PlannedRouteRefreshController plannedRouteRefreshController = PlannedRouteRefreshController.this;
                List<NavigationRoute> list = this.$routes;
                boolean z6 = this.$shouldNotifyOnStart;
                this.label = 1;
                if (plannedRouteRefreshController.executePlannedRefresh(list, z6, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            return ((C07771) create(continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    @VisibleForTesting
    public PlannedRouteRefreshController(@NotNull RouteRefresherExecutor routeRefresherExecutor, @NotNull Delayer delayer, @NotNull RouteRefreshStateHolder stateHolder, @NotNull RouteRefresherListener listener, @NotNull RoutesRefreshAttemptListener attemptListener, @NotNull n0 parentScope, @NotNull RetryRouteRefreshStrategy retryStrategy) {
        Intrinsics.j(routeRefresherExecutor, "routeRefresherExecutor");
        Intrinsics.j(delayer, "delayer");
        Intrinsics.j(stateHolder, "stateHolder");
        Intrinsics.j(listener, "listener");
        Intrinsics.j(attemptListener, "attemptListener");
        Intrinsics.j(parentScope, "parentScope");
        Intrinsics.j(retryStrategy, "retryStrategy");
        this.routeRefresherExecutor = routeRefresherExecutor;
        this.delayer = delayer;
        this.stateHolder = stateHolder;
        this.listener = listener;
        this.attemptListener = attemptListener;
        this.parentScope = parentScope;
        this.retryStrategy = retryStrategy;
        this.plannedRefreshScope = CoroutineUtils.INSTANCE.createChildScope(parentScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executePlannedRefresh(List<NavigationRoute> list, final boolean z6, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        PlannedRouteRefreshController plannedRouteRefreshController;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objExecuteRoutesRefresh = anonymousClass1.result;
        Object objC = a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objExecuteRoutesRefresh);
            RouteRefresherExecutor routeRefresherExecutor = this.routeRefresherExecutor;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.core.routerefresh.PlannedRouteRefreshController$executePlannedRefresh$routeRefresherResult$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2037invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2037invoke() {
                    if (z6) {
                        this.stateHolder.onStarted();
                    }
                }
            };
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = list;
            anonymousClass1.label = 1;
            objExecuteRoutesRefresh = routeRefresherExecutor.executeRoutesRefresh(list, function0, anonymousClass1);
            if (objExecuteRoutesRefresh == objC) {
                return objC;
            }
            plannedRouteRefreshController = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) anonymousClass1.L$1;
            plannedRouteRefreshController = (PlannedRouteRefreshController) anonymousClass1.L$0;
            ResultKt.b(objExecuteRoutesRefresh);
        }
        RoutesRefresherExecutorResult routesRefresherExecutorResult = (RoutesRefresherExecutorResult) objExecuteRoutesRefresh;
        if (routesRefresherExecutorResult instanceof RoutesRefresherExecutorResult.ReplacedByNewer) {
            LoggerProviderKt.logW("Planned route refresh error: request is skipped as a newer one is available", RouteRefreshLog.LOG_CATEGORY);
        } else if (routesRefresherExecutorResult instanceof RoutesRefresherExecutorResult.Finished) {
            RoutesRefresherExecutorResult.Finished finished = (RoutesRefresherExecutorResult.Finished) routesRefresherExecutorResult;
            plannedRouteRefreshController.attemptListener.onRoutesRefreshAttemptFinished(finished.getValue());
            if (finished.getValue().anySuccess()) {
                plannedRouteRefreshController.stateHolder.onSuccess();
                plannedRouteRefreshController.listener.onRoutesRefreshed(finished.getValue());
                List listE = e.e(finished.getValue().getPrimaryRouteRefresherResult().getRoute());
                List<RouteRefresherResult<RouteProgressData>> alternativesRouteRefresherResults = finished.getValue().getAlternativesRouteRefresherResults();
                ArrayList arrayList = new ArrayList(g.v(alternativesRouteRefresherResults, 10));
                Iterator<T> it = alternativesRouteRefresherResults.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RouteRefresherResult) it.next()).getRoute());
                }
                List<NavigationRoute> listA0 = CollectionsKt___CollectionsKt.A0(listE, arrayList);
                plannedRouteRefreshController.routesToRefresh = listA0;
                plannedRouteRefreshController.scheduleNewUpdate(listA0, false);
            } else if (finished.getValue().anyRequestFailed() && plannedRouteRefreshController.retryStrategy.shouldRetry()) {
                plannedRouteRefreshController.scheduleUpdateRetry(list, false);
            } else {
                plannedRouteRefreshController.stateHolder.onFailure(null);
                plannedRouteRefreshController.listener.onRoutesRefreshed(finished.getValue());
                plannedRouteRefreshController.scheduleNewUpdate(list, false);
            }
        }
        return Unit.f48771a;
    }

    private final void postAttempt(boolean shouldResume, Function1<? super Continuation<? super Unit>, ? extends Object> attemptBlock) {
        n0 n0Var = this.plannedRefreshScope;
        if (n0Var == null) {
            return;
        }
        l.d(n0Var, null, null, new C07751(shouldResume, this, attemptBlock, null), 3, null);
    }

    private final void scheduleNewUpdate(List<NavigationRoute> routes, boolean shouldResume) {
        this.retryStrategy.reset();
        postAttempt(shouldResume, new C07761(routes, null));
    }

    private final void scheduleUpdateRetry(List<NavigationRoute> routes, boolean shouldNotifyOnStart) {
        postAttempt(false, new C07771(routes, shouldNotifyOnStart, null));
    }

    @Nullable
    public final List<NavigationRoute> getRoutesToRefresh() {
        return this.routesToRefresh;
    }

    public final void pause() {
        LoggerProviderKt.logI("Pausing refreshes", RouteRefreshLog.LOG_CATEGORY);
        n0 n0Var = this.plannedRefreshScope;
        if (n0Var != null) {
            o0.d(n0Var, null, 1, null);
        }
        this.plannedRefreshScope = null;
    }

    public final void resume() {
        LoggerProviderKt.logI("Resuming refreshes", RouteRefreshLog.LOG_CATEGORY);
        if (this.plannedRefreshScope == null) {
            this.plannedRefreshScope = CoroutineUtils.INSTANCE.createChildScope(this.parentScope);
            List<NavigationRoute> list = this.routesToRefresh;
            if (list != null && this.retryStrategy.shouldRetry()) {
                scheduleUpdateRetry(list, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    public final void startRoutesRefreshing(@NotNull List<NavigationRoute> routes) {
        Intrinsics.j(routes, "routes");
        n0 n0Var = this.plannedRefreshScope;
        boolean z6 = true;
        if (n0Var != null) {
            if (n0Var != null) {
                o0.d(n0Var, null, 1, null);
            }
            this.plannedRefreshScope = CoroutineUtils.INSTANCE.createChildScope(this.parentScope);
        }
        if (routes.isEmpty()) {
            this.routesToRefresh = null;
            LoggerProviderKt.logI("Routes are empty, nothing to refresh", RouteRefreshLog.LOG_CATEGORY);
            this.stateHolder.reset();
            return;
        }
        List<NavigationRoute> list = routes;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(RouteRefreshValidator.INSTANCE.validateRoute((NavigationRoute) it.next()));
        }
        int i7 = 0;
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((RouteRefreshValidator.RouteValidationResult) it2.next()) instanceof RouteRefreshValidator.RouteValidationResult.Valid) {
                    List<NavigationRoute> list2 = this.routesToRefresh;
                    if (list2 == null) {
                        z6 = false;
                    } else {
                        List<NavigationRoute> list3 = list2;
                        if ((list3 instanceof Collection) && list3.isEmpty()) {
                            z6 = false;
                        } else {
                            for (NavigationRoute navigationRoute : list3) {
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator<T> it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        if (Intrinsics.e(navigationRoute.getId(), ((NavigationRoute) it3.next()).getId())) {
                                        }
                                    }
                                }
                            }
                            z6 = false;
                        }
                    }
                    this.routesToRefresh = routes;
                    scheduleNewUpdate(routes, z6);
                    return;
                }
            }
        }
        this.routesToRefresh = null;
        RouteRefreshValidator routeRefreshValidator = RouteRefreshValidator.INSTANCE;
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        for (Object obj : arrayList) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            arrayList2.add(TuplesKt.a((RouteRefreshValidator.RouteValidationResult) obj, routes.get(i7)));
            i7 = i8;
        }
        String strS = Intrinsics.s("No routes which could be refreshed. ", routeRefreshValidator.joinValidationErrorMessages(arrayList2));
        LoggerProviderKt.logI(strS, RouteRefreshLog.LOG_CATEGORY);
        this.stateHolder.onStarted();
        this.stateHolder.onFailure(strS);
        this.stateHolder.reset();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlannedRouteRefreshController(@NotNull RouteRefresherExecutor routeRefresherExecutor, @NotNull RouteRefreshOptions routeRefreshOptions, @NotNull RouteRefreshStateHolder stateHolder, @NotNull n0 parentScope, @NotNull RouteRefresherListener listener, @NotNull RoutesRefreshAttemptListener attemptListener, @NotNull Time timeProvider) {
        this(routeRefresherExecutor, new Delayer(routeRefreshOptions.getIntervalMillis(), timeProvider), stateHolder, listener, attemptListener, parentScope, new RetryRouteRefreshStrategy(2));
        Intrinsics.j(routeRefresherExecutor, "routeRefresherExecutor");
        Intrinsics.j(routeRefreshOptions, "routeRefreshOptions");
        Intrinsics.j(stateHolder, "stateHolder");
        Intrinsics.j(parentScope, "parentScope");
        Intrinsics.j(listener, "listener");
        Intrinsics.j(attemptListener, "attemptListener");
        Intrinsics.j(timeProvider, "timeProvider");
    }
}
