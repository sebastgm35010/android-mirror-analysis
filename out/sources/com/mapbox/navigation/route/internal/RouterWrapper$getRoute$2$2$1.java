package com.mapbox.navigation.route.internal;

import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.base.internal.route.RetryableThrowable;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.route.NavigationRouterCallback;
import com.mapbox.navigation.base.route.RouterFailure;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigator.RouterError;
import com.mapbox.navigator.RouterErrorType;
import com.mapbox.navigator.RouterOrigin;
import java.net.URL;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.route.internal.RouterWrapper$getRoute$2$2$1", f = "RouterWrapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RouterWrapper$getRoute$2$2$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationRouterCallback $callback;
    final /* synthetic */ RouterError $it;
    final /* synthetic */ RouterOrigin $origin;
    final /* synthetic */ RouteOptions $routeOptions;
    final /* synthetic */ URL $urlWithoutToken;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RouterWrapper$getRoute$2$2$1(RouterError routerError, RouteOptions routeOptions, RouterOrigin routerOrigin, NavigationRouterCallback navigationRouterCallback, URL url, Continuation<? super RouterWrapper$getRoute$2$2$1> continuation) {
        super(2, continuation);
        this.$it = routerError;
        this.$routeOptions = routeOptions;
        this.$origin = routerOrigin;
        this.$callback = navigationRouterCallback;
        this.$urlWithoutToken = url;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RouterWrapper$getRoute$2$2$1(this.$it, this.$routeOptions, this.$origin, this.$callback, this.$urlWithoutToken, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        if (this.$it.getType() == RouterErrorType.REQUEST_CANCELLED) {
            LoggerProviderKt.logI(kotlin.text.f.f("\n                                        Route request cancelled:\n                                        " + this.$routeOptions + "\n                                        " + this.$origin + "\n                                    "), "RouterWrapper");
            NavigationRouterCallback navigationRouterCallback = this.$callback;
            RouteOptions routeOptions = this.$routeOptions;
            RouterOrigin origin = this.$origin;
            Intrinsics.i(origin, "origin");
            navigationRouterCallback.onCanceled(routeOptions, RouterExKt.mapToSdkRouteOrigin(origin));
        } else {
            boolean zContains = kotlin.collections.e.e(RouterErrorType.NETWORK_ERROR).contains(this.$it.getType());
            URL url = this.$urlWithoutToken;
            RouterOrigin origin2 = this.$origin;
            Intrinsics.i(origin2, "origin");
            com.mapbox.navigation.base.route.RouterOrigin routerOriginMapToSdkRouteOrigin = RouterExKt.mapToSdkRouteOrigin(origin2);
            String message = this.$it.getMessage();
            Intrinsics.i(message, "it.message");
            List<RouterFailure> listE = kotlin.collections.e.e(new RouterFailure(url, routerOriginMapToSdkRouteOrigin, message, Boxing.d(this.$it.getCode()), zContains ? new RetryableThrowable() : null));
            LoggerProviderKt.logW(kotlin.text.f.f("\n                                        Route request failed with:\n                                        " + listE + "\n                                    "), "RouterWrapper");
            this.$callback.onFailure(listE, this.$routeOptions);
        }
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((RouterWrapper$getRoute$2$2$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
