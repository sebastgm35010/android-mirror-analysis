package net.easyconn.carman.common.base;

import android.app.Application;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import net.easyconn.carman.bridge.BleBridge;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes7.dex */
public class r2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f54647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54648e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f54644a = 300000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54645b = 8000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f54646c = 2000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f54649f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f54650g = false;

    private static class a extends WeakReferenceHandler {
        a(r2 r2Var, Looper looper) {
            super(r2Var, looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            r2 r2Var = (r2) this.mWeakReferenceInstance.get();
            if (r2Var == null) {
                L.w("WifiDirectExecutor", "executor is null");
                return;
            }
            Application applicationA = x.a();
            if (u2.x(applicationA).A()) {
                L.d("WifiDirectExecutor", "wifi direct is connecting");
                return;
            }
            int i7 = message.what;
            if (i7 != 1) {
                if (i7 != 2) {
                    return;
                }
                L.d("WifiDirectExecutor", "handleMessage: MSG_DISCOVER_STOP: executor.mDiscoverStopTime = " + r2Var.f54646c);
                y2.q(applicationA).D(null);
                r2Var.p();
                sendEmptyMessageDelayed(1, (long) r2Var.f54646c);
                return;
            }
            if (r2Var.f54648e <= 0) {
                L.i("WifiDirectExecutor", "background scanner done");
                r2Var.f54649f = false;
                return;
            }
            if (r2Var.k()) {
                r2Var.f54649f = false;
                return;
            }
            L.d("WifiDirectExecutor", "handleMessage: MSG_DISCOVER_START: " + r2Var.f54645b);
            y2.q(applicationA).C(false, true);
            r2Var.p();
            sendEmptyMessageDelayed(2, (long) r2Var.f54645b);
            r2.e(r2Var);
        }
    }

    public r2(Context context) {
        HandlerThread handlerThread = new HandlerThread("wifidirect");
        handlerThread.start();
        this.f54647d = new a(this, handlerThread.getLooper());
    }

    static /* synthetic */ int e(r2 r2Var) {
        int i7 = r2Var.f54648e;
        r2Var.f54648e = i7 - 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k() {
        if (a3.f54188b) {
            L.w("WifiDirectExecutor", "wifi direct is connected");
            return true;
        }
        if (!net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n()) {
            return false;
        }
        L.i("WifiDirectExecutor", "PXC is connecting");
        return true;
    }

    private boolean l() {
        try {
            return ((WifiManager) x.a().getApplicationContext().getSystemService("wifi")).isWifiEnabled();
        } catch (Throwable th) {
            L.e("WifiDirectExecutor", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        this.f54648e = this.f54644a / (this.f54645b + this.f54646c);
        this.f54647d.sendEmptyMessage(1);
        this.f54649f = true;
        L.d("WifiDirectExecutor", "startBackgroundScan: " + this.f54648e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        y2.q(x.a()).C(true, true);
        this.f54650g = true;
        L.d("WifiDirectExecutor", "startUIScan");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(Runnable runnable) {
        net.easyconn.carman.j.i().g(runnable, 200);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.f54647d.removeCallbacksAndMessages(null);
    }

    private void s(int i7, int i8, int i9, boolean z6) {
        if (!l()) {
            L.w("WifiDirectExecutor", "wifi is not open");
            return;
        }
        if (!b3.b()) {
            L.w("WifiDirectExecutor", "wifi disable");
            return;
        }
        if (k()) {
            L.w("WifiDirectExecutor", "pxc is connecting");
            return;
        }
        if (this.f54650g) {
            L.d("WifiDirectExecutor", "UI scan is running");
            return;
        }
        if (!BleBridge.getImpl().getNeedScanWhenDisconnectEC()) {
            L.d("WifiDirectExecutor", "cant need scan when disconnect ec ");
            return;
        }
        if (!z6 && this.f54649f) {
            L.d("WifiDirectExecutor", "background scan is running");
            return;
        }
        this.f54644a = i7;
        this.f54645b = i8;
        this.f54646c = i9;
        p();
        x(new Runnable() { // from class: net.easyconn.carman.common.base.o2
            @Override // java.lang.Runnable
            public final void run() {
                this.f54588b.m();
            }
        });
    }

    private void x(final Runnable runnable) {
        Application applicationA = x.a();
        if (u2.x(applicationA).A()) {
            L.w("WifiDirectExecutor", "not do stopScanner because wlan is connecting");
        } else if (runnable != null) {
            y2.q(applicationA).D(new Runnable() { // from class: net.easyconn.carman.common.base.p2
                @Override // java.lang.Runnable
                public final void run() {
                    r2.o(runnable);
                }
            });
        } else {
            y2.q(applicationA).D(null);
        }
    }

    public void q() {
        p();
        this.f54649f = false;
        this.f54650g = false;
        L.d("WifiDirectExecutor", "reset all state");
    }

    public void r() {
        t(false);
    }

    public void t(boolean z6) {
        Application applicationA = x.a();
        boolean zIsCAFTP2PChannel = ChannelUtil.isCAFTP2PChannel(applicationA);
        L.d("WifiDirectExecutor", "startBackgroundScan channel = " + ChannelUtil.getLinkChannel(applicationA) + ", isHYTY126Channel = " + zIsCAFTP2PChannel);
        if (zIsCAFTP2PChannel) {
            this.f54645b = 3000;
            this.f54646c = 1000;
        } else {
            this.f54645b = 8000;
            this.f54646c = 2000;
        }
        s(300000, this.f54645b, this.f54646c, z6);
    }

    public void u() {
        L.d("WifiDirectExecutor", "startSpecificScanner: " + this.f54650g);
        if (this.f54650g) {
            v();
        } else {
            r();
        }
    }

    public void v() {
        if (!l()) {
            L.w("WifiDirectExecutor", "wifi is not open");
        } else if (b3.b()) {
            p();
            x(new Runnable() { // from class: net.easyconn.carman.common.base.q2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54635b.n();
                }
            });
        }
    }

    public void w() {
        this.f54648e = 0;
        this.f54649f = false;
        p();
        L.i("WifiDirectExecutor", "stop wifi direct executor");
        x(null);
    }
}
