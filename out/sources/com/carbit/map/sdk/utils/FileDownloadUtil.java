package com.carbit.map.sdk.utils;

import androidx.exifinterface.media.ExifInterface;
import com.blankj.utilcode.util.Utils;
import com.carbit.base.utils.NumberUtilsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadLargeFileListener;
import com.liulishuo.filedownloader.FileDownloader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/carbit/map/sdk/utils/FileDownloadUtil;", "", "()V", "Companion", "OnDownloadListener", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FileDownloadUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final float GBT = 1.0737418E9f;
    private static final float KBT = 1024.0f;
    private static final float MBT = 1048576.0f;

    @NotNull
    private static final String TAG = "FileDownloadUtil";
    private static final float TBT = 1.0995116E12f;

    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ3\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013J\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u001b2\u0006\u0010\u001c\u001a\u00020\u0013J\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\bJ\u000e\u0010#\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fJ<\u0010$\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010&\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010(\u001a\u00020)R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lcom/carbit/map/sdk/utils/FileDownloadUtil$Companion;", "", "()V", "GBT", "", "KBT", "MBT", "TAG", "", "TBT", "clearOtherFile", "", "exception", "Ljava/io/File;", "copyFile", "inputStream", "Ljava/io/InputStream;", "savePath", "size", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/carbit/map/sdk/utils/FileDownloadUtil$OnDownloadListener;", "(Ljava/io/InputStream;Ljava/io/File;JLcom/carbit/map/sdk/utils/FileDownloadUtil$OnDownloadListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "formatProgress", "current", FileDownloadModel.TOTAL, "formatTrafficData", "Lkotlin/Pair;", "data", "getSoFar", "id", "", "getStatus", "", FileDownloadModel.PATH, "getTotal", "startDownload", "Lcom/liulishuo/filedownloader/BaseDownloadTask;", "name", "url", "startImmediately", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void clearOtherFile(@Nullable File exception) {
            l.d(o0.a(d1.b()), null, null, new FileDownloadUtil$Companion$clearOtherFile$1(exception, null), 3, null);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x013c  */
        /* JADX WARN: Code duplicated, block: B:61:0x0184 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:62:0x0185  */
        /* JADX WARN: Code duplicated, block: B:7:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0185 -> B:63:0x018e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object copyFile(@org.jetbrains.annotations.Nullable java.io.InputStream r25, @org.jetbrains.annotations.NotNull java.io.File r26, long r27, @org.jetbrains.annotations.NotNull com.carbit.map.sdk.utils.FileDownloadUtil.OnDownloadListener r29, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
            /*
                Method dump skipped, instruction units count: 588
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.carbit.map.sdk.utils.FileDownloadUtil.Companion.copyFile(java.io.InputStream, java.io.File, long, com.carbit.map.sdk.utils.FileDownloadUtil$OnDownloadListener, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @NotNull
        public final String formatProgress(long current, long total) {
            Pair<Float, String> trafficData = formatTrafficData(current);
            Pair<Float, String> trafficData2 = formatTrafficData(total);
            return NumberUtilsKt.digits$default(((Number) trafficData.h()).floatValue(), 2, 0, 2, (Object) null) + ((String) trafficData.i()) + '/' + NumberUtilsKt.digits$default(((Number) trafficData2.h()).floatValue(), 2, 0, 2, (Object) null) + ((String) trafficData2.i());
        }

        @NotNull
        public final Pair<Float, String> formatTrafficData(long data) {
            float f7 = data;
            if (f7 > FileDownloadUtil.TBT) {
                return new Pair<>(Float.valueOf(f7 / FileDownloadUtil.TBT), ExifInterface.GPS_DIRECTION_TRUE);
            }
            if (f7 > FileDownloadUtil.GBT) {
                return new Pair<>(Float.valueOf(f7 / FileDownloadUtil.GBT), "G");
            }
            if (f7 > FileDownloadUtil.MBT) {
                return new Pair<>(Float.valueOf(f7 / FileDownloadUtil.MBT), "M");
            }
            return f7 > FileDownloadUtil.KBT ? new Pair<>(Float.valueOf(f7 / FileDownloadUtil.KBT), "K") : new Pair<>(Float.valueOf(f7 / 1.0f), "");
        }

        public final long getSoFar(int id) {
            return FileDownloader.getImpl().getSoFar(id);
        }

        public final byte getStatus(int id, @NotNull String path) {
            Intrinsics.j(path, "path");
            return FileDownloader.getImpl().getStatus(id, path);
        }

        public final long getTotal(int id) {
            return FileDownloader.getImpl().getTotal(id);
        }

        @NotNull
        public final BaseDownloadTask startDownload(int id, @NotNull final String name, @NotNull final String path, @NotNull String url, @NotNull final OnDownloadListener listener, boolean startImmediately) {
            Intrinsics.j(name, "name");
            Intrinsics.j(path, "path");
            Intrinsics.j(url, "url");
            Intrinsics.j(listener, "listener");
            BaseDownloadTask create = FileDownloader.getImpl().create(url).setWifiRequired(true).setPath(Intrinsics.s(path, ".temp_X"));
            create.setPath(Intrinsics.s(path, ".temp_X"));
            create.setTag(name);
            create.setCallbackProgressTimes(300);
            create.setMinIntervalUpdateSpeed(400);
            create.setListener(new FileDownloadLargeFileListener() { // from class: com.carbit.map.sdk.utils.FileDownloadUtil$Companion$startDownload$1
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                protected void completed(@Nullable BaseDownloadTask task) {
                    new File(task == null ? null : task.getTargetFilePath()).renameTo(new File(path, name));
                    FileDownloadUtil.INSTANCE.clearOtherFile(new File(path, name));
                    l.d(o0.a(d1.c()), null, null, new FileDownloadUtil$Companion$startDownload$1$completed$1(listener, null), 3, null);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadListener
                protected void error(@Nullable BaseDownloadTask task, @Nullable Throwable e7) {
                    if (e7 != null) {
                        e7.printStackTrace();
                    }
                    L.e("FileDownloadUtil", e7);
                    l.d(o0.a(d1.c()), null, null, new FileDownloadUtil$Companion$startDownload$1$error$1(listener, null), 3, null);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadLargeFileListener
                protected void paused(@Nullable BaseDownloadTask task, long soFarBytes, long totalBytes) {
                    l.d(o0.a(d1.c()), null, null, new FileDownloadUtil$Companion$startDownload$1$paused$1(listener, null), 3, null);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadLargeFileListener
                protected void pending(@Nullable BaseDownloadTask task, long soFarBytes, long totalBytes) {
                }

                @Override // com.liulishuo.filedownloader.FileDownloadLargeFileListener
                protected void progress(@Nullable BaseDownloadTask task, long soFarBytes, long totalBytes) {
                    l.d(o0.a(d1.c()), null, null, new FileDownloadUtil$Companion$startDownload$1$progress$1(listener, task, null), 3, null);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadListener
                protected void started(@Nullable BaseDownloadTask task) {
                    super.started(task);
                    l.d(o0.a(d1.c()), null, null, new FileDownloadUtil$Companion$startDownload$1$started$1(listener, null), 3, null);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadListener
                protected void warn(@Nullable BaseDownloadTask task) {
                }
            });
            if (startImmediately) {
                create.start();
            }
            Intrinsics.i(create, "create");
            return create;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/carbit/map/sdk/utils/FileDownloadUtil$OnDownloadListener;", "", "onCompleted", "", "onError", "onPause", "onProgress", "soFarBytes", "", "totalBytes", "onStart", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnDownloadListener {
        void onCompleted();

        void onError();

        void onPause();

        void onProgress(long soFarBytes, long totalBytes);

        void onStart();
    }

    static {
        FileDownloader.setup(Utils.getApp());
    }
}
