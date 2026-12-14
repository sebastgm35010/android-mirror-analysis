package com.carbit.map.sdk.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.utils.MbtilesFileUtil$download$1$completed$1", f = "MbtilesFileUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MbtilesFileUtil$download$1$completed$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    MbtilesFileUtil$download$1$completed$1(Continuation<? super MbtilesFileUtil$download$1$completed$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MbtilesFileUtil$download$1$completed$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        MbtilesFileUtil mbtilesFileUtil = MbtilesFileUtil.INSTANCE;
        Function0<Unit> onUpdateCompleted = mbtilesFileUtil.getOnUpdateCompleted();
        if (onUpdateCompleted != null) {
            onUpdateCompleted.invoke();
        }
        Function2<Boolean, Boolean, Unit> onlineDownloadStateCallback = mbtilesFileUtil.getOnlineDownloadStateCallback();
        if (onlineDownloadStateCallback != null) {
            onlineDownloadStateCallback.invoke(Boxing.a(mbtilesFileUtil.isOnlineUpdating()), Boxing.a(true));
        }
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MbtilesFileUtil$download$1$completed$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
