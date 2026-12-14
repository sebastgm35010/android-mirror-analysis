package com.carbit.map.sdk.ui.view;

import com.carbit.base.utils.NumberUtilsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.ui.view.CarbitMapFloatView$setupMapView$4$1", f = "CarbitMapFloatView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CarbitMapFloatView$setupMapView$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CarbitMapFloatView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarbitMapFloatView$setupMapView$4$1(CarbitMapFloatView carbitMapFloatView, Continuation<? super CarbitMapFloatView$setupMapView$4$1> continuation) {
        super(2, continuation);
        this.this$0 = carbitMapFloatView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CarbitMapFloatView$setupMapView$4$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        this.this$0.getMapboxMap().getCameraState().getBearing();
        NumberUtilsKt.digits$default(this.this$0.getMapboxMap().getCameraState().getCenter().longitude(), 4, 0, 2, (Object) null);
        NumberUtilsKt.digits$default(this.this$0.getMapboxMap().getCameraState().getBearing(), 2, 0, 2, (Object) null);
        NumberUtilsKt.digits$default(this.this$0.getMapboxMap().getCameraState().getZoom(), 2, 0, 2, (Object) null);
        NumberUtilsKt.digits$default(this.this$0.getMapboxMap().getCameraState().getPitch(), 2, 0, 2, (Object) null);
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((CarbitMapFloatView$setupMapView$4$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
