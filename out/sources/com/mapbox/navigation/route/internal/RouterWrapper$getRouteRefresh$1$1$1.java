package com.mapbox.navigation.route.internal;

import com.mapbox.navigation.base.internal.RouteRefreshRequestData;
import com.mapbox.navigation.base.internal.route.NavigationRouteEx;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouterRefreshCallback;
import com.mapbox.navigation.base.route.RouterFactory;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigator.RouterError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.route.internal.RouterWrapper$getRouteRefresh$1$1$1", f = "RouterWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RouterWrapper$getRouteRefresh$1$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationRouterRefreshCallback $callback;
    final /* synthetic */ RouterError $it;
    final /* synthetic */ long $responseTimeElapsedSeconds;
    final /* synthetic */ NavigationRoute $route;
    final /* synthetic */ RouteRefreshRequestData $routeRefreshRequestData;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RouterWrapper$getRouteRefresh$1$1$1(RouterError routerError, RouteRefreshRequestData routeRefreshRequestData, NavigationRouterRefreshCallback navigationRouterRefreshCallback, NavigationRoute navigationRoute, long j7, Continuation<? super RouterWrapper$getRouteRefresh$1$1$1> continuation) {
        super(2, continuation);
        this.$it = routerError;
        this.$routeRefreshRequestData = routeRefreshRequestData;
        this.$callback = navigationRouterRefreshCallback;
        this.$route = navigationRoute;
        this.$responseTimeElapsedSeconds = j7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RouterWrapper$getRouteRefresh$1$1$1(this.$it, this.$routeRefreshRequestData, this.$callback, this.$route, this.$responseTimeElapsedSeconds, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        String strF = kotlin.text.f.f("\n                               Route refresh failed.\n                               message = " + this.$it.getMessage() + "\n                               code = " + this.$it.getCode() + "\n                               type = " + this.$it.getType() + "\n                               requestId = " + this.$it.getRequestId() + "\n                               refreshTTL = " + this.$it.getRefreshTtl() + "\n                               routeRefreshRequestData = " + this.$routeRefreshRequestData + "\n                            ");
        LoggerProviderKt.logW(strF, "RouterWrapper");
        Integer refreshTtl = this.$it.getRefreshTtl();
        if (refreshTtl != null) {
            NavigationRouteEx.updateExpirationTime(this.$route, Boxing.e(((long) refreshTtl.intValue()) + this.$responseTimeElapsedSeconds));
        }
        this.$callback.onFailure(RouterFactory.buildNavigationRouterRefreshError$default(RouterFactory.INSTANCE, "Route refresh failed", new Exception(strF), null, this.$it.getRefreshTtl(), 4, null));
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((RouterWrapper$getRouteRefresh$1$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
