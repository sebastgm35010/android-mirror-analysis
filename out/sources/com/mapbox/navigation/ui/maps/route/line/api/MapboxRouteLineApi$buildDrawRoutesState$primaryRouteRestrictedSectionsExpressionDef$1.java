package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.line.model.RouteFeatureData;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionProvider;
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
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$buildDrawRoutesState$primaryRouteRestrictedSectionsExpressionDef$1", f = "MapboxRouteLineApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MapboxRouteLineApi$buildDrawRoutesState$primaryRouteRestrictedSectionsExpressionDef$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Expression>, Object> {
    final /* synthetic */ int $legIndex;
    final /* synthetic */ RouteFeatureData $primaryRoute;
    int label;
    final /* synthetic */ MapboxRouteLineApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxRouteLineApi$buildDrawRoutesState$primaryRouteRestrictedSectionsExpressionDef$1(RouteFeatureData routeFeatureData, MapboxRouteLineApi mapboxRouteLineApi, int i7, Continuation<? super MapboxRouteLineApi$buildDrawRoutesState$primaryRouteRestrictedSectionsExpressionDef$1> continuation) {
        super(2, continuation);
        this.$primaryRoute = routeFeatureData;
        this.this$0 = mapboxRouteLineApi;
        this.$legIndex = i7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxRouteLineApi$buildDrawRoutesState$primaryRouteRestrictedSectionsExpressionDef$1(this.$primaryRoute, this.this$0, this.$legIndex, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        RouteFeatureData routeFeatureData = this.$primaryRoute;
        if (routeFeatureData == null || routeFeatureData.getRoute() == null) {
            return null;
        }
        MapboxRouteLineApi mapboxRouteLineApi = this.this$0;
        RouteLineExpressionProvider nonMaskingRestrictedLineExpressionProducer$libnavui_maps_release = MapboxRouteLineUtils.INSTANCE.getNonMaskingRestrictedLineExpressionProducer$libnavui_maps_release(mapboxRouteLineApi.restrictedExpressionData, 0.0d, this.$legIndex, mapboxRouteLineApi.routeLineOptions);
        if (nonMaskingRestrictedLineExpressionProducer$libnavui_maps_release == null) {
            return null;
        }
        return nonMaskingRestrictedLineExpressionProducer$libnavui_maps_release.generateExpression();
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Expression> continuation) {
        return ((MapboxRouteLineApi$buildDrawRoutesState$primaryRouteRestrictedSectionsExpressionDef$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
