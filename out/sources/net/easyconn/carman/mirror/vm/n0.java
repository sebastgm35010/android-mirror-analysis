package net.easyconn.carman.mirror.vm;

import android.text.TextUtils;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadListener;
import com.liulishuo.filedownloader.FileDownloadSampleListener;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.mapbox.search.result.SearchAddress;
import java.net.SocketException;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VMBridge.VmRomDownloadListener f56197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FileDownloadListener f56199c;

    class a extends FileDownloadSampleListener {
        a() {
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void blockComplete(BaseDownloadTask baseDownloadTask) {
            L.d("VmRomDownloadUtils", "blockComplete-> url=" + baseDownloadTask.getUrl());
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void completed(BaseDownloadTask baseDownloadTask) {
            L.d("VmRomDownloadUtils", "completed-> url=" + baseDownloadTask.getUrl());
            VMBridge.VmRomInfoBean vmRomInfoBean = (VMBridge.VmRomInfoBean) baseDownloadTask.getTag();
            if (n0.this.f56197a != null) {
                n0.this.f56197a.completed(vmRomInfoBean);
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadListener
        protected void connected(BaseDownloadTask baseDownloadTask, String str, boolean z6, int i7, int i8) {
            L.d("VmRomDownloadUtils", "connected-> isContinue=" + z6 + " ,soFarBytes=" + i7 + " ,totalBytes=" + i8 + " ,url=" + baseDownloadTask.getUrl());
            VMBridge.VmRomInfoBean vmRomInfoBean = (VMBridge.VmRomInfoBean) baseDownloadTask.getTag();
            if (n0.this.f56197a != null) {
                n0.this.f56197a.connected(vmRomInfoBean, z6, i7, i8);
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void error(BaseDownloadTask baseDownloadTask, Throwable th) {
            L.e("VmRomDownloadUtils", "error-> status=" + ((int) baseDownloadTask.getStatus()) + " ,Throwable=" + th + " ,url=" + baseDownloadTask.getUrl());
            VMBridge.VmRomInfoBean vmRomInfoBean = (VMBridge.VmRomInfoBean) baseDownloadTask.getTag();
            if (n0.this.f56197a != null) {
                if (th instanceof SocketException) {
                    n0.this.f56197a.error(vmRomInfoBean, VMBridge.VmRomDownloadListener.ERROR_DOWNLOAD_EXCEPTION_DISCONNECT_INTERNET);
                } else if (th instanceof FileDownloadOutOfSpaceException) {
                    n0.this.f56197a.error(vmRomInfoBean, VMBridge.VmRomDownloadListener.ERROR_DOWNLOAD_EXCEPTION_OUT_OF_SPACE);
                } else {
                    n0.this.f56197a.error(vmRomInfoBean, VMBridge.VmRomDownloadListener.ERROR_DOWNLOAD_EXCEPTION);
                }
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void paused(BaseDownloadTask baseDownloadTask, int i7, int i8) {
            L.d("VmRomDownloadUtils", "paused-> soFarBytes=" + i7 + " ,totalBytes=" + i8 + " ,url=" + baseDownloadTask.getUrl());
            VMBridge.VmRomInfoBean vmRomInfoBean = (VMBridge.VmRomInfoBean) baseDownloadTask.getTag();
            if (n0.this.f56197a != null) {
                n0.this.f56197a.paused(vmRomInfoBean, i7, i8);
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void pending(BaseDownloadTask baseDownloadTask, int i7, int i8) {
            L.d("VmRomDownloadUtils", "pending-> url=" + baseDownloadTask.getUrl());
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void progress(BaseDownloadTask baseDownloadTask, int i7, int i8) {
            L.d("VmRomDownloadUtils", "progress-> soFarBytes=" + i7 + " ,totalBytes=" + i8 + " ,url=" + baseDownloadTask.getUrl());
            VMBridge.VmRomInfoBean vmRomInfoBean = (VMBridge.VmRomInfoBean) baseDownloadTask.getTag();
            if (n0.this.f56197a != null) {
                n0.this.f56197a.onProgress(vmRomInfoBean, i7, i8);
            }
        }

        @Override // com.liulishuo.filedownloader.FileDownloadListener
        protected void retry(BaseDownloadTask baseDownloadTask, Throwable th, int i7, int i8) {
            L.w("VmRomDownloadUtils", "retry-> retryingTimes=" + i7 + " ,soFarBytes=" + i8 + " ,Throwable=" + th + " ,url=" + baseDownloadTask.getUrl());
        }

        @Override // com.liulishuo.filedownloader.FileDownloadListener
        protected void started(BaseDownloadTask baseDownloadTask) {
            L.d("VmRomDownloadUtils", "started-> url=" + baseDownloadTask.getUrl());
        }

        @Override // com.liulishuo.filedownloader.FileDownloadSampleListener, com.liulishuo.filedownloader.FileDownloadListener
        protected void warn(BaseDownloadTask baseDownloadTask) {
            L.e("VmRomDownloadUtils", "warn-> status=" + ((int) baseDownloadTask.getStatus()) + " ,url=" + baseDownloadTask.getUrl());
            VMBridge.VmRomInfoBean vmRomInfoBean = (VMBridge.VmRomInfoBean) baseDownloadTask.getTag();
            if (n0.this.f56197a != null) {
                n0.this.f56197a.error(vmRomInfoBean, VMBridge.VmRomDownloadListener.ERROR_DOWNLOAD_WARN);
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final n0 f56201a = new n0(null);
    }

    /* synthetic */ n0(a aVar) {
        this();
    }

    public static n0 f() {
        return b.f56201a;
    }

    public void b(BaseDownloadTask baseDownloadTask) {
        L.d("VmRomDownloadUtils", "continueDownload: " + baseDownloadTask);
        if (baseDownloadTask != null) {
            net.easyconn.carman.mirror.vm.a.c().a(baseDownloadTask);
        } else {
            L.w("VmRomDownloadUtils", "continueDownload: skip when not startDownload");
        }
    }

    public float c(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask == null) {
            return 0.0f;
        }
        return (net.easyconn.carman.mirror.vm.a.c().d(baseDownloadTask) * 1.0f) / net.easyconn.carman.mirror.vm.a.c().e(baseDownloadTask);
    }

    public byte d(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask != null) {
            return net.easyconn.carman.mirror.vm.a.c().f(baseDownloadTask);
        }
        return (byte) 0;
    }

    public BaseDownloadTask e(VMBridge.VmRomInfoBean vmRomInfoBean, String str) {
        L.d("VmRomDownloadUtils", "getDownloadTask: " + vmRomInfoBean + SearchAddress.SEPARATOR + str);
        if (vmRomInfoBean != null && !TextUtils.isEmpty(str)) {
            return net.easyconn.carman.mirror.vm.a.c().b(vmRomInfoBean.romPath, str);
        }
        L.e("VmRomDownloadUtils", "getDownloadTask: invalid input params, return!");
        return null;
    }

    public int g(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask != null) {
            return net.easyconn.carman.mirror.vm.a.c().d(baseDownloadTask);
        }
        return 0;
    }

    public int h(BaseDownloadTask baseDownloadTask) {
        if (baseDownloadTask != null) {
            return net.easyconn.carman.mirror.vm.a.c().e(baseDownloadTask);
        }
        return 0;
    }

    public void i(BaseDownloadTask baseDownloadTask) {
        L.d("VmRomDownloadUtils", "pauseDownload: " + baseDownloadTask);
        if (baseDownloadTask != null) {
            net.easyconn.carman.mirror.vm.a.c().g(baseDownloadTask);
        } else {
            L.w("VmRomDownloadUtils", "pauseDownload: skip when not startDownload");
        }
    }

    public void j(int i7) {
        this.f56198b = i7;
        L.d("VmRomDownloadUtils", "setCallbackProgressTimes: " + this.f56198b);
    }

    public void k(BaseDownloadTask baseDownloadTask, VMBridge.VmRomInfoBean vmRomInfoBean, VMBridge.VmRomDownloadListener vmRomDownloadListener) {
        L.d("VmRomDownloadUtils", "startDownload: " + baseDownloadTask + " ," + vmRomInfoBean + " ,mCallbackProgressTimes=" + this.f56198b + " ,listener=" + vmRomDownloadListener);
        if (vmRomInfoBean == null || baseDownloadTask == null) {
            L.e("VmRomDownloadUtils", "startDownload: invalid input params, return!");
            return;
        }
        this.f56197a = vmRomDownloadListener;
        baseDownloadTask.setCallbackProgressTimes(this.f56198b);
        net.easyconn.carman.mirror.vm.a.c().h(baseDownloadTask, vmRomInfoBean, this.f56199c);
    }

    private n0() {
        this.f56198b = 100;
        this.f56199c = new a();
    }
}
