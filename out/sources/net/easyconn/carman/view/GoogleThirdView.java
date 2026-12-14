package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.google.map.view.GoogleMapView;
import net.easyconn.carman.google.map.view.GoogleNaviView;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.cover.CoverGoogleNiView;
import net.easyconn.carman.view.cover.CoverInputThirdLayout;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class GoogleThirdView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GoogleMapView f57870b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private GoogleNaviView f57871f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private CoverGoogleNiView f57872g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private CoverInputThirdLayout f57873h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final q2.i0 f57874i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final CoverGoogleNiView.b f57875j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final CoverInputThirdLayout.d f57876k0;

    class a implements CoverGoogleNiView.b {
        a() {
        }

        @Override // net.easyconn.carman.view.cover.CoverGoogleNiView.b
        public void a() {
            GoogleThirdView.p(GoogleThirdView.this);
        }

        @Override // net.easyconn.carman.view.cover.CoverGoogleNiView.b
        public void b() {
        }
    }

    class b implements CoverInputThirdLayout.d {
        b() {
        }

        @Override // net.easyconn.carman.view.cover.CoverInputThirdLayout.d
        public void a() {
            GoogleThirdView.this.u();
        }
    }

    public GoogleThirdView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static /* synthetic */ u3.a p(GoogleThirdView googleThirdView) {
        googleThirdView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(int i7) {
        w();
    }

    public CoverInputThirdLayout getCoverInputThirdLayout() {
        return this.f57873h0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!MapHelper.isGoogleMap()) {
            SpUtil.put(getContext(), MapHelper.EVENT_NAV_MAP_SELECT, Boolean.TRUE);
            EventBus eventBus = EventBus.getDefault();
            int i7 = 23;
            if (m2.e.h().H()) {
                if (!Accounts.isLogin(getContext())) {
                    i7 = 21;
                } else if (!y3.b.f()) {
                    i7 = 22;
                }
            }
            eventBus.post(new g2.a(1901, Integer.valueOf(i7)));
        }
        EventBus.getDefault().register(this);
        w();
        GoogleMapSdkBridge.isShowGoogleThirdView = true;
        q2.h0.F().q(this.f57874i0);
        q2.h0.F().H0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBus.getDefault().unregister(this);
        r();
        GoogleMapSdkBridge.isShowGoogleThirdView = false;
        q2.h0.F().z0(this.f57874i0);
        q2.h0.F().H0(null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(g2.a aVar) {
        CoverInputThirdLayout coverInputThirdLayout;
        if (aVar != null && aVar.b() == 1906) {
            v();
            return;
        }
        if (aVar != null && aVar.b() == 1907) {
            t();
            return;
        }
        if (aVar != null && aVar.b() == 1908) {
            w();
            return;
        }
        if (aVar != null && aVar.b() == 1902) {
            if (!f3.b.f47492o) {
                net.easyconn.carman.common.base.mirror.y.f(net.easyconn.carman.common.base.x.a());
            }
            w();
            return;
        }
        if (aVar != null && aVar.b() == 1010) {
            if (this.f57873h0 == null) {
                CoverInputThirdLayout coverInputThirdLayout2 = new CoverInputThirdLayout(getContext());
                this.f57873h0 = coverInputThirdLayout2;
                coverInputThirdLayout2.setCallBack(this.f57876k0);
                addView(this.f57873h0, new FrameLayout.LayoutParams(-1, -1));
                this.f57873h0.setListenerObject((i2.a) aVar.a());
                this.f57873h0.onShow();
                return;
            }
            return;
        }
        if (aVar == null || aVar.b() != 1013) {
            if (aVar == null || aVar.b() != 1012) {
                return;
            }
            u();
            return;
        }
        if (aVar.a() == null || (coverInputThirdLayout = this.f57873h0) == null) {
            return;
        }
        coverInputThirdLayout.sendDatas((ArrayList) aVar.a());
    }

    public void q() {
    }

    public void r() {
        removeAllViews();
        CoverGoogleNiView coverGoogleNiView = this.f57872g0;
        if (coverGoogleNiView != null) {
            coverGoogleNiView.setActionListener(null);
            this.f57872g0 = null;
        }
        GoogleNaviView googleNaviView = this.f57871f0;
        if (googleNaviView != null) {
            googleNaviView.onPause();
            this.f57871f0.onStop();
            this.f57871f0.onDestroy();
            this.f57871f0 = null;
        }
        GoogleMapView googleMapView = this.f57870b;
        if (googleMapView != null) {
            googleMapView.onPause();
            this.f57870b.onStop();
            this.f57870b.onDestroy();
            this.f57870b = null;
        }
        CoverInputThirdLayout coverInputThirdLayout = this.f57873h0;
        if (coverInputThirdLayout != null) {
            coverInputThirdLayout.onHide();
            this.f57873h0 = null;
        }
    }

    public void t() {
        GoogleNaviView googleNaviView = this.f57871f0;
        if (googleNaviView != null) {
            removeView(googleNaviView);
            this.f57871f0.onPause();
            this.f57871f0.onStop();
            this.f57871f0.onDestroy();
            this.f57871f0 = null;
        }
    }

    public void u() {
        CoverInputThirdLayout coverInputThirdLayout = this.f57873h0;
        if (coverInputThirdLayout != null) {
            removeView(coverInputThirdLayout);
            this.f57873h0.onHide();
            this.f57873h0 = null;
        }
    }

    public void v() {
        L.d("GoogleThirdView", "showGoogleNaviMap");
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (b0VarM.n() && !b0VarM.k0()) {
            L.d("GoogleThirdView", "removeGoogleNaviMap: 中控屏状态，不能添加导航视图");
            return;
        }
        if (this.f57871f0 == null) {
            GoogleNaviView googleNaviView = new GoogleNaviView(getContext());
            this.f57871f0 = googleNaviView;
            googleNaviView.onCreate(null);
            this.f57871f0.onStart();
            this.f57871f0.onResume();
            addView(this.f57871f0);
        }
    }

    public void w() {
        if (net.easyconn.carman.sdk_communication.h0.k(getContext()).m().n() && !net.easyconn.carman.sdk_communication.h0.k(getContext()).m().k0()) {
            r();
            return;
        }
        if (!f3.b.j().n()) {
            if (this.f57870b != null) {
                L.d("GoogleThirdView", "showMap: googleMapVirtualView != null");
                GoogleNaviView googleNaviView = this.f57871f0;
                if (googleNaviView != null) {
                    googleNaviView.onPause();
                    this.f57871f0.onStop();
                }
                removeView(this.f57871f0);
                GoogleNaviView googleNaviView2 = this.f57871f0;
                if (googleNaviView2 != null) {
                    googleNaviView2.onDestroy();
                    this.f57871f0 = null;
                    return;
                }
                return;
            }
            this.f57870b = new GoogleMapView(getContext());
            GoogleNaviView googleNaviView3 = this.f57871f0;
            if (googleNaviView3 != null) {
                googleNaviView3.onPause();
                this.f57871f0.onStop();
            }
            removeView(this.f57871f0);
            CoverGoogleNiView coverGoogleNiView = this.f57872g0;
            if (coverGoogleNiView != null) {
                removeView(coverGoogleNiView);
                this.f57872g0 = null;
            }
            addView(this.f57870b, -1, -1);
            GoogleMapView googleMapView = this.f57870b;
            if (googleMapView != null) {
                googleMapView.onCreate(null);
                this.f57870b.onResume();
            }
            GoogleNaviView googleNaviView4 = this.f57871f0;
            if (googleNaviView4 != null) {
                googleNaviView4.onDestroy();
                this.f57871f0 = null;
                return;
            }
            return;
        }
        if ((net.easyconn.carman.sdk_communication.h0.k(getContext()).m().n() && (net.easyconn.carman.sdk_communication.h0.k(getContext()).m().k0() || net.easyconn.carman.sdk_communication.h0.k(getContext()).m().w0())) || q2.h0.F().M0()) {
            if (this.f57872g0 == null) {
                r();
                CoverGoogleNiView coverGoogleNiView2 = new CoverGoogleNiView(getContext());
                this.f57872g0 = coverGoogleNiView2;
                coverGoogleNiView2.setActionListener(this.f57875j0);
                addView(this.f57872g0);
                return;
            }
            return;
        }
        if (this.f57871f0 != null) {
            L.d("GoogleThirdView", "showMap: googleBleNaviVirtualView != null");
            GoogleMapView googleMapView2 = this.f57870b;
            if (googleMapView2 != null) {
                googleMapView2.onPause();
                this.f57870b.onStop();
                removeView(this.f57870b);
                GoogleMapView googleMapView3 = this.f57870b;
                if (googleMapView3 != null) {
                    googleMapView3.onDestroy();
                    this.f57870b = null;
                    return;
                }
                return;
            }
            return;
        }
        this.f57871f0 = new GoogleNaviView(getContext());
        GoogleMapView googleMapView4 = this.f57870b;
        if (googleMapView4 != null) {
            googleMapView4.onPause();
            this.f57870b.onStop();
        }
        CoverGoogleNiView coverGoogleNiView3 = this.f57872g0;
        if (coverGoogleNiView3 != null) {
            removeView(coverGoogleNiView3);
            this.f57872g0 = null;
        }
        removeView(this.f57870b);
        addView(this.f57871f0, new ConstraintLayout.LayoutParams(-1, -1));
        GoogleNaviView googleNaviView5 = this.f57871f0;
        if (googleNaviView5 != null) {
            googleNaviView5.onCreate(null);
            this.f57871f0.onStart();
            this.f57871f0.onResume();
        }
        GoogleMapView googleMapView5 = this.f57870b;
        if (googleMapView5 != null) {
            googleMapView5.onDestroy();
            this.f57871f0 = null;
        }
    }

    public GoogleThirdView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public GoogleThirdView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f57874i0 = new q2.i0() { // from class: net.easyconn.carman.view.j
            @Override // q2.i0
            public final void onStatusChanged(int i9) {
                this.f58324a.s(i9);
            }
        };
        this.f57875j0 = new a();
        this.f57876k0 = new b();
    }

    public void setGoogleThirdViewCallBack(u3.a aVar) {
    }
}
