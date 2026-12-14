package com.mapbox.navigation.ui.shield.api;

import com.mapbox.navigation.ui.shield.RoadShieldContentManagerContainer;
import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload;
import com.mapbox.navigation.ui.shield.model.RouteShieldCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.shield.api.MapboxRouteShieldApi$getRouteShieldsInternal$1", f = "MapboxRouteShieldApi.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
final class MapboxRouteShieldApi$getRouteShieldsInternal$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ RouteShieldCallback $callback;
    final /* synthetic */ List<RouteShieldToDownload> $shieldsToDownload;
    int label;
    final /* synthetic */ MapboxRouteShieldApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MapboxRouteShieldApi$getRouteShieldsInternal$1(MapboxRouteShieldApi mapboxRouteShieldApi, List<? extends RouteShieldToDownload> list, RouteShieldCallback routeShieldCallback, Continuation<? super MapboxRouteShieldApi$getRouteShieldsInternal$1> continuation) {
        super(2, continuation);
        this.this$0 = mapboxRouteShieldApi;
        this.$shieldsToDownload = list;
        this.$callback = routeShieldCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxRouteShieldApi$getRouteShieldsInternal$1(this.this$0, this.$shieldsToDownload, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            RoadShieldContentManagerContainer roadShieldContentManagerContainer = this.this$0.contentManager;
            List<RouteShieldToDownload> list = this.$shieldsToDownload;
            this.label = 1;
            obj = roadShieldContentManagerContainer.getShields(list, this);
            if (obj == objC) {
                return objC;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
        }
        this.$callback.onRoadShields((List) obj);
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MapboxRouteShieldApi$getRouteShieldsInternal$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
