package com.carbit.map.sdk.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.utils.MbtilesFileUtil$download$1$progress$1", f = "MbtilesFileUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MbtilesFileUtil$download$1$progress$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $progress;
    final /* synthetic */ long $soFarBytes;
    final /* synthetic */ long $totalBytes;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MbtilesFileUtil$download$1$progress$1(long j7, long j8, int i7, Continuation<? super MbtilesFileUtil$download$1$progress$1> continuation) {
        super(2, continuation);
        this.$soFarBytes = j7;
        this.$totalBytes = j8;
        this.$progress = i7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MbtilesFileUtil$download$1$progress$1(this.$soFarBytes, this.$totalBytes, this.$progress, continuation);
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
        Function3<Long, Long, Integer, Unit> onlineDownloadProgressCallback = mbtilesFileUtil.getOnlineDownloadProgressCallback();
        if (onlineDownloadProgressCallback != null) {
            Long lE = Boxing.e(this.$soFarBytes);
            long onlineUpdateTotalSize = this.$totalBytes;
            if (onlineUpdateTotalSize <= 0) {
                onlineUpdateTotalSize = mbtilesFileUtil.getOnlineUpdateTotalSize();
            }
            onlineDownloadProgressCallback.invoke(lE, Boxing.e(onlineUpdateTotalSize), Boxing.d(this.$progress));
        }
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MbtilesFileUtil$download$1$progress$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
