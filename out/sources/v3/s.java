package v3;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ViewAnimator;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.mirror.PalaceGridItemTwinSpaceApp;
import net.easyconn.carman.mirror.PalaceGridItemTwinSpaceUninstallApp;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.view.TwinSpaceBootingView;
import net.easyconn.carman.view.TwinSpaceDownloadView;
import net.easyconn.carman.view.TwinSpacePalaceGridView;
import net.easyconn.custom.home.palace_grid.PalaceGridHolder;

/* JADX INFO: loaded from: classes7.dex */
public class s extends e2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewAnimator f60512b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TwinSpaceDownloadView f60513f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TwinSpaceBootingView f60514g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TwinSpacePalaceGridView f60515h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private PalaceGridHolder f60516i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final VMBridge.VmRomDownloadListener f60517j0 = new a();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private VMBridge.VmMessageCallback f60518k0 = new b();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final net.easyconn.carman.mirror.vm.m f60519l0 = new c();

    class a extends VMBridge.VmRomDownloadListener {
        a() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void completed(VMBridge.VmRomInfoBean vmRomInfoBean) {
            if (s.this.f60513f0 != null) {
                s.this.f60513f0.B(vmRomInfoBean);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void error(VMBridge.VmRomInfoBean vmRomInfoBean, int i7) {
            if (s.this.f60513f0 != null) {
                s.this.f60513f0.C(vmRomInfoBean, i7);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void onProgress(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
            if (s.this.f60513f0 != null) {
                s.this.f60513f0.H(vmRomInfoBean, i7, i8);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void paused(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
            if (s.this.f60513f0 != null) {
                s.this.f60513f0.J(vmRomInfoBean, i7, i8);
            }
        }
    }

    class b extends VMBridge.VmMessageCallback {
        b() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public String TAG() {
            return null;
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onStartVmError(VMBridge.StartVmStep startVmStep, int i7, String str) {
            super.onStartVmError(startVmStep, i7, str);
            L.d(TAG(), "onStartVmError");
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onStartVmProgress(VMBridge.StartVmStep startVmStep, int i7) {
            super.onStartVmProgress(startVmStep, i7);
            L.d("TwinSpaceUninstallLayer", "onStartVmProgress  step=" + startVmStep + " ,progress=" + i7);
            if ((startVmStep == VMBridge.StartVmStep.Install || startVmStep == VMBridge.StartVmStep.Launch) && s.this.f60513f0 != null) {
                s.this.f60513f0.I(startVmStep, i7);
            }
        }
    }

    class c extends net.easyconn.carman.mirror.vm.m {
        c() {
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void d(List list) {
            s.this.finish();
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void e(List list) {
            s.this.K();
            if (s.this.f60513f0 != null) {
                s.this.f60512b.removeView(s.this.f60513f0);
                s.this.f60513f0 = null;
                VmFlowManager.K().i0(s.this.f60517j0);
                VmFlowManager.K().h0(s.this.f60518k0);
            }
            if (s.this.f60514g0 != null) {
                s.this.f60512b.removeView(s.this.f60514g0);
                s.this.f60514g0 = null;
            }
        }
    }

    private List I() {
        List<VMBridge.InstallAppInfo> listD = net.easyconn.carman.mirror.vm.e.d();
        ArrayList arrayList = new ArrayList();
        for (VMBridge.InstallAppInfo installAppInfo : listD) {
            String str = installAppInfo.packageName;
            if (!PalaceGridItemTwinSpaceApp.PHONE_WHITE_PACKAGE.equals(str)) {
                net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(str + "-twin", installAppInfo.appName, PalaceGridItemTwinSpaceUninstallApp.class);
                gVar.c(installAppInfo);
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    private boolean J() {
        boolean zB = y3.c.b();
        L.d("TwinSpaceUninstallLayer", "supportVM=" + zB);
        return !zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (this.f60512b == null) {
            L.e(TAG(), "onAddLauncherView error ,viewAnimator is NULL");
            return;
        }
        if (J()) {
            L.d(TAG(), "isHideGridView is true");
            return;
        }
        if (this.f60515h0 != null) {
            L.d(TAG(), "Launcher view is exists,viewAnimator getCurrentView：" + this.f60512b.getCurrentView());
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        TwinSpacePalaceGridView twinSpacePalaceGridView = new TwinSpacePalaceGridView(getContext());
        this.f60515h0 = twinSpacePalaceGridView;
        this.f60516i0 = twinSpacePalaceGridView.getPalaceGridHolder();
        this.f60516i0.addPalaceGridList(I());
        this.f60512b.addView(this.f60515h0, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        int i7 = displayMetrics.densityDpi;
        int width = view.getWidth();
        int height = view.getHeight();
        if (net.easyconn.carman.mirror.vm.c0.T0()) {
            width = displayMetrics.widthPixels;
            height = displayMetrics.heightPixels;
        }
        L.d("TwinSpaceUninstallLayer", "startVM: dpi=" + i7 + ", width=" + width + ", height=" + height);
        VmFlowManager.K().s0(new Size(width, height), i7, net.easyconn.carman.common.base.o0.z().H());
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "TwinSpaceUninstallLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_twin_space_view_animator;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(final View view) {
        super.onCreate(view);
        this.f60512b = (ViewAnimator) view.findViewById(R.id.view_animator);
        net.easyconn.carman.mirror.vm.c0.l0().V0(this.f60519l0);
        boolean z6 = getContext() instanceof Activity;
        if (y3.c.b() && VmFlowManager.K().W() && !VMBridge.getImpl().isRunning() && !VMBridge.getImpl().isLaunching()) {
            L.d(TAG(), "onCreate: start VM");
            if (z6) {
                this.f60512b.post(new Runnable() { // from class: v3.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60510b.lambda$onCreate$0(view);
                    }
                });
            } else {
                VmFlowManager.K().u0();
            }
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        boolean zX = VmFlowManager.K().X();
        boolean zW = VmFlowManager.K().W();
        boolean zU = VmFlowManager.K().U();
        L.d(TAG(), "isRomInstalled=" + zW + " isRomInstalling=" + zX + ",isBootCompleted=" + zU + " isVmUpdate=false");
        if (!zW || zX) {
            TwinSpaceDownloadView twinSpaceDownloadView = new TwinSpaceDownloadView(getContext());
            this.f60513f0 = twinSpaceDownloadView;
            this.f60512b.addView(twinSpaceDownloadView, layoutParams);
            VmFlowManager.K().u(this.f60517j0);
            VmFlowManager.K().t(this.f60518k0);
            L.d(TAG(), "addView(mTwinSpaceDownloadView)");
            return;
        }
        if (zU) {
            K();
            return;
        }
        TwinSpaceBootingView twinSpaceBootingView = new TwinSpaceBootingView(getContext());
        this.f60514g0 = twinSpaceBootingView;
        this.f60512b.addView(twinSpaceBootingView, layoutParams);
        L.d(TAG(), "addView(mTwinSpaceBootingView)");
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        net.easyconn.carman.mirror.vm.c0.l0().e1(this.f60519l0);
        TwinSpacePalaceGridView twinSpacePalaceGridView = this.f60515h0;
        if (twinSpacePalaceGridView != null) {
            twinSpacePalaceGridView.onDestroy();
        }
        TwinSpaceDownloadView twinSpaceDownloadView = this.f60513f0;
        if (twinSpaceDownloadView != null) {
            twinSpaceDownloadView.onDestroy();
            VmFlowManager.K().i0(this.f60517j0);
            VmFlowManager.K().h0(this.f60518k0);
        }
    }
}
