package com.mapbox.navigation.route.internal;

import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.internal.utils.DirectionsResponseUtilsKt;
import com.mapbox.navigation.base.internal.utils.ParseArguments;
import com.mapbox.navigation.base.internal.utils.RouteParsingManager;
import com.mapbox.navigation.base.internal.utils.RouteResponseInfo;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouterCallback;
import com.mapbox.navigation.base.route.RouterFailure;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigation.utils.internal.Time;
import com.mapbox.navigator.RouterOrigin;
import java.net.URL;
import java.nio.ByteBuffer;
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
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.route.internal.RouterWrapper$getRoute$2$3$1", f = "RouterWrapper.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
final class RouterWrapper$getRoute$2$3$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigationRouterCallback $callback;
    final /* synthetic */ RouterOrigin $origin;
    final /* synthetic */ DataRef $responseBody;
    final /* synthetic */ RouteOptions $routeOptions;
    final /* synthetic */ String $routeUrl;
    final /* synthetic */ URL $urlWithoutToken;
    int label;
    final /* synthetic */ RouterWrapper this$0;

    /* JADX INFO: renamed from: com.mapbox.navigation.route.internal.RouterWrapper$getRoute$2$3$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "parseArguments", "Lcom/mapbox/navigation/base/internal/utils/ParseArguments;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.route.internal.RouterWrapper$getRoute$2$3$1$1", f = "RouterWrapper.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ParseArguments, Continuation<? super Unit>, Object> {
        final /* synthetic */ NavigationRouterCallback $callback;
        final /* synthetic */ RouterOrigin $origin;
        final /* synthetic */ DataRef $responseBody;
        final /* synthetic */ RouteOptions $routeOptions;
        final /* synthetic */ String $routeUrl;
        final /* synthetic */ URL $urlWithoutToken;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DataRef dataRef, String str, RouterOrigin routerOrigin, NavigationRouterCallback navigationRouterCallback, URL url, RouteOptions routeOptions, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$responseBody = dataRef;
            this.$routeUrl = str;
            this.$origin = routerOrigin;
            this.$callback = navigationRouterCallback;
            this.$urlWithoutToken = url;
            this.$routeOptions = routeOptions;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
        public static final Unit m2069invokeSuspend$lambda0(NavigationRouterCallback navigationRouterCallback, URL url, RouterOrigin origin, RouteOptions routeOptions, Throwable th) {
            Intrinsics.i(origin, "origin");
            navigationRouterCallback.onFailure(kotlin.collections.e.e(new RouterFailure(url, RouterExKt.mapToSdkRouteOrigin(origin), "Failed to parse response", null, th, 8, null)), routeOptions);
            return Unit.f48771a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-1, reason: not valid java name */
        public static final Unit m2070invokeSuspend$lambda1(NavigationRouterCallback navigationRouterCallback, RouterOrigin origin, List routes) {
            DirectionsResponse directionsResponse;
            Intrinsics.i(routes, "routes");
            NavigationRoute navigationRoute = (NavigationRoute) CollectionsKt___CollectionsKt.i0(routes);
            com.mapbox.api.directions.v5.models.Metadata metadata = null;
            if (navigationRoute != null && (directionsResponse = navigationRoute.getDirectionsResponse()) != null) {
                metadata = directionsResponse.metadata();
            }
            LoggerProviderKt.logI(Intrinsics.s("Response metadata: ", metadata), "RouterWrapper");
            Intrinsics.i(origin, "origin");
            navigationRouterCallback.onRoutesReady(routes, RouterExKt.mapToSdkRouteOrigin(origin));
            return Unit.f48771a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$responseBody, this.$routeUrl, this.$origin, this.$callback, this.$urlWithoutToken, this.$routeOptions, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ParseArguments parseArguments, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(parseArguments, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                ParseArguments parseArguments = (ParseArguments) this.L$0;
                long jSeconds = Time.SystemClockImpl.INSTANCE.seconds();
                j0 defaultDispatcher = ThreadController.INSTANCE.getDefaultDispatcher();
                DataRef responseBody = this.$responseBody;
                Intrinsics.i(responseBody, "responseBody");
                String str = this.$routeUrl;
                RouterOrigin origin = this.$origin;
                Intrinsics.i(origin, "origin");
                com.mapbox.navigation.base.route.RouterOrigin routerOriginMapToSdkRouteOrigin = RouterExKt.mapToSdkRouteOrigin(origin);
                this.label = 1;
                obj = DirectionsResponseUtilsKt.parseDirectionsResponse(defaultDispatcher, responseBody, str, routerOriginMapToSdkRouteOrigin, jSeconds, parseArguments, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            final NavigationRouterCallback navigationRouterCallback = this.$callback;
            final URL url = this.$urlWithoutToken;
            final RouterOrigin routerOrigin = this.$origin;
            final RouteOptions routeOptions = this.$routeOptions;
            Expected.Transformer transformer = new Expected.Transformer() { // from class: com.mapbox.navigation.route.internal.g
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj2) {
                    return RouterWrapper$getRoute$2$3$1.AnonymousClass1.m2069invokeSuspend$lambda0(navigationRouterCallback, url, routerOrigin, routeOptions, (Throwable) obj2);
                }
            };
            final NavigationRouterCallback navigationRouterCallback2 = this.$callback;
            final RouterOrigin routerOrigin2 = this.$origin;
            ((Expected) obj).fold(transformer, new Expected.Transformer() { // from class: com.mapbox.navigation.route.internal.h
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj2) {
                    return RouterWrapper$getRoute$2$3$1.AnonymousClass1.m2070invokeSuspend$lambda1(navigationRouterCallback2, routerOrigin2, (List) obj2);
                }
            });
            return Unit.f48771a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RouterWrapper$getRoute$2$3$1(URL url, DataRef dataRef, RouterWrapper routerWrapper, String str, RouterOrigin routerOrigin, NavigationRouterCallback navigationRouterCallback, RouteOptions routeOptions, Continuation<? super RouterWrapper$getRoute$2$3$1> continuation) {
        super(2, continuation);
        this.$urlWithoutToken = url;
        this.$responseBody = dataRef;
        this.this$0 = routerWrapper;
        this.$routeUrl = str;
        this.$origin = routerOrigin;
        this.$callback = navigationRouterCallback;
        this.$routeOptions = routeOptions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RouterWrapper$getRoute$2$3$1(this.$urlWithoutToken, this.$responseBody, this.this$0, this.$routeUrl, this.$origin, this.$callback, this.$routeOptions, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            LoggerProviderKt.logI(Intrinsics.s("processing successful response from router.getRoute for ", this.$urlWithoutToken), "RouterWrapper");
            RouteResponseInfo.Companion companion = RouteResponseInfo.INSTANCE;
            ByteBuffer buffer = this.$responseBody.getBuffer();
            Intrinsics.i(buffer, "responseBody.buffer");
            RouteResponseInfo routeResponseInfoFromResponse = companion.fromResponse(buffer);
            RouteParsingManager routeParsingManager = this.this$0.routeParsingManager;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$responseBody, this.$routeUrl, this.$origin, this.$callback, this.$urlWithoutToken, this.$routeOptions, null);
            this.label = 1;
            if (routeParsingManager.parseRouteResponse(routeResponseInfoFromResponse, anonymousClass1, this) == objC) {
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

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((RouterWrapper$getRoute$2$3$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
