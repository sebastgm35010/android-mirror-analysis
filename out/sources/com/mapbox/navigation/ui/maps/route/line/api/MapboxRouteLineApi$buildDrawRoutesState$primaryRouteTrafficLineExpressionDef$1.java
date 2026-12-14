package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.line.model.InactiveRouteColors;
import com.mapbox.navigation.ui.maps.route.line.model.RouteFeatureData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionData;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/maps/extension/style/expressions/generated/Expression;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$buildDrawRoutesState$primaryRouteTrafficLineExpressionDef$1", f = "MapboxRouteLineApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxRouteLineApi$buildDrawRoutesState$primaryRouteTrafficLineExpressionDef$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Expression>, Object> {
    final /* synthetic */ int $legIndex;
    final /* synthetic */ RouteFeatureData $primaryRoute;
    final /* synthetic */ double $vanishingPointOffset;
    int label;
    final /* synthetic */ MapboxRouteLineApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxRouteLineApi$buildDrawRoutesState$primaryRouteTrafficLineExpressionDef$1(RouteFeatureData routeFeatureData, MapboxRouteLineApi mapboxRouteLineApi, double d7, int i7, Continuation<? super MapboxRouteLineApi$buildDrawRoutesState$primaryRouteTrafficLineExpressionDef$1> continuation) {
        super(2, continuation);
        this.$primaryRoute = routeFeatureData;
        this.this$0 = mapboxRouteLineApi;
        this.$vanishingPointOffset = d7;
        this.$legIndex = i7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxRouteLineApi$buildDrawRoutesState$primaryRouteTrafficLineExpressionDef$1(this.$primaryRoute, this.this$0, this.$vanishingPointOffset, this.$legIndex, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        NavigationRoute route;
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        RouteFeatureData routeFeatureData = this.$primaryRoute;
        if (routeFeatureData == null || (route = routeFeatureData.getRoute()) == null) {
            return null;
        }
        MapboxRouteLineApi mapboxRouteLineApi = this.this$0;
        double d7 = this.$vanishingPointOffset;
        int i7 = this.$legIndex;
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        List<RouteLineExpressionData> listCalculateRouteLineSegments = mapboxRouteLineUtils.calculateRouteLineSegments(route, mapboxRouteLineApi.trafficBackfillRoadClasses, true, mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources());
        List<RouteLineExpressionData> list = mapboxRouteLineApi.routeLineOptions.getStyleInactiveRouteLegsIndependently() ? (List) mapboxRouteLineApi.getAlternativelyStyleSegmentsNotInLeg$libnavui_maps_release().invoke(Boxing.d(i7), listCalculateRouteLineSegments, new InactiveRouteColors(mapboxRouteLineApi.routeLineOptions)) : listCalculateRouteLineSegments;
        int routeUnknownCongestionColor = mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getRouteUnknownCongestionColor();
        double softGradientTransition = mapboxRouteLineApi.routeLineOptions.getSoftGradientTransition();
        Double dDistance = route.getDirectionsRoute().distance();
        Intrinsics.i(dDistance, "directionsRoute.distance()");
        return mapboxRouteLineUtils.getTrafficLineExpression$libnavui_maps_release(d7, 0, routeUnknownCongestionColor, softGradientTransition / dDistance.doubleValue(), mapboxRouteLineApi.routeLineOptions.getDisplaySoftGradientForTraffic(), list);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Expression> continuation) {
        return ((MapboxRouteLineApi$buildDrawRoutesState$primaryRouteTrafficLineExpressionDef$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
