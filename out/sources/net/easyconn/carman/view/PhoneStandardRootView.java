package net.easyconn.carman.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.ec.EcBaseActivity;
import net.easyconn.carman.mirror.MirrorHomeCardView;
import net.easyconn.carman.mirror.MirrorMapBoxCard;
import net.easyconn.carman.mirror.PalaceGridItemGoogleMap;
import net.easyconn.carman.mirror.SplitScreenNavigationBar;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.ResourcesUtil;
import net.easyconn.carman.utils.ShareUtil;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.SystemWindowManager;

/* JADX INFO: loaded from: classes8.dex */
public class PhoneStandardRootView extends ConstraintLayout implements net.easyconn.carman.common.base.mirror.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.easyconn.carman.common.base.mirror.g f58067b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private DialogContainer f58068f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private MirrorDialog f58069g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.q f58070h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private net.easyconn.carman.common.base.mirror.h f58071i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View f58072j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private MirrorHomeCardView f58073k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private SplitScreenNavigationBar f58074l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private ConnectStatusFloatLayout f58075m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private ViewGroup f58076n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private FrameLayout f58077o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final MotoKeyInvalidView f58078p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f58079q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f58080r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final SplitScreenNavigationBar.g f58081s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private CarbitMapView f58082t0;

    class a extends net.easyconn.carman.common.base.mirror.g {
        a() {
        }

        private void o(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("PhoneStandardRoot", "checkNaviBarStatus() topLayer: " + fVar);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public ViewGroup c(int i7) {
            View viewFindViewById = PhoneStandardRootView.this.getRootView().findViewById(i7);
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
            return PhoneStandardRootView.this.getContext();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.e e() {
            return PhoneStandardRootView.this;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public net.easyconn.carman.common.base.mirror.q f() {
            return PhoneStandardRootView.this.f58070h0;
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void g() {
            PhoneStandardRootView.this.f58073k0.setVisibility(8);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void h() {
            PhoneStandardRootView.this.Q();
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void i(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("PhoneStandardRoot", "getLayerCount(): " + PhoneStandardRootView.this.f58071i0.i());
            if (q2.h0.F().T() && PhoneStandardRootView.this.f58071i0.i() > 0) {
                PhoneStandardRootView.this.f58077o0.setVisibility(8);
                if (PhoneStandardRootView.this.f58082t0 != null) {
                    PhoneStandardRootView.this.f58082t0.onPause();
                }
                PhoneStandardRootView.this.F();
            }
            o(fVar);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void j(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("PhoneStandardRoot", "getLayerCount(): " + PhoneStandardRootView.this.f58071i0.i());
            if (q2.h0.F().T() && PhoneStandardRootView.this.f58071i0.i() <= 0 && PhoneStandardRootView.this.f58080r0 == 0) {
                PhoneStandardRootView.this.f58077o0.setVisibility(0);
                if (PhoneStandardRootView.this.f58082t0 != null) {
                    PhoneStandardRootView.this.f58082t0.onResume();
                }
                PhoneStandardRootView.this.F();
            }
            o(PhoneStandardRootView.this.f58071i0.k());
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void k(int i7, int i8, Bundle bundle) {
            super.k(i7, i8, bundle);
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void l(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("PhoneStandardRoot", "onPause() topLayer: " + fVar);
            if (fVar.goneTop()) {
                SystemWindowManager.INSTANCE.applyWindowBackground(d(), true);
                PhoneStandardRootView.this.f58073k0.D();
            }
            PhoneStandardRootView.this.f58075m0.setVisibility(8);
            if (Config.isSdk()) {
                PhoneStandardRootView.this.f58076n0.setVisibility(8);
            }
            if (PhoneStandardRootView.this.f58082t0 != null) {
                PhoneStandardRootView.this.f58082t0.onStop();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void m(net.easyconn.carman.common.base.mirror.f fVar) {
            L.d("PhoneStandardRoot", "onResume() poppedLayer: " + fVar);
            SystemWindowManager.INSTANCE.applyWindowBackground(d(), false);
            PhoneStandardRootView.this.f58073k0.E();
            if (q2.h0.F().T()) {
                PhoneStandardRootView.this.f58075m0.setVisibility(PhoneStandardRootView.this.f58080r0 == 0 ? 0 : 8);
            } else {
                PhoneStandardRootView.this.f58075m0.setVisibility(0);
            }
            if (Config.isSdk()) {
                PhoneStandardRootView.this.f58076n0.setVisibility(0);
            }
            if (PhoneStandardRootView.this.f58082t0 != null) {
                PhoneStandardRootView.this.f58082t0.onStart();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g
        public void n() {
            PhoneStandardRootView.this.f58073k0.setVisibility(0);
        }
    }

    class b implements DialogContainer.a {
        b() {
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void a(int i7) {
            PhoneStandardRootView.this.f58069g0 = null;
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void b(MirrorDialog mirrorDialog) {
            PhoneStandardRootView.this.f58069g0 = mirrorDialog;
        }

        @Override // net.easyconn.carman.common.base.mirror.DialogContainer.a
        public void c(MirrorDialog mirrorDialog) {
            PhoneStandardRootView.this.f58069g0 = mirrorDialog;
        }
    }

    class c implements ActivityBridgeInterface.HomePageIndexListener {
        c() {
        }

        @Override // net.easyconn.carman.bridge.ActivityBridgeInterface.HomePageIndexListener
        public int getHomePageIndex() {
            return PhoneStandardRootView.this.f58080r0;
        }

        @Override // net.easyconn.carman.bridge.ActivityBridgeInterface.HomePageIndexListener
        public void setCurrentIndex(int i7) {
            if (i7 == 0) {
                PhoneStandardRootView.this.f58081s0.b();
            } else if (i7 == 1) {
                PhoneStandardRootView.this.f58081s0.a();
            }
        }
    }

    class d extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f58086b;

        d(Context context) {
            this.f58086b = context;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            Context context = this.f58086b;
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }
    }

    class e implements v2.a {
        e() {
        }

        @Override // v2.a
        public void onError(int i7, String str) {
        }

        @Override // v2.a
        public void onSuccess() {
            if (PhoneStandardRootView.this.getContext() instanceof Activity) {
                ((Activity) PhoneStandardRootView.this.getContext()).finish();
            }
        }
    }

    class f implements SplitScreenNavigationBar.g {

        class a implements net.easyconn.carman.common.g {

            /* JADX INFO: renamed from: net.easyconn.carman.view.PhoneStandardRootView$f$a$a, reason: collision with other inner class name */
            class RunnableC0304a implements Runnable {
                RunnableC0304a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    PhoneStandardRootView.this.G();
                }
            }

            class b implements Runnable {
                b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    PhoneStandardRootView.this.G();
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
                    net.easyconn.carman.j.p(new RunnableC0304a());
                }
                if (q2.h0.F().E() != null) {
                    q2.h0.F().E().g().onError(i7, str);
                }
            }
        }

        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g() {
            PalaceGridItemGoogleMap.toGoogleMapsLayer(PhoneStandardRootView.this.getContext());
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void a() {
            PhoneStandardRootView.this.H();
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void b() {
            if (MapHelper.isGoogleMap() && GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
                net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.view.o1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58349b.g();
                    }
                }, 100L);
                return;
            }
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
            PhoneStandardRootView.this.G();
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void c(int i7) {
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void d() {
            net.easyconn.carman.speech.t.e().h(PhoneStandardRootView.this.getContext());
        }

        @Override // net.easyconn.carman.mirror.SplitScreenNavigationBar.g
        public void e() {
            v3.m0.L(null);
        }
    }

    public PhoneStandardRootView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        if (q2.h0.F().T()) {
            SystemWindowManager.INSTANCE.applyMapbox((AppCompatActivity) getContext(), this.f58077o0.getVisibility() == 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        this.f58080r0 = 0;
        MirrorHomeCardView mirrorHomeCardView = this.f58073k0;
        if (mirrorHomeCardView != null) {
            mirrorHomeCardView.I();
        }
        if (this.f58077o0.getVisibility() == 8) {
            this.f58077o0.setVisibility(0);
            CarbitMapView carbitMapView = this.f58082t0;
            if (carbitMapView != null) {
                carbitMapView.onResume();
            }
            F();
        }
        if (q2.h0.F().T()) {
            this.f58075m0.setVisibility(0);
        } else {
            this.f58075m0.setVisibility(8);
        }
    }

    private void I() throws Throwable {
        CarbitMapView carbitMapView = new CarbitMapView(getContext(), null, false, false);
        this.f58082t0 = carbitMapView;
        carbitMapView.setShowHomeButtonWidget(true);
        this.f58082t0.setHomeButtonEvent(new Function0() { // from class: net.easyconn.carman.view.k1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f58331b.L();
            }
        });
        this.f58082t0.setImmersionBar(true);
        this.f58082t0.setShowZoomWidget(false);
        this.f58082t0.checkOnlineNavigationMode(null);
        this.f58077o0.addView(this.f58082t0);
        this.f58082t0.onStart();
        this.f58082t0.setSupportSharePlatform(true);
        this.f58082t0.setShareImageCallback(new Function2() { // from class: net.easyconn.carman.view.l1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return this.f58338b.M((File) obj, (Function0) obj2);
            }
        });
        this.f58073k0.setOnMapClickListener(new MirrorMapBoxCard.d() { // from class: net.easyconn.carman.view.m1
            @Override // net.easyconn.carman.mirror.MirrorMapBoxCard.d
            public final void a(int i7) {
                this.f58341a.N(i7);
            }
        });
    }

    private void J() {
        MotoKeyInvalidView motoKeyInvalidView = this.f58078p0;
        if (motoKeyInvalidView != null) {
            motoKeyInvalidView.setVisibility(0);
            this.f58078p0.s();
            this.f58078p0.setCurrentState(false);
            if (this.f58077o0.getVisibility() == 0) {
                this.f58077o0.setVisibility(8);
                CarbitMapView carbitMapView = this.f58082t0;
                if (carbitMapView != null) {
                    carbitMapView.onPause();
                }
                F();
            }
            this.f58078p0.setValidListener(new e());
        }
        if (m2.e.b().d()) {
            MotoKeyInvalidView motoKeyInvalidView2 = this.f58078p0;
            if (motoKeyInvalidView2 != null) {
                motoKeyInvalidView2.setVisibility(8);
            }
            R();
            return;
        }
        MotoKeyInvalidView motoKeyInvalidView3 = this.f58078p0;
        if (motoKeyInvalidView3 != null) {
            motoKeyInvalidView3.setVisibility(0);
            this.f58078p0.setCurrentState(false);
        }
    }

    private boolean K() {
        if (!(getContext() instanceof BaseActivity)) {
            return false;
        }
        String stringExtra = ((Activity) getContext()).getIntent().getStringExtra("direct_start");
        return i2.c.MUSIC.g().equals(stringExtra) || i2.c.PHONE.g().equals(stringExtra) || i2.c.YOUTOBE.g().equals(stringExtra) || i2.c.SPOTIFY.g().equals(stringExtra) || i2.c.SETTING.g().equals(stringExtra) || i2.c.MEMBER_CENTER.g().equals(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit L() {
        if (!(getContext() instanceof Activity)) {
            return null;
        }
        ((Activity) getContext()).finish();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit M(File file, Function0 function0) {
        ShareUtil.shareImageFile(getContext(), file);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(int i7) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        MirrorHomeCardView mirrorHomeCardView = this.f58073k0;
        if (mirrorHomeCardView != null) {
            mirrorHomeCardView.I();
        }
        if (b0VarM.n() && b0VarM.k0() && this.f58082t0.getIsNavigation() && !K()) {
            ((EcBaseActivity) getContext()).d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
        }
        if (this.f58077o0.getVisibility() == 8) {
            this.f58077o0.setVisibility(0);
            CarbitMapView carbitMapView = this.f58082t0;
            if (carbitMapView != null) {
                carbitMapView.onResume();
            }
            F();
        }
        if (q2.h0.F().T()) {
            this.f58075m0.setVisibility(0);
        }
        if (i7 == 1) {
            this.f58082t0.showTrackMenu(getContext().getString(R.string.please_stop_navigation_tips));
        } else if (i7 == 2) {
            this.f58082t0.openGroupList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() {
        boolean z6 = false;
        if (this.f58077o0.getVisibility() == 8 && q2.h0.F().T()) {
            this.f58077o0.setVisibility(0);
            CarbitMapView carbitMapView = this.f58082t0;
            if (carbitMapView != null) {
                carbitMapView.onResume();
            }
            F();
        }
        if (getContext() instanceof BaseActivity) {
            if (((BaseActivity) getContext()).t().getTopPageType() == null && this.f58070h0.s() == null) {
                z6 = true;
            }
            SystemWindowManager.INSTANCE.applyWindowBackground(getContext(), true ^ z6);
        }
        this.f58073k0.G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit P() {
        if (!(getContext() instanceof EcBaseActivity)) {
            return null;
        }
        ((EcBaseActivity) getContext()).d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
        return null;
    }

    private void R() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.n1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58345b.O();
            }
        });
    }

    public void H() {
        this.f58080r0 = 1;
        MirrorHomeCardView mirrorHomeCardView = this.f58073k0;
        if (mirrorHomeCardView != null) {
            mirrorHomeCardView.I();
        }
        if (this.f58077o0.getVisibility() == 0) {
            this.f58077o0.setVisibility(8);
            CarbitMapView carbitMapView = this.f58082t0;
            if (carbitMapView != null) {
                carbitMapView.onPause();
            }
            F();
        }
        if (q2.h0.F().T()) {
            this.f58075m0.setVisibility(8);
        } else {
            this.f58075m0.setVisibility(0);
        }
    }

    public boolean Q() {
        MirrorDialog mirrorDialog = this.f58069g0;
        if (mirrorDialog != null && mirrorDialog.isShowing()) {
            if (this.f58069g0.cancelable()) {
                this.f58069g0.dismiss();
            }
            return true;
        }
        CarbitMapView carbitMapView = this.f58082t0;
        if (carbitMapView != null && !carbitMapView.onBackPressed()) {
            return true;
        }
        if (this.f58079q0 && this.f58071i0.i() == 1) {
            return false;
        }
        return this.f58071i0.o();
    }

    public void S(Boolean bool) {
        this.f58082t0.setShowMirrorWidget(bool.booleanValue());
        this.f58082t0.setMirrorButtonEvent(bool.booleanValue() ? new Function0() { // from class: net.easyconn.carman.view.j1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f58327b.P();
            }
        } : null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if ((getContext() instanceof EcBaseActivity) && q2.h0.F().T()) {
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
            if (b0VarM.n() && b0VarM.k0()) {
                S(Boolean.TRUE);
                if (getContext() instanceof EcBaseActivity) {
                    ((EcBaseActivity) getContext()).d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (!this.f58075m0.x((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && this.f58075m0.w()) {
                this.f58075m0.u();
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setNavigationBarVisibility(int i7) {
        if (this.f58074l0.getVisibility() != i7) {
            this.f58074l0.setVisibility(i7);
        }
    }

    public PhoneStandardRootView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) throws Throwable {
        super(context, attributeSet, i7);
        a aVar = new a();
        this.f58067b = aVar;
        this.f58070h0 = new net.easyconn.carman.common.base.mirror.q(aVar);
        this.f58079q0 = false;
        this.f58080r0 = 0;
        f fVar = new f();
        this.f58081s0 = fVar;
        net.easyconn.carman.common.base.mirror.h hVarF = net.easyconn.carman.common.base.mirror.h.f();
        this.f58071i0 = hVarF;
        hVarF.D(this.f58070h0);
        View.inflate(context, net.easyconn.carman.ec.R.layout.view_root_phone_standard, this);
        this.f58072j0 = findViewById(net.easyconn.carman.ec.R.id.v_background_content);
        this.f58073k0 = (MirrorHomeCardView) findViewById(net.easyconn.carman.ec.R.id.card_view);
        SplitScreenNavigationBar splitScreenNavigationBar = (SplitScreenNavigationBar) findViewById(net.easyconn.carman.ec.R.id.navigation_bar);
        this.f58074l0 = splitScreenNavigationBar;
        splitScreenNavigationBar.setActionListener(fVar);
        this.f58075m0 = (ConnectStatusFloatLayout) findViewById(net.easyconn.carman.ec.R.id.connect_status_layout);
        this.f58077o0 = (FrameLayout) findViewById(net.easyconn.carman.ec.R.id.fl_home_map);
        MotoKeyInvalidView motoKeyInvalidView = (MotoKeyInvalidView) findViewById(net.easyconn.carman.ec.R.id.moto_invalid_view);
        this.f58078p0 = motoKeyInvalidView;
        if (q2.h0.F().T()) {
            this.f58080r0 = 0;
            I();
        } else {
            this.f58080r0 = 1;
        }
        this.f58077o0.setVisibility(q2.h0.F().T() ? 0 : 8);
        SystemWindowManager systemWindowManager = SystemWindowManager.INSTANCE;
        systemWindowManager.applyStatusBarMargin(findViewById(R.id.mirror_container));
        systemWindowManager.applyStatusBarMargin(findViewById(R.id.mirror_map_container));
        systemWindowManager.applyStatusBarMargin(findViewById(net.easyconn.carman.ec.R.id.mirror_full_container));
        systemWindowManager.applyStatusBarMargin(findViewById(net.easyconn.carman.ec.R.id.layout_cover));
        systemWindowManager.applyStatusBarMargin(findViewById(net.easyconn.carman.ec.R.id.fl_container));
        if (motoKeyInvalidView != null) {
            systemWindowManager.applyStatusBarMargin(motoKeyInvalidView);
        }
        F();
        systemWindowManager.applyNavigationBarMargin(this.f58072j0);
        DialogContainer dialogContainer = (DialogContainer) findViewById(net.easyconn.carman.ec.R.id.layer_dialog);
        this.f58068f0 = dialogContainer;
        dialogContainer.setEventListener(new b());
        net.easyconn.carman.common.base.mirror.d.o(this.f58068f0);
        net.easyconn.carman.common.base.mirror.d.p((ToastContainer) findViewById(net.easyconn.carman.ec.R.id.layer_toast));
        ActivityBridge.getImpl().setHomePageIndexListener(new c());
        this.f58076n0 = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.fl_back);
        if (Config.isSdk()) {
            this.f58076n0.setVisibility(0);
            systemWindowManager.applyStatusBarMargin(this.f58076n0);
            this.f58076n0.setOnClickListener(new d(context));
        } else {
            systemWindowManager.applyStatusBarMargin(this.f58073k0);
        }
        boolean zD = m2.e.b().d();
        L.d("PhoneStandardRoot", "isKeyValid = " + zD);
        if (!Config.isSdk() || zD) {
            return;
        }
        J();
    }
}
