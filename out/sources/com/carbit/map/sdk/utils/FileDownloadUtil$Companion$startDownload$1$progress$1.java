package com.carbit.map.sdk.utils;

import com.liulishuo.filedownloader.BaseDownloadTask;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.utils.FileDownloadUtil$Companion$startDownload$1$progress$1", f = "FileDownloadUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FileDownloadUtil$Companion$startDownload$1$progress$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ FileDownloadUtil.OnDownloadListener $listener;
    final /* synthetic */ BaseDownloadTask $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileDownloadUtil$Companion$startDownload$1$progress$1(FileDownloadUtil.OnDownloadListener onDownloadListener, BaseDownloadTask baseDownloadTask, Continuation<? super FileDownloadUtil$Companion$startDownload$1$progress$1> continuation) {
        super(2, continuation);
        this.$listener = onDownloadListener;
        this.$task = baseDownloadTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FileDownloadUtil$Companion$startDownload$1$progress$1(this.$listener, this.$task, continuation);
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
        BaseDownloadTask baseDownloadTask = this.$task;
        Intrinsics.g(baseDownloadTask);
        onDownloadListener.onProgress(baseDownloadTask.getLargeFileSoFarBytes(), this.$task.getLargeFileTotalBytes());
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((FileDownloadUtil$Companion$startDownload$1$progress$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
