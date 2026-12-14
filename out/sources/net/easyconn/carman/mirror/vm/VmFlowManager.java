package net.easyconn.carman.mirror.vm;

import android.app.Application;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Size;
import com.google.logging.type.LogSeverity;
import com.liulishuo.filedownloader.BaseDownloadTask;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.sdk_communication.u0;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MirrorUtils;
import net.easyconn.carman.utils.SpUtil;
import v3.t0;

/* JADX INFO: loaded from: classes7.dex */
public class VmFlowManager {
    private final VMBridge.VmMessageCallback A;
    private final VMBridge.VmFuncCallback B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f56049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application f56050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f56051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f56052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f56053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Size f56054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f56055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f56056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f56057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f56058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private VMBridge.StartVmStep f56059k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f56060l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f56061m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f56062n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f56063o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f56064p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private VMBridge.VmRomInfoBean f56065q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f56066r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f56067s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f56068t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f56069u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f56070v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f56071w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    VMBridge.VmRomDownloadListener f56072x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private u0 f56073y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private u0 f56074z;

    @Retention(RetentionPolicy.SOURCE)
    protected @interface RomFinishedStep {
    }

    class a extends net.easyconn.carman.mirror.vm.d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ VMBridge.UpdateRomCallback f56075a;

        a(VMBridge.UpdateRomCallback updateRomCallback) {
            this.f56075a = updateRomCallback;
        }

