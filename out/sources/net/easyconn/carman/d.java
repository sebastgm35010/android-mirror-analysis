package net.easyconn.carman;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.bridge.VmFloatBridge;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.MediaProjectionKeeper;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.mirror.vm.VM2RomPresenter;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;

/* JADX INFO: loaded from: classes7.dex */
public class d implements c2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55185b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f55186f0 = 100;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Handler f55187g0 = new Handler();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Activity activity) {
        if (net.easyconn.carman.common.base.o0.I()) {
            OpenMirrorAppBridge.getImpl().openMirror(activity);
        } else {
            MirrorBasePresentation.p(101);
        }
    }

    private void i(final Activity activity, boolean z6, int i7) {
        L.d("ActivitySwitchRunnable", "switchDisplayScreen: isFloatMirror = " + z6 + ", mType = " + i7);
        if (!net.easyconn.carman.common.base.o0.z().T() || z6) {
            Runnable runnable = new Runnable() { // from class: net.easyconn.carman.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.d(activity);
                }
            };
            if (!z6) {
                runnable.run();
                return;
            }
            if (!net.easyconn.carman.common.base.x0.i().j()) {
                net.easyconn.carman.common.base.o0.z().C0(false);
                MediaProjectionKeeper.e().p(null);
            }
            OpenAndSafeDriveAppState.getInstance().runOnProjectDisConnect(runnable);
        }
    }

    public void b() {
        this.f55187g0.removeCallbacksAndMessages(null);
    }

    public void c(int i7) {
        f(Integer.valueOf(i7));
        this.f55187g0.removeCallbacksAndMessages(null);
        this.f55187g0.post(this);
    }

    public void e(boolean z6) {
        if (z6) {
            L.d("ActivitySwitchRunnable", "onProjectStateChanged: isConnected");
            if (MirrorBasePresentation.g() == 101) {
                MirrorBasePresentation.n();
                L.d("ActivitySwitchRunnable", "resetLaunchLayerPage ECP_APP_PAGE_PHONE_SCREEN 2");
            }
        }
    }

    public void g(net.easyconn.carman.common.base.h1 h1Var, int i7) {
        if (h1Var == net.easyconn.carman.common.base.h1.TRUE_MIRROR && MirrorBasePresentation.g() == 101) {
            MirrorBasePresentation.n();
            L.d("ActivitySwitchRunnable", "resetLaunchLayerPage ECP_APP_PAGE_PHONE_SCREEN 1");
        }
    }

    @Override // net.easyconn.carman.c2
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void f(Integer num) {
        this.f55185b = num.intValue();
        this.f55186f0 = 100;
    }

    @Override // java.lang.Runnable
    public void run() {
        L.d("ActivitySwitchRunnable", "---run---");
        int i7 = this.f55185b;
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        Activity activityO = b.n().o();
        boolean zT = net.easyconn.carman.common.base.o0.z().T();
        L.d("ActivitySwitchRunnable", "get currentActiviry:" + activityO + " :" + this.f55186f0 + ", type:" + i7);
        boolean z6 = activityO instanceof BaseActivity;
        if (z6) {
            BaseActivity baseActivity = (BaseActivity) activityO;
            boolean zX = baseActivity.x();
            if (i7 == 3) {
                L.d("ActivitySwitchRunnable", "isShowing: " + zX + " isTrueMirror: " + zT);
                if (!zX && zT) {
                    baseActivity.M0();
                }
            }
        }
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (i7 == 21) {
            OpenMirrorAppBridge.getImpl().openFloatMirror(applicationA);
            if (net.easyconn.carman.common.base.o0.z().T()) {
                return;
            }
            OpenMirrorAppBridge.getImpl().openMirror(activityO);
            return;
        }
        if (i7 == 7) {
            OpenMirrorAppBridge.getImpl().setFloatMirror(false);
            if (net.easyconn.carman.common.base.o0.z().T()) {
                if (b0VarM.g0()) {
                    L.d("ActivitySwitchRunnable", "isFixTrueMirror");
                } else {
                    net.easyconn.carman.common.base.o0.z().C0(false);
                    net.easyconn.carman.common.base.o0.z().r0(false, true);
                    net.easyconn.carman.common.base.o0.z().r0(false, false);
                }
            }
            if (z6) {
                ((BaseActivity) activityO).J0(i7);
                return;
            }
            return;
        }
        if (i7 == 101) {
            boolean zIsFloatMirror = OpenMirrorAppBridge.getImpl().isFloatMirror();
            OpenMirrorAppBridge.getImpl().setFloatMirror(false);
            j4.z zVar = new j4.z(net.easyconn.carman.common.base.x.a());
            zVar.a(101, 1);
            net.easyconn.carman.sdk_communication.h0.k(applicationA).m().e(zVar);
            i(activityO, zIsFloatMirror, this.f55185b);
            return;
        }
        if (this.f55185b == 100) {
            VmFloatBridge.getImpl().setFloatMirror(false);
            VmFloatBridge.getImpl().syncFloatMirrorState(false);
            VM2RomPresenter.f56034i.j(null);
            net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
            if (fVarK instanceof v3.x) {
                fVarK.finish();
                return;
            }
            return;
        }
        if (net.easyconn.carman.common.base.o0.z().T()) {
            if (b0VarM.g0()) {
                L.d("ActivitySwitchRunnable", "isFixTrueMirror");
            } else {
                net.easyconn.carman.common.base.o0.z().C0(false);
                net.easyconn.carman.common.base.o0.z().r0(false, true);
                net.easyconn.carman.common.base.o0.z().r0(false, false);
            }
        }
        if (!z6) {
            L.d("ActivitySwitchRunnable", "drop!!!!");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        BaseActivity baseActivity2 = (BaseActivity) activityO;
        if (i7 == 1 || i7 == 2) {
            baseActivity2.J0(i7);
        } else if (i7 == 3) {
            baseActivity2.K0(false);
        }
        L.d("ActivitySwitchRunnable", "cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
