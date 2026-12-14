package v3;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.net.SocketException;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.VMTrackHttp;
import net.easyconn.carman.common.httpapi.request.VmTrackRequest;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.mirror.VMMirrorControlLayout;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.DensityUtils;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.view.TwinSpaceBootingView;

/* JADX INFO: loaded from: classes7.dex */
public class t0 extends e2 {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static Boolean f60524r0 = Boolean.FALSE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private VMBridge.VmMessageCallback f60525b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String f60526f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private FrameLayout f60527g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TwinSpaceBootingView f60528h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ViewGroup f60529i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ImageView f60530j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ImageView f60531k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private ImageView f60532l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private VMMirrorControlLayout f60533m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private SurfaceView f60534n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f60535o0 = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View.OnLayoutChangeListener f60536p0 = new d();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private long f60537q0 = 0;

    class a implements VMMirrorControlLayout.a {
        a() {
        }

        @Override // net.easyconn.carman.mirror.VMMirrorControlLayout.a
        public void a() {
            if (Config.supportVirtualLauncher()) {
                t0.this.finish();
            } else if (Config.supportVmMainIcon()) {
                net.easyconn.carman.mirror.vm.c0.l0().P0(VMBridge.LAUNCHER_PACKAGE_NAME);
            }
        }

        @Override // net.easyconn.carman.mirror.VMMirrorControlLayout.a
        public void b() {
            VMBridge.getImpl().dispatchKeyEvent(187);
        }

        @Override // net.easyconn.carman.mirror.VMMirrorControlLayout.a
        public void onBackClick() {
            net.easyconn.carman.common.base.mirror.h.f().v();
        }
    }

