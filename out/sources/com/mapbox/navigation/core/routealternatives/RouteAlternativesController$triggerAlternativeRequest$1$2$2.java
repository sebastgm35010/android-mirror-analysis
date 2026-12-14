package com.mapbox.navigation.core.routealternatives;

import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "alternatives", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "origin", "Lcom/mapbox/navigation/base/route/RouterOrigin;"}, k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "com.mapbox.navigation.core.routealternatives.RouteAlternativesController$triggerAlternativeRequest$1$2$2", f = "RouteAlternativesController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RouteAlternativesController$triggerAlternativeRequest$1$2$2 extends SuspendLambda implements Function3<List<? extends NavigationRoute>, RouterOrigin, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationRouteAlternativesRequestCallback $listener;
    final /* synthetic */ RouteProgress $routeProgress;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RouteAlternativesController$triggerAlternativeRequest$1$2$2(NavigationRouteAlternativesRequestCallback navigationRouteAlternativesRequestCallback, RouteProgress routeProgress, Continuation<? super RouteAlternativesController$triggerAlternativeRequest$1$2$2> continuation) {
        super(3, continuation);
        this.$listener = navigationRouteAlternativesRequestCallback;
        this.$routeProgress = routeProgress;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        List<NavigationRoute> list = (List) this.L$0;
        RouterOrigin routerOrigin = (RouterOrigin) this.L$1;
        NavigationRouteAlternativesRequestCallback navigationRouteAlternativesRequestCallback = this.$listener;
        if (navigationRouteAlternativesRequestCallback != null) {
            navigationRouteAlternativesRequestCallback.onRouteAlternativeRequestFinished(this.$routeProgress, list, routerOrigin);
        }
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function3
    @Nullable
    public final Object invoke(@NotNull List<NavigationRoute> list, @NotNull RouterOrigin routerOrigin, @Nullable Continuation<? super Unit> continuation) {
        RouteAlternativesController$triggerAlternativeRequest$1$2$2 routeAlternativesController$triggerAlternativeRequest$1$2$2 = new RouteAlternativesController$triggerAlternativeRequest$1$2$2(this.$listener, this.$routeProgress, continuation);
        routeAlternativesController$triggerAlternativeRequest$1$2$2.L$0 = list;
        routeAlternativesController$triggerAlternativeRequest$1$2$2.L$1 = routerOrigin;
        return routeAlternativesController$triggerAlternativeRequest$1$2$2.invokeSuspend(Unit.f48771a);
    }
}
