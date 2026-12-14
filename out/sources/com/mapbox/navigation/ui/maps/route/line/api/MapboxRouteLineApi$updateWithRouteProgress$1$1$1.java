package com.mapbox.navigation.ui.maps.route.line.api;

import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.ui.maps.route.line.model.InactiveRouteColors;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$updateWithRouteProgress$1$1$1", f = "MapboxRouteLineApi.kt", i = {0}, l = {1936}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
final class MapboxRouteLineApi$updateWithRouteProgress$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ RouteLegProgress $routeLegProgress;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MapboxRouteLineApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxRouteLineApi$updateWithRouteProgress$1$1$1(MapboxRouteLineApi mapboxRouteLineApi, RouteLegProgress routeLegProgress, Continuation<? super MapboxRouteLineApi$updateWithRouteProgress$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mapboxRouteLineApi;
        this.$routeLegProgress = routeLegProgress;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxRouteLineApi$updateWithRouteProgress$1$1$1(this.this$0, this.$routeLegProgress, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        MapboxRouteLineApi mapboxRouteLineApi;
        kotlinx.coroutines.sync.b bVar;
        RouteLegProgress routeLegProgress;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            kotlinx.coroutines.sync.b bVar2 = this.this$0.mutex;
            mapboxRouteLineApi = this.this$0;
            RouteLegProgress routeLegProgress2 = this.$routeLegProgress;
            this.L$0 = bVar2;
            this.L$1 = mapboxRouteLineApi;
            this.L$2 = routeLegProgress2;
            this.label = 1;
            if (bVar2.b(null, this) == objC) {
                return objC;
            }
            bVar = bVar2;
            routeLegProgress = routeLegProgress2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            routeLegProgress = (RouteLegProgress) this.L$2;
            mapboxRouteLineApi = (MapboxRouteLineApi) this.L$1;
            bVar = (kotlinx.coroutines.sync.b) this.L$0;
            ResultKt.b(obj);
        }
        try {
            mapboxRouteLineApi.getAlternativelyStyleSegmentsNotInLeg$libnavui_maps_release().invoke(Boxing.d(routeLegProgress.getLegIndex()), mapboxRouteLineApi.routeLineExpressionData, new InactiveRouteColors(mapboxRouteLineApi.routeLineOptions));
            Unit unit = Unit.f48771a;
            return Unit.f48771a;
        } finally {
            bVar.c(null);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MapboxRouteLineApi$updateWithRouteProgress$1$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
