package w2;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.ecsocksserver.SocksService;
import net.easyconn.carman.sdk.ISocksInterface;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static a f60769i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f60770a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f60771b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f60772c = new HandlerC0376a(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f60773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f60774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ISocksInterface f60775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ServiceConnection f60776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f60777h;

    /* JADX INFO: renamed from: w2.a$a, reason: collision with other inner class name */
    class HandlerC0376a extends Handler {
        HandlerC0376a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            L.d("Socks5Manager", "handleMessage() what:" + message.what + ", isSocketConnecting:" + a.this.f60771b);
            int i7 = message.what;
            if (i7 == 0) {
                a.b(a.this);
            } else if (i7 == 1) {
                a.b(a.this);
            } else {
                if (i7 != 2) {
                    return;
                }
                a.b(a.this);
            }
        }
    }

    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            L.e("Socks5Manager", "onBindingDied() name:" + componentName);
            a.this.f60770a.set(false);
            a.this.f60775f = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            L.d("Socks5Manager", "onServiceConnected() name:" + componentName + ", service:" + iBinder);
            a.this.f60770a.set(true);
            a.this.f60775f = ISocksInterface.Stub.asInterface(iBinder);
            try {
                a.this.f60775f.start(a.this.f60773d, a.this.f60774e);
            } catch (RemoteException e7) {
                L.e("Socks5Manager", e7);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            L.e("Socks5Manager", "onServiceDisconnected() name:" + componentName);
            a.this.f60770a.set(false);
            a.this.f60775f = null;
        }
    }

    public interface c {
    }

    private a() {
    }

    static /* synthetic */ c b(a aVar) {
        aVar.getClass();
        return null;
    }

    private void h() {
        Application applicationA = x.a();
        if (this.f60776g == null) {
            this.f60776g = new b();
            L.d("Socks5Manager", "bindService() result:" + applicationA.bindService(new Intent(applicationA, (Class<?>) SocksService.class), this.f60776g, 1));
        }
    }

    public static synchronized a i() {
        try {
            if (f60769i == null) {
                f60769i = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f60769i;
    }

    private void p(boolean z6, String str) {
        L.ps("Socks5Manager", "startSocksServer() enableSockServerAuth:" + z6 + ", uuid:" + str);
        this.f60771b = false;
        if (z6) {
            String strMd5 = MD5Utils.Md5(str);
            this.f60773d = "carbit";
            this.f60774e = strMd5.length() != 0 ? strMd5 : null;
        } else {
            this.f60773d = null;
            this.f60774e = null;
        }
        ISocksInterface iSocksInterface = this.f60775f;
        if (iSocksInterface == null) {
            h();
            return;
        }
        try {
            iSocksInterface.start(this.f60773d, this.f60774e);
        } catch (RemoteException e7) {
            L.e("Socks5Manager", e7);
        }
    }

    private void s() {
        if (this.f60776g != null) {
            x.a().unbindService(this.f60776g);
            this.f60776g = null;
            L.d("Socks5Manager", "unbindService()");
        }
    }

    public boolean j() {
        return this.f60770a.get();
    }

    public void k(boolean z6) {
        this.f60772c.removeCallbacksAndMessages(null);
        if (z6) {
            this.f60772c.sendEmptyMessageDelayed(0, 2000L);
        } else {
            this.f60772c.sendEmptyMessageDelayed(1, 2000L);
        }
    }

    public void l() {
        this.f60772c.sendEmptyMessage(2);
    }

    public void m() {
        this.f60770a.set(false);
    }

    public synchronized void n(boolean z6) {
        try {
            Boolean bool = this.f60777h;
            if (bool != null && bool.booleanValue() != z6) {
                this.f60777h = Boolean.valueOf(z6);
                SpUtil.put(x.a(), "Socks5Manager", Boolean.valueOf(z6));
            }
            L.d("Socks5Manager", "setSupportNetShare() support:" + z6 + ", supportNetShare:" + this.f60777h);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void o(ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
        if (ecp_c2p_client_info == null) {
            p(false, null);
        } else {
            p(ecp_c2p_client_info.q(), ecp_c2p_client_info.I());
        }
    }

    public void q() {
        L.p("Socks5Manager", "stopSocksServer");
        ISocksInterface iSocksInterface = this.f60775f;
        if (iSocksInterface != null) {
            try {
                iSocksInterface.stop();
            } catch (RemoteException e7) {
                L.e("Socks5Manager", e7);
            }
            this.f60775f = null;
        }
        m();
        s();
        l();
    }

    public synchronized boolean r() {
        try {
            if (this.f60777h == null) {
                this.f60777h = Boolean.valueOf(SpUtil.getBoolean(x.a(), "Socks5Manager", false));
            }
            L.d("Socks5Manager", "supportNetShare() supportNetShare:" + this.f60777h);
        } catch (Throwable th) {
            throw th;
        }
        return this.f60777h.booleanValue();
    }
}
