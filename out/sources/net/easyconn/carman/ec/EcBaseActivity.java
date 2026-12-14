package net.easyconn.carman.ec;

import android.text.TextUtils;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.common.ForegroundService;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.mirror.f;
import net.easyconn.carman.common.base.mirror.h;
import net.easyconn.carman.common.base.mirror.y;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.base.z0;
import net.easyconn.carman.mirror.g;
import net.easyconn.carman.mirror.l0;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.MapboxDataHelper;
import q2.h0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class EcBaseActivity extends BaseActivity {
    private final Runnable M0 = new Runnable() { // from class: q2.b
        @Override // java.lang.Runnable
        public final void run() {
            this.f59871b.Y0();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0() {
        L.d("EcBaseActivity", "onPXCConnectStateChange() removeCover");
        t().onHide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(String str) {
        t().addToCover(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1() {
        Z().removeCallbacks(this.M0);
        L.ps("EcBaseActivity", "onPXCConnectStateChange() addToCover");
        t().addToCover("showCoverWithOutMap");
    }

    @Override // net.easyconn.carman.common.base.BaseProjectableActivity
    public void L(z0 z0Var) {
        ForegroundService.G(z0Var);
        h0.F().B0(this);
    }

    public void b1() {
    }

    public void c1() {
        L.ps("EcBaseActivity", "removeCover()->>>>>>");
        Z().removeCallbacks(this.M0);
        Z().post(this.M0);
    }

    public void d1(final String str) {
        if (net.easyconn.carman.sdk_communication.h0.k(this).m().k0() || h0.F().M0()) {
            if (!MapboxDataHelper.getInstance().isNavigation() && !MapHelper.isGoogleMap()) {
                L.d("EcBaseActivity", "! isNavigation");
                return;
            }
            if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
                if (!f3.b.j().n() && MapHelper.isGoogleMap()) {
                    L.d("EcBaseActivity", "enableGoogleMap");
                    return;
                } else if (h.f().k() instanceof g) {
                    L.d("EcBaseActivity", "top is GoogleNaviLayer");
                    if (!f3.b.f47492o) {
                        y.f(x.a());
                    }
                }
            }
            if (!Config.isMotoSeries()) {
                boolean zT = h0.F().T();
                f fVarK = h.f().k();
                if (zT) {
                    if (fVarK != null && !(fVarK instanceof g)) {
                        L.d("EcBaseActivity", "top = " + fVarK);
                        return;
                    }
                } else if (!(fVarK instanceof l0) && !(fVarK instanceof g)) {
                    L.d("EcBaseActivity", "! MirrorMapLayer");
                    return;
                }
            } else if (g0() != null && (!(g0() instanceof BaseFragment) || !TextUtils.equals(((BaseFragment) g0()).getSelfTag(), "MapboxCbtFragment"))) {
                L.d("EcBaseActivity", "! getTopFragment");
                return;
            }
        }
        Z().removeCallbacks(this.M0);
        L.ps("EcBaseActivity", "onPXCConnectStateChange() addToCover");
        runOnUiThread(new Runnable() { // from class: q2.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f59875b.Z0(str);
            }
        });
    }

    public void e1() {
        if ((net.easyconn.carman.sdk_communication.h0.k(this).m().k0() || h0.F().M0()) && GoogleMapSdkBridge.getInstance().enableGoogleMap() && f3.b.j().n()) {
            runOnUiThread(new Runnable() { // from class: q2.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59873b.a1();
                }
            });
        }
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void s0() {
        f fVarK;
        super.s0();
        b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (!(h.f().k() instanceof l0) || (fVarK = h.f().k()) == null) {
            return;
        }
        ((l0) fVarK).S(b0VarM.n() && b0VarM.k0());
    }
}
