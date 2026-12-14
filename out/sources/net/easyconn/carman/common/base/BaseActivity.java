package net.easyconn.carman.common.base;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bridge.ActivityBridge;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.ScreenUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseActivity extends BaseProjectableActivity implements i2.e, x1.c, x1.a, x1.d {
    private ArrayList D0 = new ArrayList();
    private int E0;
    private int F0;
    private int G0;
    private long H0;
    private long I0;
    private ArrayList J0;
    protected ArrayList K0;
    protected ArrayList L0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("BaseActivity", "wifi direct connected, start mdns discovery");
            net.easyconn.carman.sdk_communication.s.D().I();
        }
    }

    public interface b {
    }

    public BaseActivity() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.H0 = jUptimeMillis;
        this.I0 = jUptimeMillis;
        this.J0 = new ArrayList();
        this.K0 = new ArrayList();
        this.L0 = new ArrayList();
    }

    private void W() {
        int iE0 = e0();
        int iD0 = d0();
        double d7 = iE0;
        this.E0 = (int) (0.3125d * d7);
        this.F0 = (int) (((double) iD0) * 0.407d);
        this.G0 = (int) (d7 * 0.0125d);
        L.e("BaseActivity", "===width===" + this.E0 + "===height===" + this.F0);
    }

    private void h0(Bundle bundle, BaseFragment baseFragment, BaseFragment baseFragment2, int i7) {
        Bundle arguments = baseFragment2.getArguments();
        if (arguments == null) {
            baseFragment2.setArguments(bundle);
        } else {
            arguments.putAll(bundle);
        }
        baseFragment2.setRequestCode(i7);
        baseFragment2.setFromFragment(baseFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0() {
        MirrorBasePresentation mirrorBasePresentation = this.f54143q0;
        if (mirrorBasePresentation != null) {
            mirrorBasePresentation.i();
        }
        net.easyconn.carman.common.base.mirror.l0.d().k();
    }

    public void A0(String str, int i7) {
        if (str.equals("screen_always_light")) {
            if (1 == i7) {
                l2.z.e();
            } else {
                l2.z.n();
            }
        }
        str.equals("lock_screen");
    }

    public boolean B0() {
        boolean z6;
        Exception e7;
        try {
            w0();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
            if (backStackEntryCount != 0) {
                z6 = false;
                for (int i7 = 0; i7 < backStackEntryCount; i7++) {
                    try {
                        if (TextUtils.equals(supportFragmentManager.getBackStackEntryAt(i7).getName(), "PersonalCenterFragment")) {
                            z6 = true;
                        }
                        supportFragmentManager.popBackStack();
                    } catch (Exception e8) {
                        e7 = e8;
                        L.e("BaseActivity", e7);
                        return z6;
                    }
                }
            } else {
                z6 = false;
            }
            t0(false, true);
        } catch (Exception e9) {
            z6 = false;
            e7 = e9;
        }
        return z6;
    }

    public void C0() {
    }

    public void D0(boolean z6) {
        try {
            x0(z6);
            getSupportFragmentManager().popBackStack();
            boolean z7 = true;
            if (getSupportFragmentManager().getBackStackEntryCount() != 1) {
                z7 = false;
            }
            t0(z6, z7);
        } catch (Exception e7) {
            L.e("BaseActivity", e7);
        }
    }

    public void E0(Fragment fragment) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
            if (backStackEntryCount != 0) {
                for (int i7 = backStackEntryCount - 1; i7 > 0; i7--) {
                    if (TextUtils.equals(fragment instanceof BaseFragment ? ((BaseFragment) fragment).getSelfTag() : fragment.getClass().getSimpleName(), supportFragmentManager.getBackStackEntryAt(i7).getName())) {
                        return;
                    }
                    supportFragmentManager.popBackStack();
                }
            }
        } catch (Exception e7) {
            L.e("BaseActivity", e7);
        }
    }

    public void F0() {
    }

    public synchronized void G0(BaseFragment baseFragment, boolean z6) {
        try {
            i0();
            if (baseFragment.isAdded()) {
                E0(baseFragment);
            } else {
                B0();
                y0(z6);
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(l(), baseFragment, baseFragment.getSelfTag());
                fragmentTransactionBeginTransaction.addToBackStack(baseFragment.getSelfTag());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                z0(z6, true);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void H0(i2.e eVar) {
        if (eVar == null || this.D0.contains(eVar)) {
            return;
        }
        this.D0.add(eVar);
    }

    public void I0(int i7) {
    }

    public void J0(int i7) {
    }

    public abstract void K0(boolean z6);

    public void L0() {
        l2.j(this).G();
    }

    public void M0() {
        l2.g.q("switchForegroundIfOnBackground");
    }

    public void N0(int i7, Bundle bundle) {
    }

    public void O() {
    }

    public void O0() {
    }

    public abstract void P();

    public void P0() {
    }

    public synchronized void Q(Fragment fragment, boolean z6, boolean z7) {
        try {
            if (fragment.isAdded()) {
                E0(fragment);
            } else {
                v0(z6, z7);
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                String selfTag = fragment instanceof BaseFragment ? ((BaseFragment) fragment).getSelfTag() : fragment.getClass().getSimpleName();
                fragmentTransactionBeginTransaction.add(l(), fragment, selfTag);
                fragmentTransactionBeginTransaction.addToBackStack(selfTag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                n0(z6, z7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract void Q0(String str);

    public void R(BaseFragment baseFragment, boolean z6) {
        Q(baseFragment, z6, true);
    }

    public void R0() {
        runOnUiThread(new Runnable() { // from class: net.easyconn.carman.common.base.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f54183b.m0();
            }
        });
    }

    public void S(BaseFragment baseFragment, boolean z6, Bundle bundle) {
        if (baseFragment.isAdded()) {
            E0(baseFragment);
            return;
        }
        v0(z6, true);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Bundle arguments = baseFragment.getArguments();
        if (arguments == null) {
            baseFragment.setArguments(bundle);
        } else {
            arguments.putAll(bundle);
        }
        fragmentTransactionBeginTransaction.add(l(), baseFragment, baseFragment.getSelfTag());
        fragmentTransactionBeginTransaction.addToBackStack(baseFragment.getSelfTag());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        n0(z6, true);
    }

    public void S0() {
    }

    public void T(Bundle bundle, BaseFragment baseFragment, BaseFragment baseFragment2, int i7) {
        if (baseFragment2.isAdded()) {
            E0(baseFragment2);
            return;
        }
        v0(true, true);
        h0(bundle, baseFragment, baseFragment2, i7);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(l(), baseFragment2, baseFragment2.getSelfTag());
        fragmentTransactionBeginTransaction.addToBackStack(baseFragment2.getSelfTag());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        n0(true, true);
    }

    public void T0() {
        net.easyconn.carman.sdk_communication.h0 h0VarK = net.easyconn.carman.sdk_communication.h0.k(this);
        if (h0VarK.m().n()) {
            h0VarK.m().e(new j4.d(this));
        }
    }

    public abstract void U(boolean z6);

    public void U0() {
        net.easyconn.carman.sdk_communication.h0 h0VarK = net.easyconn.carman.sdk_communication.h0.k(this);
        if (h0VarK.m().n()) {
            h0VarK.m().e(new j4.e(this));
        }
    }

    public b V() {
        return null;
    }

    public abstract x1.e X();

    public int Y() {
        return 0;
    }

    public abstract Handler Z();

    public int a0() {
        W();
        return this.F0;
    }

    public int b0() {
        return this.G0;
    }

    public int c0() {
        W();
        return this.E0;
    }

    public int d0() {
        int screenWidth = ScreenUtils.getScreenWidth(this);
        int screenHeight = ScreenUtils.getScreenHeight(this);
        ScreenUtils.getScreenWidth(this);
        ScreenUtils.getScreenHeight(this);
        return screenWidth > screenHeight ? screenHeight : screenWidth;
    }

    public int e0() {
        int screenWidth = ScreenUtils.getScreenWidth(this);
        int screenHeight = ScreenUtils.getScreenHeight(this);
        return screenWidth > screenHeight ? screenWidth : screenHeight;
    }

    public List f0() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
        if (backStackEntryCount < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(backStackEntryCount);
        for (int i7 = backStackEntryCount - 1; i7 >= 0; i7--) {
            arrayList.add(supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(i7).getName()));
        }
        return arrayList;
    }

    public Fragment g0() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int backStackEntryCount = supportFragmentManager.getBackStackEntryCount();
        if (backStackEntryCount == 0) {
            return null;
        }
        return supportFragmentManager.findFragmentByTag(supportFragmentManager.getBackStackEntryAt(backStackEntryCount - 1).getName());
    }

    public abstract void i0();

    public boolean j0() {
        if (Config.isMotoEasyride()) {
            return false;
        }
        return OverSeaHelper.isOverseaSpeechOpen(this);
    }

    public boolean k0() {
        return SpUtil.getInt(this, "sp_thirdapp_open", 0) == 1;
    }

    public boolean l0() {
        return false;
    }

    public void n0(boolean z6, boolean z7) {
    }

    public abstract void o0(IDevice iDevice);

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        NewMotion newMotion = NewMotion.HOME_ORIENTATION_PORTRAIT;
        HashMap map = new HashMap();
        int i7 = configuration.orientation;
        if (i7 == 2) {
            map.put("ORIENTATION", "竖屏");
        } else if (i7 == 1) {
            map.put("ORIENTATION", "横屏");
            newMotion = NewMotion.HOME_ORIENTATION_LANDSCAPE;
        }
        int iUptimeMillis = (int) (((SystemClock.uptimeMillis() - this.H0) / 1000) / 60);
        L.e(AnalyticsConstants.LOG_TAG, "-------------Activity onConfigurationChanged---------------" + ((String) map.get("ORIENTATION")) + ":" + iUptimeMillis);
        if (iUptimeMillis > 0) {
            net.easyconn.carman.i1.onAction(newMotion.value, map, iUptimeMillis);
        }
        this.H0 = SystemClock.uptimeMillis();
    }

    @Override // net.easyconn.carman.common.base.BaseProjectableActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        H0(this);
        l2.z.e();
        l2.z.h(getApplicationContext());
        l2.z.g(this);
        ActivityBridge.getImpl().setFragmentActivity(this, Y());
    }

    @Override // net.easyconn.carman.common.base.BaseProjectableActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (this.I0 == this.H0) {
            HashMap map = new HashMap();
            map.put("ORIENTATION", "竖屏");
            int iUptimeMillis = (int) (((SystemClock.uptimeMillis() - this.H0) / 1000) / 60);
            L.e(AnalyticsConstants.LOG_TAG, "-------------Activity onDestroy and configuration not changed---------------" + ((String) map.get("ORIENTATION")) + ":" + iUptimeMillis);
            if (iUptimeMillis > 0) {
                net.easyconn.carman.i1.onAction(NewMotion.HOME_ORIENTATION_PORTRAIT.value, map, iUptimeMillis);
            }
        }
        boolean z6 = net.easyconn.carman.b.n().p() instanceof BaseActivity;
        L.d("BaseActivity", "isTopActivityBase = " + z6);
        if (!z6) {
            u2.x(this).s();
        }
        super.onDestroy();
        if (Config.isSdk()) {
            return;
        }
        w2.a.i().q();
    }

    @Override // net.easyconn.carman.common.base.BaseProjectableActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        l2.z.n();
        L.w(AnalyticsConstants.LOG_TAG, getClass().getSimpleName() + " - display - :onPause");
        net.easyconn.carman.i1.onPause(this);
        a3.f54188b = false;
    }

    @Override // net.easyconn.carman.common.base.BaseProjectableActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        net.easyconn.carman.sdk_communication.u.e().g(this);
        if (c2.a.c(getApplicationContext()).i(getApplicationContext()) || net.easyconn.carman.sdk_communication.h0.k(this).m().n()) {
            l2.z.e();
        } else {
            l2.z.n();
        }
        L.w(AnalyticsConstants.LOG_TAG, getClass().getSimpleName() + " - display - :onResume");
        net.easyconn.carman.i1.onResume(this);
        y2.q(this).r(new a());
    }

    @Override // net.easyconn.carman.common.base.BaseProjectableActivity
    public void p(boolean z6) {
        super.p(z6);
        w2.a.i().l();
    }

    public abstract void p0(IDevice iDevice, int i7);

    public void q0() {
        Intent intent = new Intent();
        intent.setAction("android.bluetooth.adapter.action.REQUEST_ENABLE");
        try {
            startActivityForResult(intent, 10001);
        } catch (Exception e7) {
            L.e("BaseActivity", e7);
        }
    }

    public void r0() {
    }

    public void s0() {
        L.i("BaseActivity", "onPXCConnectStateChange");
        if (net.easyconn.carman.sdk_communication.h0.k(this).m().n() || a3.f54188b) {
            L0();
        }
    }

    protected void t0(boolean z6, boolean z7) {
    }

    public void u0(h1 h1Var) {
    }

    public void v0(boolean z6, boolean z7) {
    }

    public void w0() {
    }

    protected void x0(boolean z6) {
    }

    public void y0(boolean z6) {
    }

    protected void z0(boolean z6, boolean z7) {
    }
}
