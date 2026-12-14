package com.mapbox.navigation.core.routealternatives;

import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouterOrigin;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.OnlineRouteAlternativesSwitchKt$requestOnlineRouteWithRetryOrNull$2$navigationRoutes$1", f = "OnlineRouteAlternativesSwitch.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OnlineRouteAlternativesSwitchKt$requestOnlineRouteWithRetryOrNull$2$navigationRoutes$1 extends SuspendLambda implements Function2<n0, Continuation<? super List<? extends NavigationRoute>>, Object> {
    final /* synthetic */ RouteOptions $newRouteOptions;
    final /* synthetic */ DirectionsRequestResult $routeRequestResult;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnlineRouteAlternativesSwitchKt$requestOnlineRouteWithRetryOrNull$2$navigationRoutes$1(DirectionsRequestResult directionsRequestResult, RouteOptions routeOptions, Continuation<? super OnlineRouteAlternativesSwitchKt$requestOnlineRouteWithRetryOrNull$2$navigationRoutes$1> continuation) {
        super(2, continuation);
        this.$routeRequestResult = directionsRequestResult;
        this.$newRouteOptions = routeOptions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OnlineRouteAlternativesSwitchKt$requestOnlineRouteWithRetryOrNull$2$navigationRoutes$1(this.$routeRequestResult, this.$newRouteOptions, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        return NavigationRoute.INSTANCE.create(((DirectionsRequestResult.SuccessfulResponse) this.$routeRequestResult).getBody(), this.$newRouteOptions, RouterOrigin.Offboard.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<NavigationRoute>> continuation) {
        return ((OnlineRouteAlternativesSwitchKt$requestOnlineRouteWithRetryOrNull$2$navigationRoutes$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
