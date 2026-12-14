package net.easyconn.carman.mirror;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import net.easyconn.carman.HomeActivity;
import net.easyconn.carman.PermissionRequestActivity;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.bridge.PermissionBridge;
import net.easyconn.carman.bridge.VmFloatBridge;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.VirtualScreenRoot;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.DialogTips;
import net.easyconn.carman.utils.DisplayMetricsUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.PermissionRequestManager;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.utils.ResourcesUtil;

/* JADX INFO: loaded from: classes7.dex */
public class VirtualScreenRootMirrorPermission extends VirtualScreenRoot implements net.easyconn.carman.common.base.mirror.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.easyconn.carman.common.base.mirror.g f55794b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Handler f55795f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private DialogContainer f55796g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private MirrorDialog f55797h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ImageView f55798i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ConstraintLayout f55799j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final net.easyconn.carman.common.base.mirror.q f55800k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.h f55801l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final Runnable f55802m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f55803n0;

    class a extends net.easyconn.carman.common.base.mirror.g {
        a() {
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public ViewGroup c(int i7) {
            View viewFindViewById = VirtualScreenRootMirrorPermission.this.findViewById(i7);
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
            return VirtualScreenRootMirrorPermission.this.getContext();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.e e() {
            return VirtualScreenRootMirrorPermission.this;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.q f() {
            return VirtualScreenRootMirrorPermission.this.f55800k0;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void h() {
            VirtualScreenRootMirrorPermission.this.onBackPressed();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void i(net.easyconn.carman.common.base.mirror.f fVar) {
            super.i(fVar);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void j(net.easyconn.carman.common.base.mirror.f fVar) {
            super.j(fVar);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void k(int i7, int i8, Bundle bundle) {
            L.d("VirtualScreenRootMirrorPermission", "onLayerResult() requestCode: " + i7 + " resultCode: " + i8 + " data: " + bundle);
            super.k(i7, i8, bundle);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void l(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("VirtualScreenRootMirrorPermission", "onPause() topLayer: " + fVar);
            if (fVar.goneTop()) {
                VirtualScreenRootMirrorPermission.this.P();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void m(net.easyconn.carman.common.base.mirror.f fVar) {
        }
    }

    class b implements DialogContainer.a {
        b() {
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void a(int i7) {
            VirtualScreenRootMirrorPermission.this.f55797h0 = null;
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void b(MirrorDialog mirrorDialog) {
            VirtualScreenRootMirrorPermission.this.f55797h0 = mirrorDialog;
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void c(MirrorDialog mirrorDialog) {
            VirtualScreenRootMirrorPermission.this.f55797h0 = mirrorDialog;
        }
    }

    class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f55806b;

        c(View view) {
            this.f55806b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f55806b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            int iIntValue = Double.valueOf(((double) this.f55806b.getWidth()) * 0.38d).intValue();
            if (iIntValue > 0) {
                L.d("VirtualScreenRootMirrorPermission", "ImageMixPresenter setDisplayWidth w=" + iIntValue);
                net.easyconn.carman.common.base.k.f().m(iIntValue);
            }
        }
    }

    class d implements ViewTreeObserver.OnGlobalLayoutListener {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Context context) {
            VirtualScreenRootMirrorPermission.this.O(context);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            final Application applicationA = net.easyconn.carman.common.base.x.a();
            VirtualScreenRootMirrorPermission.this.f55799j0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            int height = VirtualScreenRootMirrorPermission.this.f55799j0.getHeight();
            int width = VirtualScreenRootMirrorPermission.this.f55799j0.getWidth();
            if (height != 0 && width != 0) {
                VirtualScreenRootMirrorPermission.this.O(applicationA);
            } else {
                L.d("VirtualScreenRootMirrorPermission", "modifyHeight == 0 || modifyWidth == 0");
                net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.mirror.i3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55910b.b(applicationA);
                    }
                }, 500L);
            }
        }
    }

    public VirtualScreenRootMirrorPermission(Context context) {
        this(context, null);
    }

    private void G() {
        this.f55799j0.getViewTreeObserver().addOnGlobalLayoutListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(final List list, boolean z6) {
        if (list.isEmpty() && z6) {
            net.easyconn.carman.common.bluetoothpair.p.N().B0(new net.easyconn.carman.common.bluetoothpair.p.e() { // from class: net.easyconn.carman.mirror.f3
                @Override // net.easyconn.carman.common.bluetoothpair.p.e
                public final void a() {
                    this.f55891a.H(list);
                }
            });
        } else {
            H(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(final List list, final boolean z6) {
        net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.mirror.e3
            @Override // java.lang.Runnable
            public final void run() {
                this.f55882b.I(list, z6);
            }
        }, z6 ? 500L : 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        final boolean zY = net.easyconn.carman.common.bluetoothpair.p.N().Y();
        DialogTips dialogTips = new DialogTips();
        dialogTips.setShowLandScape(true);
        dialogTips.setShowSafeDrive(true);
        dialogTips.setShowToMirror(true);
        dialogTips.setShowPostNotificationBar(true);
        dialogTips.setShowOperateOnPhone(12);
        dialogTips.setSwitchFront(false);
        final List listF = net.easyconn.carman.permission.f.f(getContext(), dialogTips, false);
        if (zY && !net.easyconn.carman.common.bluetoothpair.p.N().T()) {
            net.easyconn.carman.common.bluetoothpair.p.N().F0();
        }
        L.d("VirtualScreenRootMirrorPermission", "onAttachedToWindow: showBluetooth = " + zY + ", permissions.size() = " + listF.size());
        OpenAndSafeDriveAppState.getInstance().runOnEasyConnect(new Runnable() { // from class: net.easyconn.carman.mirror.d3
            @Override // java.lang.Runnable
            public final void run() {
                this.f55873b.J(listF, zY);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M(boolean z6) {
        L.d("VirtualScreenRootMirrorPermission", "VirtualScreenRootMirrorPermission: checkEasyConnPermissions: " + z6);
        if (z6) {
            net.easyconn.carman.common.base.o0.z().C0(true);
            if (OpenMirrorAppBridge.getImpl().isFloatMirror()) {
                Activity activityP = net.easyconn.carman.b.n().p();
                if (activityP != null) {
                    activityP.moveTaskToBack(true);
                }
                if (net.easyconn.carman.common.base.o0.I()) {
                    return;
                }
                if (activityP instanceof HomeActivity) {
                    HomeActivity homeActivity = (HomeActivity) activityP;
                    homeActivity.c1();
                    homeActivity.F0();
                }
                OpenMirrorAppBridge.getImpl().setMoveToBackWhenMirrorMode(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N(List list) {
        PermissionCheck.checkEasyConnPermissions((List<net.easyconn.carman.permission.e>) list, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.mirror.h3
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                VirtualScreenRootMirrorPermission.M(z6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(Context context) {
        Point phoneDisplaySize = DisplayMetricsUtil.getPhoneDisplaySize(net.easyconn.carman.common.base.x.a());
        if (phoneDisplaySize.x == 0 || phoneDisplaySize.y == 0) {
            L.d("VirtualScreenRootMirrorPermission", "phoneSize.x == 0 || phoneSize.y == 0");
            return;
        }
        Protocol.ReqConfigCapture reqConfigCaptureA = net.easyconn.carman.common.base.o0.z().A();
        float fMin = (Math.min(phoneDisplaySize.x, phoneDisplaySize.y) * 1.0f) / Math.max(phoneDisplaySize.x, phoneDisplaySize.y);
        if (reqConfigCaptureA == null || reqConfigCaptureA.getDeviceWidth() == 0 || reqConfigCaptureA.getDeviceHeight() == 0) {
            L.d("VirtualScreenRootMirrorPermission", "capture == null || capture.getDeviceWidth() == 0 || capture.getDeviceHeight() == 0");
            return;
        }
        float deviceWidth = (reqConfigCaptureA.getDeviceWidth() * 1.0f) / reqConfigCaptureA.getDeviceHeight();
        boolean z6 = deviceWidth >= fMin;
        int height = this.f55799j0.getHeight();
        int width = this.f55799j0.getWidth();
        if (z6) {
            width = (int) (height * fMin);
        } else {
            height = (int) (width / fMin);
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f55799j0.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = width;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = height;
        this.f55799j0.setLayoutParams(layoutParams);
        L.d("VirtualScreenRootMirrorPermission", "modifyWidth:" + width + "   modifyHeight:" + height + "  ratio:" + fMin + "  useHeight:" + z6 + "  rationDevice:" + deviceWidth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        this.f55799j0.setBackgroundColor(getResources().getColor(R.color.c_nav_mask_bg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void H(final List list) {
        boolean z6;
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0()) {
            boolean zIsSamePermission = PermissionRequestManager.getManager().isSamePermission(list);
            Activity activityP = net.easyconn.carman.b.n().p();
            if (zIsSamePermission || !((PermissionRequestManager.getManager().isRequesting() || PermissionBridge.getImpl().isRequestMirrorProjection()) && !(this.f55801l0.k() instanceof net.easyconn.carman.permission.s) && (activityP instanceof PermissionRequestActivity))) {
                z6 = false;
            } else {
                activityP.finish();
                L.d("VirtualScreenRootMirrorPermission", "finishLastPermission");
                z6 = true;
            }
            L.d("VirtualScreenRootMirrorPermission", "isSamePermission = " + zIsSamePermission);
            if (!b0VarM.n()) {
                L.d("VirtualScreenRootMirrorPermission", "skip when disconnect");
            } else {
                net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.mirror.g3
                    @Override // java.lang.Runnable
                    public final void run() {
                        VirtualScreenRootMirrorPermission.N(list);
                    }
                }, z6 ? 300L : 0L);
                L.w("VirtualScreenRootMirrorPermission", "VirtualScreenRootMirrorPermission: isOnlySupportMirror, return!");
            }
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void a() {
        MirrorBasePresentation.f54465g0 = "DEFAULT";
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void e(final int i7) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.b3
            @Override // java.lang.Runnable
            public final void run() {
                this.f55849b.L(i7);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void L(int i7) {
        this.f55803n0 = i7;
        if (i7 > 100000) {
            L.d("VirtualScreenRootMirrorPermission", "skip app");
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void o() {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (VmFloatBridge.getImpl().isFloatMirror()) {
            return;
        }
        net.easyconn.carman.j.o(this.f55802m0);
        net.easyconn.carman.j.q(this.f55802m0, 100L);
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void onBackPressed() {
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void onDestroy() {
        onDismiss();
        this.f55801l0.w();
        Handler handler = this.f55795f0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f55795f0 = null;
        }
        DialogContainer dialogContainer = this.f55796g0;
        if (dialogContainer != null) {
            dialogContainer.setEventListener(null);
            this.f55796g0.dismissAll();
            this.f55796g0 = null;
        }
        net.easyconn.carman.common.base.mirror.d.k();
    }

    @Override // net.easyconn.carman.common.base.mirror.i0
    public void onDismiss() {
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void q() {
        net.easyconn.carman.j.o(this.f55802m0);
        net.easyconn.carman.j.q(this.f55802m0, 100L);
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void r() {
    }

    @Override // net.easyconn.carman.common.base.mirror.VirtualScreenRoot
    public void s() {
    }

    public VirtualScreenRootMirrorPermission(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VirtualScreenRootMirrorPermission(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        a aVar = new a();
        this.f55794b = aVar;
        this.f55795f0 = new Handler(Looper.getMainLooper());
        net.easyconn.carman.common.base.mirror.q qVar = new net.easyconn.carman.common.base.mirror.q(aVar);
        this.f55800k0 = qVar;
        this.f55802m0 = new Runnable() { // from class: net.easyconn.carman.mirror.c3
            @Override // java.lang.Runnable
            public final void run() {
                this.f55857b.K();
            }
        };
        this.f55803n0 = -1;
        View.inflate(context, net.easyconn.carman.ec.R.layout.virtual_screen_mirror_permission, this);
        this.f55799j0 = (ConstraintLayout) findViewById(net.easyconn.carman.ec.R.id.csl_parent);
        G();
        this.f55798i0 = (ImageView) findViewById(net.easyconn.carman.ec.R.id.v_content);
        DialogContainer dialogContainer = (DialogContainer) findViewById(net.easyconn.carman.ec.R.id.layer_dialog);
        this.f55796g0 = dialogContainer;
        dialogContainer.setEventListener(new b());
        net.easyconn.carman.common.base.mirror.d.m(this.f55796g0);
        net.easyconn.carman.common.base.mirror.h hVarF = net.easyconn.carman.common.base.mirror.h.f();
        this.f55801l0 = hVarF;
        hVarF.C(qVar);
        L.d("VirtualScreenRootMirrorPermission", "onCreate mLayerManager = " + this.f55801l0);
        View viewFindViewById = findViewById(net.easyconn.carman.common.R.id.mirror_container);
        viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(new c(viewFindViewById));
    }
}
