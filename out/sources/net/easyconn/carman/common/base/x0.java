package net.easyconn.carman.common.base;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.ScreenBrightnessUtils;

/* JADX INFO: loaded from: classes7.dex */
public class x0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile x0 f54735f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f54739a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54740b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54741c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54742d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f54734e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List f54736g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List f54737h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Handler f54738i = new a(Looper.getMainLooper());

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            L.d("MirrorImageChecker", "mCheckHandler handleMessage: " + message.what);
            x0 x0VarI = x0.i();
            int i7 = message.what;
            if (10301 == i7) {
                x0.f54734e.set(false);
                removeMessages(10301);
                if (x0.i().f54739a) {
                    o0.z().C0(false);
                    MediaProjectionKeeper.e().p(null);
                }
                if (o0.z().f54567l != null) {
                    o0.z().f54567l.o();
                    return;
                }
                return;
            }
            if (10302 == i7) {
                x0VarI.f54740b = true;
                return;
            }
            if (10303 == i7) {
                boolean zIsScreenOffOrLocked = ScreenBrightnessUtils.isScreenOffOrLocked();
                boolean zJ = x0VarI.j();
                L.d("MirrorImageChecker", "onImageLoss isScreenOffOrLocked = " + zIsScreenOffOrLocked + ", isCapturedContentVisible = " + zJ);
                if (!zJ || zIsScreenOffOrLocked) {
                    removeMessages(10303);
                    sendEmptyMessageDelayed(10303, 5000L);
                } else {
                    x0.i().f54741c = true;
                    x0.i().m();
                }
            }
        }
    }

    public interface b {
        void a(boolean z6);
    }

    public interface c {
        void a();
    }

    private x0() {
    }

    public static x0 i() {
        if (f54735f == null) {
            synchronized (x0.class) {
                try {
                    if (f54735f == null) {
                        f54735f = new x0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54735f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        n(this.f54739a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        List<c> list = f54737h;
        synchronized (list) {
            try {
                for (c cVar : list) {
                    if (cVar != null) {
                        cVar.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n(boolean z6) {
        List<b> list = f54736g;
        synchronized (list) {
            try {
                for (b bVar : list) {
                    if (bVar != null) {
                        bVar.a(z6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g() {
        if (this.f54740b) {
            this.f54741c = false;
            Handler handler = f54738i;
            handler.removeMessages(10303);
            handler.sendEmptyMessageDelayed(10303, 5000L);
        }
    }

    void h() {
        L.d("MirrorImageChecker", "send MSG_TIMEOUT_PROJECT_FAILED");
        Handler handler = f54738i;
        handler.removeMessages(10301);
        handler.removeMessages(10302);
        handler.sendEmptyMessageDelayed(10301, 5000L);
        handler.sendEmptyMessageDelayed(10302, 5000L);
        this.f54740b = false;
        this.f54741c = false;
        f54734e.set(true);
    }

    public boolean j() {
        if (Build.VERSION.SDK_INT >= 35) {
            return this.f54739a;
        }
        return true;
    }

    public boolean k() {
        return this.f54741c;
    }

    public void o(b bVar) {
        if (bVar != null) {
            List list = f54736g;
            synchronized (list) {
                list.add(bVar);
            }
        }
    }

    public void p(c cVar) {
        if (cVar != null) {
            List list = f54737h;
            synchronized (list) {
                try {
                    if (!list.contains(cVar)) {
                        list.add(cVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void q() {
        AtomicBoolean atomicBoolean = f54734e;
        if (atomicBoolean.get()) {
            L.d("MirrorImageChecker", "remove MSG_TIMEOUT_PROJECT_FAILED");
            f54738i.removeMessages(10301);
            atomicBoolean.set(false);
        }
    }

    public void r(boolean z6, String str) {
        L.d("MirrorImageChecker", "setCapturedContentVisible: " + z6 + " from: " + str + ", startCheckImageLoss = " + this.f54740b);
        if (this.f54739a != z6) {
            this.f54739a = z6;
        }
        f54738i.removeMessages(10303);
        if (z6) {
            g();
        } else {
            this.f54742d = 0;
        }
        net.easyconn.carman.j.i().f(new Runnable() { // from class: net.easyconn.carman.common.base.w0
            @Override // java.lang.Runnable
            public final void run() {
                this.f54725b.l();
            }
        });
    }

    public void s() {
        if (this.f54739a || ScreenBrightnessUtils.isScreenOffOrLocked()) {
            return;
        }
        int i7 = this.f54742d + 1;
        this.f54742d = i7;
        if (i7 > 5) {
            this.f54742d = 0;
            r(true, "tryRecoverVisibleCapture");
        }
        L.d("MirrorImageChecker", "tryRecoverVisibleCapture recoverVisibleCaptureCount: " + this.f54742d);
    }

    public void t(c cVar) {
        if (cVar != null) {
            List list = f54737h;
            synchronized (list) {
                list.remove(cVar);
            }
        }
    }

    public void u(b bVar) {
        if (bVar != null) {
            List list = f54736g;
            synchronized (list) {
                list.remove(bVar);
            }
        }
    }
}
