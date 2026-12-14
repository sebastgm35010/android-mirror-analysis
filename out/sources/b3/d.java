package b3;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.widget.EditText;
import com.carbit.map.sdk.business.NavigationPresenter;
import java.util.ArrayList;
import net.easyconn.carman.HomeActivity;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.bridge.MapBoxNaviBridge;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.h;
import net.easyconn.carman.common.base.mirror.q;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.mirror.y;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.g;
import net.easyconn.carman.common.httpapi.HttpPsnActivateFunctionApi;
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;
import net.easyconn.carman.common.inter.CoverInputView;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.ec.EcBaseActivity;
import net.easyconn.carman.i1;
import net.easyconn.carman.j;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.BacKMirrorTools;
import net.easyconn.carman.utils.BleMapPresentation;
import net.easyconn.carman.utils.GoogleMapNaviPresentation;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.GoogleThirdView;
import net.easyconn.carman.view.cover.CoverLayout;
import org.greenrobot.eventbus.EventBus;
import q2.h0;

/* JADX INFO: loaded from: classes7.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f1715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f1716b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f1717c = new b();

    class a implements BacKMirrorTools.EditFinishCallBack {
        a() {
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public boolean getShadeState() {
            L.d("GoogleBridgeImpl", "setShadeState:");
            return false;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onEditDown() {
            net.easyconn.carman.mirror.e eVar;
            L.d("GoogleBridgeImpl", "onEditDown:");
            if (!(h.f().k() instanceof net.easyconn.carman.mirror.e) || (eVar = (net.easyconn.carman.mirror.e) h.f().k()) == null) {
                return;
            }
            eVar.y();
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public Void onItemClick(int i7) {
            net.easyconn.carman.mirror.e eVar;
            L.d("GoogleBridgeImpl", "onItemClick:" + i7);
            if (!(h.f().k() instanceof net.easyconn.carman.mirror.e) || (eVar = (net.easyconn.carman.mirror.e) h.f().k()) == null) {
                return null;
            }
            eVar.w(i7);
            return null;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public Void onLoadMore() {
            return null;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void setShadeState(boolean z6) {
            L.d("GoogleBridgeImpl", "setShadeState:" + z6);
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onTextChanged(String str) {
            L.d("GoogleBridgeImpl", "onTextChanged:" + str);
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onHideSoftInput() {
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onSelectionChange(int i7, int i8) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u() {
        y.f(x.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v() {
        if (h.f().k() instanceof net.easyconn.carman.mirror.g) {
            h.f().q();
        }
    }

    @Override // b3.e
    public void a(EditText editText) {
        BacKMirrorTools.INSTANCE.registSoftInput(editText, new a(), h0.F().D() != null);
    }

    @Override // b3.e
    public void b() {
        L.d("GoogleBridgeImpl", "onPhoneBackPress:");
        GoogleThirdView googleThirdViewD = h0.F().D();
        if (googleThirdViewD != null) {
            googleThirdViewD.q();
        }
        q qVarJ = h.f().j();
        if (qVarJ != null) {
            qVarJ.I();
        }
    }

    @Override // b3.e
    public void c(int i7) {
        L.d("GoogleBridgeImpl", "onBackPressed: status = " + i7);
        if (i7 == b3.a.f1711b) {
            if (GoogleMapSdkBridge.isShowGoogleThirdView) {
                EventBus.getDefault().post(new g2.a(1907));
            }
        } else {
            GoogleThirdView googleThirdViewD = h0.F().D();
            if (googleThirdViewD != null) {
                googleThirdViewD.q();
            }
        }
    }

    @Override // b3.e
    public void d() {
        L.d("GoogleBridgeImpl", "onBackPress:");
        if (GoogleMapSdkBridge.isShowGoogleThirdView) {
            EventBus.getDefault().post(new g2.a(1907));
        }
        h.f().v();
    }

    @Override // b3.e
    public void e() {
        y.c();
        h0.F().B();
    }

    @Override // b3.e
    public void f(Context context) {
        try {
            this.f1716b = false;
            EventBus eventBus = EventBus.getDefault();
            int i7 = 23;
            if (m2.e.h().H()) {
                if (!Accounts.isLogin(x.a())) {
                    i7 = 21;
                } else if (!y3.b.f()) {
                    i7 = 22;
                }
            }
            eventBus.post(new g2.a(1901, Integer.valueOf(i7)));
            EventBus.getDefault().post(new g2.a(1908));
            Activity activityP = net.easyconn.carman.b.n().p();
            L.d("GoogleBridgeImpl", "notifyStopNavigation topActivity = " + activityP);
            if ((activityP instanceof HomeActivity) && (net.easyconn.carman.sdk_communication.h0.k(context).m().k0() || h0.F().M0())) {
                ((HomeActivity) activityP).c1();
            }
            if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
                BleMapPresentation.getInstance().updateMapView();
                GoogleMapNaviPresentation.getInstance().sendNavigationStatus2Car(false);
                GoogleMapNaviPresentation.getInstance().sendNaviEnd();
            }
        } catch (Exception e7) {
            L.e("GoogleBridgeImpl", e7.getMessage());
        }
    }

    @Override // b3.e
    public boolean g() {
        return h0.F().R();
    }

    @Override // b3.e
    public boolean h() {
        return h0.F().S() && !net.easyconn.carman.sdk_communication.h0.k(x.a()).m().k0();
    }

    @Override // b3.e
    public void i(ArrayList arrayList) {
        if (arrayList != null) {
            BacKMirrorTools.INSTANCE.sendListToCover(arrayList);
        } else {
            BacKMirrorTools.INSTANCE.sendNoResultToCover();
        }
    }

    @Override // b3.e
    public void j() {
        BaseCoverLayout baseCoverLayoutT;
        Activity activityO = net.easyconn.carman.b.n().o();
        if ((activityO instanceof BaseActivity) && (baseCoverLayoutT = ((BaseActivity) activityO).t()) != null && (baseCoverLayoutT.getTopView() instanceof CoverInputView)) {
            ((CoverInputView) baseCoverLayoutT.getTopView()).clearInputContent();
        }
        GoogleThirdView googleThirdViewD = h0.F().D();
        if (googleThirdViewD == null || googleThirdViewD.getCoverInputThirdLayout() == null) {
            return;
        }
        googleThirdViewD.getCoverInputThirdLayout().clearInputContent();
    }

    @Override // b3.e
    public boolean k(Context context) {
        return OrientationManager.get().isLand(context);
    }

    @Override // b3.e
    public int l() {
        return OrientationManager.get().getMirrorWidth();
    }

    @Override // b3.e
    public boolean m() {
        return true;
    }

    @Override // b3.e
    public void n(boolean z6, Context context) {
        L.d("GoogleBridgeImpl", "isStartNavigation isStart = " + z6);
        b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(context).m();
        if (z6 && b0VarM.n() && b0VarM.k0()) {
            h0.F().B();
            j.p(new Runnable() { // from class: b3.b
                @Override // java.lang.Runnable
                public final void run() {
                    d.u();
                }
            });
        }
        if (MapBoxNaviBridge.getInstance().enableMapBox() && z6) {
            NavigationPresenter.INSTANCE.stopNavi(true);
        }
        f3.b.j().A(z6);
        if (z6) {
            i1.onAction(NewMotion.GOOGLE_NAVIGATION_START.value, "");
            EventBus.getDefault().post(new g2.a(1902));
            GoogleMapNaviPresentation.getInstance().sendNavigationStatus2Car(z6);
            if (((b0VarM.n() && b0VarM.k0()) || h0.F().M0()) && (context instanceof EcBaseActivity)) {
                ((EcBaseActivity) context).d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
                j.q(new Runnable() { // from class: b3.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.v();
                    }
                }, 2000L);
            }
            net.easyconn.carman.common.base.mirror.f fVarE = h.f().e("GoogleMapLayer");
            if (fVarE instanceof net.easyconn.carman.mirror.e) {
                h.f().s(fVarE);
            }
        } else {
            GoogleMapNaviPresentation.googleMapNaviInfo = null;
            GoogleMapNaviPresentation.getInstance().initNavInfoInterface(false);
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO instanceof BaseActivity) {
                BaseCoverLayout baseCoverLayoutT = ((BaseActivity) activityO).t();
                if ((baseCoverLayoutT instanceof CoverLayout) && baseCoverLayoutT.isShowing() && (b0VarM.k0() || h0.F().M0())) {
                    L.d("GoogleBridgeImpl", "GoogleMapLayer");
                    h.f().A(new net.easyconn.carman.mirror.e());
                }
            }
        }
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            BleMapPresentation.getInstance().updateMapView();
        }
        h0.F().B();
    }

    @Override // b3.e
    public int o() {
        return OrientationManager.get().getMirrorHeight();
    }

    @Override // b3.e
    public void p() {
        BacKMirrorTools.INSTANCE.unRegitSoftInput();
    }

    @Override // b3.e
    public void q(f fVar) {
        this.f1715a = fVar;
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            if (!m2.e.b().e()) {
                fVar.a();
                return;
            }
            if (!SpUtil.contains(x.a(), "token_psn")) {
                if (h0.F().E() != null) {
                    h0.F().E().g().onError(101811, "Please bind the vehicle");
                    return;
                }
                return;
            }
            Application applicationA = x.a();
            m5.b bVar = m5.b.GOOGLEMAPS_MAP;
            if (SpUtil.getBoolean(applicationA, bVar.value, true)) {
                new HttpPsnActivateFunctionApi(this.f1717c).activateFunction(new String[]{bVar.value});
            } else {
                h0.F().o(new String[]{bVar.value});
                fVar.a();
            }
        }
    }

    @Override // b3.e
    public void showToast(String str) {
        h0.F().B();
        v.j(str);
    }

    @Override // b3.e
    public void startNavigation() {
        net.easyconn.carman.sdk_communication.h0.k(x.a()).m();
        if (GoogleMapSdkBridge.isShowGoogleThirdView) {
            EventBus.getDefault().post(new g2.a(1906));
        }
        GoogleMapNaviPresentation.getInstance().initNavInfoInterface(true);
        h.f().a(new net.easyconn.carman.mirror.g());
    }

    @Override // b3.e
    public void stopNavigation() {
        this.f1716b = false;
        h.f().A(new net.easyconn.carman.mirror.e());
    }

    @Override // b3.e
    public boolean supportCarInput() {
        return net.easyconn.carman.sdk_communication.h0.k(x.a()).m().S0();
    }

    class b implements g {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f1715a.a();
            }
        }

        /* JADX INFO: renamed from: b3.d$b$b, reason: collision with other inner class name */
        class RunnableC0017b implements Runnable {
            RunnableC0017b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f1715a.a();
            }
        }

        b() {
        }

        @Override // net.easyconn.carman.common.g
        public void a(int i7, String str) {
            if (h0.F().E() != null) {
                h0.F().E().g().a(i7, str);
            }
        }

        @Override // net.easyconn.carman.common.g
        public void f(AcquireRightResponse acquireRightResponse, String str) {
            if (h0.F().E() != null) {
                h0.F().E().g().f(acquireRightResponse, str);
            }
            j.p(new RunnableC0017b());
        }

        @Override // net.easyconn.carman.common.g
        public void onError(int i7, String str) {
            if (i7 == 0) {
                j.p(new a());
            }
            if (h0.F().E() != null) {
                h0.F().E().g().onError(i7, str);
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
    }
}
