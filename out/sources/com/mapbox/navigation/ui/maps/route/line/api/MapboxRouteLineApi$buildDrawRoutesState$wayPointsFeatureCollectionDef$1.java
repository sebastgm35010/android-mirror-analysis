package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.line.model.RouteFeatureData;
import java.util.List;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/geojson/FeatureCollection;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/geojson/FeatureCollection;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$buildDrawRoutesState$wayPointsFeatureCollectionDef$1", f = "MapboxRouteLineApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxRouteLineApi$buildDrawRoutesState$wayPointsFeatureCollectionDef$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super FeatureCollection>, Object> {
    final /* synthetic */ RouteFeatureData $primaryRoute;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxRouteLineApi$buildDrawRoutesState$wayPointsFeatureCollectionDef$1(RouteFeatureData routeFeatureData, Continuation<? super MapboxRouteLineApi$buildDrawRoutesState$wayPointsFeatureCollectionDef$1> continuation) {
        super(2, continuation);
        this.$primaryRoute = routeFeatureData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxRouteLineApi$buildDrawRoutesState$wayPointsFeatureCollectionDef$1(this.$primaryRoute, continuation);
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
        FeatureCollection featureCollectionBuildWayPointFeatureCollection$libnavui_maps_release = null;
        if (routeFeatureData != null && (route = routeFeatureData.getRoute()) != null) {
            featureCollectionBuildWayPointFeatureCollection$libnavui_maps_release = MapboxRouteLineUtils.INSTANCE.buildWayPointFeatureCollection$libnavui_maps_release(route);
        }
        return featureCollectionBuildWayPointFeatureCollection$libnavui_maps_release == null ? FeatureCollection.fromFeatures((List<Feature>) kotlin.collections.f.k()) : featureCollectionBuildWayPointFeatureCollection$libnavui_maps_release;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super FeatureCollection> continuation) {
        return ((MapboxRouteLineApi$buildDrawRoutesState$wayPointsFeatureCollectionDef$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
