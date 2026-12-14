package net.easyconn.carman.mirror.vm;

import android.text.TextUtils;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadListener;
import com.liulishuo.filedownloader.FileDownloadSampleListener;
import com.mapbox.search.result.SearchAddress;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VMBridge.VmAppDownloadListener f56190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDownloadListener f56191b;

    class a extends FileDownloadSampleListener {
        a() {
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void blockComplete(BaseDownloadTask baseDownloadTask) {
            L.d("VmAppDownloadUtils", "blockComplete-> url=" + baseDownloadTask.getUrl());
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void completed(BaseDownloadTask baseDownloadTask) {
            L.d("VmAppDownloadUtils", "completed-> url=" + baseDownloadTask.getUrl());
            if (l.this.f56190a != null) {
                VMBridge.InstallAppInfo installAppInfo = (VMBridge.InstallAppInfo) baseDownloadTask.getTag();
                installAppInfo.localApkPath = baseDownloadTask.getPath();
                l.this.f56190a.onAppDownloadSuccess(installAppInfo);
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadListener
        protected void connected(BaseDownloadTask baseDownloadTask, String str, boolean z6, int i7, int i8) {
            L.d("VmAppDownloadUtils", "connected-> isContinue=" + z6 + " ,soFarBytes=" + i7 + " ,totalBytes=" + i8 + " ,url=" + baseDownloadTask.getUrl());
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void error(BaseDownloadTask baseDownloadTask, Throwable th) {
            L.e("VmAppDownloadUtils", "error-> status=" + ((int) baseDownloadTask.getStatus()) + " ,Throwable=" + th + " ,url=" + baseDownloadTask.getUrl());
            if (l.this.f56190a != null) {
                l.this.f56190a.onAppDownloadError((VMBridge.InstallAppInfo) baseDownloadTask.getTag(), th);
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void paused(BaseDownloadTask baseDownloadTask, int i7, int i8) {
            L.d("VmAppDownloadUtils", "paused-> soFarBytes=" + i7 + " ,totalBytes=" + i8 + " ,url=" + baseDownloadTask.getUrl());
            if (l.this.f56190a != null) {
                l.this.f56190a.onAppDownloadPaused((VMBridge.InstallAppInfo) baseDownloadTask.getTag(), (int) ((i7 / i8) * 100.0f));
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void pending(BaseDownloadTask baseDownloadTask, int i7, int i8) {
            L.d("VmAppDownloadUtils", "pending-> url=" + baseDownloadTask.getUrl());
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void progress(BaseDownloadTask baseDownloadTask, int i7, int i8) {
            L.d("VmAppDownloadUtils", "progress-> soFarBytes=" + i7 + " ,totalBytes=" + i8 + " ,url=" + baseDownloadTask.getUrl());
            if (l.this.f56190a != null) {
                l.this.f56190a.onAppDownloadProgress((VMBridge.InstallAppInfo) baseDownloadTask.getTag(), (int) ((i7 / i8) * 100.0f));
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadListener
        protected void retry(BaseDownloadTask baseDownloadTask, Throwable th, int i7, int i8) {
            L.w("VmAppDownloadUtils", "retry-> retryingTimes=" + i7 + " ,soFarBytes=" + i8 + " ,Throwable=" + th + " ,url=" + baseDownloadTask.getUrl());
        }

        @Override // com.liulishuo.filedownloader.FileDownloadListener
        protected void started(BaseDownloadTask baseDownloadTask) {
            L.d("VmAppDownloadUtils", "started-> url=" + baseDownloadTask.getUrl());
            if (l.this.f56190a != null) {
                l.this.f56190a.onAppDownloadBegin((VMBridge.InstallAppInfo) baseDownloadTask.getTag());
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void warn(BaseDownloadTask baseDownloadTask) {
            L.e("VmAppDownloadUtils", "warn-> status=" + ((int) baseDownloadTask.getStatus()) + " ,url=" + baseDownloadTask.getUrl());
            if (l.this.f56190a != null) {
                l.this.f56190a.onAppDownloadError((VMBridge.InstallAppInfo) baseDownloadTask.getTag(), new Exception("Tasks with the same download connection or storage path already exist"));
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final l f56193a = new l(null);
    }

    /* synthetic */ l(a aVar) {
        this();
    }

    public static l d() {
        return b.f56193a;
    }

    public byte b(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask != null) {
            return net.easyconn.carman.mirror.vm.a.c().f(baseDownloadTask);
        }
        return (byte) 0;
    }

    public BaseDownloadTask c(VMBridge.InstallAppInfo installAppInfo, String str) {
        L.d("VmAppDownloadUtils", "getDownloadTask: " + installAppInfo + SearchAddress.SEPARATOR + str);
        if (installAppInfo != null && !TextUtils.isEmpty(str)) {
            return net.easyconn.carman.mirror.vm.a.c().b(installAppInfo.downloadPath, str);
        }
        L.e("VmAppDownloadUtils", "getDownloadTask: invalid input params, return!");
        return null;
    }

    public int e(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask == null) {
            return 0;
        }
        return (int) ((net.easyconn.carman.mirror.vm.a.c().d(baseDownloadTask) / net.easyconn.carman.mirror.vm.a.c().e(baseDownloadTask)) * 100.0f);
    }

    public boolean f(BaseDownloadTask baseDownloadTask) {
        byte b7 = b(baseDownloadTask);
        boolean z6 = (b7 == 0 || -3 == b7) ? false : true;
        L.d("VmAppDownloadUtils", "hasDownloadTask: " + z6 + " ," + baseDownloadTask);
        return z6;
    }

    public boolean g(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask != null) {
            return baseDownloadTask.isRunning();
        }
        return false;
    }

    private l() {
        this.f56191b = new a();
    }
}
