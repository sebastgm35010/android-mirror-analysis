package v3;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ViewAnimator;
import net.easyconn.carman.bridge.ActivityBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.Vm2HelpDialog;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.mirror.vm.VM2RomPresenter;
import net.easyconn.carman.mirror.vm.VmNoticeDialog;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.TwinSpace2DownloadView;
import net.easyconn.carman.view.TwinSpaceBootingView;
import net.easyconn.carman.view.VM2PalaceGridView;

/* JADX INFO: loaded from: classes7.dex */
public class m0 extends e2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f60473b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ViewAnimator f60474f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private VM2PalaceGridView f60475g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TwinSpace2DownloadView f60476h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TwinSpaceBootingView f60477i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final net.easyconn.carman.mirror.vm.f f60478j0 = new a();

    class a extends net.easyconn.carman.mirror.vm.f {
        a() {
        }

        @Override // net.easyconn.carman.mirror.vm.f
        public void b() {
            L.d("VM2LauncherLayer", "onVmPowerOff()");
            ActivityBridge.getImpl().shortCutStartFragment(7);
        }

        @Override // net.easyconn.carman.mirror.vm.f
        public void c() {
            L.d("VM2LauncherLayer", "onVmPowerOn()");
            m0.this.K();
            if (m0.this.f60476h0 != null) {
                m0.this.f60474f0.removeView(m0.this.f60476h0);
                m0.this.f60476h0 = null;
            }
            if (m0.this.f60477i0 != null) {
                m0.this.f60474f0.removeView(m0.this.f60477i0);
                m0.this.f60477i0 = null;
            }
        }
    }

    private static void H(String str) {
        if (VM2RomPresenter.f56034i.i() && !TextUtils.isEmpty(str)) {
            L.d("VM2LauncherLayer", "checkRedirect(): " + str);
            x.J0(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I(View view) {
        SpUtil.put(net.easyconn.carman.common.base.x.a(), "IS_FIRST_START_VM", Boolean.FALSE);
        L("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J(String str) {
        net.easyconn.carman.common.base.mirror.y.b();
        if (VM2AppApi.f56023d.j()) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.speech_text_net_error);
        } else {
            net.easyconn.carman.common.base.mirror.h.f().A(new m0());
            H(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (this.f60474f0 == null) {
            L.e(TAG(), "onAddLauncherView error ,viewAnimator is NULL");
            return;
        }
        if (this.f60475g0 == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            VM2PalaceGridView vM2PalaceGridView = new VM2PalaceGridView(getContext());
            this.f60475g0 = vM2PalaceGridView;
            this.f60474f0.addView(vM2PalaceGridView, layoutParams);
            return;
        }
        L.d(TAG(), "Launcher view is exists,viewAnimator getCurrentView：" + this.f60474f0.getCurrentView());
    }

    public static void L(final String str) {
        if (!Accounts.isLogin(net.easyconn.carman.common.base.x.a())) {
            v4.i.N(net.easyconn.carman.common.base.x.a(), 4);
            return;
        }
        if (!y3.b.h()) {
            v4.i.G("twinspace");
            return;
        }
        if (!SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), Vm2HelpDialog.SHOW_VM2_HELP_DIALOG, false)) {
            SpUtil.put(net.easyconn.carman.common.base.x.a(), Vm2HelpDialog.SHOW_VM2_HELP_DIALOG, Boolean.TRUE);
            SpUtil.put(net.easyconn.carman.common.base.x.a(), Vm2HelpDialog.OPEN_VM2_CONNECT_COUNT, 1);
            L.d("VM2LauncherLayer", "set OPEN_VM2_CONNECT_COUNT = 1");
        }
        if (SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "IS_FIRST_START_VM", true)) {
            if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().n()) {
                VmNoticeDialog vmNoticeDialog = (VmNoticeDialog) net.easyconn.carman.common.base.mirror.d.d(VmNoticeDialog.class);
                vmNoticeDialog.setOnOkClickListener(new View.OnClickListener() { // from class: v3.k0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        m0.I(view);
                    }
                });
                vmNoticeDialog.show();
                return;
            }
            return;
        }
        if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof m0) {
            L.d("VM2LauncherLayer", "VM2LauncherLayer already at the top level");
            H(str);
            return;
        }
        z1.A().d();
        VM2AppApi vM2AppApi = VM2AppApi.f56023d;
        if (vM2AppApi.j()) {
            net.easyconn.carman.common.base.mirror.y.e(net.easyconn.carman.common.base.x.a());
            vM2AppApi.e(new Runnable() { // from class: v3.l0
                @Override // java.lang.Runnable
                public final void run() {
                    m0.J(str);
                }
            });
        } else {
            net.easyconn.carman.common.base.mirror.h.f().A(new m0());
            H(str);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "VM2LauncherLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.layer_twin_space_launcher;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60473b = (ViewGroup) view.findViewById(net.easyconn.carman.ec.R.id.ll_root);
        this.f60474f0 = (ViewAnimator) view.findViewById(net.easyconn.carman.ec.R.id.view_animator);
        VM2RomPresenter vM2RomPresenter = VM2RomPresenter.f56034i;
        vM2RomPresenter.k(this.f60478j0);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        boolean zI = vM2RomPresenter.i();
        boolean zH = vM2RomPresenter.h();
        boolean zG = vM2RomPresenter.g();
        L.d(TAG(), "isRomInstalled=" + zI + " ,isRomHasUpdate=" + zH + " ,isBootCompleted=" + zG);
        if (!zI || zH) {
            h.D();
            TwinSpace2DownloadView twinSpace2DownloadView = new TwinSpace2DownloadView(getContext());
            this.f60476h0 = twinSpace2DownloadView;
            this.f60474f0.addView(twinSpace2DownloadView, layoutParams);
            L.d(TAG(), "addView(mTwinSpaceDownloadView)");
            return;
        }
        if (zG) {
            K();
            return;
        }
        L.d(TAG(), "addView(mTwinSpaceLoadingNewView)");
        TwinSpaceBootingView twinSpaceBootingView = new TwinSpaceBootingView(getContext());
        this.f60477i0 = twinSpaceBootingView;
        this.f60474f0.addView(twinSpaceBootingView, layoutParams);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        VM2RomPresenter.f56034i.o(this.f60478j0);
        VM2PalaceGridView vM2PalaceGridView = this.f60475g0;
        if (vM2PalaceGridView != null) {
            vM2PalaceGridView.onDestroy();
        }
        TwinSpace2DownloadView twinSpace2DownloadView = this.f60476h0;
        if (twinSpace2DownloadView != null) {
            twinSpace2DownloadView.onDestroy();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public void onLayerResult(int i7, int i8, Bundle bundle) {
        VM2PalaceGridView vM2PalaceGridView;
        super.onLayerResult(i7, i8, bundle);
        L.d("VM2LauncherLayer", "onLayerResult requestCode=" + i7 + " ,resultCode=" + i8);
        if (i7 == 1 && i8 == -1 && (vM2PalaceGridView = this.f60475g0) != null) {
            vM2PalaceGridView.initCard();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStart() {
        super.onSplitMirrorStart();
        VM2PalaceGridView vM2PalaceGridView = this.f60475g0;
        if (vM2PalaceGridView != null) {
            vM2PalaceGridView.onSplitMirrorStart();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStop() {
        super.onSplitMirrorStop();
        VM2PalaceGridView vM2PalaceGridView = this.f60475g0;
        if (vM2PalaceGridView != null) {
            vM2PalaceGridView.onSplitMirrorStop();
        }
    }
}
