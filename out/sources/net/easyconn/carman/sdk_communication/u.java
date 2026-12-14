package net.easyconn.carman.sdk_communication;

import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.bridge.ActivityBridge;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class u extends Thread {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final String f57084m0 = "u";

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static u f57085n0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f57086b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private AtomicBoolean f57087f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f57088g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Handler f57089h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private long f57090i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private BaseActivity f57091j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ConcurrentLinkedQueue f57092k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final Object f57093l0;

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f57094b;

        a(t tVar) {
            this.f57094b = tVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            x1.e eVarX;
            if (u.this.f57091j0 == null || (eVarX = u.this.f57091j0.X()) == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            i1.onAction(NewMotion.ECP_C2P_KEY_CONTROL.value, String.valueOf(this.f57094b.b()));
            int iB = this.f57094b.b();
            if (iB == 4112) {
                eVarX.h();
            } else if (iB == 4128) {
                eVarX.c();
            } else if (iB == 4144) {
                eVarX.l();
            } else if (iB == 4167) {
                eVarX.b();
            } else if (iB == 4208) {
                eVarX.d();
            } else if (iB == 4224) {
                eVarX.f();
            } else if (iB == 4176) {
                eVarX.a();
            } else if (iB != 4177) {
                switch (iB) {
                    case 4160:
                        eVarX.j();
                        break;
                    case 4161:
                        if (System.currentTimeMillis() - u.this.f57090i0 >= 500) {
                            u.this.f57090i0 = System.currentTimeMillis();
                            eVarX.i();
                        } else {
                            L.e(u.f57084m0, "skip event because too soon " + this.f57094b.b());
                        }
                        break;
                    case 4162:
                        if (System.currentTimeMillis() - u.this.f57090i0 >= 500) {
                            u.this.f57090i0 = System.currentTimeMillis();
                            eVarX.k();
                        } else {
                            L.e(u.f57084m0, "skip event because too soon " + this.f57094b.b());
                        }
                        break;
                    case 4163:
                    case 4164:
                        eVarX.g();
                        break;
                    default:
                        boolean z6 = false;
                        switch (iB) {
                            case 4240:
                                ActivityBridge.getImpl().enforceLandscapeOrPortrait(true, this.f57094b.a());
                                break;
                            case 4241:
                                ActivityBridge.getImpl().enforceLandscapeOrPortrait(false, this.f57094b.a());
                                break;
                            case 4242:
                                int rotation = ((WindowManager) net.easyconn.carman.common.base.x.a().getSystemService("window")).getDefaultDisplay().getRotation();
                                L.d(u.f57084m0, "ECP_BTN_ENFORCE_OR_CANCEL_LANDSCAPE displayRotation:" + rotation);
                                if (rotation != 1 && rotation != 3) {
                                    z6 = true;
                                }
                                ActivityBridge.getImpl().enforceLandscapeOrPortrait(z6, this.f57094b.a());
                                break;
                        }
                        break;
                }
            } else {
                eVarX.e();
            }
            L.d(u.f57084m0, "process cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    private u(String str) {
        super(str);
        this.f57086b = new AtomicBoolean(false);
        this.f57087f0 = new AtomicBoolean(false);
        this.f57088g0 = false;
        this.f57092k0 = new ConcurrentLinkedQueue();
        this.f57093l0 = new Object();
        this.f57089h0 = new Handler(Looper.getMainLooper());
        setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
    }

    public static synchronized u e() {
        try {
            if (f57085n0 == null) {
                f57085n0 = new u("MultiKey");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f57085n0;
    }

    public void d(t tVar) {
        this.f57092k0.add(tVar);
        synchronized (this.f57093l0) {
            this.f57093l0.notifyAll();
        }
    }

    public void g(BaseActivity baseActivity) {
        this.f57091j0 = baseActivity;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int i7 = 100;
        while (true) {
            int i8 = i7 - 1;
            if (i7 <= 0 || this.f57091j0 != null) {
                break;
            }
            try {
                Thread.sleep(50L);
            } catch (InterruptedException unused) {
            }
            i7 = i8;
        }
        while (!this.f57086b.get()) {
            if (this.f57092k0.isEmpty()) {
                synchronized (this.f57093l0) {
                    try {
                        this.f57093l0.wait(500L);
                    } catch (InterruptedException unused2) {
                    }
                }
            } else {
                this.f57089h0.post(new a((t) this.f57092k0.poll()));
            }
        }
        this.f57087f0.set(false);
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        if (!this.f57087f0.get()) {
            this.f57087f0.set(true);
            super.start();
        }
    }
}
