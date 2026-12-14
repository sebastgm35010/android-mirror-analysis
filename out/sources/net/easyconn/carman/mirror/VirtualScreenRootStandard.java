package net.easyconn.carman.mirror;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.group.callback.Error;
import java.util.List;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.ToastContainer;
import net.easyconn.carman.common.base.mirror.VirtualScreenRoot;
import net.easyconn.carman.speech.SpeechDialog;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.ResourcesUtil;
import net.easyconn.server.PackageService;

/* JADX INFO: loaded from: classes7.dex */
public class VirtualScreenRootStandard extends VirtualScreenRoot implements net.easyconn.carman.common.base.mirror.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.easyconn.carman.common.base.mirror.g f55809b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private View f55810f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private SplitScreenStatusBar f55811g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private MirrorHomeCardView f55812h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private SplitScreenNavigationBar f55813i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private DialogContainer f55814j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private MirrorDialog f55815k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private FrameLayout f55816l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Handler f55817m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.q f55818n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.h f55819o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private SplitScreenNavigationBar.g f55820p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final net.easyconn.carman.common.ftp.p.m f55821q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final PackageService.i f55822r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private long f55823s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f55824t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f55825u0;

    class a extends net.easyconn.carman.common.base.mirror.g {
        a() {
        }

        private void o(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("VirtualScreenRootStandard", "checkNaviBarStatus() topLayer: " + fVar);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public ViewGroup c(int i7) {
            View viewFindViewById = VirtualScreenRootStandard.this.findViewById(i7);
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
            return VirtualScreenRootStandard.this.getContext();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.e e() {
            return VirtualScreenRootStandard.this;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.q f() {
            return VirtualScreenRootStandard.this.f55818n0;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void g() {
            VirtualScreenRootStandard.this.f55812h0.setVisibility(8);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void h() {
            VirtualScreenRootStandard.this.onBackPressed();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void i(net.easyconn.carman.common.base.mirror.f fVar) {
            o(fVar);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void j(net.easyconn.carman.common.base.mirror.f fVar) {
            o(VirtualScreenRootStandard.this.f55819o0.k());
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void k(int i7, int i8, Bundle bundle) {
            super.k(i7, i8, bundle);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void l(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("VirtualScreenRootStandard", "onPause() topLayer: " + fVar);
            if (fVar.goneTop()) {
                VirtualScreenRootStandard.this.f55810f0.setBackgroundColor(VirtualScreenRootStandard.this.getResources().getColor(R.color.c_bg));
                VirtualScreenRootStandard.this.f55812h0.D();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void m(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("VirtualScreenRootStandard", "onResume() poppedLayer: " + fVar);
            if (OrientationManager.get().isMirrorLand()) {
                VirtualScreenRootStandard.this.f55810f0.setBackgroundResource(R.drawable.theme_ivi_home_img_horizontalbg);
            } else {
                VirtualScreenRootStandard.this.f55810f0.setBackgroundResource(R.drawable.theme_ivi_home_img_verticalbg);
            }
            VirtualScreenRootStandard.this.f55812h0.E();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void n() {
            VirtualScreenRootStandard.this.f55812h0.setVisibility(0);
        }
    }

    class b implements SplitScreenNavigationBar.g {
        b() {
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void a() {
            if (VirtualScreenRootStandard.this.f55812h0 != null) {
                VirtualScreenRootStandard.this.f55812h0.I();
            }
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void b() {
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void c(int i7) {
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void d() {
            net.easyconn.carman.speech.t.e().h(VirtualScreenRootStandard.this.getContext());
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void e() {
            v3.m0.L(null);
        }
    }

    class c implements DialogContainer.a {
        c() {
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void a(int i7) {
            VirtualScreenRootStandard.this.f55815k0 = null;
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void b(MirrorDialog mirrorDialog) {
            VirtualScreenRootStandard.this.f55815k0 = mirrorDialog;
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void c(MirrorDialog mirrorDialog) {
            VirtualScreenRootStandard.this.f55815k0 = mirrorDialog;
        }
    }

    class d implements net.easyconn.carman.common.ftp.p.m {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c() {
            net.easyconn.carman.common.base.mirror.h.f().a(new v4.l());
        }

        @Override // net.easyconn.carman.common.ftp.p.m
        public void a(List list, List list2) {
            L.d("VirtualScreenRootStandard", "onOtaUpdate() localDataList: " + list + " remoteDataList: " + list2);
            net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
            StringBuilder sb = new StringBuilder();
            sb.append("topLayer: ");
            sb.append(fVarK);
            L.d("VirtualScreenRootStandard", sb.toString());
            if (fVarK instanceof v4.l) {
                return;
            }
            L.d("VirtualScreenRootStandard", "onOtaUpdate() mDialog: " + VirtualScreenRootStandard.this.f55815k0);
            if (list != null && list.size() > 0) {
                net.easyconn.carman.common.ftp.p.E().h0(VirtualScreenRootStandard.this.getContext(), list);
            } else {
                if (list2 == null || list2.size() <= 0) {
                    return;
                }
                net.easyconn.carman.common.ftp.p.E().f0(new Runnable() { // from class: net.easyconn.carman.mirror.j3
                    @Override // java.lang.Runnable
                    public final void run() {
                        VirtualScreenRootStandard.d.c();
                    }
                });
            }
        }
    }

    class e implements PackageService.i {
        e() {
        }

        @Override // net.easyconn.server.PackageService.i
        public void a() {
            PackageService.q0(VirtualScreenRootStandard.this.getContext(), false);
        }
    }

    public VirtualScreenRootStandard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void A() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        L.e("VirtualScreenRootStandard", "time: " + jUptimeMillis);
        if (jUptimeMillis - this.f55823s0 >= 2000) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.again_click_exit);
            this.f55823s0 = jUptimeMillis;
        } else {
            L.e("VirtualScreenRootStandard", "send ECP_P2C_STOP_SERVICE");
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
            b0VarM.e1("exit");
            b0VarM.e(new j4.f0(getContext()));
        }
    }

    public boolean B(int i7) {
        return true;
    }

    public boolean C(int i7) {
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void a() {
        if (TextUtils.equals(MirrorBasePresentation.f54465g0, "WRC_LEFT_UP")) {
            C(-95);
        } else if (TextUtils.equals(MirrorBasePresentation.f54465g0, "WRC_LEFT_DOWN")) {
            B(-95);
        }
        MirrorBasePresentation.f54465g0 = "DEFAULT";
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void e(int i7) {
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    /* JADX INFO: renamed from: k */
    public void L(int i7) {
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void o() {
        MirrorHomeCardView mirrorHomeCardView = this.f55812h0;
        if (mirrorHomeCardView != null) {
            mirrorHomeCardView.v();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void onBackPressed() {
        MirrorDialog mirrorDialog = this.f55815k0;
        if (mirrorDialog == null || !mirrorDialog.isShowing()) {
            if (this.f55819o0.m()) {
                return;
            }
            A();
        } else if (this.f55815k0.cancelable()) {
            this.f55815k0.dismiss();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void onDestroy() {
        onDismiss();
        net.easyconn.carman.common.ftp.p.E().m0(this.f55821q0);
        PackageService.L0(null);
        this.f55819o0.w();
        this.f55812h0.onDestroy();
        Handler handler = this.f55817m0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f55817m0 = null;
        }
        DialogContainer dialogContainer = this.f55814j0;
        if (dialogContainer != null) {
            dialogContainer.setEventListener(null);
            this.f55814j0 = null;
        }
        SplitScreenNavigationBar splitScreenNavigationBar = this.f55813i0;
        if (splitScreenNavigationBar != null) {
            splitScreenNavigationBar.onDestroy();
        }
        net.easyconn.carman.common.base.mirror.d.k();
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void onDismiss() {
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void r() {
        SplitScreenNavigationBar splitScreenNavigationBar = this.f55813i0;
        if (splitScreenNavigationBar != null) {
            splitScreenNavigationBar.x();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void s() {
        MirrorDialog mirrorDialog = this.f55815k0;
        if ((mirrorDialog instanceof SpeechDialog) && mirrorDialog.isShowing()) {
            this.f55815k0.dismiss();
        }
    }

    public VirtualScreenRootStandard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        a aVar = new a();
        this.f55809b = aVar;
        this.f55817m0 = new Handler(Looper.getMainLooper());
        this.f55818n0 = new net.easyconn.carman.common.base.mirror.q(aVar);
        this.f55820p0 = new b();
        d dVar = new d();
        this.f55821q0 = dVar;
        e eVar = new e();
        this.f55822r0 = eVar;
        this.f55824t0 = Error.Code.INNER_SERVER_ERROR;
        this.f55825u0 = 1;
        net.easyconn.carman.common.base.mirror.h hVarF = net.easyconn.carman.common.base.mirror.h.f();
        this.f55819o0 = hVarF;
        hVarF.C(this.f55818n0);
        if (OrientationManager.get().isLand(context)) {
            View.inflate(context, net.easyconn.carman.ec.R.layout.virtual_screen_standard_land, this);
        } else {
            View.inflate(context, net.easyconn.carman.ec.R.layout.virtual_screen_default_port, this);
        }
        this.f55810f0 = findViewById(net.easyconn.carman.ec.R.id.v_background_content);
        this.f55811g0 = (SplitScreenStatusBar) findViewById(net.easyconn.carman.ec.R.id.status_bar);
        this.f55812h0 = (MirrorHomeCardView) findViewById(net.easyconn.carman.ec.R.id.card_view);
        SplitScreenNavigationBar splitScreenNavigationBar = (SplitScreenNavigationBar) findViewById(net.easyconn.carman.ec.R.id.navigation_bar);
        this.f55813i0 = splitScreenNavigationBar;
        splitScreenNavigationBar.setActionListener(this.f55820p0);
        DialogContainer dialogContainer = (DialogContainer) findViewById(net.easyconn.carman.ec.R.id.layer_dialog);
        this.f55814j0 = dialogContainer;
        dialogContainer.setEventListener(new c());
        net.easyconn.carman.common.base.mirror.d.m(this.f55814j0);
        net.easyconn.carman.common.base.mirror.d.n((ToastContainer) findViewById(net.easyconn.carman.ec.R.id.layer_toast));
        net.easyconn.carman.common.ftp.p.E().c0(dVar);
        PackageService.L0(eVar);
        this.f55816l0 = (FrameLayout) findViewById(net.easyconn.carman.ec.R.id.fl_track_finish);
    }
}
