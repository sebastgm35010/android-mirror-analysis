package net.easyconn.carman.common.base;

import android.app.Application;
import android.content.Context;
import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class u2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static u2 f54692l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54694b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f54697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g2 f54698f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f54693a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedBlockingQueue f54695c = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f54696d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final net.easyconn.carman.c2 f54699g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f54700h = new e();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final net.easyconn.carman.c2 f54701i = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final net.easyconn.carman.c2 f54702j = new g();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f54703k = new h();

    class a implements net.easyconn.carman.c2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WifiP2pDevice f54704b;

        a() {
        }

        @Override // net.easyconn.carman.c2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void f(WifiP2pDevice wifiP2pDevice) {
            if (wifiP2pDevice != null) {
                L.d("WifiDirectHandler", "setParameter:" + wifiP2pDevice.deviceName);
            } else {
                L.d("WifiDirectHandler", "setParameter:null");
            }
            this.f54704b = wifiP2pDevice;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u2.this.f54696d.get()) {
                L.d("WifiDirectHandler", "mConnectRunnable is running ");
                return;
            }
            u2.this.f54696d.set(true);
            try {
                try {
                    WifiP2pDevice wifiP2pDevice = this.f54704b;
                    if (wifiP2pDevice != null) {
                        u2.this.p(wifiP2pDevice);
                    }
                } catch (Exception e7) {
                    L.e("WifiDirectHandler", e7);
                    u2.this.f54696d.set(false);
                    u2.this.t();
                }
            } finally {
                l2.j(x.a()).C();
            }
        }
    }

    class b implements WifiP2pManager.ActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WifiP2pDevice f54706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f54707b;

        b(WifiP2pDevice wifiP2pDevice, Context context) {
            this.f54706a = wifiP2pDevice;
            this.f54707b = context;
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onFailure(int i7) {
            u2.this.q(this.f54707b, this.f54706a.deviceName, i7);
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onSuccess() {
            u2.this.y(this.f54706a);
        }
    }

    class c implements WifiP2pManager.ActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WifiP2pDevice f54709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f54710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f54711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f54712d;

        c(WifiP2pDevice wifiP2pDevice, Runnable runnable, boolean z6, Context context) {
            this.f54709a = wifiP2pDevice;
            this.f54710b = runnable;
            this.f54711c = z6;
            this.f54712d = context;
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onFailure(int i7) {
            L.e("WifiDirectHandler", "cancelConnect failed:" + i7);
            if (this.f54711c) {
                u2.this.q(this.f54712d, this.f54709a.deviceName, i7);
            } else {
                u2.this.y(this.f54709a);
            }
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onSuccess() {
            L.d("WifiDirectHandler", "cancelConnect success, reset device status");
            this.f54709a.status = 3;
            this.f54710b.run();
        }
    }

    class d implements WifiP2pManager.ActionListener {
        d(u2 u2Var) {
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onFailure(int i7) {
            L.w("WifiDirectHandler", "cancelConnect fail: " + i7);
        }

        @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
        public void onSuccess() {
            L.d("WifiDirectHandler", "cancelConnect success");
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n()) {
                return;
            }
            int iV = net.easyconn.carman.sdk_communication.b0.V();
            L.d("WifiDirectHandler", "reconnectTimeoutRunnable run, transportType: " + iV);
            if (u2.this.f54698f != null) {
                u2.this.f54698f.e(iV);
            }
        }
    }

    class f implements net.easyconn.carman.c2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WifiP2pDevice f54715b;

        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            y2 y2VarQ = y2.q(x.a());
            y2VarQ.C(false, false);
            y2VarQ.j();
            u2.this.f54694b = this.f54715b.deviceAddress;
            u2.this.K(this.f54715b.deviceName);
        }

        @Override // net.easyconn.carman.c2
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void f(WifiP2pDevice wifiP2pDevice) {
            this.f54715b = wifiP2pDevice;
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("WifiDirectHandler", "connectTimeoutRunnable run");
            u2.this.n(x.a(), this.f54715b, new Runnable() { // from class: net.easyconn.carman.common.base.v2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54723b.b();
                }
            }, true);
        }
    }

    class g implements net.easyconn.carman.c2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f54717b;

        g() {
        }

        @Override // net.easyconn.carman.c2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void f(String str) {
            this.f54717b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("WifiDirectHandler", "connectFailedRunnable run");
            u2.this.q(x.a(), this.f54717b, -1);
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("WifiDirectHandler", "mMirrorTimeoutRunnable run");
            if (net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n()) {
                L.i("WifiDirectHandler", "pxc is connected");
            } else {
                u2.l(u2.this);
                if (u2.this.f54698f != null) {
                    u2.this.f54698f.g();
                }
            }
            u2.this.u();
        }
    }

    private u2(Context context) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(WifiP2pDevice wifiP2pDevice, Context context) {
        a3.d(context, wifiP2pDevice, new b(wifiP2pDevice, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(String str) {
        try {
            WifiP2pDevice wifiP2pDevice = (WifiP2pDevice) this.f54695c.poll(15L, TimeUnit.SECONDS);
            this.f54694b = null;
            if (this.f54693a.get()) {
                return;
            }
            if (wifiP2pDevice == null) {
                if (a3.f54188b) {
                    L.w("WifiDirectHandler", "WifiDirect already connect!");
                    return;
                } else {
                    L.w("WifiDirectHandler", "not found target device");
                    q(x.a(), str, -1);
                    return;
                }
            }
            if (wifiP2pDevice.status == 0) {
                L.d("WifiDirectHandler", "target device is connected");
                D();
                F();
                return;
            }
            L.d("WifiDirectHandler", "retry connect to:" + wifiP2pDevice.deviceName);
            a3.d(x.a(), wifiP2pDevice, null);
            this.f54702j.f(wifiP2pDevice.deviceName);
            net.easyconn.carman.j.i().g(this.f54702j, 15000);
        } catch (InterruptedException e7) {
            L.e("WifiDirectHandler", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(final String str) {
        L.d("WifiDirectHandler", "waitRetryConnect to:" + str);
        this.f54693a.set(false);
        this.f54695c.clear();
        if (this.f54697e == null) {
            HandlerThread handlerThread = new HandlerThread("waitRetryConnect-thread");
            handlerThread.start();
            this.f54697e = new Handler(handlerThread.getLooper());
            L.d("WifiDirectHandler", "new handler to execute:" + this.f54697e);
        } else {
            L.d("WifiDirectHandler", "use current handler to execute:" + this.f54697e);
        }
        this.f54697e.post(new Runnable() { // from class: net.easyconn.carman.common.base.t2
            @Override // java.lang.Runnable
            public final void run() {
                this.f54687b.C(str);
            }
        });
    }

    static /* synthetic */ v0 l(u2 u2Var) {
        u2Var.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(Context context, WifiP2pDevice wifiP2pDevice, Runnable runnable, boolean z6) {
        boolean z7;
        Iterator it = y2.q(context).o().iterator();
        loop0: while (true) {
            z7 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                n2 n2Var = (n2) it.next();
                if (TextUtils.equals(wifiP2pDevice.deviceAddress, n2Var.d().deviceAddress)) {
                    if (n2Var.d().status == 1) {
                        z7 = true;
                    }
                }
            }
        }
        if (z7) {
            a3.b(context, new c(wifiP2pDevice, runnable, z6, context));
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(final WifiP2pDevice wifiP2pDevice) {
        final Application applicationA = x.a();
        if (applicationA == null) {
            L.d("WifiDirectHandler", "context is null");
        } else {
            n(applicationA, wifiP2pDevice, new Runnable() { // from class: net.easyconn.carman.common.base.s2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54681b.B(wifiP2pDevice, applicationA);
                }
            }, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(Context context, String str, int i7) {
        L.w("WifiDirectHandler", "connect fail:" + w(i7));
        F();
        m(false);
        g2 g2Var = this.f54698f;
        if (g2Var != null) {
            g2Var.h(str);
        }
        D();
        l2.j(x.a()).F(false);
        if (i7 == -1) {
            a3.b(context, new d(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        g2 g2Var = this.f54698f;
        if (g2Var != null) {
            g2Var.f();
        }
    }

    private String w(int i7) {
        if (i7 == 0) {
            return "ERROR";
        }
        if (i7 != 1) {
            return i7 != 2 ? "TIME_OUT" : "BUSY";
        }
        return "P2P_UNSUPPORTED";
    }

    public static u2 x(Context context) {
        if (f54692l == null) {
            synchronized (u2.class) {
                try {
                    if (f54692l == null) {
                        f54692l = new u2(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54692l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(WifiP2pDevice wifiP2pDevice) {
        m(false);
        this.f54701i.f(wifiP2pDevice);
        net.easyconn.carman.j.i().g(this.f54701i, 15000);
    }

    public boolean A() {
        return this.f54696d.get();
    }

    public void D() {
        t();
        net.easyconn.carman.j jVarI = net.easyconn.carman.j.i();
        jVarI.n(this.f54701i);
        jVarI.n(this.f54702j);
        jVarI.n(this.f54700h);
    }

    public void E() {
        L.d("WifiDirectHandler", "removeMirrorTimeoutRunnable");
        net.easyconn.carman.j.i().n(this.f54703k);
    }

    public void F() {
        L.d("WifiDirectHandler", "resetAutoConnectState: " + A());
        if (A()) {
            this.f54696d.set(false);
            this.f54699g.f(null);
        }
    }

    public synchronized void G(g2 g2Var) {
        this.f54698f = g2Var;
    }

    public void H(boolean z6) {
        this.f54693a.set(z6);
    }

    public void I(Context context) {
        if (this.f54698f != null) {
            L.d("WifiDirectHandler", "showConnectingDialog = " + this.f54698f);
            this.f54698f.showConnectingDialog();
        }
    }

    public void J(String str) {
        L.d("WifiDirectHandler", "showEcConnecting-> " + ((Object) null));
        g2 g2Var = this.f54698f;
        if (g2Var != null) {
            g2Var.c(str);
        }
        net.easyconn.carman.j.i().n(this.f54703k);
        net.easyconn.carman.j.i().g(this.f54703k, 30000);
    }

    public void m(boolean z6) {
        if (z6) {
            L.i("WifiDirectHandler", "cancel");
        }
    }

    public void o(WifiP2pDevice wifiP2pDevice) {
        if (TextUtils.equals(wifiP2pDevice.deviceAddress, this.f54694b)) {
            L.d("WifiDirectHandler", "mDeviceQueue.size:" + this.f54695c.size() + ", add result:" + this.f54695c.offer(wifiP2pDevice));
        }
    }

    public void r(Context context, WifiP2pDevice wifiP2pDevice, boolean z6) {
        if (A()) {
            L.v("WifiDirectHandler", "WifiP2pManager is doing connecting, skip connect to " + wifiP2pDevice.deviceName);
            return;
        }
        f2.b.e().P("connectToDevice_WifiP2pDevice", Long.valueOf(System.currentTimeMillis()));
        I(context);
        L.d("WifiDirectHandler", "connect to device:" + wifiP2pDevice.deviceName + " , " + wifiP2pDevice.deviceAddress + ",fromView:" + z6);
        this.f54699g.f(wifiP2pDevice);
        net.easyconn.carman.j.i().f(this.f54699g);
        l2.j(x.a()).w(wifiP2pDevice.deviceName, "connectToDevice");
    }

    public void s() {
        f54692l = null;
        Handler handler = this.f54697e;
        if (handler != null) {
            handler.getLooper().quit();
            this.f54697e = null;
        }
    }

    public void u() {
        L.d("WifiDirectHandler", "dismissMirrorLoadingDialog...");
        g2 g2Var = this.f54698f;
        if (g2Var != null) {
            g2Var.a();
        }
    }

    public g2 v() {
        return this.f54698f;
    }

    public void z(Context context) {
        L.d("WifiDirectHandler", "handleReconnectBusiness() saved mac address:" + SpUtil.getString(context, ClientVerify.SP_KEY_WIFI_DIRECT_MAC, null) + " discover isStopped:" + a3.f54189c);
        L.d("WifiDirectHandler", "handleReconnectBusiness wait connect to last saved device");
        I(context);
        net.easyconn.carman.j.i().g(this.f54700h, 35000);
    }
}
