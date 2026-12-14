package v3;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ViewAnimator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.mirror.MirrorVMCard;
import net.easyconn.carman.mirror.PalaceGridItemTwinSpaceApp;
import net.easyconn.carman.mirror.PalaceGridItemTwinSpaceUninstall;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.TwinSpaceBootingView;
import net.easyconn.carman.view.TwinSpaceDownloadView;
import net.easyconn.carman.view.TwinSpacePalaceLauncherGridView;
import net.easyconn.custom.home.palace_grid.PalaceGridHolder;

/* JADX INFO: loaded from: classes7.dex */
public class q extends e2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewAnimator f60496b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TwinSpaceDownloadView f60497f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TwinSpaceBootingView f60498g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TwinSpacePalaceLauncherGridView f60499h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private PalaceGridHolder f60500i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final VMBridge.VmRomDownloadListener f60501j0 = new a();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private VMBridge.VmMessageCallback f60502k0 = new b();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final net.easyconn.carman.mirror.vm.m f60503l0 = new c();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final net.easyconn.carman.mirror.vm.m f60504m0 = new e();

    class a extends VMBridge.VmRomDownloadListener {
        a() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void completed(VMBridge.VmRomInfoBean vmRomInfoBean) {
            if (q.this.f60497f0 != null) {
                q.this.f60497f0.B(vmRomInfoBean);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void error(VMBridge.VmRomInfoBean vmRomInfoBean, int i7) {
            if (q.this.f60497f0 != null) {
                q.this.f60497f0.C(vmRomInfoBean, i7);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void onProgress(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
            if (q.this.f60497f0 != null) {
                q.this.f60497f0.H(vmRomInfoBean, i7, i8);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmRomDownloadListener
        public void paused(VMBridge.VmRomInfoBean vmRomInfoBean, int i7, int i8) {
            if (q.this.f60497f0 != null) {
                q.this.f60497f0.J(vmRomInfoBean, i7, i8);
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
            L.d("TwinSpaceLauncherLayer", "onStartVmProgress  step=" + startVmStep + " ,progress=" + i7);
            if ((startVmStep == VMBridge.StartVmStep.Install || startVmStep == VMBridge.StartVmStep.Launch) && q.this.f60497f0 != null) {
                q.this.f60497f0.I(startVmStep, i7);
            }
        }
    }

    class c extends net.easyconn.carman.mirror.vm.m {
        c() {
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void d(List list) {
            L.d("TwinSpaceLauncherLayer", "onVmPowerOff()");
            if (q.this.f60499h0 != null) {
                q.this.f60496b.removeView(q.this.f60499h0);
                q.this.f60499h0 = null;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (q.this.f60498g0 == null) {
                q.this.f60498g0 = new TwinSpaceBootingView(q.this.getContext());
                q.this.f60496b.addView(q.this.f60498g0, layoutParams);
            }
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void e(List list) {
            L.d("TwinSpaceLauncherLayer", "onVmPowerOn()");
            q.this.S();
            if (q.this.f60497f0 != null) {
                q.this.f60496b.removeView(q.this.f60497f0);
                q.this.f60497f0 = null;
                VmFlowManager.K().i0(q.this.f60501j0);
                VmFlowManager.K().h0(q.this.f60502k0);
            }
            if (q.this.f60498g0 != null) {
                q.this.f60496b.removeView(q.this.f60498g0);
                q.this.f60498g0 = null;
            }
        }
    }

    class d extends MirrorStandardDialog.d {
        d() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCenterEnterClick() {
            super.onCenterEnterClick();
            SpUtil.put(q.this.getContext(), "IS_FIRST_LAUNCHER", Boolean.FALSE);
        }
    }

    class e extends net.easyconn.carman.mirror.vm.m {
        e() {
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void a(List list, VMBridge.InstallAppInfo installAppInfo, int i7) {
            super.a(list, installAppInfo, i7);
            L.d("TwinSpaceLauncherLayer", "onInstallAppStatusChanged:" + installAppInfo + "  installStatus=" + i7);
            int i8 = installAppInfo.vmInstallState;
            if (i8 == 5 || i8 == 0) {
                net.easyconn.carman.common.base.mirror.v.h(q.this.getContext(), installAppInfo.appName + q.this.getContext().getString(R.string.vm_app_install_failed));
                q.this.f60500i0.removePalaceGrid(installAppInfo.packageName + "-twin");
                return;
            }
            if (i8 == 1 || i8 == 6 || i8 == 2) {
                int iO = q.this.O(installAppInfo);
                int iFindPositionWithPalaceGrid = q.this.f60500i0.findPositionWithPalaceGrid(installAppInfo.packageName + "-twin");
                L.d("TwinSpaceLauncherLayer", "onInstallAppStatusChanged currentPosition=" + iFindPositionWithPalaceGrid + " , targetPosition=" + iO);
                if (iO >= 0) {
                    if (iFindPositionWithPalaceGrid + 1 > iO || iFindPositionWithPalaceGrid == -1) {
                        q.this.f60500i0.removePalaceGrid(installAppInfo.packageName + "-twin");
                        net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(installAppInfo.packageName + "-twin", installAppInfo.appName, PalaceGridItemTwinSpaceApp.class);
                        gVar.c(installAppInfo);
                        q.this.f60500i0.addPalaceGrid(iO, gVar);
                    }
                }
            }
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void b(List list, VMBridge.InstallAppInfo installAppInfo, int i7) {
            super.b(list, installAppInfo, i7);
            L.d("TwinSpaceLauncherLayer", "onUnInstallAppStatusChanged:" + installAppInfo + "  installStatus=" + i7);
            int i8 = installAppInfo.vmInstallState;
            if (i8 == 0 || i8 == 5) {
                q.this.f60500i0.removePalaceGrid(installAppInfo.packageName + "-twin");
            }
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void c(List list) {
            super.c(list);
            L.d("TwinSpaceLauncherLayer", "onVmListInited: ");
            q.this.U();
        }
    }

    private String N() {
        StringBuilder sb = new StringBuilder();
        sb.append(getResources().getString(R.string.vm_launcher_label));
        List listS = net.easyconn.carman.mirror.vm.o0.q().s();
        for (int i7 = 0; i7 < listS.size(); i7++) {
            sb.append(((VMBridge.VmAppLimitInfo) listS.get(i7)).appName);
            if (i7 != listS.size() - 1) {
                sb.append("、");
            }
        }
        return sb.toString();
    }

    private List P() {
        List<VMBridge.InstallAppInfo> listD = net.easyconn.carman.mirror.vm.e.d();
        ArrayList arrayList = new ArrayList();
        for (VMBridge.InstallAppInfo installAppInfo : listD) {
            String str = installAppInfo.packageName;
            net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(str + "-twin", installAppInfo.appName, PalaceGridItemTwinSpaceApp.class);
            gVar.c(installAppInfo);
            arrayList.add(gVar);
        }
        return arrayList;
    }

    private boolean Q() {
        boolean zB = y3.c.b();
        L.d("TwinSpaceLauncherLayer", ",supportVM=" + zB);
        return !zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(View view) {
        T(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (this.f60496b == null) {
            L.e(TAG(), "onAddLauncherView error ,viewAnimator is NULL");
            return;
        }
        if (Q()) {
            L.d(TAG(), "isHideGridView is true");
            return;
        }
        if (this.f60499h0 != null) {
            L.d(TAG(), "Launcher view is exists,viewAnimator getCurrentView：" + this.f60496b.getCurrentView());
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        TwinSpacePalaceLauncherGridView twinSpacePalaceLauncherGridView = new TwinSpacePalaceLauncherGridView(getContext());
        this.f60499h0 = twinSpacePalaceLauncherGridView;
        this.f60500i0 = twinSpacePalaceLauncherGridView.getPalaceGridHolder();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemTwinSpaceUninstall.KEY_TWIN_SPACE, getResources().getString(R.string.vm_app_uninstall), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_delete, PalaceGridItemTwinSpaceUninstall.class));
        this.f60500i0.addPalaceGridList(arrayList);
        U();
        T(true);
        this.f60499h0.setOnTitleActionClickListener(new net.easyconn.carman.common.base.mirror.b0() { // from class: v3.p
            @Override // net.easyconn.carman.common.base.mirror.b0
            public final void onActionClick(View view) {
                this.f60495a.R(view);
            }
        });
        this.f60496b.addView(this.f60499h0, layoutParams);
    }

    private void T(boolean z6) {
        MirrorStandardDialog mirrorStandardDialog;
        if ((!z6 || SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "IS_FIRST_LAUNCHER", true)) && (mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class)) != null) {
            mirrorStandardDialog.setTitle(R.string.notice_cozy);
            mirrorStandardDialog.setContent(N(), 3);
            mirrorStandardDialog.setCanceledOnTouchOutside(false);
            mirrorStandardDialog.setCenterEnterText(R.string.i_know);
            mirrorStandardDialog.setActionListener(new d());
            mirrorStandardDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (this.f60499h0 == null) {
            L.e("TwinSpaceLauncherLayer", "twinSpacePalaceGridView is null");
            return;
        }
        if (Q()) {
            L.d(TAG(), "isHideGridView is true");
            return;
        }
        List<net.easyconn.custom.home.palace_grid.g> listP = P();
        int iFindPositionWithPalaceGrid = this.f60500i0.findPositionWithPalaceGrid(PalaceGridItemTwinSpaceUninstall.KEY_TWIN_SPACE);
        if (iFindPositionWithPalaceGrid < 0) {
            L.w("TwinSpaceLauncherLayer", "twin manager app icon does not found, Cannot add twinSpace app icon");
            return;
        }
        this.f60500i0.addPalaceGridList(iFindPositionWithPalaceGrid, listP);
        PalaceGridItemTwinSpaceApp.setRomUpdateSkip(false);
        net.easyconn.carman.mirror.vm.c0.l0().V0(this.f60504m0);
        L.d("TwinSpaceLauncherLayer", "refreshVmList: size:" + listP.size());
    }

    public static void V(Context context) {
        net.easyconn.carman.common.base.mirror.h.f().A(new q());
        MirrorVMCard.showVmBackGroundLayer();
        uAction();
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
        L.d("TwinSpaceLauncherLayer", "startVM: dpi=" + i7 + ", width=" + width + ", height=" + height);
        VmFlowManager.K().s0(new Size(width, height), i7, net.easyconn.carman.common.base.o0.z().H());
    }

    private static void uAction() {
        String str;
        HashMap map = new HashMap();
        if (y3.b.g() && y3.b.f() && y3.b.h()) {
            str = "vip-mapbox-spotify+平行世界";
        } else if (y3.b.g() && y3.b.f()) {
            str = "vip-mapbox-spotify";
        } else if (y3.b.f() || y3.b.f()) {
            str = "vip-mapbox";
        } else {
            str = y3.b.g() ? "vip-spotify" : "vip-none";
        }
        map.put(str, "Twin-Space");
        i1.onAction(NewMotion.APP_FUNCTION_CARD_USE.value, map);
    }

    public int O(VMBridge.InstallAppInfo installAppInfo) {
        int iFindPositionWithPalaceGrid;
        List listD = net.easyconn.carman.mirror.vm.e.d();
        VMBridge.InstallAppInfo installAppInfo2 = null;
        for (int i7 = 0; i7 < listD.size() - 1; i7++) {
            if (((VMBridge.InstallAppInfo) listD.get(i7)).packageName.equals(installAppInfo.packageName)) {
                installAppInfo2 = (VMBridge.InstallAppInfo) listD.get(i7 + 1);
            }
        }
        if (installAppInfo2 != null) {
            iFindPositionWithPalaceGrid = this.f60500i0.findPositionWithPalaceGrid(installAppInfo2.packageName + "-twin");
            if (iFindPositionWithPalaceGrid < 0) {
                iFindPositionWithPalaceGrid = this.f60500i0.findPositionWithPalaceGrid(PalaceGridItemTwinSpaceUninstall.KEY_TWIN_SPACE);
            }
        } else {
            iFindPositionWithPalaceGrid = this.f60500i0.findPositionWithPalaceGrid(PalaceGridItemTwinSpaceUninstall.KEY_TWIN_SPACE);
        }
        L.d("TwinSpaceLauncherLayer", "getInsertPosition: " + installAppInfo.appName + ",result=" + iFindPositionWithPalaceGrid + ", targetApp=" + installAppInfo2);
        return iFindPositionWithPalaceGrid;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "TwinSpaceLauncherLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.layer_twin_space_view_animator;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(final View view) {
        super.onCreate(view);
        this.f60496b = (ViewAnimator) view.findViewById(net.easyconn.carman.ec.R.id.view_animator);
        net.easyconn.carman.mirror.vm.c0.l0().V0(this.f60503l0);
        boolean z6 = getContext() instanceof Activity;
        if (VmFlowManager.K().W() && !VMBridge.getImpl().isRunning() && !VMBridge.getImpl().isLaunching()) {
            L.d(TAG(), "onCreate: start VM");
            if (z6) {
                this.f60496b.post(new Runnable() { // from class: v3.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60493b.lambda$onCreate$0(view);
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
            this.f60497f0 = twinSpaceDownloadView;
            this.f60496b.addView(twinSpaceDownloadView, layoutParams);
            VmFlowManager.K().u(this.f60501j0);
            VmFlowManager.K().t(this.f60502k0);
            L.d(TAG(), "addView(mTwinSpaceDownloadView)");
            return;
        }
        if (zU) {
            S();
            return;
        }
        TwinSpaceBootingView twinSpaceBootingView = new TwinSpaceBootingView(getContext());
        this.f60498g0 = twinSpaceBootingView;
        this.f60496b.addView(twinSpaceBootingView, layoutParams);
        L.d(TAG(), "addView(mTwinSpaceBootingView)");
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        net.easyconn.carman.mirror.vm.c0.l0().e1(this.f60503l0);
        net.easyconn.carman.mirror.vm.c0.l0().e1(this.f60504m0);
        TwinSpacePalaceLauncherGridView twinSpacePalaceLauncherGridView = this.f60499h0;
        if (twinSpacePalaceLauncherGridView != null) {
            twinSpacePalaceLauncherGridView.onDestroy();
        }
        TwinSpaceDownloadView twinSpaceDownloadView = this.f60497f0;
        if (twinSpaceDownloadView != null) {
            twinSpaceDownloadView.onDestroy();
            VmFlowManager.K().i0(this.f60501j0);
            VmFlowManager.K().h0(this.f60502k0);
        }
    }
}
