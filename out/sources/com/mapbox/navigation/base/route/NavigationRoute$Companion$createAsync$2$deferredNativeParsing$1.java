package com.mapbox.navigation.base.route;

import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.internal.SDKRouteParser;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigator.RouteInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/bindgen/Expected;", "", "", "Lcom/mapbox/navigator/RouteInterface;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/bindgen/Expected;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.base.route.NavigationRoute$Companion$createAsync$2$deferredNativeParsing$1", f = "NavigationRoute.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class NavigationRoute$Companion$createAsync$2$deferredNativeParsing$1 extends SuspendLambda implements Function2<n0, Continuation<? super Expected<String, List<? extends RouteInterface>>>, Object> {
    final /* synthetic */ DataRef $directionsResponseJson;
    final /* synthetic */ SDKRouteParser $routeParser;
    final /* synthetic */ String $routeRequestUrl;
    final /* synthetic */ RouterOrigin $routerOrigin;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NavigationRoute$Companion$createAsync$2$deferredNativeParsing$1(SDKRouteParser sDKRouteParser, DataRef dataRef, String str, RouterOrigin routerOrigin, Continuation<? super NavigationRoute$Companion$createAsync$2$deferredNativeParsing$1> continuation) {
        super(2, continuation);
        this.$routeParser = sDKRouteParser;
        this.$directionsResponseJson = dataRef;
        this.$routeRequestUrl = str;
        this.$routerOrigin = routerOrigin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NavigationRoute$Companion$createAsync$2$deferredNativeParsing$1(this.$routeParser, this.$directionsResponseJson, this.$routeRequestUrl, this.$routerOrigin, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        RouteInterface routeInterface;
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        Expected<String, List<RouteInterface>> directionsResponse = this.$routeParser.parseDirectionsResponse(this.$directionsResponseJson, this.$routeRequestUrl, this.$routerOrigin);
        List<RouteInterface> value = directionsResponse.getValue();
        String responseUuid = null;
        if (value != null && (routeInterface = (RouteInterface) CollectionsKt___CollectionsKt.i0(value)) != null) {
            responseUuid = routeInterface.getResponseUuid();
        }
        LoggerProviderKt.logD(Intrinsics.s("parsed directions response to RouteInterface for ", responseUuid), "NavigationRoute");
        return directionsResponse;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Expected<String, List<RouteInterface>>> continuation) {
        return ((NavigationRoute$Companion$createAsync$2$deferredNativeParsing$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
