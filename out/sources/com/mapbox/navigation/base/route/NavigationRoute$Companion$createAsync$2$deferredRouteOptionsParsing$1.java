package com.mapbox.navigation.base.route;

import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import java.net.URL;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/api/directions/v5/models/RouteOptions;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.base.route.NavigationRoute$Companion$createAsync$2$deferredRouteOptionsParsing$1", f = "NavigationRoute.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class NavigationRoute$Companion$createAsync$2$deferredRouteOptionsParsing$1 extends SuspendLambda implements Function2<n0, Continuation<? super RouteOptions>, Object> {
    final /* synthetic */ String $routeRequestUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NavigationRoute$Companion$createAsync$2$deferredRouteOptionsParsing$1(String str, Continuation<? super NavigationRoute$Companion$createAsync$2$deferredRouteOptionsParsing$1> continuation) {
        super(2, continuation);
        this.$routeRequestUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NavigationRoute$Companion$createAsync$2$deferredRouteOptionsParsing$1(this.$routeRequestUrl, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        RouteOptions routeOptionsFromUrl = RouteOptions.fromUrl(new URL(this.$routeRequestUrl));
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            LoggerProviderKt.logD(Intrinsics.s("parsed request url to RouteOptions: ", routeOptionsFromUrl.toUrl("***")), "NavigationRoute");
        }
        return routeOptionsFromUrl;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super RouteOptions> continuation) {
        return ((NavigationRoute$Companion$createAsync$2$deferredRouteOptionsParsing$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
