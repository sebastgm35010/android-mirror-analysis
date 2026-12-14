package net.easyconn.carman.ecsocksserver;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import net.easyconn.carman.sdk.ISocksInterface;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class SocksService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Thread f55221b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Thread f55222f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ISocksInterface.Stub f55223g0 = new a();

    class a extends ISocksInterface.Stub {
        a() {
        }

        @Override // net.easyconn.carman.sdk.ISocksInterface.Stub, net.easyconn.carman.sdk.ISocksInterface
        public void start(String str, String str2) {
            SocksService.this.g(str, str2);
        }

        @Override // net.easyconn.carman.sdk.ISocksInterface.Stub, net.easyconn.carman.sdk.ISocksInterface
        public void stop() {
            SocksService.this.h();
        }
    }

    static {
        try {
            System.loadLibrary("ECSocksServer");
        } catch (Throwable th) {
            L.e("SocksService", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(String str, String str2) {
        L.e("SocksService", "begin startSocks5 ");
        L.e("SocksService", "end   startSocks5 ret:" + startSocks5(10923, str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        L.e("SocksService", "begin startDnsServer ");
        L.e("SocksService", "end   startDnsServer ret:" + startDnsServer(10924));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(final String str, final String str2) {
        synchronized (this) {
            try {
                Thread thread = this.f55221b;
                if (thread == null || !thread.isAlive()) {
                    Thread thread2 = new Thread(new Runnable() { // from class: w2.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f60780b.e(str, str2);
                        }
                    }, "socks5");
                    this.f55221b = thread2;
                    thread2.start();
                }
                Thread thread3 = this.f55222f0;
                if (thread3 == null || !thread3.isAlive()) {
                    Thread thread4 = new Thread(new Runnable() { // from class: w2.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f60783b.f();
                        }
                    }, "dns");
                    this.f55222f0 = thread4;
                    thread4.start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0024 A[Catch: all -> 0x0011, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:6:0x000b, B:12:0x0017, B:11:0x0014, B:13:0x0020, B:15:0x0024, B:16:0x0027, B:20:0x0031, B:19:0x002e, B:21:0x003a), top: B:25:0x0001, inners: #1, #2 }] */
    public void h() {
        synchronized (this) {
            if (this.f55221b != null) {
                stopSocks5();
                try {
                    this.f55221b.join(3000L);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
                this.f55221b = null;
                L.e("SocksService", "stopSocks5 succeed");
                if (this.f55222f0 != null) {
                    stopDnsServer();
                    try {
                        this.f55222f0.join(3000L);
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                    this.f55222f0 = null;
                    L.e("SocksService", "stopDnsServer succeed");
                }
            } else if (this.f55222f0 != null) {
                stopDnsServer();
                this.f55222f0.join(3000L);
                this.f55222f0 = null;
                L.e("SocksService", "stopDnsServer succeed");
            }
            throw th;
        }
    }

    private native int startDnsServer(int i7);

    private native int startSocks5(int i7, String str, String str2);

    private native void stopDnsServer();

    private native void stopSocks5();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        L.d("SocksService", "onBind()");
        return this.f55223g0;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        L.d("SocksService", "onCreate()");
    }

    @Override // android.app.Service
    public void onDestroy() {
        L.d("SocksService", "onDestroy()");
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        L.d("SocksService", "onStartCommand()");
        return 2;
    }
}
