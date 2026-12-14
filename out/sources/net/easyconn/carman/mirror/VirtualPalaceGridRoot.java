package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.SPUtils;
import com.carbit.group.callback.Error;
import java.util.HashMap;
import java.util.List;
import net.easyconn.carman.TrueMirrorService;
import net.easyconn.carman.bridge.ActivityBridge;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.ToastContainer;
import net.easyconn.carman.common.base.mirror.VirtualScreenRoot;
import net.easyconn.carman.common.dialog.MirrorMaskDialog;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.mirror.vm.VmNoticeDialog;
import net.easyconn.carman.music.layer.LocalMusicLayer;
import net.easyconn.carman.music.layer.SpotifyMusicListLayer;
import net.easyconn.carman.speech.SpeechDialog;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.DensityUtils;
import net.easyconn.carman.utils.DialogTips;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.ResourcesUtil;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.cover.CoverDrivingView;
import net.easyconn.carman.view.cover.CoverMaskView;
import net.easyconn.server.PackageService;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes7.dex */
public class VirtualPalaceGridRoot extends VirtualScreenRoot implements net.easyconn.carman.common.base.mirror.e {
    private final PackageService.i A0;
    private long B0;
    private int C0;
    private int D0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.easyconn.carman.common.base.mirror.g f55757b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f55758f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final View f55759g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final CoverDrivingView f55760h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final CoverMaskView f55761i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private MirrorPalaceGridView f55762j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private SplitScreenNavigationBar f55763k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private DialogContainer f55764l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private MirrorDialog f55765m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final FrameLayout f55766n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Handler f55767o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final net.easyconn.carman.common.base.mirror.q f55768p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.h f55769q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private SplitMirrorManagerView f55770r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private SplitMirrorDisplayView f55771s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final ImageView f55772t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f55773u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f55774v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private CommonControlLayout f55775w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private SplitScreenNavigationBar.g f55776x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final Runnable f55777y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final net.easyconn.carman.common.ftp.p.m f55778z0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VirtualPalaceGridRoot.this.f55760h0.getVisibility() == 0 || !net.easyconn.carman.common.base.z1.A().p()) {
                return;
            }
            if (!SPUtils.getInstance().getBoolean("sp_cancel_driving_shade", false) && DrivingModeUtils.isDrivingMOde(VirtualPalaceGridRoot.this.getContext()) && net.easyconn.carman.common.base.z1.A().b()) {
                VirtualPalaceGridRoot.this.f55760h0.setVisibility(0);
                VirtualPalaceGridRoot.this.f55760h0.setCancelView(DrivingModeUtils.isSupportCancelShade(VirtualPalaceGridRoot.this.getContext()) ? 0 : 8);
            }
        }
    }

    class b implements net.easyconn.carman.common.ftp.p.m {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c() {
            net.easyconn.carman.common.base.mirror.h.f().A(new v4.l());
        }

        @Override // net.easyconn.carman.common.ftp.p.m
        public void a(List list, List list2) {
            if (net.easyconn.carman.sdk_communication.h0.k(VirtualPalaceGridRoot.this.getContext()).m().d0()) {
                return;
            }
            L.d("VirtualPalaceGridRoot", "onOtaUpdate() localDataList: " + list + " remoteDataList: " + list2);
            net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
            StringBuilder sb = new StringBuilder();
            sb.append("topLayer: ");
            sb.append(fVarK);
            L.d("VirtualPalaceGridRoot", sb.toString());
            if (fVarK instanceof v4.l) {
                return;
            }
            L.d("VirtualPalaceGridRoot", "onOtaUpdate() mDialog: " + VirtualPalaceGridRoot.this.f55765m0);
            if (list != null && list.size() > 0) {
                net.easyconn.carman.common.ftp.p.E().h0(VirtualPalaceGridRoot.this.getContext(), list);
            } else {
                if (list2 == null || list2.size() <= 0) {
                    return;
                }
                net.easyconn.carman.common.ftp.p.E().f0(new Runnable() { // from class: net.easyconn.carman.mirror.x2
                    @Override // java.lang.Runnable
                    public final void run() {
                        VirtualPalaceGridRoot.b.c();
                    }
                });
            }
        }
    }

    class c implements PackageService.i {
        c() {
        }

        @Override // net.easyconn.server.PackageService.i
        public void a() {
            PackageService.q0(VirtualPalaceGridRoot.this.getContext(), false);
        }
    }

    class d extends net.easyconn.carman.common.base.mirror.g {
        d() {
        }

        private void o(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("VirtualPalaceGridRoot", "checkNaviBarStatus() topLayer: " + fVar);
            VirtualPalaceGridRoot virtualPalaceGridRoot = VirtualPalaceGridRoot.this;
            virtualPalaceGridRoot.b0(virtualPalaceGridRoot.T());
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void a() {
            VirtualPalaceGridRoot virtualPalaceGridRoot = VirtualPalaceGridRoot.this;
            virtualPalaceGridRoot.b0(virtualPalaceGridRoot.T());
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public ViewGroup c(int i7) {
            View viewFindViewById = VirtualPalaceGridRoot.this.findViewById(i7);
            if (viewFindViewById instanceof ViewGroup) {
                return (ViewGroup) viewFindViewById;
            }
            if (viewFindViewById == null) {
                throw new NullPointerException("findViewById return is null id: " + ResourcesUtil.getIdName(i7));
            }
            throw new IllegalArgumentException("findViewById return not ViewGroup view: " + viewFindViewById);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public Context d() {
            return VirtualPalaceGridRoot.this.getContext();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.e e() {
            return VirtualPalaceGridRoot.this;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.q f() {
            return VirtualPalaceGridRoot.this.f55768p0;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void g() {
            VirtualPalaceGridRoot.this.f55762j0.setVisibility(8);
            if (VirtualPalaceGridRoot.this.f55770r0 != null) {
                VirtualPalaceGridRoot.this.f55770r0.v(false);
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void h() {
            VirtualPalaceGridRoot.this.onBackPressed();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void i(net.easyconn.carman.common.base.mirror.f fVar) {
            o(fVar);
            if (fVar.goneTop()) {
                VirtualPalaceGridRoot.this.f55773u0 = true;
                VirtualPalaceGridRoot.this.a0();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void j(net.easyconn.carman.common.base.mirror.f fVar) {
            o(VirtualPalaceGridRoot.this.f55769q0.k());
            if (VirtualPalaceGridRoot.this.f55769q0.k() == null || (VirtualPalaceGridRoot.this.f55769q0.k() instanceof v3.i)) {
                VirtualPalaceGridRoot.this.f55773u0 = false;
                VirtualPalaceGridRoot.this.a0();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void k(int i7, int i8, Bundle bundle) {
            super.k(i7, i8, bundle);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void l(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("VirtualPalaceGridRoot", "onPause() topLayer: " + fVar);
            if (fVar.goneTop()) {
                VirtualPalaceGridRoot.this.f55762j0.U();
                VirtualPalaceGridRoot.this.f55773u0 = true;
                VirtualPalaceGridRoot.this.a0();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void m(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("VirtualPalaceGridRoot", "onResume() poppedLayer: " + fVar);
            VirtualPalaceGridRoot.this.f55762j0.W();
            VirtualPalaceGridRoot.this.f55773u0 = false;
            VirtualPalaceGridRoot.this.a0();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void n() {
            if (net.easyconn.carman.common.base.z1.A().b()) {
                VirtualPalaceGridRoot.this.f55762j0.setVisibility(8);
            } else {
                VirtualPalaceGridRoot.this.f55762j0.setVisibility(0);
            }
            if (VirtualPalaceGridRoot.this.f55770r0 == null || !net.easyconn.carman.common.base.z1.A().b()) {
                return;
            }
            VirtualPalaceGridRoot.this.f55770r0.E(false);
        }
    }

    class e implements SplitScreenNavigationBar.g {

        class a extends MirrorStandardDialog.d {
            a() {
            }

            @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
            public void onCancelClick() {
                SPUtils.getInstance().put("sp_show_drive_warning_mirror", 0);
                super.onCancelClick();
            }

            @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
            public void onEnterClick() {
                super.onEnterClick();
                SPUtils.getInstance().put("sp_show_drive_warning_mirror", 2);
                OpenMirrorAppBridge.getImpl().openMirror(VirtualPalaceGridRoot.this.getContext());
            }
        }

        e() {
        }

        private void f() {
            if (((VirtualPalaceGridRoot.this.f55765m0 instanceof VmNoticeDialog) || (VirtualPalaceGridRoot.this.f55765m0 instanceof MirrorMaskDialog)) && VirtualPalaceGridRoot.this.f55765m0.isShowing()) {
                VirtualPalaceGridRoot.this.f55765m0.dismiss();
            }
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void a() {
            if (VirtualPalaceGridRoot.this.f55771s0 != null && VirtualPalaceGridRoot.this.f55771s0.P()) {
                L.d("VirtualPalaceGridRoot", "skip stopMirror when animation running");
                return;
            }
            net.easyconn.carman.common.base.z1.A().a(false);
            if (VirtualPalaceGridRoot.this.f55762j0 != null) {
                VirtualPalaceGridRoot.this.f55762j0.h0();
            }
            f();
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void b() {
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void c(int i7) {
            L.d("VirtualPalaceGridRoot", "onMirrorClick");
            int i8 = SpUtil.getInt(VirtualPalaceGridRoot.this.getContext(), "MIRROR_FLOAT_OR_MIRROR_OVERLAY", 0);
            L.d("VirtualPalaceGridRoot", "clickMirrorCard:" + i8);
            if (net.easyconn.carman.common.base.z1.A().p() && i8 == 0) {
                f();
                if (i7 == 10) {
                    if (VirtualPalaceGridRoot.this.f55768p0.s() instanceof v3.n) {
                        VirtualPalaceGridRoot.this.f55768p0.D();
                    }
                    net.easyconn.carman.common.base.z1.A().a(true);
                    return;
                } else {
                    if (i7 == 11) {
                        OpenMirrorAppBridge.getImpl().openMirror(VirtualPalaceGridRoot.this.getContext());
                        return;
                    }
                    return;
                }
            }
            if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().U0() && i8 == 1) {
                f();
                OpenMirrorAppBridge.getImpl().openFloatMirror(VirtualPalaceGridRoot.this.getContext());
                return;
            }
            int i9 = SPUtils.getInstance().getInt("sp_show_drive_warning_mirror", 0);
            if (!DrivingModeUtils.isDrivingMOde(VirtualPalaceGridRoot.this.getContext()) || i9 != 0) {
                if (i9 != 1) {
                    f();
                    OpenMirrorAppBridge.getImpl().openMirror(VirtualPalaceGridRoot.this.getContext());
                    return;
                }
                return;
            }
            MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.a(MirrorStandardDialog.class);
            if (mirrorStandardDialog != null) {
                SPUtils.getInstance().put("sp_show_drive_warning_mirror", 1);
                mirrorStandardDialog.setContent(R.string.drive_shade_tips2);
                mirrorStandardDialog.setEnterText(R.string.dialog_button_agree);
                mirrorStandardDialog.setCanceledOnTouchOutside(false);
                mirrorStandardDialog.setActionListener(new a());
                mirrorStandardDialog.show();
            }
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void d() {
            net.easyconn.carman.speech.t.e().h(VirtualPalaceGridRoot.this.getContext());
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void e() {
            v3.m0.L(null);
        }
    }

    class f implements DialogContainer.a {
        f() {
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void a(int i7) {
            VirtualPalaceGridRoot.this.f55765m0 = null;
            if (VirtualPalaceGridRoot.this.f55771s0 != null) {
                VirtualPalaceGridRoot.this.f55771s0.S();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void b(MirrorDialog mirrorDialog) {
            VirtualPalaceGridRoot.this.f55765m0 = mirrorDialog;
            if (VirtualPalaceGridRoot.this.f55771s0 != null) {
                VirtualPalaceGridRoot.this.f55771s0.T(mirrorDialog);
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void c(MirrorDialog mirrorDialog) {
            VirtualPalaceGridRoot.this.f55765m0 = mirrorDialog;
        }
    }

    class g implements SplitMirrorManagerView.d {
        g() {
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorManagerView.d
        public void a() {
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorManagerView.d
        public void onDismiss() {
        }
    }

    class h implements SplitMirrorDisplayView.e {
        h() {
        }

        private void e() {
            if (VirtualPalaceGridRoot.this.f55758f0 == 0) {
                return;
            }
            long jCurrentTimeMillis = (System.currentTimeMillis() - VirtualPalaceGridRoot.this.f55758f0) / 1000;
            VirtualPalaceGridRoot.this.f55758f0 = 0L;
            HashMap map = new HashMap();
            map.put("type", "分屏镜像");
            map.put("time", String.valueOf(jCurrentTimeMillis));
            net.easyconn.carman.i1.onAction(NewMotion.MIRROR_TIME.value, map);
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorDisplayView.e
        public void a(boolean z6, net.easyconn.carman.common.base.b2 b2Var, Rect rect) {
            L.d("VirtualPalaceGridRoot", "onStartMirrorBegin: ");
            VirtualPalaceGridRoot.this.f55758f0 = System.currentTimeMillis();
            int dimensionPixelSize = DimenUtil.getDimensionPixelSize(VirtualPalaceGridRoot.this.getContext(), net.easyconn.carman.theme.dark.R.dimen.r_4);
            View viewFindViewById = VirtualPalaceGridRoot.this.findViewById(R.id.mirror_container);
            View viewFindViewById2 = VirtualPalaceGridRoot.this.findViewById(R.id.mirror_map_container);
            VirtualPalaceGridRoot.this.c0(b2Var, viewFindViewById, dimensionPixelSize);
            VirtualPalaceGridRoot.this.c0(b2Var, viewFindViewById2, dimensionPixelSize);
            VirtualPalaceGridRoot virtualPalaceGridRoot = VirtualPalaceGridRoot.this;
            virtualPalaceGridRoot.c0(b2Var, virtualPalaceGridRoot.f55772t0, dimensionPixelSize);
            VirtualPalaceGridRoot virtualPalaceGridRoot2 = VirtualPalaceGridRoot.this;
            virtualPalaceGridRoot2.c0(b2Var, virtualPalaceGridRoot2.f55770r0, dimensionPixelSize);
            OutlineProvider.clipRoundRect(viewFindViewById, net.easyconn.carman.theme.dark.R.dimen.r_2);
            OutlineProvider.clipRoundRect(viewFindViewById2, net.easyconn.carman.theme.dark.R.dimen.r_2);
            OutlineProvider.clipRoundRect((View) VirtualPalaceGridRoot.this.f55772t0, net.easyconn.carman.theme.dark.R.dimen.r_2);
            OutlineProvider.clipRoundRect((View) VirtualPalaceGridRoot.this.f55770r0, net.easyconn.carman.theme.dark.R.dimen.r_2);
            VirtualPalaceGridRoot.this.f55763k0.setMirrorStatus(10);
            int width = ((VirtualPalaceGridRoot.this.getDisplay().getWidth() - rect.width()) - DimenUtil.getDimensionPixelSize(VirtualPalaceGridRoot.this.getContext(), net.easyconn.carman.theme.dark.R.dimen.L_d)) - dimensionPixelSize;
            VirtualPalaceGridRoot.this.f55770r0.D(-width, 0.0f);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) VirtualPalaceGridRoot.this.f55770r0.getLayoutParams();
            if (width > 0) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = width;
            }
            if (b2Var == net.easyconn.carman.common.base.b2.START) {
                layoutParams.startToEnd = -1;
                layoutParams.endToStart = net.easyconn.carman.ec.R.id.mirror_palace_holder_right;
            } else {
                layoutParams.startToEnd = net.easyconn.carman.ec.R.id.mirror_palace_holder_left;
                layoutParams.endToStart = -1;
            }
            VirtualPalaceGridRoot.this.f55770r0.setLayoutParams(layoutParams);
            if (VirtualPalaceGridRoot.this.f55768p0.s() == null) {
                VirtualPalaceGridRoot.this.f55770r0.E(z6);
            }
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorDisplayView.e
        public void b(boolean z6, net.easyconn.carman.common.base.b2 b2Var) {
            L.d("VirtualPalaceGridRoot", "onStopMirrorBegin");
            VirtualPalaceGridRoot.this.f55763k0.setMirrorStatus(11);
            e();
            if (VirtualPalaceGridRoot.this.f55768p0.s() == null && VirtualPalaceGridRoot.this.f55770r0 != null) {
                VirtualPalaceGridRoot.this.f55770r0.v(z6);
            }
            VirtualPalaceGridRoot.this.b0(false);
            if (VirtualPalaceGridRoot.this.f55762j0 != null) {
                VirtualPalaceGridRoot.this.f55762j0.setVisibility(0);
            }
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorDisplayView.e
        public void c(boolean z6, net.easyconn.carman.common.base.b2 b2Var) {
            L.d("VirtualPalaceGridRoot", "onStopMirrorEnd: " + b2Var);
            View viewFindViewById = VirtualPalaceGridRoot.this.findViewById(R.id.mirror_container);
            View viewFindViewById2 = VirtualPalaceGridRoot.this.findViewById(R.id.mirror_map_container);
            VirtualPalaceGridRoot.this.c0(b2Var, viewFindViewById, 0);
            VirtualPalaceGridRoot.this.c0(b2Var, viewFindViewById2, 0);
            VirtualPalaceGridRoot virtualPalaceGridRoot = VirtualPalaceGridRoot.this;
            virtualPalaceGridRoot.c0(b2Var, virtualPalaceGridRoot.f55772t0, 0);
            VirtualPalaceGridRoot virtualPalaceGridRoot2 = VirtualPalaceGridRoot.this;
            virtualPalaceGridRoot2.c0(b2Var, virtualPalaceGridRoot2.f55770r0, 0);
            OutlineProvider.clipRoundRect(viewFindViewById, 0.0f);
            OutlineProvider.clipRoundRect(viewFindViewById2, 0.0f);
            OutlineProvider.clipRoundRect((View) VirtualPalaceGridRoot.this.f55772t0, 0.0f);
            OutlineProvider.clipRoundRect((View) VirtualPalaceGridRoot.this.f55770r0, 0.0f);
            VirtualPalaceGridRoot.this.f55774v0 = false;
            VmFlowManager.K().x("onStopMirrorEnd");
            if (k2.b.h(VirtualPalaceGridRoot.this.getContext()) && k2.b.m()) {
                ActivityBridge.getImpl().enforceLandscapeOrPortrait(false, 0);
            }
            if (Build.VERSION.SDK_INT >= 35) {
                TrueMirrorService.v(16);
                L.d("VirtualPalaceGridRoot", "onStopMirrorEnd setMediaProjection null for android 15");
            }
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorDisplayView.e
        public void d(boolean z6, net.easyconn.carman.common.base.b2 b2Var) {
            L.d("VirtualPalaceGridRoot", "onStartMirrorEnd: " + b2Var);
            VirtualPalaceGridRoot.this.f55768p0.s();
            L.d("VirtualPalaceGridRoot", "onStartMirrorEnd: mIsSplitMirrorShowing=" + VirtualPalaceGridRoot.this.f55774v0);
            if (!VirtualPalaceGridRoot.this.f55774v0) {
                VmFlowManager.K().q0("onStartMirrorEnd", true);
                net.easyconn.carman.mirror.vm.q.e().f("onStartMirrorEnd", true);
            }
            VirtualPalaceGridRoot.this.f55774v0 = true;
            VirtualPalaceGridRoot virtualPalaceGridRoot = VirtualPalaceGridRoot.this;
            virtualPalaceGridRoot.b0(virtualPalaceGridRoot.T());
            L.d("VirtualPalaceGridRoot", "发送消息: 更新行车遮罩状态");
            VirtualPalaceGridRoot.this.onEventMainThread("event_car_info_mirror");
            if (VirtualPalaceGridRoot.this.f55762j0 != null) {
                VirtualPalaceGridRoot.this.f55762j0.setVisibility(8);
            }
        }

        @Override // net.easyconn.carman.mirror.SplitMirrorDisplayView.e
        public void onSwitchPosition() {
            net.easyconn.carman.common.base.b2 b2VarE;
            if (VirtualPalaceGridRoot.this.f55770r0 == null || VirtualPalaceGridRoot.this.f55771s0 == null || (b2VarE = net.easyconn.carman.common.base.z1.A().e()) == null) {
                return;
            }
            net.easyconn.carman.common.base.b2 b2Var = net.easyconn.carman.common.base.b2.START;
            if (b2VarE == b2Var) {
                net.easyconn.carman.common.base.z1.A().n(net.easyconn.carman.common.base.b2.END);
            } else {
                net.easyconn.carman.common.base.z1.A().n(b2Var);
            }
            net.easyconn.carman.common.base.z1.A().l(false);
            net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
            if (fVarK instanceof net.easyconn.carman.permission.s) {
                ((net.easyconn.carman.permission.s) fVarK).G();
            }
        }
    }

    class i implements CommonControlLayout.a {
        i() {
        }

        @Override // net.easyconn.carman.mirror.CommonControlLayout.a
        public void a(Rect rect) {
        }

        @Override // net.easyconn.carman.mirror.CommonControlLayout.a
        public void onBackClick() {
            VirtualPalaceGridRoot.this.f55768p0.C();
        }
    }

    class j implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f55789b;

        j(View view) {
            this.f55789b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f55789b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            net.easyconn.carman.common.base.k.f().m(Double.valueOf(((double) this.f55789b.getWidth()) * 0.38d).intValue());
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f55791b;

        k(View view) {
            this.f55791b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i7 = VirtualPalaceGridRoot.this.getContext().getResources().getDisplayMetrics().densityDpi;
            int width = this.f55791b.getWidth();
            int height = this.f55791b.getHeight();
            L.d("VirtualPalaceGridRoot", "startVM: dpi=" + i7 + ", width=" + width + ", height=" + height);
            if (Config.supportCustomNaviBar()) {
                height -= DensityUtils.dip2px(VirtualPalaceGridRoot.this.getContext(), 25.0f);
            }
            VmFlowManager.K().s0(new Size(width, height), i7, net.easyconn.carman.common.base.o0.z().H());
        }
    }

    class l implements OpenMirrorAppBridgeInterface.OnAppStatusCallback {
        l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(String str) {
            VirtualPalaceGridRoot.this.f55763k0.onMirrorAppLaunch(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            VirtualPalaceGridRoot.this.f55763k0.v();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(String str) {
            VirtualPalaceGridRoot.this.f55763k0.onTwinSpaceAppLaunch(str);
        }

        @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface.OnAppStatusCallback
        public void onMirrorAppLaunch(final String str) {
            VirtualPalaceGridRoot.this.f55763k0.post(new Runnable() { // from class: net.easyconn.carman.mirror.a3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55839b.d(str);
                }
            });
        }

        @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface.OnAppStatusCallback
        public void onMirrorStatusChange(int i7) {
            L.d("VirtualPalaceGridRoot", "cardId:" + i7);
            SpUtil.put(VirtualPalaceGridRoot.this.getContext(), "MIRROR_FLOAT_OR_MIRROR_OVERLAY", Integer.valueOf(i7));
            VirtualPalaceGridRoot.this.f55763k0.post(new Runnable() { // from class: net.easyconn.carman.mirror.z2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56248b.e();
                }
            });
        }

        @Override // net.easyconn.carman.bridge.OpenMirrorAppBridgeInterface.OnAppStatusCallback
        public void onTwinSpaceAppLaunch(final String str) {
            VirtualPalaceGridRoot.this.f55763k0.post(new Runnable() { // from class: net.easyconn.carman.mirror.y2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56245b.f(str);
                }
            });
        }
    }

    public VirtualPalaceGridRoot(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean T() {
        if (!net.easyconn.carman.common.base.z1.A().b()) {
            return false;
        }
        net.easyconn.carman.common.base.mirror.f fVarS = this.f55768p0.s();
        L.d("VirtualPalaceGridRoot", "top layer is: " + fVarS);
        if (fVarS instanceof l0) {
            return ((l0) fVarS).J();
        }
        return (fVarS instanceof v4.p) || (fVarS instanceof LocalMusicLayer) || (fVarS instanceof SpotifyMusicListLayer) || (fVarS instanceof net.easyconn.carman.phone.layer.g) || (fVarS instanceof v3.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(boolean z6) {
        Activity activityO;
        L.d("VirtualPalaceGridRoot", "VirtualScreenRootSplitMirror: checkEasyConnPermissions: " + z6);
        if (z6) {
            net.easyconn.carman.common.base.o0.z().C0(true);
            if (!net.easyconn.carman.sdk_communication.h0.k(getContext()).m().d0() || (activityO = net.easyconn.carman.b.n().o()) == null) {
                return;
            }
            activityO.moveTaskToBack(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (Config.isOnlySupportMirror() || (b0VarM.d0() && !b0VarM.g0())) {
            if (MirrorBasePresentation.g() == 101) {
                L.d("VirtualPalaceGridRoot", "getsLayerPage: ECP_APP_PAGE_PHONE_SCREEN, return!");
                return;
            }
            if (!net.easyconn.carman.common.base.o0.z().T()) {
                DialogTips dialogTips = new DialogTips();
                dialogTips.setShowLandScape(true);
                dialogTips.setShowSafeDrive(false);
                dialogTips.setShowToMirror(true);
                dialogTips.setShowPostNotificationBar(true);
                dialogTips.setShowOperateOnPhone(12);
                dialogTips.setSwitchFront(false);
                PermissionCheck.checkEasyConnPermissions(dialogTips, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.mirror.w2
                    @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                    public final void onResult(boolean z6) {
                        this.f56239b.U(z6);
                    }
                });
            }
            L.w("VirtualPalaceGridRoot", "VirtualScreenRootSplitMirror: isOnlySupportMirror, return!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W() {
        OpenMirrorAppBridge.getImpl().openMirror(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(View view, boolean z6) {
        this.f55775w0.layoutDefault(new Rect(0, 0, view.getWidth(), view.getHeight()), z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        if (this.f55773u0) {
            this.f55772t0.setImageDrawable(ContextCompat.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_bg_layer_default));
        } else {
            this.f55772t0.setImageDrawable(new ColorDrawable(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(final boolean z6) {
        CommonControlLayout commonControlLayout;
        final View viewFindViewById = findViewById(net.easyconn.carman.ec.R.id.v_common_control_root);
        if (viewFindViewById == null || (commonControlLayout = this.f55775w0) == null) {
            return;
        }
        commonControlLayout.setVisibility(4);
        viewFindViewById.post(new Runnable() { // from class: net.easyconn.carman.mirror.v2
            @Override // java.lang.Runnable
            public final void run() {
                this.f56020b.X(viewFindViewById, z6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(net.easyconn.carman.common.base.b2 b2Var, View view, int i7) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (i7 > 0) {
                if (view.getLayoutDirection() != 1) {
                    marginLayoutParams.setMarginStart(b2Var == net.easyconn.carman.common.base.b2.START ? 0 : i7);
                    marginLayoutParams.setMarginEnd(b2Var != net.easyconn.carman.common.base.b2.END ? i7 : 0);
                } else if (b0VarM.T() != -1) {
                    marginLayoutParams.setMarginEnd(b2Var == net.easyconn.carman.common.base.b2.END ? 0 : i7);
                    marginLayoutParams.setMarginStart(b2Var != net.easyconn.carman.common.base.b2.START ? i7 : 0);
                } else {
                    marginLayoutParams.setMarginEnd(b2Var == net.easyconn.carman.common.base.b2.START ? i7 : 0);
                    marginLayoutParams.setMarginStart(b2Var == net.easyconn.carman.common.base.b2.END ? i7 : 0);
                }
            } else {
                marginLayoutParams.setMarginStart(i7);
                marginLayoutParams.setMarginEnd(i7);
            }
            marginLayoutParams.topMargin = i7;
            marginLayoutParams.bottomMargin = i7;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public void R() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        L.e("VirtualPalaceGridRoot", "time: " + jUptimeMillis);
        if (jUptimeMillis - this.B0 >= 2000) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.again_click_exit);
            this.B0 = jUptimeMillis;
        } else {
            L.e("VirtualPalaceGridRoot", "send ECP_P2C_STOP_SERVICE");
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
            b0VarM.e1("exit");
            b0VarM.e(new j4.f0(getContext()));
        }
    }

    public boolean S(Context context) {
        return 1 == context.getResources().getConfiguration().getLayoutDirection();
    }

    public boolean Y(int i7) {
        return true;
    }

    public boolean Z(int i7) {
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void a() {
        SplitMirrorDisplayView splitMirrorDisplayView = this.f55771s0;
        if (splitMirrorDisplayView != null) {
            splitMirrorDisplayView.a();
        }
        if (TextUtils.equals(MirrorBasePresentation.f54465g0, "WRC_LEFT_UP")) {
            Z(-95);
        } else if (TextUtils.equals(MirrorBasePresentation.f54465g0, "WRC_LEFT_DOWN")) {
            Y(-95);
        }
        MirrorBasePresentation.f54465g0 = "DEFAULT";
        if (net.easyconn.carman.common.base.z1.A().p() && this.f55771s0 != null && net.easyconn.carman.common.base.z1.A().b()) {
            this.f55771s0.K();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void e(int i7) {
    }

    public MirrorDialog getCurrentDialog() {
        return this.f55765m0;
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    /* JADX INFO: renamed from: k */
    public void L(int i7) {
        if (i7 == 101) {
            OpenAndSafeDriveAppState.getInstance().runOnEasyConnect(new Runnable() { // from class: net.easyconn.carman.mirror.t2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56010b.W();
                }
            }, false);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void o() {
        MirrorPalaceGridView mirrorPalaceGridView = this.f55762j0;
        if (mirrorPalaceGridView != null) {
            mirrorPalaceGridView.C();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        net.easyconn.carman.j.o(this.f55777y0);
        net.easyconn.carman.j.q(this.f55777y0, 100L);
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void onBackPressed() {
        MirrorDialog mirrorDialog = this.f55765m0;
        if (mirrorDialog == null || !mirrorDialog.isShowing()) {
            if (this.f55769q0.m()) {
                return;
            }
            R();
        } else if (this.f55765m0.cancelable()) {
            this.f55765m0.dismiss();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        onDismiss();
        net.easyconn.carman.common.ftp.p.E().m0(this.f55778z0);
        PackageService.L0(null);
        this.f55769q0.w();
        this.f55762j0.onDestroy();
        SplitMirrorManagerView splitMirrorManagerView = this.f55770r0;
        if (splitMirrorManagerView != null) {
            splitMirrorManagerView.onDestroy();
            this.f55770r0 = null;
        }
        SplitMirrorDisplayView splitMirrorDisplayView = this.f55771s0;
        if (splitMirrorDisplayView != null) {
            splitMirrorDisplayView.onDestroy();
            this.f55771s0 = null;
        }
        Handler handler = this.f55767o0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f55767o0 = null;
        }
        DialogContainer dialogContainer = this.f55764l0;
        if (dialogContainer != null) {
            dialogContainer.setEventListener(null);
            this.f55764l0 = null;
        }
        SplitScreenNavigationBar splitScreenNavigationBar = this.f55763k0;
        if (splitScreenNavigationBar != null) {
            splitScreenNavigationBar.onDestroy();
        }
        net.easyconn.carman.common.base.mirror.d.k();
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void onDismiss() {
        SplitMirrorDisplayView splitMirrorDisplayView = this.f55771s0;
        if (splitMirrorDisplayView != null) {
            splitMirrorDisplayView.onDismiss();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals(str, "event_car_info_driving")) {
            L.d("VirtualPalaceGridRoot", "收到消息: 行车状态");
            boolean z6 = (net.easyconn.carman.common.base.mirror.h.f().k() instanceof v3.b1) && !SPUtils.getInstance().getBoolean("is_white_application", false);
            boolean z7 = net.easyconn.carman.common.base.z1.A().b() && net.easyconn.carman.common.base.z1.A().p() && !SPUtils.getInstance().getBoolean("sp_cancel_driving_shade", false);
            boolean zJ = x3.a.i().j(null);
            if (z6 || zJ) {
                this.f55760h0.setCancelView(8);
                this.f55760h0.setVisibility(0);
                return;
            } else {
                if (z7) {
                    this.f55760h0.setCancelView(DrivingModeUtils.isSupportCancelShade(getContext()) ? 0 : 8);
                    this.f55760h0.setVisibility(0);
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals(str, "event_car_info_stop")) {
            this.f55760h0.setVisibility(8);
            L.d("VirtualPalaceGridRoot", "收到消息: 停车状态 ");
            return;
        }
        if (TextUtils.equals(str, "event_car_info_mirror")) {
            L.d("VirtualPalaceGridRoot", "收到消息: 更新行车遮罩状态");
            this.f55760h0.postDelayed(new a(), 300L);
        } else {
            if (TextUtils.equals(str, "event_car_info_browser_keyboard_cancel")) {
                this.f55761i0.setVisibility(8);
                if (net.easyconn.carman.t2.b().c() != null) {
                    net.easyconn.carman.t2.b().c().d();
                }
                L.d("VirtualPalaceGridRoot", "收到消息: 取消浏览器键盘遮罩");
                return;
            }
            if (TextUtils.equals(str, "event_car_info_browser_keyboard")) {
                this.f55761i0.setVisibility(0);
                L.d("VirtualPalaceGridRoot", "收到消息: 显示浏览器键盘遮罩");
            }
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public boolean p() {
        CoverDrivingView coverDrivingView = this.f55760h0;
        return coverDrivingView != null && coverDrivingView.getVisibility() == 0;
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void q() {
        net.easyconn.carman.j.o(this.f55777y0);
        net.easyconn.carman.j.q(this.f55777y0, 100L);
        SplitMirrorDisplayView splitMirrorDisplayView = this.f55771s0;
        if (splitMirrorDisplayView != null) {
            splitMirrorDisplayView.K();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void r() {
        SplitScreenNavigationBar splitScreenNavigationBar = this.f55763k0;
        if (splitScreenNavigationBar != null) {
            splitScreenNavigationBar.x();
        }
        MirrorPalaceGridView mirrorPalaceGridView = this.f55762j0;
        if (mirrorPalaceGridView != null) {
            mirrorPalaceGridView.T();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void s() {
        MirrorDialog mirrorDialog = this.f55765m0;
        if ((mirrorDialog instanceof SpeechDialog) && mirrorDialog.isShowing()) {
            this.f55765m0.dismiss();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void t(Context context) {
        L.d("VirtualPalaceGridRoot", "onResetAttach");
        if (net.easyconn.carman.common.base.z1.A().p()) {
            if (this.f55771s0 == null || context == null) {
                L.e("VirtualPalaceGridRoot", "vDisplayView == null or context == null");
                return;
            }
            this.f55771s0.U(context, findViewById(net.easyconn.carman.ec.R.id.mirror_palace_holder_left), findViewById(net.easyconn.carman.ec.R.id.mirror_palace_holder_right));
        }
    }

    public VirtualPalaceGridRoot(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VirtualPalaceGridRoot(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        View viewFindViewById;
        super(context, attributeSet, i7);
        d dVar = new d();
        this.f55757b = dVar;
        this.f55767o0 = new Handler(Looper.getMainLooper());
        net.easyconn.carman.common.base.mirror.q qVar = new net.easyconn.carman.common.base.mirror.q(dVar);
        this.f55768p0 = qVar;
        this.f55773u0 = false;
        this.f55774v0 = false;
        this.f55776x0 = new e();
        this.f55777y0 = new Runnable() { // from class: net.easyconn.carman.mirror.u2
            @Override // java.lang.Runnable
            public final void run() {
                this.f56014b.V();
            }
        };
        b bVar = new b();
        this.f55778z0 = bVar;
        c cVar = new c();
        this.A0 = cVar;
        this.C0 = Error.Code.INNER_SERVER_ERROR;
        this.D0 = 1;
        net.easyconn.carman.common.base.mirror.h hVarF = net.easyconn.carman.common.base.mirror.h.f();
        this.f55769q0 = hVarF;
        hVarF.C(qVar);
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(context).m();
        if (OrientationManager.get().isLand(context)) {
            View.inflate(context, net.easyconn.carman.ec.R.layout.virtual_palace_grid_root_land, this);
            View viewFindViewById2 = findViewById(net.easyconn.carman.ec.R.id.navigation_bar_start);
            View viewFindViewById3 = findViewById(net.easyconn.carman.ec.R.id.navigation_bar_end);
            View view = (b0VarM.T() != 0 ? b0VarM.T() != 1 || S(context) : !S(context)) ? viewFindViewById2 : viewFindViewById3;
            if (viewFindViewById2 == view) {
                net.easyconn.carman.permission.s.f56453n0 = true;
                viewFindViewById2.setVisibility(0);
                viewFindViewById3.setVisibility(8);
            } else {
                net.easyconn.carman.permission.s.f56453n0 = false;
                viewFindViewById2.setVisibility(8);
                viewFindViewById3.setVisibility(0);
            }
            this.f55763k0 = (SplitScreenNavigationBar) view;
        } else {
            View.inflate(context, net.easyconn.carman.ec.R.layout.virtual_palace_grid_root_port, this);
            this.f55763k0 = (SplitScreenNavigationBar) findViewById(net.easyconn.carman.ec.R.id.navigation_bar);
        }
        this.f55760h0 = (CoverDrivingView) findViewById(net.easyconn.carman.ec.R.id.view_cover);
        this.f55761i0 = (CoverMaskView) findViewById(net.easyconn.carman.ec.R.id.view_cover_mask);
        this.f55759g0 = findViewById(net.easyconn.carman.ec.R.id.v_background_content);
        this.f55762j0 = (MirrorPalaceGridView) findViewById(net.easyconn.carman.ec.R.id.card_view);
        this.f55763k0.setActionListener(this.f55776x0);
        DialogContainer dialogContainer = (DialogContainer) findViewById(net.easyconn.carman.ec.R.id.layer_dialog);
        this.f55764l0 = dialogContainer;
        dialogContainer.setEventListener(new f());
        net.easyconn.carman.common.base.mirror.d.m(this.f55764l0);
        net.easyconn.carman.common.base.mirror.d.n((ToastContainer) findViewById(net.easyconn.carman.ec.R.id.layer_toast));
        net.easyconn.carman.common.ftp.p.E().c0(bVar);
        PackageService.L0(cVar);
        this.f55772t0 = (ImageView) findViewById(net.easyconn.carman.ec.R.id.v_bg_layer);
        if (net.easyconn.carman.common.base.z1.A().p()) {
            this.f55770r0 = (SplitMirrorManagerView) findViewById(net.easyconn.carman.ec.R.id.split_mirror_manager);
            SplitMirrorDisplayView splitMirrorDisplayView = (SplitMirrorDisplayView) findViewById(net.easyconn.carman.ec.R.id.split_mirror_display);
            this.f55771s0 = splitMirrorDisplayView;
            SplitMirrorManagerView splitMirrorManagerView = this.f55770r0;
            if (splitMirrorManagerView != null && splitMirrorDisplayView != null) {
                splitMirrorManagerView.setOnPageStatusChangedListener(new g());
                this.f55771s0.W(context, findViewById(net.easyconn.carman.ec.R.id.mirror_palace_holder_left), findViewById(net.easyconn.carman.ec.R.id.mirror_palace_holder_right));
                this.f55771s0.setOnSplitMirrorStatusListener(new h());
                CommonControlLayout commonControlLayout = (CommonControlLayout) findViewById(net.easyconn.carman.ec.R.id.v_common_control);
                this.f55775w0 = commonControlLayout;
                if (commonControlLayout != null) {
                    commonControlLayout.setOnActionListener(new i());
                }
                b0(false);
            }
        }
        View viewFindViewById4 = findViewById(R.id.mirror_container);
        viewFindViewById4.getViewTreeObserver().addOnGlobalLayoutListener(new j(viewFindViewById4));
        if (MirrorPalaceGridView.g0()) {
            viewFindViewById4.post(new k(viewFindViewById4));
        }
        this.f55766n0 = (FrameLayout) findViewById(net.easyconn.carman.ec.R.id.fl_track_finish);
        if (net.easyconn.carman.sdk_communication.h0.k(getContext()).m().d0() && (viewFindViewById = findViewById(net.easyconn.carman.ec.R.id.mirror_full_container)) != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.topToTop = 0;
            viewFindViewById.setLayoutParams(layoutParams);
            viewFindViewById.setClickable(true);
            viewFindViewById.setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_bg));
        }
        OpenMirrorAppBridge.getImpl().setAppStatusCallback(new l());
        EventBus.getDefault().register(this);
    }
}
