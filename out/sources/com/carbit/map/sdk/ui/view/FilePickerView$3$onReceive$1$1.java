package com.carbit.map.sdk.ui.view;

import android.content.Context;
import com.github.mjdev.libaums.UsbMassStorageDevice;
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
@DebugMetadata(c = "com.carbit.map.sdk.ui.view.FilePickerView$3$onReceive$1$1", f = "FilePickerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FilePickerView$3$onReceive$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ UsbMassStorageDevice $it;
    int label;
    final /* synthetic */ FilePickerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FilePickerView$3$onReceive$1$1(FilePickerView filePickerView, Context context, UsbMassStorageDevice usbMassStorageDevice, Continuation<? super FilePickerView$3$onReceive$1$1> continuation) {
        super(2, continuation);
        this.this$0 = filePickerView;
        this.$context = context;
        this.$it = usbMassStorageDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FilePickerView$3$onReceive$1$1(this.this$0, this.$context, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        this.this$0.readDevice(this.$context, this.$it);
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((FilePickerView$3$onReceive$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
