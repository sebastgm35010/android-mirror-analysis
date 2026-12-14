package com.mapbox.navigation.ui.maps.route.line.api;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi$buildDrawRoutesState$3$1", f = "MapboxRouteLineApi.kt", i = {}, l = {1661}, m = "invokeSuspend", n = {}, s = {})
final class MapboxRouteLineApi$buildDrawRoutesState$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ u0 $deferred;
    Object L$0;
    int label;
    final /* synthetic */ MapboxRouteLineApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxRouteLineApi$buildDrawRoutesState$3$1(MapboxRouteLineApi mapboxRouteLineApi, u0 u0Var, Continuation<? super MapboxRouteLineApi$buildDrawRoutesState$3$1> continuation) {
        super(2, continuation);
        this.this$0 = mapboxRouteLineApi;
        this.$deferred = u0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxRouteLineApi$buildDrawRoutesState$3$1(this.this$0, this.$deferred, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        MapboxRouteLineApi mapboxRouteLineApi;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            MapboxRouteLineApi mapboxRouteLineApi2 = this.this$0;
            u0 u0Var = this.$deferred;
            this.L$0 = mapboxRouteLineApi2;
            this.label = 1;
            Object objC2 = u0Var.c(this);
            if (objC2 == objC) {
                return objC;
            }
            mapboxRouteLineApi = mapboxRouteLineApi2;
            obj = objC2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mapboxRouteLineApi = (MapboxRouteLineApi) this.L$0;
            ResultKt.b(obj);
        }
        mapboxRouteLineApi.routeLineExpressionData = (List) obj;
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MapboxRouteLineApi$buildDrawRoutesState$3$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
