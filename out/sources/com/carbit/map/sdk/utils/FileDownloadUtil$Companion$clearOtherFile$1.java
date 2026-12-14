package com.carbit.map.sdk.utils;

import java.io.File;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.carbit.map.sdk.utils.FileDownloadUtil$Companion$clearOtherFile$1", f = "FileDownloadUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FileDownloadUtil$Companion$clearOtherFile$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $exception;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileDownloadUtil$Companion$clearOtherFile$1(File file, Continuation<? super FileDownloadUtil$Companion$clearOtherFile$1> continuation) {
        super(2, continuation);
        this.$exception = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FileDownloadUtil$Companion$clearOtherFile$1(this.$exception, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        File parentFile;
        File[] fileArrListFiles;
        kotlin.coroutines.intrinsics.a.c();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        File file = this.$exception;
        Iterator itA = (file == null || (parentFile = file.getParentFile()) == null || (fileArrListFiles = parentFile.listFiles()) == null) ? null : ArrayIteratorKt.a(fileArrListFiles);
        if (itA != null && itA.hasNext()) {
            File file2 = (File) itA.next();
            L.d("FileDownloadUtil", Intrinsics.s("next.absolutePath=", file2.getAbsolutePath()));
            File file3 = this.$exception;
            L.d("FileDownloadUtil", Intrinsics.s("exception.absolutePath=", file3 != null ? file3.getAbsolutePath() : null));
            if (!file2.equals(this.$exception)) {
                file2.delete();
                L.d("FileDownloadUtil", Intrinsics.s("clear.file=", file2.getAbsolutePath()));
            }
        }
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((FileDownloadUtil$Companion$clearOtherFile$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
