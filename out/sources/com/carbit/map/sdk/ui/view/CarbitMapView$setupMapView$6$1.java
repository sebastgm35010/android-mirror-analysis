package com.carbit.map.sdk.ui.view;

import com.carbit.base.utils.NumberUtilsKt;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.ui.view.CarbitMapView$setupMapView$6$1", f = "CarbitMapView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CarbitMapView$setupMapView$6$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CarbitMapView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarbitMapView$setupMapView$6$1(CarbitMapView carbitMapView, Continuation<? super CarbitMapView$setupMapView$6$1> continuation) {
        super(2, continuation);
        this.this$0 = carbitMapView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CarbitMapView$setupMapView$6$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        double bearing = (360.0d - this.this$0.getMapboxMap().getCameraState().getBearing()) % 360.0d;
        this.this$0.getMBinding().setRotation(Boxing.c((float) bearing));
        FloatingView<?> mFloatingView = this.this$0.getMFloatingView();
        if (mFloatingView != null) {
            mFloatingView.setRotation(bearing);
        }
        this.this$0.getMBinding().setDebugInfo("latitude:" + NumberUtilsKt.digits$default(this.this$0.getMapboxMap().getCameraState().getCenter().latitude(), 4, 0, 2, (Object) null) + "\nlongitude:" + NumberUtilsKt.digits$default(this.this$0.getMapboxMap().getCameraState().getCenter().longitude(), 4, 0, 2, (Object) null) + "\nbearing:" + NumberUtilsKt.digits$default(this.this$0.getMapboxMap().getCameraState().getBearing(), 2, 0, 2, (Object) null) + "\nzoom:" + NumberUtilsKt.digits$default(this.this$0.getMapboxMap().getCameraState().getZoom(), 2, 0, 2, (Object) null) + "\npitch:" + NumberUtilsKt.digits$default(this.this$0.getMapboxMap().getCameraState().getPitch(), 2, 0, 2, (Object) null) + '\n');
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((CarbitMapView$setupMapView$6$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