        @Override // net.easyconn.carman.mirror.vm.d.c
        public void a(final VMBridge.VmRomInfoBean vmRomInfoBean) {
            final VMBridge.UpdateRomCallback updateRomCallback = this.f56075a;
            if (updateRomCallback != null) {
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        updateRomCallback.toUpdateRomInfo(vmRomInfoBean);
                    }
                });
            }
        }
    }

    class b extends VMBridge.VmRomDownloadListener {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(VMBridge.VmRomInfoBean vmRomInfoBean) {
            Iterator it = VmFlowManager.this.f56064p.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmRomDownloadListener) it.next()).completed(vmRomInfoBean);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(final VMBridge.VmRomInfoBean vmRomInfoBean) {
            net.easyconn.carman.mirror.vm.d.d().k(null);
            String strB = l2.p.b(VmFlowManager.this.f56053e);
            L.d("VmFlowManager", "downLoadVMInner: Local files romFileMd5=" + strB);
            if (vmRomInfoBean.md5Num.equals(strB) || !TextUtils.isEmpty(VmFlowManager.this.F())) {
                f2.b.e().V("");
                net.easyconn.carman.mirror.vm.d.d().j(vmRomInfoBean);
                if (!VmFlowManager.this.W()) {
                    VmFlowManager.K().S();
                }
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56229b.c(vmRomInfoBean);
                    }
                });
                return;
            }
            L.e("VmFlowManager", "downLoadVMInner: error: ");
            String strH = VmFlowManager.this.H();
            if (FileUtils.isFileExist(strH)) {
                L.d("VmFlowManager", "downLoadVMInner: error romPath=" + strH + " isDelete=" + FileUtils.deleteFile(strH));
            }
            VmFlowManager.this.r0(vmRomInfoBean);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void completed(final VMBridge.VmRomInfoBean vmRomInfoBean) {
            L.d("VmFlowManager", "downLoadVMInner: completed:  romInfoBean md5Num=" + vmRomInfoBean.md5Num);
            net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.mirror.vm.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56227b.d(vmRomInfoBean);
                }
            });
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void connected(VMBridge.VmRomInfoBean vmRomInfoBean, boolean z6, int i7, int i8) {
            L.d("VmFlowManager", "connected: " + i8);
            Iterator it = VmFlowManager.this.f56064p.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmRomDownloadListener) it.next()).connected(vmRomInfoBean, false, i7, i8);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void error(VMBridge.VmRomInfoBean vmRomInfoBean, int i7) {
            L.d("VmFlowManager", "error: " + i7);
            Iterator it = VmFlowManager.this.f56064p.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmRomDownloadListener) it.next()).error(vmRomInfoBean, i7);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void onProgress(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
            L.d("VmFlowManager", "onProgress: " + i7);
            net.easyconn.carman.mirror.vm.d.d().k(vmRomInfoBean);
            Iterator it = VmFlowManager.this.f56064p.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmRomDownloadListener) it.next()).onProgress(vmRomInfoBean, i7, i8);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void paused(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
            L.d("VmFlowManager", "paused: " + i7);
            net.easyconn.carman.mirror.vm.d.d().k(vmRomInfoBean);
            Iterator it = VmFlowManager.this.f56064p.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmRomDownloadListener) it.next()).paused(vmRomInfoBean, i7, i8);
            }
        }
    }

    class c implements VMBridge.VmDeleteStatusCallback {
        c() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmDeleteStatusCallback
        public void onDeleteComplete() {
            VMBridge.getImpl().createVMInner();
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmDeleteStatusCallback
        public void onDeleteStart() {
        }
    }

    class d extends u0 {
        d() {
        }

        @Override // net.easyconn.carman.sdk_communication.u0
        public boolean a() {
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("VmFlowManager", "mPxcConnectRunnable: ");
            VMBridge.getImpl().setVmMute(false, "mPxcConnectRunnable");
            VMBridge.getImpl().enableVM();
        }
    }

    class e extends u0 {
        e() {
        }

        @Override // net.easyconn.carman.sdk_communication.u0
        public boolean a() {
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("VmFlowManager", "mPxcDisConnectRunnable: ");
            VMBridge.getImpl().setVmMute(true, "mPxcDisConnectRunnable");
            VMBridge.getImpl().disableVM();
        }
    }

    class f extends VMBridge.VmMessageCallback {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(String str) {
            Iterator it = VmFlowManager.this.f56061m.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmMessageCallback) it.next()).onAppResume(str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            Iterator it = VmFlowManager.this.f56061m.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmMessageCallback) it.next()).onBootCompleted();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            Iterator it = VmFlowManager.this.f56061m.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmMessageCallback) it.next()).onVmShutDown();
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public String TAG() {
            return "VmFlowManager";
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onAppResume(final String str) {
            L.d(TAG(), "onAppResume: mLastShowAppPkgName=" + VmFlowManager.this.f56066r + " ,mCurrentShowAppPkgName=" + VmFlowManager.this.f56067s + " ,packageName=" + str);
            if (!TextUtils.equals(str, VmFlowManager.this.f56067s)) {
                VmFlowManager vmFlowManager = VmFlowManager.this;
                vmFlowManager.f56066r = vmFlowManager.f56067s;
                VmFlowManager.this.f56067s = str;
            }
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56231b.d(str);
                }
            });
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onBootCompleted() {
            L.d(TAG(), "onBootCompleted: mLastShowAppPkgName=" + VmFlowManager.this.f56066r + " ,mCurrentShowAppPkgName=" + VmFlowManager.this.f56067s);
            VmFlowManager.this.l0(true);
            VmFlowManager.this.f56066r = "";
            VmFlowManager.this.f56067s = "";
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56234b.e();
                }
            });
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onStartVmError(VMBridge.StartVmStep startVmStep, int i7, String str) {
            VmFlowManager.K().c0(startVmStep, i7, str);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onStartVmProgress(VMBridge.StartVmStep startVmStep, int i7) {
            VmFlowManager.K().d0(startVmStep, i7);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onVmShutDown() {
            L.d(TAG(), "onVmShutDown: mLastShowAppPkgName=" + VmFlowManager.this.f56066r + " ,mCurrentShowAppPkgName=" + VmFlowManager.this.f56067s);
            VmFlowManager.this.l0(false);
            VmFlowManager.this.f56066r = "";
            VmFlowManager.this.f56067s = "";
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56233b.f();
                }
            });
        }
    }

    class g extends VMBridge.VmFuncCallback {
        g() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmFuncCallback
        public String TAG() {
            return "VmFlowManager";
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmFuncCallback
        public void cancelStartVM() {
            super.cancelStartVM();
            VmFlowManager.this.v0();
            VmFlowManager.this.f56052d.removeMessages(4);
            VmFlowManager.this.f56052d.removeMessages(7);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmFuncCallback
        public void reStartVM() {
            super.reStartVM();
            VmFlowManager.this.f56052d.removeMessages(4);
            VmFlowManager.this.f56052d.removeMessages(7);
            VmFlowManager.this.f56052d.sendEmptyMessageDelayed(7, 1000L);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmFuncCallback
        public void setIsVmNaviSpeaking(boolean z6) {
            super.setIsVmNaviSpeaking(z6);
            c0.l0().d0(z6);
        }
    }

    private class h extends Handler {
        public h(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            L.d("VmFlowManager", "ThreadHandler handleMessage: msg.what=" + message.what);
            int i7 = message.what;
            if (i7 == 1) {
                VMBridge.getImpl().createVMInner();
                if (VmFlowManager.this.V()) {
                    VmFlowManager.this.S();
                }
                VmFlowManager.this.y();
                return;
            }
            if (i7 == 3) {
                VmFlowManager.this.T();
                return;
            }
            if (i7 == 4) {
                File file = new File(VmFlowManager.this.f56050b.getCacheDir(), "wallPaperDA.png");
                try {
                    VmFlowManager vmFlowManager = VmFlowManager.this;
                    if (vmFlowManager.A(vmFlowManager.f56050b.getAssets(), file.getName(), file, new byte[1048576], false)) {
                        VMBridge.getImpl().setVmWallpaper(file.getAbsolutePath());
                    }
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
                VMBridge impl = VMBridge.getImpl();
                VmFlowManager vmFlowManager2 = VmFlowManager.this;
                impl.startVMInner(vmFlowManager2.f56054f, vmFlowManager2.f56055g, vmFlowManager2.f56056h, Accounts.getAccountId(VmFlowManager.this.f56050b));
                return;
            }
            if (i7 == 6) {
                L.d("VmFlowManager", "MSG_DELETE_VMOS:");
                VMBridge.VmDeleteStatusCallback vmDeleteStatusCallback = (VMBridge.VmDeleteStatusCallback) message.obj;
                vmDeleteStatusCallback.onDeleteStart();
                net.easyconn.carman.mirror.vm.d.d().i();
                net.easyconn.carman.mirror.vm.d.d().j(null);
                VmFlowManager.this.j0(null);
                VMBridge.getImpl().deleteVMOSInner();
                if (VmFlowManager.this.f56053e != null && VmFlowManager.this.f56053e.delete()) {
                    L.d("VmFlowManager", "delete rom file:" + VmFlowManager.this.H());
                }
                vmDeleteStatusCallback.onDeleteComplete();
                return;
            }
            if (i7 == 7) {
                L.d("VmFlowManager", "run MSG_RESTART_VM");
                VmFlowManager.this.f56070v = true;
                VmFlowManager.this.u0();
                return;
            }
            if (i7 != 8) {
                return;
            }
            File file2 = new File(net.easyconn.carman.common.base.x.a().getExternalFilesDir(""), "/roms/sdk.zip");
            File file3 = new File(net.easyconn.carman.common.base.x.a().getDataDir(), "osimg");
            L.d("VmFlowManager", "vm2RomFile:" + file2.exists());
            L.d("VmFlowManager", "vm2DataFile:" + file3.exists() + "  vm2DataFile:" + file3);
            if (file2.exists()) {
                L.d("VmFlowManager", "vm2RomFile exists, delete it");
                file2.delete();
            }
            if (file3.exists()) {
                VmFlowManager.C(file3);
                L.d("VmFlowManager", "vm2DataFile exists, delete it:");
            }
        }
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final VmFlowManager f56084a = new VmFlowManager(null);
    }

    /* synthetic */ VmFlowManager(a aVar) {
        this();
    }

    public static boolean C(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                C(file2);
            }
        }
        return file.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String H() {
        String absolutePath = this.f56053e.getAbsolutePath();
        L.d("VmFlowManager", "getDownloadRomSavePath: " + absolutePath);
        return absolutePath;
    }

    public static VmFlowManager K() {
        return i.f56084a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        if (VMBridge.getImpl().isRomInstalling()) {
            L.d("VmFlowManager", "installVMInner: isRomInstalling return!");
            return;
        }
        if (VMBridge.getImpl().isRunning()) {
            VMBridge.getImpl().shutdown();
        }
        boolean zInstallVMInner = VMBridge.getImpl().installVMInner(this.f56053e);
        L.d("VmFlowManager", "installVMInner: installVmSucceed=" + zInstallVMInner);
        if (zInstallVMInner) {
            o0.q().v(null);
            j0(net.easyconn.carman.mirror.vm.d.d().g());
            String strH = H();
            if (FileUtils.isFileExist(strH)) {
                L.d("VmFlowManager", "installVMInner: romPath=" + strH + " isDelete=" + FileUtils.deleteFile(strH));
            }
            if (MirrorUtils.isMirroring()) {
                L.d("VmFlowManager", "MediaProjectService or Split Mirror is already open");
                return;
            }
            if (Config.supportCustomStartup()) {
                L.e("VmFlowManager", "installVMInner return because sdk");
                return;
            }
            this.f56068t = true;
            L.d("VmFlowManager", "installVMInner: mIsInstallVmCompleteStart=" + this.f56068t);
            if (M() != null) {
                L.d("VmFlowManager", "installVMInner: use last stored size to start vm");
                u0();
                return;
            }
            L.d("VmFlowManager", "installVMInner: use last phone size to start vm");
            DisplayMetrics displayMetrics = net.easyconn.carman.common.base.x.a().getResources().getDisplayMetrics();
            VMBridge.VMSizeBean vMSizeBean = new VMBridge.VMSizeBean();
            Size sizeL = t0.L();
            if (sizeL != null) {
                vMSizeBean.width = sizeL.getWidth();
                vMSizeBean.height = sizeL.getHeight();
            } else {
                vMSizeBean.width = displayMetrics.widthPixels;
                vMSizeBean.height = displayMetrics.heightPixels;
            }
            vMSizeBean.dpi = displayMetrics.densityDpi;
            vMSizeBean.isDAProduct = net.easyconn.carman.common.base.o0.z().H();
            s0(new Size(vMSizeBean.width, vMSizeBean.height), vMSizeBean.dpi, vMSizeBean.isDAProduct);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z() {
        K().p0("mShutdownVMWithMirrorRunnable");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(int i7, String str) {
        Iterator it = this.f56061m.iterator();
        while (it.hasNext()) {
            ((VMBridge.VmMessageCallback) it.next()).onStartVmError(this.f56059k, i7, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0() {
        Iterator it = this.f56061m.iterator();
        while (it.hasNext()) {
            ((VMBridge.VmMessageCallback) it.next()).onStartVmProgress(this.f56059k, this.f56060l);
        }
    }

    private void g0() {
        List<net.easyconn.carman.common.base.mirror.f> listG = net.easyconn.carman.common.base.mirror.h.f().g();
        if (listG != null) {
            net.easyconn.carman.common.base.mirror.f fVar = null;
            for (net.easyconn.carman.common.base.mirror.f fVar2 : listG) {
                if (fVar2 instanceof e2) {
                    break;
                } else {
                    fVar = fVar2;
                }
            }
            if (fVar != null) {
                net.easyconn.carman.common.base.mirror.h.f().u(fVar);
            } else {
                net.easyconn.carman.common.base.mirror.h.f().q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(VMBridge.VmRomInfoBean vmRomInfoBean) {
        this.f56065q = vmRomInfoBean;
        String str = "vmos_installed_rom_key" + VMBridge.getImpl().getVmId();
        String json = vmRomInfoBean != null ? GsonUtils.toJson(vmRomInfoBean) : "";
        SpUtil.put(this.f56050b, str, json);
        L.d("VmFlowManager", "saveInstalledRomInfo: " + str + " ,jsonStr=" + json);
    }

    private void k0(VMBridge.VMSizeBean vMSizeBean) {
        SpUtil.put(this.f56050b, "vmos_size_" + VMBridge.getImpl().getVmId(), vMSizeBean);
        L.d("VmFlowManager", "saveLastSize: mLastSizeKey=vmos_size_" + VMBridge.getImpl().getVmId() + " ,vmSizeBean=" + vMSizeBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(boolean z6) {
        this.f56058j = z6;
        L.d("VmFlowManager", "mIsBootCompleted: " + z6);
    }

    private void m0(int i7) {
        this.f56056h = i7;
        L.d("VmFlowManager", "setDpiLogic: " + this.f56056h);
    }

    private void n0(boolean z6) {
        this.f56057i = z6;
        L.d("VmFlowManager", "setIsDAProduct: " + z6);
    }

    private void t0(Size size, int i7, int i8, boolean z6, boolean z7) {
        long j7;
        L.d("VmFlowManager", "startVMInner: size=" + size + " ,dpi=" + i7 + " ,dpiLogic=" + i8 + " ,isDAProduct=" + z6 + " ,needConvert=" + z7 + "\nlast mSize=" + this.f56054f + ",mDpi=" + this.f56055g + " ,mIsDAProduct=" + this.f56057i + " ,mIsInstallVmCompleteStart=" + this.f56068t);
        boolean z8 = this.f56068t;
        this.f56068t = false;
        if (size == null || size.getHeight() <= 0 || size.getWidth() <= 0) {
            L.e("VmFlowManager", "startVMInner: size is invalid, return!");
            return;
        }
        L.d("VmFlowManager", "startVMInner: needConvert=" + z7);
        if (z7) {
            i7 = z(size, i7);
        } else {
            m0(i8);
        }
        if (VMBridge.getImpl().isLaunching() || VMBridge.getImpl().isRunning()) {
            L.d("VmFlowManager", "startVMInner: be starting or running");
            if (size.equals(this.f56054f) && i7 == this.f56055g && z6 == this.f56057i) {
                L.d("VmFlowManager", "startVMInner: size & dpi & isDAProduct not changed, return!");
                return;
            } else {
                p0("startVMInner");
                j7 = 1000;
            }
        } else {
            j7 = 0;
        }
        this.f56054f = size;
        this.f56055g = i7;
        n0(z6);
        VMBridge.VMSizeBean vMSizeBean = new VMBridge.VMSizeBean();
        vMSizeBean.width = size.getWidth();
        vMSizeBean.height = size.getHeight();
        vMSizeBean.dpi = i7;
        vMSizeBean.dpiLogic = this.f56056h;
        vMSizeBean.isDAProduct = z6;
        k0(vMSizeBean);
        if (!W()) {
            L.e("VmFlowManager", "startVMInner: rom is not install, not allow start!");
            return;
        }
        if (VMBridge.getImpl().isRomInstalling()) {
            L.w("VmFlowManager", "startVMInner:RomUpdate RomInstalling, return!");
            return;
        }
        String[] strArr = {"VirtualMachineLayer", "TwinSpaceUninstallLayer", "TwinSpaceLauncherLayer"};
        boolean z9 = false;
        for (int i9 = 0; i9 < 3; i9++) {
            if (net.easyconn.carman.common.base.mirror.h.f().e(strArr[i9]) != null) {
                z9 = true;
            }
        }
        L.d("VmFlowManager", "startVMInner: isInstallVmCompleteStart=" + z8 + " ,isVmFront=" + z9);
        if (!z8 && Config.onlyStartupVmWhenShowIn() && !z9 && !this.f56070v) {
            L.w("VmFlowManager", "startVMInner: onlyStartupVmWhenShowIn, return!");
            return;
        }
        this.f56070v = false;
        this.f56052d.removeMessages(4);
        this.f56052d.sendEmptyMessageDelayed(4, j7);
        L.d("VmFlowManager", "startVMInner: MSG_START_VM delay=" + j7);
    }

    public static int v(int i7, int i8) {
        L.d("VmFlowManager", "calculateDpi: width=" + i7 + " ,height=" + i8);
        int iMin = Math.min(i7, i8);
        int iMax = Math.max(i7, i8);
        boolean z6 = i7 > i8;
        L.d("VmFlowManager", "calculateDpi: min=" + iMin + " ,max=" + iMax + " ,isLand=" + z6);
        if (z6 && iMax == 1920 && iMin == 720) {
            return 320;
        }
        float f7 = iMin / iMax;
        int i9 = 8;
        if (z6) {
            if (f7 >= 0.5f) {
                i9 = 12;
            }
        } else if (f7 >= 0.85f) {
            i9 = 4;
        }
        return w(iMin * iMax, LogSeverity.EMERGENCY_VALUE, 480, 200, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        if (this.f56049a == 0) {
            return;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.f56049a) / 1000;
        this.f56049a = 0L;
        new HashMap().put("time", Long.valueOf(jCurrentTimeMillis));
        i1.onAction(NewMotion.TWIN_SPACE_TIME.value, String.valueOf(jCurrentTimeMillis));
    }

    private static int w(int i7, int i8, int i9, int i10, int i11) {
        if (i7 > i8 * i9) {
            return w(i7, i8 + 40, i9 + 40, i10 + i11, i11);
        }
        L.d("VmFlowManager", "calculateDpi: " + i10);
        return i10;
    }

    private int z(Size size, int i7) {
        L.i("VmFlowManager", "convertToPad: -----START----- dpi=" + i7 + " ,size=" + size);
        int width = size.getWidth();
        int height = size.getHeight();
        float fMin = ((float) Math.min(width, height)) * 160.0f;
        int i8 = (int) (fMin / ((float) 600));
        int i9 = (int) (fMin / ((float) LogSeverity.EMERGENCY_VALUE));
        L.d("VmFlowManager", "convertToPad: dpiMaxLogic=" + i8 + " ,dpiMaxPhysic=" + i9);
        if (width < height) {
            L.d("VmFlowManager", "convertToPad: 竖屏车机，不需要设置高德地图平板模式,逻辑dpi使用计算推荐的dpi");
            m0(v(width, height));
        } else {
            L.d("VmFlowManager", "convertToPad: 横屏车机，需要设置高德地图平板模式,逻辑dpi使用支持高德pad模式反推得到的dpi");
            m0(i8);
        }
        int width2 = size.getWidth();
        int height2 = size.getHeight();
        int iMin = Math.min(width2, height2);
        float f7 = i9;
        L.i("VmFlowManager", "convertToPad: screenInches=" + Math.sqrt(Math.pow(width2 / f7, 2.0d) + Math.pow(height2 / f7, 2.0d)) + " ,dpMin=" + ((iMin * 160.0f) / f7));
        return i9;
    }

    protected boolean A(AssetManager assetManager, String str, File file, byte[] bArr, boolean z6) throws IOException {
        long length;
        L.d("VmFlowManager", "copyFile: assetFile=" + str + " ,outputFile=" + file);
        InputStream inputStreamOpen = assetManager.open(str);
        if (inputStreamOpen == null) {
            L.e("VmFlowManager", "copyFile: not found rom in assets");
            c0(VMBridge.StartVmStep.ExtraFromAsset, -1, "not found rom in assets");
            return false;
        }
        File file2 = new File(file.getAbsolutePath() + ".tmp");
        if (file2.exists() && !file2.delete()) {
            return false;
        }
        file2.getParentFile().mkdirs();
        file2.createNewFile();
        if (z6) {
            AssetFileDescriptor assetFileDescriptorOpenFd = assetManager.openFd(str);
            try {
                length = assetFileDescriptorOpenFd.getLength();
                assetFileDescriptorOpenFd.close();
            } finally {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
            }
        } else {
            length = 0;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
        if (z6) {
            try {
                d0(VMBridge.StartVmStep.ExtraFromAsset, 0);
            } catch (Throwable th2) {
                try {
                    bufferedOutputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    throw th2;
                }
            }
        }
        int i7 = 0;
        while (true) {
            int i8 = inputStreamOpen.read(bArr);
            if (i8 <= 0) {
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                file2.renameTo(file);
                L.d("VmFlowManager", String.format("copy %s -> %s", str, file));
                return true;
            }
            bufferedOutputStream.write(bArr, 0, i8);
            i7 += i8;
            if (z6 && length > 0) {
                d0(VMBridge.StartVmStep.ExtraFromAsset, (int) (((long) (i7 * 100)) / length));
            }
        }
    }

    public void B() {
        L.d("VmFlowManager", "createVM: ");
        this.f56052d.removeMessages(1);
        this.f56052d.sendEmptyMessage(1);
    }

    public void D() {
        h hVar = this.f56052d;
        if (hVar != null) {
            Message.obtain(hVar, 8, null).sendToTarget();
        }
    }

    public void E(VMBridge.VmDeleteStatusCallback vmDeleteStatusCallback) {
        this.f56052d.removeMessages(6);
        Message.obtain(this.f56052d, 6, vmDeleteStatusCallback).sendToTarget();
    }

    public String F() {
        return f2.b.e().j();
    }

    public float G(VMBridge.VmRomInfoBean vmRomInfoBean) {
        float fC = n0.f().c(n0.f().e(vmRomInfoBean, H()));
        L.d("VmFlowManager", "getDownloadProgress: " + fC);
        return fC;
    }

    public byte I(VMBridge.VmRomInfoBean vmRomInfoBean) {
        byte bD = n0.f().d(n0.f().e(vmRomInfoBean, H()));
        L.d("VmFlowManager", "getDownloadStatus: " + ((int) bD));
        return bD;
    }

    public VMBridge.VmRomInfoBean J() {
        VMBridge.VmRomInfoBean vmRomInfoBean = this.f56065q;
        if (vmRomInfoBean == null) {
            String str = "vmos_installed_rom_key" + VMBridge.getImpl().getVmId();
            String string = SpUtil.getString(this.f56050b, str, "");
            L.d("VmFlowManager", "getInstalledRomInfo: " + str + " ,jsonStr=" + string);
            vmRomInfoBean = !TextUtils.isEmpty(string) ? (VMBridge.VmRomInfoBean) GsonUtils.fromJson(string, VMBridge.VmRomInfoBean.class) : null;
        }
        L.d("VmFlowManager", "getInstalledRomInfo: " + vmRomInfoBean);
        return vmRomInfoBean;
    }

    public String L() {
        L.d("VmFlowManager", "getLastShowAppPkgName: " + this.f56066r);
        return this.f56066r;
    }

    public VMBridge.VMSizeBean M() {
        String string = SpUtil.getString(this.f56050b, "vmos_size_" + VMBridge.getImpl().getVmId(), "");
        L.d("VmFlowManager", "getLastSize: mLastSizeKey=vmos_size_" + VMBridge.getImpl().getVmId() + " ,jsonStr=" + string);
        return VMBridge.VMSizeBean.parseJsonStr(string);
    }

    public float N() {
        VMBridge.VmRomInfoBean vmRomInfoBeanG = net.easyconn.carman.mirror.vm.d.d().g();
        float f7 = vmRomInfoBeanG != null ? vmRomInfoBeanG.versionCode : 0.0f;
        float installedRomVersionCode = VMBridge.getImpl().getInstalledRomVersionCode();
        L.d("VmFlowManager", "getLastVmVersion: lastVmOnlineDownloadVersion=" + f7 + " ,realVmRomVersion=" + installedRomVersionCode);
        return installedRomVersionCode;
    }

    public int O(VMBridge.VmRomInfoBean vmRomInfoBean) {
        return n0.f().g(n0.f().e(vmRomInfoBean, H()));
    }

    public void P(VMBridge.UpdateRomCallback updateRomCallback) {
        net.easyconn.carman.mirror.vm.d.d().f(true, N(), new a(updateRomCallback));
    }

    public int Q(VMBridge.VmRomInfoBean vmRomInfoBean) {
        return n0.f().h(n0.f().e(vmRomInfoBean, H()));
    }

    public void R(Application application, boolean z6) {
        String strE = f2.a.e(application);
        L.w("VmFlowManager", "initialize: application=" + application + " ,currentProcessName=" + strE + " ,debug=" + z6);
        VMBridge.getImpl().initialize(application, z6);
        if (strE.equalsIgnoreCase(application.getPackageName())) {
            this.f56050b = application;
            this.f56053e = new File(this.f56050b.getExternalFilesDir(""), "/roms/sdk.zip");
            L.d("VmFlowManager", "initialize: mRomFile=" + this.f56053e);
            HandlerThread handlerThread = new HandlerThread("VmFlowManager");
            this.f56051c = handlerThread;
            handlerThread.start();
            this.f56052d = new h(this.f56051c.getLooper());
            this.f56069u = true;
            B();
        }
    }

    public void S() {
        L.d("VmFlowManager", "installVM: ");
        this.f56052d.removeMessages(3);
        this.f56052d.sendEmptyMessage(3);
    }

    public boolean U() {
        L.d("VmFlowManager", "mIsBootCompleted: " + this.f56058j);
        return this.f56058j;
    }

    public boolean V() {
        if (this.f56053e == null) {
            return false;
        }
        return FileUtils.isFileExist(H());
    }

    public boolean W() {
        boolean zIsRomNotInstalled = VMBridge.getImpl().isRomNotInstalled();
        StringBuilder sb = new StringBuilder();
        sb.append("isRomInstalled: ");
        sb.append(!zIsRomNotInstalled);
        sb.append(" ,InstalledRomInfo=");
        sb.append(J());
        L.d("VmFlowManager", sb.toString());
        return !zIsRomNotInstalled;
    }

    public boolean X() {
        boolean zIsRomInstalling = VMBridge.getImpl().isRomInstalling();
        L.d("VmFlowManager", "isRomInstalling: " + zIsRomInstalling + " ,InstalledRomInfo=" + J());
        return zIsRomInstalling;
    }

    public boolean Y() {
        boolean z6 = (W() || V()) ? false : true;
        L.d("VmFlowManager", "isRomNotDownloaded: " + z6);
        return z6;
    }

    protected void c0(VMBridge.StartVmStep startVmStep, final int i7, final String str) {
        L.w("VmFlowManager", "onStartVmError: step=" + startVmStep + " ,error=" + i7 + " ,msg=" + str);
        this.f56059k = startVmStep;
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f56221b.a0(i7, str);
            }
        });
    }

    protected void d0(VMBridge.StartVmStep startVmStep, int i7) {
        L.d("VmFlowManager", "onStartVmProgress: step=" + startVmStep + " ,progress=" + i7);
        this.f56059k = startVmStep;
        this.f56060l = i7;
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f56224b.b0();
            }
        });
        if (startVmStep == VMBridge.StartVmStep.Install && i7 == 100) {
            net.easyconn.carman.mirror.vm.d.d().i();
        }
    }

    public void e0() {
        n0.f().i(n0.f().e(net.easyconn.carman.mirror.vm.d.d().c(), H()));
    }

    public void f0() {
        L.d("VmFlowManager", "prepareVMSurfaceView: " + this.f56054f);
        VMBridge.getImpl().prepareVMSurfaceView(this.f56054f);
    }

    public void h0(VMBridge.VmMessageCallback vmMessageCallback) {
        L.d("VmFlowManager", "removeVmMsgCallback: " + vmMessageCallback);
        this.f56061m.remove(vmMessageCallback);
    }

    public void i0(VMBridge.VmRomDownloadListener vmRomDownloadListener) {
        L.d("VmFlowManager", "removeRomDownloadListener: " + vmRomDownloadListener);
        this.f56064p.remove(vmRomDownloadListener);
    }

    public void o0(int i7) {
        L.d("VmFlowManager", "setRomDownloadCallbackProgressTimes: " + i7);
        n0.f().j(i7);
    }

    public void p0(String str) {
        L.d("VmFlowManager", "shutdown: " + str);
        h hVar = this.f56052d;
        if (hVar != null) {
            hVar.removeMessages(4);
            this.f56052d.removeMessages(7);
        }
        VMBridge.getImpl().shutdown();
    }

    public void q0(String str, boolean z6) {
        L.d("VmFlowManager", "shutdownVMWithMirror: from=" + str + " ,showToast=" + z6 + ", showVmShutdownToast:" + this.f56069u);
        if (Config.supportVirtualLauncher()) {
            if (this.f56069u && z6 && (VMBridge.getImpl().isRunning() || VMBridge.getImpl().isLaunching())) {
                L.d("VmFlowManager", "MToast: vm_tips_startmirror_shutdown");
                this.f56069u = false;
                net.easyconn.carman.common.base.mirror.v.j(net.easyconn.carman.common.base.x.a().getString(R.string.vm_tips_startmirror_shutdown));
            }
            g0();
            x("shutdownVMWithMirror");
            L.d("VmFlowManager", "shutdownVMWithMirror: executeDelay " + this.f56071w);
            net.easyconn.carman.j.i().g(this.f56071w, 15000);
        }
    }

    public void r0(VMBridge.VmRomInfoBean vmRomInfoBean) {
        String strF = F();
        if (!TextUtils.isEmpty(strF)) {
            vmRomInfoBean.romPath = strF;
            L.d("VmFlowManager", "setDebugLocalRom path=" + vmRomInfoBean.romPath);
        }
        BaseDownloadTask baseDownloadTaskE = n0.f().e(vmRomInfoBean, H());
        if (baseDownloadTaskE != null && baseDownloadTaskE.isRunning() && -2 == n0.f().d(baseDownloadTaskE)) {
            n0.f().b(baseDownloadTaskE);
        } else {
            n0.f().k(baseDownloadTaskE, vmRomInfoBean, this.f56072x);
        }
    }

    public void s0(Size size, int i7, boolean z6) {
        L.d("VmFlowManager", "startVM: size=" + size + " ,dpi=" + i7 + " ,isDAProduct=" + z6);
        this.f56049a = System.currentTimeMillis();
        t0(size, i7, 0, z6, true);
    }

    public void t(VMBridge.VmMessageCallback vmMessageCallback) {
        if (this.f56061m.contains(vmMessageCallback)) {
            return;
        }
        L.d("VmFlowManager", "addVmMsgCallback: " + vmMessageCallback);
        this.f56061m.add(vmMessageCallback);
    }

    public void u(VMBridge.VmRomDownloadListener vmRomDownloadListener) {
        L.d("VmFlowManager", "addRomDownloadListener: " + vmRomDownloadListener);
        if (this.f56064p.contains(vmRomDownloadListener)) {
            return;
        }
        this.f56064p.add(vmRomDownloadListener);
    }

    public void u0() {
        int i7;
        L.d("VmFlowManager", "startVMWithLastSize: ");
        VMBridge.VMSizeBean vMSizeBeanM = M();
        if (vMSizeBeanM != null) {
            Size size = new Size(vMSizeBeanM.width, vMSizeBeanM.height);
            int i8 = vMSizeBeanM.dpiLogic;
            if (i8 == 0) {
                L.d("VmFlowManager", "startVMWithLastSize: lastSize.dpiLogic == 0");
                z(size, vMSizeBeanM.dpi);
                i7 = this.f56056h;
            } else {
                i7 = i8;
            }
            t0(size, vMSizeBeanM.dpi, i7, vMSizeBeanM.isDAProduct, false);
        }
    }

    public void x(String str) {
        L.d("VmFlowManager", "cancelShutdownVMWithMirror: from: " + str + " ,removeExecuteDelay: " + this.f56071w);
        net.easyconn.carman.j.i().n(this.f56071w);
    }

    public void y() {
        if (TextUtils.isEmpty(F())) {
            return;
        }
        net.easyconn.carman.mirror.vm.d.d().k(null);
        net.easyconn.carman.mirror.vm.d.d().i();
        if (W()) {
            L.d("VmFlowManager", "deleteVMOS");
            E(new c());
        }
    }

    private VmFlowManager() {
        this.f56057i = false;
        this.f56058j = false;
        this.f56059k = VMBridge.StartVmStep.UnKonw;
        this.f56060l = 0;
        this.f56061m = new CopyOnWriteArrayList();
        this.f56062n = new CopyOnWriteArrayList();
        this.f56063o = new CopyOnWriteArrayList();
        this.f56064p = new CopyOnWriteArrayList();
        this.f56065q = null;
        this.f56066r = "";
        this.f56067s = "";
        this.f56068t = false;
        this.f56069u = false;
        this.f56070v = false;
        this.f56071w = new Runnable() { // from class: net.easyconn.carman.mirror.vm.s
            @Override // java.lang.Runnable
            public final void run() {
                VmFlowManager.Z();
            }
        };
        this.f56072x = new b();
        this.f56073y = new d();
        this.f56074z = new e();
        f fVar = new f();
        this.A = fVar;
        g gVar = new g();
        this.B = gVar;
        VMBridge.getImpl().setMessageCallback(fVar);
        VMBridge.getImpl().setVmFuncCallback(gVar);
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        b0VarM.d(this.f56074z);
        b0VarM.b(this.f56073y);
    }
}
