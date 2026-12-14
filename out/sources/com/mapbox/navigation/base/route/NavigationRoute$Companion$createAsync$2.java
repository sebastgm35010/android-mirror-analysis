package com.mapbox.navigation.base.route;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.internal.SDKRouteParser;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.ThreadController;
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
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.base.route.NavigationRoute$Companion$createAsync$2", f = "NavigationRoute.kt", i = {0, 0, 1}, l = {239, PsExtractor.VIDEO_STREAM_MASK, 241}, m = "invokeSuspend", n = {"deferredResponseParsing", "deferredRouteOptionsParsing", "deferredRouteOptionsParsing"}, s = {"L$0", "L$1", "L$0"})
final class NavigationRoute$Companion$createAsync$2 extends SuspendLambda implements Function2<n0, Continuation<? super List<? extends NavigationRoute>>, Object> {
    final /* synthetic */ DataRef $directionsResponseJson;
    final /* synthetic */ boolean $optimiseMemory;
    final /* synthetic */ Long $responseTimeElapsedSeconds;
    final /* synthetic */ SDKRouteParser $routeParser;
    final /* synthetic */ String $routeRequestUrl;
    final /* synthetic */ RouterOrigin $routerOrigin;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NavigationRoute$Companion$createAsync$2(Long l6, boolean z6, DataRef dataRef, SDKRouteParser sDKRouteParser, String str, RouterOrigin routerOrigin, Continuation<? super NavigationRoute$Companion$createAsync$2> continuation) {
        super(2, continuation);
        this.$responseTimeElapsedSeconds = l6;
        this.$optimiseMemory = z6;
        this.$directionsResponseJson = dataRef;
        this.$routeParser = sDKRouteParser;
        this.$routeRequestUrl = str;
        this.$routerOrigin = routerOrigin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        NavigationRoute$Companion$createAsync$2 navigationRoute$Companion$createAsync$2 = new NavigationRoute$Companion$createAsync$2(this.$responseTimeElapsedSeconds, this.$optimiseMemory, this.$directionsResponseJson, this.$routeParser, this.$routeRequestUrl, this.$routerOrigin, continuation);
        navigationRoute$Companion$createAsync$2.L$0 = obj;
        return navigationRoute$Companion$createAsync$2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:27:0x0104  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        u0 u0VarB;
        Object objC;
        u0 u0Var;
        NavigationRoute.Companion companion;
        Object objC2;
        NavigationRoute.Companion companion2;
        Expected expected;
        DirectionsResponse directionsResponse;
        Object objC3;
        Expected expected2;
        DirectionsResponse directionsResponse2;
        NavigationRoute.Companion companion3;
        Object objC4 = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 != 0) {
            if (i7 == 1) {
                companion = (NavigationRoute.Companion) this.L$2;
                u0 u0Var2 = (u0) this.L$1;
                u0 u0Var3 = (u0) this.L$0;
                ResultKt.b(obj);
                u0VarB = u0Var3;
                u0Var = u0Var2;
                objC = obj;
            } else if (i7 == 2) {
                expected = (Expected) this.L$2;
                NavigationRoute.Companion companion4 = (NavigationRoute.Companion) this.L$1;
                u0 u0Var4 = (u0) this.L$0;
                ResultKt.b(obj);
                u0Var = u0Var4;
                companion2 = companion4;
                objC2 = obj;
                directionsResponse = (DirectionsResponse) objC2;
                this.L$0 = companion2;
                this.L$1 = expected;
                this.L$2 = directionsResponse;
                this.label = 3;
                objC3 = u0Var.c(this);
                if (objC3 == objC4) {
                    return objC4;
                }
                expected2 = expected;
                directionsResponse2 = directionsResponse;
                companion3 = companion2;
            } else {
                if (i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                DirectionsResponse directionsResponse3 = (DirectionsResponse) this.L$2;
                Expected expected3 = (Expected) this.L$1;
                NavigationRoute.Companion companion5 = (NavigationRoute.Companion) this.L$0;
                ResultKt.b(obj);
                directionsResponse2 = directionsResponse3;
                expected2 = expected3;
                companion3 = companion5;
                objC3 = obj;
            }
            Intrinsics.i(objC3, "deferredRouteOptionsParsing.await()");
            List listCreate = companion3.create(expected2, directionsResponse2, (RouteOptions) objC3, this.$responseTimeElapsedSeconds, this.$optimiseMemory);
            NavigationRoute navigationRoute = (NavigationRoute) CollectionsKt___CollectionsKt.i0(listCreate);
            LoggerProviderKt.logD(Intrinsics.s("NavigationRoute.createAsync finished for ", navigationRoute != null ? navigationRoute.getDirectionsResponse().uuid() : null), "NavigationRoute");
            return listCreate;
        }
        ResultKt.b(obj);
        n0 n0Var = (n0) this.L$0;
        ThreadController.Companion companion6 = ThreadController.INSTANCE;
        u0VarB = l.b(n0Var, companion6.getDefaultDispatcher(), null, new NavigationRoute$Companion$createAsync$2$deferredResponseParsing$1(this.$directionsResponseJson, null), 2, null);
        u0 u0VarB2 = l.b(n0Var, companion6.getDefaultDispatcher(), null, new NavigationRoute$Companion$createAsync$2$deferredNativeParsing$1(this.$routeParser, this.$directionsResponseJson, this.$routeRequestUrl, this.$routerOrigin, null), 2, null);
        u0 u0VarB3 = l.b(n0Var, companion6.getDefaultDispatcher(), null, new NavigationRoute$Companion$createAsync$2$deferredRouteOptionsParsing$1(this.$routeRequestUrl, null), 2, null);
        NavigationRoute.Companion companion7 = NavigationRoute.INSTANCE;
        this.L$0 = u0VarB;
        this.L$1 = u0VarB3;
        this.L$2 = companion7;
        this.label = 1;
        objC = u0VarB2.c(this);
        if (objC == objC4) {
            return objC4;
        }
        u0Var = u0VarB3;
        companion = companion7;
        Expected expected4 = (Expected) objC;
        this.L$0 = u0Var;
        this.L$1 = companion;
        this.L$2 = expected4;
        this.label = 2;
        objC2 = u0VarB.c(this);
        if (objC2 == objC4) {
            return objC4;
        }
        companion2 = companion;
        expected = expected4;
        directionsResponse = (DirectionsResponse) objC2;
        this.L$0 = companion2;
        this.L$1 = expected;
        this.L$2 = directionsResponse;
        this.label = 3;
        objC3 = u0Var.c(this);
        if (objC3 == objC4) {
            return objC4;
        }
        expected2 = expected;
        directionsResponse2 = directionsResponse;
        companion3 = companion2;
        Intrinsics.i(objC3, "deferredRouteOptionsParsing.await()");
        List listCreate2 = companion3.create(expected2, directionsResponse2, (RouteOptions) objC3, this.$responseTimeElapsedSeconds, this.$optimiseMemory);
        NavigationRoute navigationRoute2 = (NavigationRoute) CollectionsKt___CollectionsKt.i0(listCreate2);
        LoggerProviderKt.logD(Intrinsics.s("NavigationRoute.createAsync finished for ", navigationRoute2 != null ? navigationRoute2.getDirectionsResponse().uuid() : null), "NavigationRoute");
        return listCreate2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<NavigationRoute>> continuation) {
        return ((NavigationRoute$Companion$createAsync$2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
