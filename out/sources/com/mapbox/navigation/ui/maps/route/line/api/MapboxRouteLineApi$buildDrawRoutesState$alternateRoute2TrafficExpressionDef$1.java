package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.line.model.RouteFeatureData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineColorResources;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/maps/extension/style/expressions/generated/Expression;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$buildDrawRoutesState$alternateRoute2TrafficExpressionDef$1", f = "MapboxRouteLineApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxRouteLineApi$buildDrawRoutesState$alternateRoute2TrafficExpressionDef$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Expression>, Object> {
    final /* synthetic */ RouteFeatureData $alternativeRoute2;
    final /* synthetic */ Pair<List<RouteFeatureData>, List<RouteFeatureData>> $partitionedRoutes;
    int label;
    final /* synthetic */ MapboxRouteLineApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MapboxRouteLineApi$buildDrawRoutesState$alternateRoute2TrafficExpressionDef$1(Pair<? extends List<RouteFeatureData>, ? extends List<RouteFeatureData>> pair, RouteFeatureData routeFeatureData, MapboxRouteLineApi mapboxRouteLineApi, Continuation<? super MapboxRouteLineApi$buildDrawRoutesState$alternateRoute2TrafficExpressionDef$1> continuation) {
        super(2, continuation);
        this.$partitionedRoutes = pair;
        this.$alternativeRoute2 = routeFeatureData;
        this.this$0 = mapboxRouteLineApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxRouteLineApi$buildDrawRoutesState$alternateRoute2TrafficExpressionDef$1(this.$partitionedRoutes, this.$alternativeRoute2, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        if (((List) this.$partitionedRoutes.i()).size() <= 1) {
            return null;
        }
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        RouteFeatureData routeFeatureData = this.$alternativeRoute2;
        Intrinsics.g(routeFeatureData);
        NavigationRoute route = routeFeatureData.getRoute();
        RouteLineColorResources routeLineColorResources = this.this$0.routeLineOptions.getResourceProvider().getRouteLineColorResources();
        CopyOnWriteArrayList copyOnWriteArrayList = this.this$0.trafficBackfillRoadClasses;
        Double d7 = (Double) this.this$0.alternativesDeviationOffset.get(this.$alternativeRoute2.getRoute().getId());
        return mapboxRouteLineUtils.getTrafficLineExpressionProducer$libnavui_maps_release(route, routeLineColorResources, copyOnWriteArrayList, false, d7 == null ? 0.0d : d7.doubleValue(), 0, this.this$0.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteUnknownCongestionColor(), this.this$0.routeLineOptions.getDisplaySoftGradientForTraffic(), this.this$0.routeLineOptions.getSoftGradientTransition()).generateExpression();
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Expression> continuation) {
        return ((MapboxRouteLineApi$buildDrawRoutesState$alternateRoute2TrafficExpressionDef$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
