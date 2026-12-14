package net.easyconn.carman.common.base;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.wifi.p2p.WifiP2pDevice;
import android.os.Build;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.carmanlib.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationUtils;
import net.easyconn.carman.utils.PxcUtils;
import net.easyconn.carman.utils.WifiUtls;

/* JADX INFO: loaded from: classes7.dex */
public class l2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static l2 f54365k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WiFiDirectReceiver f54367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r2 f54368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g2 f54369d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f54372g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f54370e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f54371f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f54373h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f54374i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f54375j = 0;

    class a extends net.easyconn.carman.b2 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Context f54376f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l2 l2Var, String str, Context context) {
            super(str);
            this.f54376f0 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("WifiDirectConnectHelper", "onResume() check wifi direct connected, start mdns discovery");
            net.easyconn.carman.sdk_communication.s.D().I();
            u2.x(this.f54376f0).F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements Runnable {

        class a extends net.easyconn.carman.b2 {
            a(b bVar, String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public void run() {
                net.easyconn.carman.sdk_communication.s.D().I();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b() {
            l2.j(x.a()).p(null);
        }

        @Override // java.lang.Runnable
        public void run() {
            L.cd("WifiDirectConnectHelper", "wait time out runnable run");
            Application applicationA = x.a();
            if (net.easyconn.carman.sdk_communication.h0.k(applicationA).m().n()) {
                L.d("WifiDirectConnectHelper", "skip run timeout when ec connected");
                return;
            }
            if (!a3.f54188b) {
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.m2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.b.b();
                    }
                });
                return;
            }
            L.d("WifiDirectConnectHelper", "skip run timeout when mWifiDirectConnected");
            l2.j(applicationA).m(100008, R.string.wifi_p2p_error_100008);
            u2.x(x.a()).E();
            if (l2.j(applicationA).f54369d != null) {
                l2.j(applicationA).f54369d.g();
            }
            net.easyconn.carman.j.i().f(new a(this, "startDiscovery_Home"));
        }
    }

    public interface c {
        void onError(int i7, String str);
    }

    private static class d implements g2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l2 f54377a;

        public d(l2 l2Var) {
            this.f54377a = l2Var;
        }

        @Override // net.easyconn.carman.common.base.g2
        public void a() {
            if (this.f54377a.f54369d != null) {
                this.f54377a.f54369d.a();
            }
        }

        @Override // net.easyconn.carman.common.base.g2
        public void b() {
            if (this.f54377a.f54369d != null) {
                this.f54377a.f54369d.b();
            }
        }

        @Override // net.easyconn.carman.common.base.g2
        public void c(String str) {
            if (this.f54377a.f54369d != null) {
                this.f54377a.f54369d.c(str);
            }
        }

        @Override // net.easyconn.carman.common.base.g2
        public void d() {
            if (this.f54377a.f54369d != null) {
                this.f54377a.f54369d.d();
            }
        }

        @Override // net.easyconn.carman.common.base.g2
        public void e(int i7) {
            if (this.f54377a.f54369d != null) {
                this.f54377a.f54369d.e(i7);
            }
        }

        @Override // net.easyconn.carman.common.base.g2
        public void f() {
            if (this.f54377a.f54369d != null) {
                this.f54377a.f54369d.f();
            }
        }

        @Override // net.easyconn.carman.common.base.g2
        public void g() {
            this.f54377a.m(100010, R.string.wifi_p2p_error_100010);
            if (this.f54377a.f54369d != null) {
                this.f54377a.f54369d.g();
            }
        }

        @Override // net.easyconn.carman.common.base.g2
        public void h(String str) {
            L.e("WifiDirectConnectHelper", "connectFailed() name:" + str);
            this.f54377a.m(100009, R.string.wifi_p2p_error_100009);
            if (this.f54377a.f54369d != null) {
                this.f54377a.f54369d.h(str);
            }
        }

        @Override // net.easyconn.carman.common.base.g2
        public void i(boolean z6) {
            if (this.f54377a.f54369d != null) {
                this.f54377a.f54369d.i(z6);
            }
        }

        @Override // net.easyconn.carman.common.base.g2
        public void showConnectingDialog() {
            if (this.f54377a.f54369d != null) {
                L.d("WifiDirectConnectHelper", "showConnectingDialog callBack = " + this.f54377a.f54369d);
                this.f54377a.f54369d.showConnectingDialog();
            }
        }
    }

    private static class e implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l2 f54378b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final List f54379f0 = new ArrayList();

        public e(l2 l2Var) {
            this.f54378b = l2Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (!this.f54379f0.contains(activity)) {
                this.f54379f0.add(activity);
                if (l2.j(activity).f54370e) {
                    this.f54378b.A();
                }
            }
            L.d("WifiDirectConnectHelper", "onActivityResumed activity = " + activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            this.f54379f0.add(activity);
            if (l2.j(activity).f54370e) {
                this.f54378b.A();
            }
            L.d("WifiDirectConnectHelper", "onActivityStarted activity = " + activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            L.d("WifiDirectConnectHelper", "onActivityStopped activity = " + activity);
            this.f54379f0.remove(activity);
            if (this.f54379f0.size() == 0) {
                this.f54378b.y();
            }
        }
    }

    private l2(Context context) {
        r2 r2Var = new r2(context);
        this.f54368c = r2Var;
        this.f54367b = new WiFiDirectReceiver(context, r2Var);
    }

    private void i(final WifiP2pDevice wifiP2pDevice) {
        final Application applicationA = x.a();
        if (wifiP2pDevice.status == 0 && a3.f54188b) {
            m(100008, R.string.wifi_p2p_error_100008);
            return;
        }
        PxcUtils.pauseConnect();
        final u2 u2VarX = u2.x(applicationA);
        if (a3.f54188b) {
            L.d("WifiDirectConnectHelper", "other device is connected, disconnect it");
            a3.e(applicationA);
            net.easyconn.carman.j.i().g(new Runnable() { // from class: net.easyconn.carman.common.base.j2
                @Override // java.lang.Runnable
                public final void run() {
                    u2VarX.r(applicationA, wifiP2pDevice, false);
                }
            }, 100);
        } else if (u2VarX.A()) {
            L.d("WifiDirectConnectHelper", "current is doing connecting");
        } else {
            u2VarX.r(applicationA, wifiP2pDevice, false);
        }
    }

    public static l2 j(Context context) {
        if (f54365k == null) {
            synchronized (l2.class) {
                try {
                    if (f54365k == null) {
                        f54365k = new l2(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54365k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i7, int i8) {
        n(i7, i8, null);
    }

    private void n(final int i7, final int i8, final c cVar) {
        net.easyconn.carman.j.p(new Runnable(i8, i7, cVar) { // from class: net.easyconn.carman.common.base.i2

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            public final /* synthetic */ int f54281f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            public final /* synthetic */ int f54282g0;

            @Override // java.lang.Runnable
            public final void run() {
                this.f54280b.t(this.f54281f0, this.f54282g0, null);
            }
        });
    }

    private void o() {
        Application applicationA = x.a();
        if (y2.q(applicationA).p()) {
            m(100007, R.string.wifi_p2p_error_100007);
            return;
        }
        if (Build.VERSION.SDK_INT < 33 || x.a().getApplicationInfo().targetSdkVersion < 33) {
            if (!LocationUtils.hasLocationPermission(applicationA)) {
                m(100005, R.string.wifi_p2p_error_100005);
                return;
            } else if (!LocationUtils.isLocationEnabled(applicationA)) {
                m(100006, R.string.wifi_p2p_error_100006);
                return;
            }
        } else if (ContextCompat.checkSelfPermission(x.a(), "android.permission.NEARBY_WIFI_DEVICES") != 0) {
            n(100013, R.string.wifi_p2p_error_100013, null);
            return;
        }
        m(100007, R.string.wifi_p2p_error_100007);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(WifiP2pDevice wifiP2pDevice) {
        L.d("WifiDirectConnectHelper", "handleResult() device:" + wifiP2pDevice);
        if (wifiP2pDevice == null) {
            L.d("WifiDirectConnectHelper", this.f54366a + " not in device list");
            o();
            return;
        }
        L.d("WifiDirectConnectHelper", wifiP2pDevice.deviceName + " in device list, status:" + a3.f(wifiP2pDevice.status));
        i(wifiP2pDevice);
    }

    private void q() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.h2
            @Override // java.lang.Runnable
            public final void run() {
                this.f54278b.u();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(int i7, int i8, c cVar) {
        String string;
        try {
            string = x.a().getString(i7);
        } catch (Exception e7) {
            L.e("WifiDirectConnectHelper", e7);
            string = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        L.cd("WifiDirectConnectHelper", "handleError error = " + i8 + ", message = " + string);
        if (cVar != null) {
            cVar.onError(i8, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        L.d("WifiDirectConnectHelper", "handleSuccess ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Context context) {
        net.easyconn.carman.j.i().f(new a(this, "startDiscovery_Home", context));
    }

    public void A() {
        if (BuildConfigBridge.getImpl().isLHU()) {
            return;
        }
        final Application applicationA = x.a();
        y2.q(applicationA).r(new Runnable() { // from class: net.easyconn.carman.common.base.k2
            @Override // java.lang.Runnable
            public final void run() {
                this.f54332b.v(applicationA);
            }
        });
        if (WifiUtls.isWifiApOpen(applicationA) && !net.easyconn.carman.sdk_communication.h0.k(applicationA).m().n()) {
            L.d("WifiDirectConnectHelper", "onResume() wifi ap is open, start mdns discovery");
            net.easyconn.carman.sdk_communication.s.D().I();
        }
        if (net.easyconn.carman.sdk_communication.b0.d1() && b3.b()) {
            this.f54368c.r();
        } else {
            L.d("WifiDirectConnectHelper", "not support wifi direct");
        }
        if (this.f54371f.get()) {
            return;
        }
        this.f54367b.c("onResume");
        this.f54371f.set(true);
    }

    public void B(Application application) {
    }

    public void C() {
        this.f54368c.q();
    }

    public void D() {
        L.d("WifiDirectConnectHelper", "startReconnectScan");
        if (net.easyconn.carman.sdk_communication.b0.d1() && b3.b()) {
            this.f54368c.r();
        }
    }

    public void E() {
        this.f54368c.v();
    }

    public void F(boolean z6) {
        if (!net.easyconn.carman.sdk_communication.b0.d1() || !b3.b()) {
            L.d("WifiDirectConnectHelper", "not support wifi direct");
        } else {
            L.d("WifiDirectConnectHelper", "startWifiDirectExecutor");
            this.f54368c.t(z6);
        }
    }

    public void G() {
        this.f54368c.w();
        L.i("WifiDirectConnectHelper", "stop wifi direct executor scan");
    }

    public String k() {
        return "";
    }

    public i1 l() {
        return null;
    }

    public void r() {
        if (this.f54372g == null) {
            Application applicationA = x.a();
            e eVar = new e(this);
            this.f54372g = eVar;
            applicationA.registerActivityLifecycleCallbacks(eVar);
        }
        u2 u2VarX = u2.x(x.a());
        if (u2VarX.v() == null) {
            u2VarX.G(new d(this));
        }
        if (net.easyconn.carman.b.n().q()) {
            A();
            L.d("WifiDirectConnectHelper", "init: isAppStarted,onResume");
        }
        L.d("WifiDirectConnectHelper", "init");
        this.f54370e = true;
    }

    public void w(String str, String str2) {
        L.d("WifiDirectConnectHelper", "onFindDeviceP2P: " + str + " ,from=" + str2);
    }

    public void x(String str) {
        L.d("WifiDirectConnectHelper", "onFindDeviceWifi: " + str);
    }

    public void y() {
        if (BuildConfigBridge.getImpl().isLHU()) {
            return;
        }
        if (net.easyconn.carman.sdk_communication.b0.d1()) {
            this.f54368c.w();
        } else {
            L.d("WifiDirectConnectHelper", "not support wifi direct");
        }
        a3.f54188b = false;
        L.d("WifiDirectConnectHelper", "onPause");
        if (this.f54371f.get()) {
            try {
                this.f54367b.f("onPause");
                this.f54371f.set(false);
            } catch (Throwable th) {
                L.e("WifiDirectConnectHelper", th);
            }
        }
        Application applicationA = x.a();
        u2.x(applicationA).F();
        u2.x(applicationA).D();
    }

    public void z() {
        G();
        net.easyconn.carman.j.i().n(this.f54373h);
        u2.x(x.a()).E();
        q();
    }
}
