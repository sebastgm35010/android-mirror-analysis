package com.carbit.map.sdk.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.utils.FileDownloadUtil$Companion$copyFile$5", f = "FileDownloadUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FileDownloadUtil$Companion$copyFile$5 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ FileDownloadUtil.OnDownloadListener $listener;
    final /* synthetic */ long $size;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileDownloadUtil$Companion$copyFile$5(FileDownloadUtil.OnDownloadListener onDownloadListener, long j7, Continuation<? super FileDownloadUtil$Companion$copyFile$5> continuation) {
        super(2, continuation);
        this.$listener = onDownloadListener;
        this.$size = j7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FileDownloadUtil$Companion$copyFile$5(this.$listener, this.$size, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        FileDownloadUtil.OnDownloadListener onDownloadListener = this.$listener;
        long j7 = this.$size;
        onDownloadListener.onProgress(j7, j7);
        this.$listener.onCompleted();
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((FileDownloadUtil$Companion$copyFile$5) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