    class b extends VMBridge.VmMessageCallback {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Config.supportVirtualLauncher()) {
                    L.d(b.this.TAG(), "onAppResume: supportVmSingle finish VirtualMachineLayer");
                    t0.this.finish();
                } else {
                    L.d(b.this.TAG(), "onAppResume:pressMirrorBack");
                    net.easyconn.carman.common.base.mirror.h.f().v();
                }
            }
        }

        /* JADX INFO: renamed from: v3.t0$b$b, reason: collision with other inner class name */
        class RunnableC0371b implements Runnable {
            RunnableC0371b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                L.d("VirtualMachineLayer", "setAppStartLoading onBootCompleted: prepareVMSurfaceView");
                t0.this.S();
            }
        }

        b() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public String TAG() {
            return "VirtualMachineLayer";
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onAppResume(String str) {
            L.d(TAG(), "onAppResume: mShowAppPackageName=" + t0.this.f60526f0 + " ,packageName=" + str);
            t0.this.N(true);
            if ((!Config.supportVmMainIcon() || Config.supportVirtualLauncher()) && VMBridge.getImpl().isLauncherForeground() && !TextUtils.equals(VMBridge.LAUNCHER_PACKAGE_NAME, VmFlowManager.K().L()) && !TextUtils.isEmpty(VmFlowManager.K().L())) {
                net.easyconn.carman.j.p(new a());
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onBootCompleted() {
            L.d(TAG(), "onBootCompleted: mShowAppPackageName=" + t0.this.f60526f0);
            if (!TextUtils.isEmpty(t0.this.f60526f0)) {
                net.easyconn.carman.mirror.vm.c0.l0().P0(t0.this.f60526f0);
            }
            net.easyconn.carman.j.p(new RunnableC0371b());
            t0.this.N(true);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onVmShutDown() {
            super.onVmShutDown();
            t0.this.N(false);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f60542b;

        c(View view) {
            this.f60542b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            DisplayMetrics displayMetrics = t0.this.getContext().getResources().getDisplayMetrics();
            int i7 = displayMetrics.densityDpi;
            int width = this.f60542b.getWidth();
            int height = this.f60542b.getHeight();
            if (net.easyconn.carman.mirror.vm.c0.T0()) {
                width = displayMetrics.widthPixels;
                height = displayMetrics.heightPixels;
            }
            L.d("VirtualMachineLayer", "onCreate: width=" + width + ", height=" + height);
            if (Config.supportCustomNaviBar()) {
                height -= t0.M(t0.this.getContext());
            }
            L.d("VirtualMachineLayer", "startVM: dpi=" + i7 + ", width=" + width + ", height=" + height);
            VmFlowManager.K().s0(new Size(width, height), i7, net.easyconn.carman.common.base.o0.z().H());
        }
    }

    class d implements View.OnLayoutChangeListener {
        d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            boolean z6 = t0.this.getContext() instanceof Activity;
            L.d(t0.this.TAG(), "mVMMirrorControlLayout onLayoutChange onPhone=" + z6);
            if (z6) {
                return;
            }
            Rect rect = new Rect(0, 0, t0.this.f60529i0.getWidth(), t0.this.f60529i0.getHeight());
            L.d(t0.this.TAG(), "mLayoutNavi onLayoutChange: " + rect);
            t0.this.f60533m0.layoutDefault(rect);
        }
    }

    public static Size L() {
        net.easyconn.carman.common.base.mirror.f fVarL = net.easyconn.carman.common.base.mirror.h.f().l();
        if (!(fVarL instanceof t0) && !(fVarL instanceof q)) {
            L.e("VirtualMachineLayer", "topLayer is not VirtualMachineLayer or TwinSpaceLauncherLayer topLayer=" + fVarL);
            return null;
        }
        View view = ((e2) fVarL).getView();
        L.d("VirtualMachineLayer", "getVmDisplaySize: width=" + view.getWidth() + ", height=" + view.getHeight());
        return new Size(view.getWidth(), view.getHeight());
    }

    public static int M(Context context) {
        if (context == net.easyconn.carman.common.base.x.a()) {
            throw new RuntimeException("getVmNaviBarHeight context can not be ApplicationContext!");
        }
        if (OrientationManager.get().isLand(context)) {
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.vm_custom_navibar_height_land);
            L.d("VirtualMachineLayer", "getVmNaviBarHeight: isLand, height=" + dimensionPixelSize + " ,h=" + DensityUtils.dip2px(context, 25.0f));
            return dimensionPixelSize;
        }
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.vm_custom_navibar_height_port);
        L.d("VirtualMachineLayer", "getVmNaviBarHeight: isPort, height=" + dimensionPixelSize2 + " ,h=" + DensityUtils.dip2px(context, 64.0f));
        return dimensionPixelSize2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(boolean z6) {
        O(z6, false);
    }

    private void O(boolean z6, boolean z7) {
        L.d(TAG(), "intoVmInnerPage: " + z6 + " ,hideDelay=" + z7);
        if (z6 || !z7) {
            VMBridge.onShowVmInnerPage(z6);
            VMBridge.getImpl().sendPageStatus(z6);
        } else {
            VMBridge.onShowVmInnerPage(false);
            net.easyconn.carman.j.q(new Runnable() { // from class: v3.s0
                @Override // java.lang.Runnable
                public final void run() {
                    t0.P();
                }
            }, 500L);
        }
        if (z6) {
            this.f60528h0.setVisibility(8);
            this.f60535o0 = false;
        } else {
            this.f60528h0.setVisibility(0);
            this.f60535o0 = true;
        }
        if (!Config.supportCustomNaviBar() && !Config.supportCustomFloatNaviBar()) {
            this.f60529i0.setVisibility(8);
        } else if (z6) {
            this.f60529i0.setVisibility(0);
        } else {
            this.f60529i0.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P() {
        VMBridge.getImpl().sendPageStatus(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R(View view) {
        net.easyconn.carman.mirror.vm.c0.l0().P0(VMBridge.LAUNCHER_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        L.d(TAG(), "reAddVmSurfaceView: surfaceView=" + this.f60534n0);
        SurfaceView surfaceView = this.f60534n0;
        if (surfaceView != null) {
            ViewParent parent = surfaceView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f60534n0);
                L.w(TAG(), "reAddVmSurfaceView: removeView from parent=" + parent);
            }
        }
        SurfaceView vMSurfaceView = VMBridge.getImpl().getVMSurfaceView(getContext());
        this.f60534n0 = vMSurfaceView;
        if (vMSurfaceView == null) {
            L.e(TAG(), "reAddVmSurfaceView: getVMSurfaceView null");
            return;
        }
        ViewParent parent2 = vMSurfaceView.getParent();
        if (parent2 instanceof ViewGroup) {
            ((ViewGroup) parent2).removeView(this.f60534n0);
            L.w(TAG(), "reAddVmSurfaceView: removeView from parent=" + parent2);
        }
        L.w(TAG(), "reAddVmSurfaceView: addView to parent=" + this.f60527g0);
        FrameLayout frameLayout = this.f60527g0;
        if (frameLayout != null) {
            frameLayout.addView(this.f60534n0, new FrameLayout.LayoutParams(-1, -1));
            VmFlowManager.K().f0();
            this.f60534n0.setVisibility(0);
        }
    }

    private void U() {
        if (f60524r0.booleanValue()) {
            return;
        }
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m().M();
        L.d(TAG(), "VMTrackHttp post");
        VMTrackHttp vMTrackHttp = new VMTrackHttp();
        VmTrackRequest vmTrackRequest = new VmTrackRequest();
        VmTrackRequest.Data data = new VmTrackRequest.Data();
        if (ecp_c2p_client_infoM != null) {
            data.setHardwareId(ecp_c2p_client_infoM.t() + FileUtils.FILE_EXTENSION_SEPARATOR + ecp_c2p_client_infoM.I());
        }
        data.setClientId(f2.a.g(getContext()));
        try {
            data.setClientIp(NetUtils.getIpAddress(getContext()));
        } catch (SocketException e7) {
            e7.printStackTrace();
        }
        vmTrackRequest.setData(data);
        vMTrackHttp.setBody(vmTrackRequest);
        vMTrackHttp.setOnJsonHttpResponseListener(new e());
        vMTrackHttp.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$0(View view) {
        net.easyconn.carman.common.base.mirror.h.f().v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$1(View view) {
        VMBridge.getImpl().dispatchKeyEvent(187);
    }

    public String K() {
        return this.f60526f0;
    }

    public void T(String str) {
        L.d(TAG(), "setAppStartLoading: " + str);
        this.f60526f0 = str;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "VirtualMachineLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        if (Config.supportCustomFloatNaviBar()) {
            return R.layout.layer_vm_float;
        }
        return OrientationManager.get().isLand(getContext()) ? R.layout.layer_vm : R.layout.layer_vm_port;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        boolean z6 = false;
        if (!this.f60535o0) {
            if (!VMBridge.getImpl().isLauncherForeground()) {
                VMBridge.getImpl().dispatchKeyEvent(4);
                z6 = true;
            } else if ((Config.supportCustomNaviBar() || Config.supportCustomFloatNaviBar()) && Config.supportVmMainIcon()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - this.f60537q0 > 2000) {
                    net.easyconn.carman.common.base.mirror.v.i(getContext(), getResources().getString(net.easyconn.carman.common.R.string.again_click_exit), 1000);
                    z6 = true;
                }
                this.f60537q0 = jElapsedRealtime;
            }
        }
        L.d(TAG(), "onBackPressed: mIsLoadingShowing=" + this.f60535o0 + " ,result=" + z6);
        return z6;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        L.d(TAG(), "onCreate: ");
        this.f60527g0 = (FrameLayout) view.findViewById(R.id.fl_vm_container);
        this.f60528h0 = (TwinSpaceBootingView) view.findViewById(R.id.booting_view);
        this.f60529i0 = (ViewGroup) view.findViewById(R.id.layoutNavi);
        if (Config.supportCustomNaviBar()) {
            this.f60530j0 = (ImageView) view.findViewById(R.id.btn_menu);
            this.f60531k0 = (ImageView) view.findViewById(R.id.btn_home);
            this.f60532l0 = (ImageView) view.findViewById(R.id.btn_back);
            if (ChannelUtil.isAHJH01Channel()) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f60529i0.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams).height = DensityUtils.dip2px(getContext(), 35.0f);
                this.f60529i0.setLayoutParams(layoutParams);
            }
            this.f60532l0.setOnClickListener(new View.OnClickListener() { // from class: v3.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    t0.lambda$onCreate$0(view2);
                }
            });
            this.f60530j0.setOnClickListener(new View.OnClickListener() { // from class: v3.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    t0.lambda$onCreate$1(view2);
                }
            });
            if (Config.supportVmMainIcon()) {
                this.f60531k0.setOnClickListener(new View.OnClickListener() { // from class: v3.r0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        t0.R(view2);
                    }
                });
            } else {
                this.f60531k0.setOnClickListener(new View.OnClickListener() { // from class: v3.q0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        t0.Q(view2);
                    }
                });
            }
        } else if (Config.supportCustomFloatNaviBar()) {
            VMMirrorControlLayout vMMirrorControlLayout = (VMMirrorControlLayout) view.findViewById(R.id.layout_control);
            this.f60533m0 = vMMirrorControlLayout;
            vMMirrorControlLayout.setVisibility(getContext() instanceof Activity ? 8 : 0);
            this.f60533m0.setBtHomeVisible(true);
            this.f60533m0.setOnActionListener(new a());
            this.f60529i0.addOnLayoutChangeListener(this.f60536p0);
        }
        this.f60525b = new b();
        VmFlowManager.K().t(this.f60525b);
        boolean z6 = getContext() instanceof Activity;
        if (y3.c.b() && (Config.onlyStartupVmWhenShowIn() || z6)) {
            L.d(TAG(), "onCreate: restart VM");
            view.post(new c(view));
        }
        S();
        boolean z7 = !TextUtils.isEmpty(VMBridge.getImpl().getForegroundPackageName());
        L.d(TAG(), "onCreate: hasShowedApp=" + z7 + " ,isVmRunning=" + VMBridge.getImpl().isRunning());
        if (VMBridge.getImpl().isRunning() && z7) {
            N(true);
        } else {
            N(false);
        }
        if (z6) {
            return;
        }
        U();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        SurfaceView surfaceView;
        L.ps(TAG(), "onDestroy: ");
        net.easyconn.carman.mirror.vm.c0.l0().b0();
        if (this.f60525b != null) {
            VmFlowManager.K().h0(this.f60525b);
            this.f60525b = null;
        }
        FrameLayout frameLayout = this.f60527g0;
        if (frameLayout != null && (surfaceView = this.f60534n0) != null) {
            frameLayout.removeView(surfaceView);
            VMBridge.getImpl().releaseSurfaceView();
        }
        if (Config.supportCustomFloatNaviBar()) {
            this.f60533m0.setOnActionListener(null);
            this.f60529i0.removeOnLayoutChangeListener(this.f60536p0);
            L.d(TAG(), "removeOnLayoutChangeListener mFloatOnLayoutChangeListener");
        }
        net.easyconn.carman.mirror.vm.c0.l0().K0(this.f60526f0, "onDestroy");
        this.f60526f0 = "";
        O(false, true);
        net.easyconn.carman.mirror.vm.c0.l0().P0(VMBridge.LAUNCHER_PACKAGE_NAME);
        super.onDestroy();
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onPause() {
        super.onPause();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        VMBridge.onShowVmInnerPage(!this.f60535o0);
        VMBridge.getImpl().sendPageStatus(!this.f60535o0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q(View view) {
    }

    class e implements HttpApiBase.JsonHttpResponseListener {
        e() {
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onSuccess(Object obj, String str) {
            Boolean unused = t0.f60524r0 = Boolean.TRUE;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
        }
    }
}
