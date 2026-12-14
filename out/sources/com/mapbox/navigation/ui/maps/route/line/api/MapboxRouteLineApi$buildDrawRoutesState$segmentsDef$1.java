package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.line.model.RouteFeatureData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionData;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1", f = "MapboxRouteLineApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super List<? extends RouteLineExpressionData>>, Object> {
    final /* synthetic */ Pair<List<RouteFeatureData>, List<RouteFeatureData>> $partitionedRoutes;
    int label;
    final /* synthetic */ MapboxRouteLineApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1(Pair<? extends List<RouteFeatureData>, ? extends List<RouteFeatureData>> pair, MapboxRouteLineApi mapboxRouteLineApi, Continuation<? super MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1> continuation) {
        super(2, continuation);
        this.$partitionedRoutes = pair;
        this.this$0 = mapboxRouteLineApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1(this.$partitionedRoutes, this.this$0, continuation);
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
        RouteFeatureData routeFeatureData = (RouteFeatureData) CollectionsKt___CollectionsKt.i0((List) this.$partitionedRoutes.h());
        List<RouteLineExpressionData> listCalculateRouteLineSegments = null;
        if (routeFeatureData != null && (route = routeFeatureData.getRoute()) != null) {
            MapboxRouteLineApi mapboxRouteLineApi = this.this$0;
            listCalculateRouteLineSegments = MapboxRouteLineUtils.INSTANCE.calculateRouteLineSegments(route, mapboxRouteLineApi.trafficBackfillRoadClasses, true, mapboxRouteLineApi.routeLineOptions.getResourceProvider().getRouteLineColorResources());
        }
        return listCalculateRouteLineSegments == null ? kotlin.collections.f.k() : listCalculateRouteLineSegments;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super List<RouteLineExpressionData>> continuation) {
        return ((MapboxRouteLineApi$buildDrawRoutesState$segmentsDef$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
