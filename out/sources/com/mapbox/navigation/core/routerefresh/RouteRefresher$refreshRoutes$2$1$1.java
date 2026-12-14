package com.mapbox.navigation.core.routerefresh;

import android.util.Log;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.internal.RouteProgressData;
import com.mapbox.navigation.core.internal.utils.CoroutineUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.RouteRefresher$refreshRoutes$2$1$1", f = "RouteRefresher.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
final class RouteRefresher$refreshRoutes$2$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super RouteRefresherResult<RouteProgressData>>, Object> {
    final /* synthetic */ Pair<NavigationRoute, RouteProgressData> $routeData;
    final /* synthetic */ long $timeout;
    int label;
    final /* synthetic */ RouteRefresher this$0;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.routerefresh.RouteRefresher$refreshRoutes$2$1$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResult;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.routerefresh.RouteRefresher$refreshRoutes$2$1$1$1", f = "RouteRefresher.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super RouteRefresherResult<RouteProgressData>>, Object> {
        final /* synthetic */ Pair<NavigationRoute, RouteProgressData> $routeData;
        final /* synthetic */ RouteProgressData $routeProgressData;
        int label;
        final /* synthetic */ RouteRefresher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RouteProgressData routeProgressData, RouteRefresher routeRefresher, Pair<NavigationRoute, RouteProgressData> pair, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$routeProgressData = routeProgressData;
            this.this$0 = routeRefresher;
            this.$routeData = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$routeProgressData, this.this$0, this.$routeData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                if (this.$routeProgressData == null) {
                    Log.w(RouteRefreshLog.LOG_CATEGORY, "Can't refresh route " + ((NavigationRoute) this.$routeData.h()).getId() + ": no route progress data for it");
                    return new RouteRefresherResult((NavigationRoute) this.$routeData.h(), this.$routeProgressData, RouteRefresherStatus.FAILURE);
                }
                RouteRefresher routeRefresher = this.this$0;
                NavigationRoute navigationRoute = (NavigationRoute) this.$routeData.h();
                RouteProgressData routeProgressData = this.$routeProgressData;
                this.label = 1;
                obj = routeRefresher.refreshRoute(navigationRoute, routeProgressData, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return (RouteRefresherResult) obj;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super RouteRefresherResult<RouteProgressData>> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RouteRefresher$refreshRoutes$2$1$1(Pair<NavigationRoute, RouteProgressData> pair, long j7, RouteRefresher routeRefresher, Continuation<? super RouteRefresher$refreshRoutes$2$1$1> continuation) {
        super(2, continuation);
        this.$routeData = pair;
        this.$timeout = j7;
        this.this$0 = routeRefresher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RouteRefresher$refreshRoutes$2$1$1(this.$routeData, this.$timeout, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            RouteProgressData routeProgressData = (RouteProgressData) this.$routeData.i();
            RouteRefresherResult routeRefresherResult = new RouteRefresherResult((NavigationRoute) this.$routeData.h(), routeProgressData, RouteRefresherStatus.FAILURE);
            CoroutineUtils coroutineUtils = CoroutineUtils.INSTANCE;
            long j7 = this.$timeout;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(routeProgressData, this.this$0, this.$routeData, null);
            this.label = 1;
            obj = coroutineUtils.withTimeoutOrDefault(j7, routeRefresherResult, anonymousClass1, this);
            if (obj == objC) {
                return objC;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super RouteRefresherResult<RouteProgressData>> continuation) {
        return ((RouteRefresher$refreshRoutes$2$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
