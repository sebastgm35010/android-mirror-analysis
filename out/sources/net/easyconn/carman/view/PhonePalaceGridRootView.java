package net.easyconn.carman.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import net.easyconn.carman.bridge.ActivityBridge;
import net.easyconn.carman.bridge.ActivityBridgeInterface;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.ToastContainer;
import net.easyconn.carman.common.httpapi.HttpPsnActivateFunctionApi;
import net.easyconn.carman.common.httpapi.HttpPsnDeviceApiBase;
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.ec.EcBaseActivity;
import net.easyconn.carman.mirror.MirrorMapBoxCard;
import net.easyconn.carman.mirror.MirrorPalaceGridView;
import net.easyconn.carman.mirror.SplitScreenNavigationBar;
import net.easyconn.carman.mirror.n3;
import net.easyconn.carman.mirror.vm.VmNoticeDialog;
import net.easyconn.carman.music.layer.LocalMusicLayer;
import net.easyconn.carman.music.layer.SpotifyMusicListLayer;
import net.easyconn.carman.speech.SpeechDialog;
import net.easyconn.carman.system.fragment.DebugFragment;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapThemeModeUtils;
import net.easyconn.carman.utils.ResourcesUtil;
import net.easyconn.carman.utils.ShareUtil;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.SystemWindowManager;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.view.cover.CoverLayout;
import net.easyconn.carman.view.cover.CoverLockLayout;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class PhonePalaceGridRootView extends ConstraintLayout implements net.easyconn.carman.common.base.mirror.e {
    private boolean A0;
    private int B0;
    private final SplitScreenNavigationBar.g C0;
    private CarbitMapView D0;
    HttpPsnDeviceApiBase E0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d3.c f58031b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final net.easyconn.carman.common.base.mirror.g f58032f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private DialogContainer f58033g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private MirrorDialog f58034h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.q f58035i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.h f58036j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ImageView f58037k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private ImageView f58038l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private CoverLayout f58039m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private MirrorPalaceGridView f58040n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private SplitScreenNavigationBar f58041o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ConnectStatusFloatLayout f58042p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private ViewGroup f58043q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private TextView f58044r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private TextView f58045s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private TextView f58046t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private TextView f58047u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private TextView f58048v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private TextView f58049w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private FrameLayout f58050x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final MotoKeyInvalidView f58051y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private ConstraintLayout f58052z0;

    class a extends net.easyconn.carman.common.base.mirror.g {
        a() {
        }

        private void o(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("PhonePalaceGridRootView", "checkNaviBarStatus() topLayer: " + fVar);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public ViewGroup c(int i7) {
            View viewFindViewById = PhonePalaceGridRootView.this.getRootView().findViewById(i7);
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
            return PhonePalaceGridRootView.this.getContext();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.e e() {
            return PhonePalaceGridRootView.this;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.q f() {
            return PhonePalaceGridRootView.this.f58035i0;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void g() {
            PhonePalaceGridRootView.this.f58040n0.setVisibility(8);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void h() {
            PhonePalaceGridRootView.this.b0();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void i(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("PhonePalaceGridRootView", "getLayerCount(): " + PhonePalaceGridRootView.this.f58036j0.i());
            if (q2.h0.F().T() && PhonePalaceGridRootView.this.f58036j0.i() > 0) {
                PhonePalaceGridRootView.this.f58050x0.setVisibility(8);
                TranslucentStatusUtil.setTextDark(d(), false);
                if (PhonePalaceGridRootView.this.D0 != null) {
                    PhonePalaceGridRootView.this.D0.onPause();
                }
                PhonePalaceGridRootView.this.N();
            }
            o(fVar);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void j(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("PhonePalaceGridRootView", "getLayerCount(): " + PhonePalaceGridRootView.this.f58036j0.i());
            if (q2.h0.F().T() && PhonePalaceGridRootView.this.f58036j0.i() <= 0 && PhonePalaceGridRootView.this.B0 == 0) {
                PhonePalaceGridRootView.this.f58050x0.setVisibility(0);
                TranslucentStatusUtil.setTextDark(d(), !MapThemeModeUtils.get().isNight());
                if (PhonePalaceGridRootView.this.D0 != null) {
                    PhonePalaceGridRootView.this.D0.onResume();
                }
                PhonePalaceGridRootView.this.N();
            }
            o(PhonePalaceGridRootView.this.f58036j0.k());
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void k(int i7, int i8, Bundle bundle) {
            super.k(i7, i8, bundle);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void l(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("PhonePalaceGridRootView", "onPause() topLayer: " + fVar);
            if (fVar.goneTop()) {
                SystemWindowManager.INSTANCE.applyWindowBackground(d(), true);
                PhonePalaceGridRootView.this.L(Boolean.TRUE);
                PhonePalaceGridRootView.this.f58040n0.U();
            }
            if ((fVar instanceof net.easyconn.carman.mirror.e) || (fVar instanceof net.easyconn.carman.mirror.g)) {
                TranslucentStatusUtil.setTextDark(d(), true);
            }
            PhonePalaceGridRootView.this.f58042p0.setVisibility(8);
            if (Config.isSdk()) {
                PhonePalaceGridRootView.this.f58043q0.setVisibility(8);
            }
            if (PhonePalaceGridRootView.this.D0 != null) {
                PhonePalaceGridRootView.this.D0.onStop();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void m(net.easyconn.carman.common.base.mirror.f fVar) {
            boolean z6;
            L.d("PhonePalaceGridRootView", "onResume() poppedLayer: " + fVar);
            SystemWindowManager.INSTANCE.applyWindowBackground(d(), false);
            PhonePalaceGridRootView.this.L(Boolean.FALSE);
            PhonePalaceGridRootView.this.k0();
            PhonePalaceGridRootView.this.f58040n0.W();
            if (q2.h0.F().T()) {
                PhonePalaceGridRootView.this.f58042p0.setVisibility(PhonePalaceGridRootView.this.B0 == 0 ? 0 : 8);
            } else {
                PhonePalaceGridRootView.this.f58042p0.setVisibility(0);
            }
            if ((fVar instanceof net.easyconn.carman.mirror.e) || (fVar instanceof net.easyconn.carman.mirror.g) || ((z6 = fVar instanceof net.easyconn.carman.mirror.l0))) {
                if ((d() instanceof BaseActivity) && !((CoverLayout) ((BaseActivity) d()).t()).isShowing()) {
                    net.easyconn.carman.common.base.mirror.f fVarS = PhonePalaceGridRootView.this.f58035i0.s();
                    L.d("PhonePalaceGridRootView", "onResume() topLayer: " + fVarS);
                    if ((fVarS instanceof net.easyconn.carman.mirror.e) || (fVarS instanceof net.easyconn.carman.mirror.g) || (fVarS instanceof net.easyconn.carman.mirror.l0)) {
                        TranslucentStatusUtil.setTextDark(d(), true);
                    } else {
                        TranslucentStatusUtil.setTextDark(d(), false);
                    }
                }
            } else if (z6 && (d() instanceof BaseActivity) && !((CoverLayout) ((BaseActivity) d()).t()).isShowing()) {
                net.easyconn.carman.common.base.mirror.f fVarS2 = PhonePalaceGridRootView.this.f58035i0.s();
                L.d("PhonePalaceGridRootView", "onResume() topLayer: " + fVarS2);
                if (fVarS2 instanceof net.easyconn.carman.mirror.l0) {
                    TranslucentStatusUtil.setTextDark(d(), true);
                } else {
                    TranslucentStatusUtil.setTextDark(d(), false);
                }
            }
            if (Config.isSdk()) {
                PhonePalaceGridRootView.this.f58043q0.setVisibility(0);
            }
            if (PhonePalaceGridRootView.this.D0 != null) {
                PhonePalaceGridRootView.this.D0.onStart();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void n() {
            PhonePalaceGridRootView.this.f58040n0.setVisibility(0);
        }
    }

    class b extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long[] f58054b = new long[10];

        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            long[] jArr = this.f58054b;
            System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
            long[] jArr2 = this.f58054b;
            jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
            if (SystemClock.uptimeMillis() - this.f58054b[6] <= 3000) {
                this.f58054b = new long[10];
                net.easyconn.carman.common.base.mirror.h.f().a(new q1());
            }
        }
    }

    class c implements DialogContainer.a {
        c() {
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void a(int i7) {
            PhonePalaceGridRootView.this.f58034h0 = null;
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void b(MirrorDialog mirrorDialog) {
            PhonePalaceGridRootView.this.f58034h0 = mirrorDialog;
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void c(MirrorDialog mirrorDialog) {
            PhonePalaceGridRootView.this.f58034h0 = mirrorDialog;
        }
    }

    class d implements ActivityBridgeInterface.HomePageIndexListener {
        d() {
        }

        @Override // net.easyconn.carman.bridge.ActivityBridgeInterface.HomePageIndexListener
        public int getHomePageIndex() {
            return PhonePalaceGridRootView.this.B0;
        }

        @Override // net.easyconn.carman.bridge.ActivityBridgeInterface.HomePageIndexListener
        public void setCurrentIndex(int i7) {
            if (i7 == 0) {
                PhonePalaceGridRootView.this.C0.b();
            } else if (i7 == 1) {
                PhonePalaceGridRootView.this.C0.a();
            }
        }
    }

    class e extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f58058b;

        e(Context context) {
            this.f58058b = context;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            Context context = this.f58058b;
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }
    }

    class f implements v2.a {
        f() {
        }

        @Override // v2.a
        public void onError(int i7, String str) {
        }

        @Override // v2.a
        public void onSuccess() {
            if (PhonePalaceGridRootView.this.getContext() instanceof Activity) {
                ((Activity) PhonePalaceGridRootView.this.getContext()).finish();
            }
        }
    }

    class g implements SplitScreenNavigationBar.g {

        class a implements net.easyconn.carman.common.g {

            /* JADX INFO: renamed from: net.easyconn.carman.view.PhonePalaceGridRootView$g$a$a, reason: collision with other inner class name */
            class RunnableC0303a implements Runnable {
                RunnableC0303a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    PhonePalaceGridRootView.this.O();
                }
            }

            class b implements Runnable {
                b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    PhonePalaceGridRootView.this.O();
                }
            }

            a() {
            }

            @Override // net.easyconn.carman.common.g
            public void a(int i7, String str) {
                if (q2.h0.F().E() != null) {
                    q2.h0.F().E().g().a(i7, str);
                }
            }

            @Override // net.easyconn.carman.common.g
            public void b(OrderListResponse orderListResponse, String str) {
            }

            @Override // net.easyconn.carman.common.g
            public void c(GetDeviceFunctionResponse getDeviceFunctionResponse, String str) {
            }

            @Override // net.easyconn.carman.common.g
            public void d(AcquireRightResponse acquireRightResponse, String str) {
            }

            @Override // net.easyconn.carman.common.g
            public void f(AcquireRightResponse acquireRightResponse, String str) {
                if (q2.h0.F().E() != null) {
                    q2.h0.F().E().g().f(acquireRightResponse, str);
                }
                net.easyconn.carman.j.p(new b());
            }

            @Override // net.easyconn.carman.common.g
            public void onError(int i7, String str) {
                if (i7 == 0) {
                    net.easyconn.carman.j.p(new RunnableC0303a());
                }
                if (q2.h0.F().E() != null) {
                    q2.h0.F().E().g().onError(i7, str);
                }
            }
        }

        g() {
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void a() {
            PhonePalaceGridRootView.this.R();
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void b() {
            a aVar = new a();
            if (Config.isSdk() && m2.e.b().f()) {
                if (!SpUtil.contains(net.easyconn.carman.common.base.x.a(), "token_psn")) {
                    if (q2.h0.F().E() != null) {
                        q2.h0.F().E().g().onError(101811, "Please bind the vehicle");
                        return;
                    }
                    return;
                } else {
                    Application applicationA = net.easyconn.carman.common.base.x.a();
                    m5.b bVar = m5.b.MAPBOX_MAP;
                    if (SpUtil.getBoolean(applicationA, bVar.value, true)) {
                        new HttpPsnActivateFunctionApi(aVar).activateFunction(new String[]{bVar.value});
                        return;
                    }
                    q2.h0.F().o(new String[]{bVar.value});
                }
            }
            PhonePalaceGridRootView.this.O();
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void c(int i7) {
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void d() {
            net.easyconn.carman.speech.t.e().h(PhonePalaceGridRootView.this.getContext());
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void e() {
            v3.m0.L(null);
        }
    }

    class h implements net.easyconn.carman.common.g {
        h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h() {
            PhonePalaceGridRootView.this.k0();
        }

        @Override // net.easyconn.carman.common.g
        public void a(int i7, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void b(OrderListResponse orderListResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void c(GetDeviceFunctionResponse getDeviceFunctionResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void d(AcquireRightResponse acquireRightResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void e(Object obj, String str) {
            L.d("PhonePalaceGridRootView", obj + "  s：" + str);
            if (obj instanceof Integer) {
                if (((Integer) obj).intValue() == 0) {
                    SpUtil.put(net.easyconn.carman.common.base.x.a(), "device_info_test", 1);
                } else {
                    SpUtil.put(net.easyconn.carman.common.base.x.a(), "device_info_test", 2);
                }
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58285b.h();
                    }
                });
            }
        }

        @Override // net.easyconn.carman.common.g
        public void f(AcquireRightResponse acquireRightResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void onError(int i7, String str) {
        }
    }

    class i implements d3.c {
        i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(c3.a aVar) {
            PhonePalaceGridRootView.this.f58046t0.setText(aVar.f1829d);
            PhonePalaceGridRootView.this.f58047u0.setText(aVar.f1828c + "");
            PhonePalaceGridRootView.this.f58048v0.setText(aVar.f1830e + "");
            PhonePalaceGridRootView.this.f58049w0.setText(aVar.f1831f + "");
            PhonePalaceGridRootView.this.f58038l0.setImageBitmap(aVar.f1832g);
        }

        @Override // d3.c
        public void onArrival() {
        }

        @Override // d3.c
        public void onNaviStart() {
        }

        @Override // d3.c
        public void onReceiveNavInfo(final c3.a aVar) {
            if (aVar == null || PhonePalaceGridRootView.this.f58046t0 == null) {
                return;
            }
            PhonePalaceGridRootView.this.f58046t0.post(new Runnable() { // from class: net.easyconn.carman.view.i1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58321b.b(aVar);
                }
            });
        }
    }

    public PhonePalaceGridRootView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        if (q2.h0.F().T()) {
            SystemWindowManager.INSTANCE.applyMapbox((AppCompatActivity) getContext(), this.f58050x0.getVisibility() == 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        this.B0 = 0;
        MirrorPalaceGridView mirrorPalaceGridView = this.f58040n0;
        if (mirrorPalaceGridView != null) {
            mirrorPalaceGridView.h0();
        }
        if (this.f58050x0.getVisibility() == 8) {
            this.f58050x0.setVisibility(0);
            TranslucentStatusUtil.setTextDark(getContext(), !MapThemeModeUtils.get().isNight());
            CarbitMapView carbitMapView = this.D0;
            if (carbitMapView != null) {
                carbitMapView.onResume();
            }
            N();
        }
        if (q2.h0.F().T()) {
            this.f58042p0.setVisibility(0);
        } else {
            this.f58042p0.setVisibility(8);
        }
    }

    private void S() throws Throwable {
        CarbitMapView carbitMapView = new CarbitMapView(getContext(), null, false, false);
        this.D0 = carbitMapView;
        carbitMapView.setShowHomeButtonWidget(true);
        this.D0.setHomeButtonEvent(new Function0() { // from class: net.easyconn.carman.view.d1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f58258b.W();
            }
        });
        this.D0.setImmersionBar(false);
        this.D0.setShowZoomWidget(false);
        this.D0.checkOnlineNavigationMode(null);
        this.f58050x0.addView(this.D0);
        this.D0.onStart();
        this.D0.setSupportSharePlatform(true);
        this.D0.setShareImageCallback(new Function2() { // from class: net.easyconn.carman.view.e1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return this.f58263b.X((File) obj, (Function0) obj2);
            }
        });
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f58040n0.setOnMapClickListener(new MirrorMapBoxCard.d() { // from class: net.easyconn.carman.view.f1
            @Override // net.easyconn.carman.mirror.MirrorMapBoxCard.d
            public final void a(int i7) {
                this.f58269a.Y(i7);
            }
        });
    }

    private void T() {
        try {
            this.f58031b = new i();
        } catch (ClassNotFoundException unused) {
            L.e("PhonePalaceGridRootView", "NavInfoInterface class not found, using empty implementation.");
        }
    }

    private void U() {
        MotoKeyInvalidView motoKeyInvalidView = this.f58051y0;
        if (motoKeyInvalidView != null) {
            motoKeyInvalidView.setVisibility(0);
            this.f58051y0.s();
            this.f58051y0.setCurrentState(false);
            if (this.f58050x0.getVisibility() == 0) {
                this.f58050x0.setVisibility(8);
                CarbitMapView carbitMapView = this.D0;
                if (carbitMapView != null) {
                    carbitMapView.onPause();
                }
                N();
            }
            this.f58051y0.setValidListener(new f());
        }
        if (m2.e.b().d()) {
            j0();
            return;
        }
        MotoKeyInvalidView motoKeyInvalidView2 = this.f58051y0;
        if (motoKeyInvalidView2 != null) {
            motoKeyInvalidView2.setVisibility(0);
            this.f58051y0.setCurrentState(false);
        }
    }

    private boolean V() {
        if (!(getContext() instanceof BaseActivity)) {
            return false;
        }
        String stringExtra = ((Activity) getContext()).getIntent().getStringExtra("direct_start");
        return i2.c.MUSIC.g().equals(stringExtra) || i2.c.PHONE.g().equals(stringExtra) || i2.c.YOUTOBE.g().equals(stringExtra) || i2.c.SPOTIFY.g().equals(stringExtra) || i2.c.SETTING.g().equals(stringExtra) || i2.c.MEMBER_CENTER.g().equals(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit W() {
        if (!(getContext() instanceof Activity)) {
            return null;
        }
        ((Activity) getContext()).finish();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit X(File file, Function0 function0) {
        ShareUtil.shareImageFile(getContext(), file);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(int i7) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        MirrorPalaceGridView mirrorPalaceGridView = this.f58040n0;
        if (mirrorPalaceGridView != null) {
            mirrorPalaceGridView.h0();
        }
        if (b0VarM.n() && b0VarM.k0() && this.D0.getIsNavigation() && !V()) {
            ((EcBaseActivity) getContext()).d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
        }
        if (this.f58050x0.getVisibility() == 8) {
            this.f58050x0.setVisibility(0);
            TranslucentStatusUtil.setTextDark(getContext(), !MapThemeModeUtils.get().isNight());
            CarbitMapView carbitMapView = this.D0;
            if (carbitMapView != null) {
                carbitMapView.onResume();
            }
            N();
        }
        if (q2.h0.F().T()) {
            this.f58042p0.setVisibility(0);
        }
        if (i7 == 1) {
            this.D0.showTrackMenu(getContext().getString(R.string.please_stop_navigation_tips));
        } else if (i7 == 2) {
            this.D0.openGroupList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z() {
        boolean z6 = false;
        if (this.f58050x0.getVisibility() == 8 && q2.h0.F().T()) {
            this.f58050x0.setVisibility(0);
            CarbitMapView carbitMapView = this.D0;
            if (carbitMapView != null) {
                carbitMapView.onResume();
            }
            N();
        }
        if (getContext() instanceof BaseActivity) {
            if (((BaseActivity) getContext()).t().getTopPageType() == null && this.f58035i0.s() == null) {
                z6 = true;
            }
            SystemWindowManager.INSTANCE.applyWindowBackground(getContext(), true ^ z6);
        }
        this.f58040n0.Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit a0() {
        if (!(getContext() instanceof EcBaseActivity)) {
            return null;
        }
        ((EcBaseActivity) getContext()).d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
        return null;
    }

    private void j0() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.c1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58200b.Z();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0() {
        if (SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "device_info_test", 2) != 2) {
            this.f58045s0.setVisibility(0);
        } else {
            this.f58045s0.setVisibility(8);
        }
    }

    public void L(Boolean bool) {
        L.ps("PhonePalaceGridRootView", "applyWindowBackground() useColorBg: " + bool);
        if (!bool.booleanValue()) {
            this.f58037k0.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_img_verticalbg);
        } else {
            this.f58037k0.setImageDrawable(null);
            this.f58037k0.setBackgroundResource(net.easyconn.carman.theme.dark.R.color.c_bg);
        }
    }

    public void M() {
        this.D0.cancelAllAnimators();
    }

    public void P() {
        MirrorDialog mirrorDialog = this.f58034h0;
        if ((mirrorDialog instanceof VmNoticeDialog) && mirrorDialog.isShowing()) {
            this.f58034h0.dismiss();
        }
    }

    public void Q() {
        this.f58042p0.v();
    }

    public void R() {
        this.B0 = 1;
        MirrorPalaceGridView mirrorPalaceGridView = this.f58040n0;
        if (mirrorPalaceGridView != null) {
            mirrorPalaceGridView.h0();
        }
        if (this.f58050x0.getVisibility() == 0) {
            this.f58050x0.setVisibility(8);
            TranslucentStatusUtil.setTextDark(getContext(), false);
            CarbitMapView carbitMapView = this.D0;
            if (carbitMapView != null) {
                carbitMapView.onPause();
            }
            N();
        }
        if (q2.h0.F().T()) {
            this.f58042p0.setVisibility(8);
        } else {
            this.f58042p0.setVisibility(0);
        }
    }

    public boolean b0() {
        MirrorDialog mirrorDialog = this.f58034h0;
        if (mirrorDialog != null && mirrorDialog.isShowing()) {
            if (this.f58034h0.cancelable()) {
                this.f58034h0.dismiss();
            }
            return true;
        }
        CarbitMapView carbitMapView = this.D0;
        if (carbitMapView != null && !carbitMapView.onBackPressed()) {
            return true;
        }
        if (this.A0 && this.f58036j0.i() == 1) {
            return false;
        }
        return this.f58036j0.o();
    }

    public void c0() {
        this.f58041o0.x();
        this.f58041o0.y();
        MirrorPalaceGridView mirrorPalaceGridView = this.f58040n0;
        if (mirrorPalaceGridView != null) {
            mirrorPalaceGridView.Y();
        }
    }

    public void d0() {
        if (this.D0 != null) {
            L.d("PhonePalaceGridRootView", "onMapThemeUpdate");
            this.D0.onThemeUpdate();
            TranslucentStatusUtil.setTextDark(getContext(), !MapThemeModeUtils.get().isNight());
        }
    }

    public void e0(boolean z6) {
        MirrorPalaceGridView mirrorPalaceGridView = this.f58040n0;
        if (mirrorPalaceGridView != null) {
            mirrorPalaceGridView.X();
        }
        ConnectStatusFloatLayout connectStatusFloatLayout = this.f58042p0;
        if (connectStatusFloatLayout != null) {
            connectStatusFloatLayout.y();
        }
        if (z6) {
            net.easyconn.carman.speech.t.e().d();
        }
        if (net.easyconn.carman.sdk_communication.h0.k(getContext()).m().k0()) {
            L.d("PhonePalaceGridRootView", "onPXCConnectStateChange ni product");
        } else {
            this.f58036j0.r();
        }
        if (z6) {
            if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.mirror.d) {
                net.easyconn.carman.common.base.mirror.h.f().p();
            }
        } else if (getContext() instanceof BaseActivity) {
            SystemWindowManager.INSTANCE.applyWindowBackground(getContext(), !(m2.e.b().d() ? ((BaseActivity) getContext()).t().getTopPageType() == null && this.f58035i0.s() == null : false));
        }
    }

    public void f0() {
        CarbitMapView carbitMapView = this.D0;
        if (carbitMapView != null) {
            carbitMapView.onStop();
        }
    }

    public void g0() {
        MirrorDialog mirrorDialog = this.f58034h0;
        if ((mirrorDialog instanceof SpeechDialog) && mirrorDialog.isShowing()) {
            this.f58034h0.dismiss();
        }
    }

    public void h0(boolean z6) {
        SpUtil.put(getContext(), "first_start_auto_app", Boolean.FALSE);
        ConnectStatusFloatLayout connectStatusFloatLayout = this.f58042p0;
        if (connectStatusFloatLayout != null) {
            connectStatusFloatLayout.z(z6);
        }
        MirrorPalaceGridView mirrorPalaceGridView = this.f58040n0;
        if (mirrorPalaceGridView != null) {
            mirrorPalaceGridView.V(z6);
        }
    }

    public void i0() {
        L.d("PhonePalaceGridRootView", "vCoverLayout getTopView:" + this.f58039m0.getTopView());
        if (this.f58039m0.getTopView() instanceof CoverLockLayout) {
            SystemWindowManager.INSTANCE.applyWindowBackgroundColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_bg3);
        }
        CarbitMapView carbitMapView = this.D0;
        if (carbitMapView != null) {
            carbitMapView.onStart();
        }
        net.easyconn.carman.common.base.mirror.f fVarS = this.f58035i0.s();
        if (fVarS != null) {
            fVarS.onActivityResume();
        }
    }

    public void l0() {
        this.f58036j0.r();
    }

    public void m0() {
        ConnectStatusFloatLayout connectStatusFloatLayout = this.f58042p0;
        if (connectStatusFloatLayout != null) {
            connectStatusFloatLayout.B();
        }
    }

    public void n0(Boolean bool) {
        this.D0.setShowMirrorWidget(bool.booleanValue());
        this.D0.setMirrorButtonEvent(bool.booleanValue() ? new Function0() { // from class: net.easyconn.carman.view.g1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f58275b.a0();
            }
        } : null);
    }

    public void o0(String str) {
        L.d("PhonePalaceGridRootView", "startDirectModule: standardType = " + str);
        if (l2.f0.c(str)) {
            setNavigationBarVisibility(0);
            return;
        }
        if (this.A0) {
            return;
        }
        this.A0 = true;
        L.d("PhonePalaceGridRootView", "isStartDirectModule: " + this.A0);
        setNavigationBarVisibility(8);
        if (i2.c.MUSIC.g().equals(str)) {
            net.easyconn.carman.common.base.mirror.h.f().a(new LocalMusicLayer());
            return;
        }
        if (i2.c.PHONE.g().equals(str)) {
            net.easyconn.carman.common.base.mirror.h.f().a(new net.easyconn.carman.phone.layer.g());
            return;
        }
        if (i2.c.YOUTOBE.g().equals(str)) {
            net.easyconn.carman.common.base.mirror.h.f().a(new n3());
            return;
        }
        if (i2.c.SPOTIFY.g().equals(str)) {
            net.easyconn.carman.common.base.mirror.h.f().a(new SpotifyMusicListLayer());
        } else if (i2.c.SETTING.g().equals(str)) {
            net.easyconn.carman.common.base.mirror.h.f().a(new v4.p());
        } else if (i2.c.MEMBER_CENTER.g().equals(str)) {
            v4.i.E();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if ((getContext() instanceof EcBaseActivity) && q2.h0.F().T()) {
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
            if (b0VarM.n() && b0VarM.k0()) {
                n0(Boolean.TRUE);
                if (getContext() instanceof EcBaseActivity) {
                    ((EcBaseActivity) getContext()).d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
                }
            }
        }
    }

    public void onDestroy() {
        L.d("PhonePalaceGridRootView", "onDestroy");
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            f3.b.j().x(this.f58031b);
        }
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        CarbitMapView carbitMapView = this.D0;
        if (carbitMapView != null) {
            carbitMapView.onDestroy();
        }
        if (Config.isSdk()) {
            L.d("PhonePalaceGridRootView", "getPhoneImpl: " + this.f58036j0.j() + ", mLayerManagerImpl: " + this.f58035i0);
            if (this.f58036j0.j() == this.f58035i0) {
                this.f58036j0.x();
            } else {
                L.w("PhonePalaceGridRootView", "not releasePhoneImpl");
            }
        } else {
            this.f58036j0.n();
            net.easyconn.carman.common.base.mirror.d.k();
        }
        this.f58040n0.onDestroy();
        SplitScreenNavigationBar splitScreenNavigationBar = this.f58041o0;
        if (splitScreenNavigationBar != null) {
            splitScreenNavigationBar.onDestroy();
        }
        DialogContainer dialogContainer = this.f58033g0;
        if (dialogContainer != null) {
            dialogContainer.setEventListener(null);
            this.f58033g0 = null;
        }
        CarbitMapView carbitMapView2 = this.D0;
        if (carbitMapView2 != null) {
            carbitMapView2.onDestroy();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        L.d("PhonePalaceGridRootView", "onEventMainThread: eventCenter = " + aVar.b());
        if (aVar.b() == 1703) {
            d0();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (!this.f58042p0.x((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && this.f58042p0.w()) {
                this.f58042p0.u();
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setNavigationBarVisibility(int i7) {
        L.d("PhonePalaceGridRootView", "setNavigationBarVisibility visibility = " + i7);
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            f3.b.f47493p = i7 == 8;
        }
        if (this.f58041o0.getVisibility() != i7) {
            this.f58041o0.setVisibility(i7);
        }
    }

    public PhonePalaceGridRootView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhonePalaceGridRootView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) throws Throwable {
        super(context, attributeSet, i7);
        a aVar = new a();
        this.f58032f0 = aVar;
        this.f58035i0 = new net.easyconn.carman.common.base.mirror.q(aVar);
        this.A0 = false;
        this.B0 = 0;
        g gVar = new g();
        this.C0 = gVar;
        this.E0 = new HttpPsnDeviceApiBase(new h());
        this.f58036j0 = net.easyconn.carman.common.base.mirror.h.f();
        L.d("PhonePalaceGridRootView", "setPhoneImpl: " + this.f58035i0 + ", mLayerManager: " + this.f58036j0);
        this.f58036j0.D(this.f58035i0);
        this.E0.getDeviceInfo();
        View.inflate(context, net.easyconn.carman.ec.R.layout.view_root_phone_palace_grid, this);
        this.f58044r0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.test_switch);
        this.f58045s0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_watermark);
        SystemWindowManager systemWindowManager = SystemWindowManager.INSTANCE;
        systemWindowManager.applyStatusBarMargin(this.f58044r0);
        this.f58052z0 = (ConstraintLayout) findViewById(net.easyconn.carman.ec.R.id.google_ble_test);
        this.f58046t0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.text_google_roadName);
        this.f58047u0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.text_google_distanceToTurn);
        this.f58048v0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.text_google_totalDistance);
        this.f58049w0 = (TextView) findViewById(net.easyconn.carman.ec.R.id.text_google_totalTimeRemaining);
        this.f58038l0 = (ImageView) findViewById(net.easyconn.carman.ec.R.id.text_google_maneuver);
        this.f58052z0.setVisibility(DebugFragment.f57351u0 ? 0 : 8);
        this.f58044r0.setOnClickListener(new b());
        this.f58037k0 = (ImageView) findViewById(net.easyconn.carman.ec.R.id.v_background_content);
        this.f58039m0 = (CoverLayout) findViewById(net.easyconn.carman.ec.R.id.layout_cover);
        this.f58040n0 = (MirrorPalaceGridView) findViewById(net.easyconn.carman.ec.R.id.grid_view);
        SplitScreenNavigationBar splitScreenNavigationBar = (SplitScreenNavigationBar) findViewById(net.easyconn.carman.ec.R.id.navigation_bar);
        this.f58041o0 = splitScreenNavigationBar;
        splitScreenNavigationBar.setActionListener(gVar);
        this.f58042p0 = (ConnectStatusFloatLayout) findViewById(net.easyconn.carman.ec.R.id.connect_status_layout);
        this.f58050x0 = (FrameLayout) findViewById(net.easyconn.carman.ec.R.id.fl_home_map);
        MotoKeyInvalidView motoKeyInvalidView = (MotoKeyInvalidView) findViewById(net.easyconn.carman.ec.R.id.moto_invalid_view);
        this.f58051y0 = motoKeyInvalidView;
        if (q2.h0.F().T()) {
            this.B0 = 0;
            S();
        } else {
            this.B0 = 1;
        }
        this.f58050x0.setVisibility(q2.h0.F().T() ? 0 : 8);
        systemWindowManager.applyStatusBarMargin(findViewById(R.id.mirror_container));
        systemWindowManager.applyStatusBarMargin(findViewById(net.easyconn.carman.ec.R.id.mirror_full_container));
        systemWindowManager.applyStatusBarMargin(findViewById(net.easyconn.carman.ec.R.id.fl_container));
        if (motoKeyInvalidView != null) {
            systemWindowManager.applyStatusBarMargin(motoKeyInvalidView);
        }
        systemWindowManager.applyWindowBackground(getContext(), true);
        N();
        DialogContainer dialogContainer = (DialogContainer) findViewById(net.easyconn.carman.ec.R.id.layer_dialog);
        this.f58033g0 = dialogContainer;
        dialogContainer.setEventListener(new c());
        net.easyconn.carman.common.base.mirror.d.o(this.f58033g0);
        net.easyconn.carman.common.base.mirror.d.p((ToastContainer) findViewById(net.easyconn.carman.ec.R.id.layer_toast));
        ActivityBridge.getImpl().setHomePageIndexListener(new d());
        this.f58043q0 = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.fl_back);
        if (Config.isSdk()) {
            this.f58043q0.setVisibility(0);
            systemWindowManager.applyStatusBarMargin(this.f58043q0);
            this.f58043q0.setOnClickListener(new e(context));
        } else {
            systemWindowManager.applyStatusBarMargin(this.f58040n0);
        }
        boolean zD = m2.e.b().d();
        L.d("PhonePalaceGridRootView", "isKeyValid = " + zD);
        k0();
        T();
        if (Config.isSdk() && !zD) {
            U();
        }
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            f3.b.j().e(this.f58031b);
        }
    }
}
