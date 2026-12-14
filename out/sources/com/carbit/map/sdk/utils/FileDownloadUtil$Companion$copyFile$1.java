package com.carbit.map.sdk.utils;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.wlf.filedownloader.base.BaseUrlFileInfo;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "com.carbit.map.sdk.utils.FileDownloadUtil$Companion", f = "FileDownloadUtil.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {130, 140, 160, 165}, m = "copyFile", n = {"this", "savePath", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "tempFile", "bufferedOutputStream", "bufferedInputStream", "size", "this", "savePath", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "tempFile", "bufferedOutputStream", "bufferedInputStream", "bytesCopied", "buffer", "size", BaseUrlFileInfo.RANGE_TYPE_BYTES}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "I$0"})
final class FileDownloadUtil$Companion$copyFile$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileDownloadUtil.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileDownloadUtil$Companion$copyFile$1(FileDownloadUtil.Companion companion, Continuation<? super FileDownloadUtil$Companion$copyFile$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.copyFile(null, null, 0L, null, this);
    }
}
