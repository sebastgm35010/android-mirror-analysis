package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.line.model.RouteFeatureData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineColorResources;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/maps/extension/style/expressions/generated/Expression;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$buildDrawRoutesState$alternateRoute1TrafficExpressionDef$1", f = "MapboxRouteLineApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxRouteLineApi$buildDrawRoutesState$alternateRoute1TrafficExpressionDef$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Expression>, Object> {
    final /* synthetic */ RouteFeatureData $alternativeRoute1;
    int label;
    final /* synthetic */ MapboxRouteLineApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxRouteLineApi$buildDrawRoutesState$alternateRoute1TrafficExpressionDef$1(RouteFeatureData routeFeatureData, MapboxRouteLineApi mapboxRouteLineApi, Continuation<? super MapboxRouteLineApi$buildDrawRoutesState$alternateRoute1TrafficExpressionDef$1> continuation) {
        super(2, continuation);
        this.$alternativeRoute1 = routeFeatureData;
        this.this$0 = mapboxRouteLineApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxRouteLineApi$buildDrawRoutesState$alternateRoute1TrafficExpressionDef$1(this.$alternativeRoute1, this.this$0, continuation);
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
        RouteFeatureData routeFeatureData = this.$alternativeRoute1;
        if (routeFeatureData == null || (route = routeFeatureData.getRoute()) == null) {
            return null;
        }
        MapboxRouteLineApi mapboxRouteLineApi = this.this$0;
        MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
        RouteLineColorResources routeLineColorResources = mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources();
        CopyOnWriteArrayList copyOnWriteArrayList = mapboxRouteLineApi.trafficBackfillRoadClasses;
        Double d7 = (Double) mapboxRouteLineApi.alternativesDeviationOffset.get(route.getId());
        RouteLineExpressionProvider trafficLineExpressionProducer$libnavui_maps_release = mapboxRouteLineUtils.getTrafficLineExpressionProducer$libnavui_maps_release(route, routeLineColorResources, copyOnWriteArrayList, false, d7 == null ? 0.0d : d7.doubleValue(), 0, mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources().getAlternativeRouteUnknownCongestionColor(), mapboxRouteLineApi.routeLineOptions.getDisplaySoftGradientForTraffic(), mapboxRouteLineApi.routeLineOptions.getSoftGradientTransition());
        if (trafficLineExpressionProducer$libnavui_maps_release == null) {
            return null;
        }
        return trafficLineExpressionProducer$libnavui_maps_release.generateExpression();
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Expression> continuation) {
        return ((MapboxRouteLineApi$buildDrawRoutesState$alternateRoute1TrafficExpressionDef$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
