package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;"}, k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.RouteLineComponent$onAttached$3$routesFlow$1", f = "RouteLineComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RouteLineComponent$onAttached$3$routesFlow$1 extends SuspendLambda implements Function2<RoutesUpdatedResult, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RouteLineComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RouteLineComponent$onAttached$3$routesFlow$1(RouteLineComponent routeLineComponent, Continuation<? super RouteLineComponent$onAttached$3$routesFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = routeLineComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RouteLineComponent$onAttached$3$routesFlow$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull RoutesUpdatedResult routesUpdatedResult, @Nullable Continuation<? super Unit> continuation) {
        return ((RouteLineComponent$onAttached$3$routesFlow$1) create(routesUpdatedResult, continuation)).invokeSuspend(Unit.f48771a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        this.this$0.currentRoutesProgressData = null;
        return Unit.f48771a;
    }
}
