package net.easyconn.carman.mirror.vm;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.HashMap;
import net.easyconn.carman.i1;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f56184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f56185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f56186d = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f56187a;

    private static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 1) {
                k.a(h2.a.VM2_RUNNING_SHORT);
            } else if (i7 == 2) {
                k.a(h2.a.VM2_RUNNING_MIDDLE);
            } else {
                if (i7 != 3) {
                    return;
                }
                k.a(h2.a.VM2_RUNNING_LONG);
            }
        }
    }

    private k() {
    }

    public static void a(h2.a aVar) {
        L.d("Vm2StatusUpload", "onAction: " + aVar);
        boolean zQ = f2.b.e().q();
        boolean z6 = f2.b.e().f() == f2.d.SANDBOX;
        if (zQ || z6) {
            L.w("Vm2StatusUpload", "onAction: not send, isDebugMode=" + zQ + " ,isSandboxEnvironment=" + z6 + " ,isCarbitEnvironment=");
            return;
        }
        String str = Build.BRAND + "_" + Build.MODEL + "_" + Build.VERSION.SDK_INT;
        HashMap map = new HashMap();
        map.put("phoneModel", str);
        i1.onAction(aVar.value, map);
    }

    private void b(int i7, long j7) {
        if (this.f56187a == null) {
            return;
        }
        Message message = new Message();
        message.what = i7;
        this.f56187a.sendMessageDelayed(message, j7);
    }

    public void c() {
        e(true);
        L.d("Vm2StatusUpload", "start: " + f56184b);
        f56185c = SystemClock.uptimeMillis();
        HandlerThread handlerThread = new HandlerThread("Vm2StatusUpload");
        handlerThread.start();
        this.f56187a = new a(handlerThread.getLooper());
        long j7 = f56184b;
        if (j7 < 600000) {
            b(1, 600000 - j7);
            b(2, 1800000 - f56184b);
            b(3, 3600000 - f56184b);
        } else if (j7 < 1800000) {
            b(2, 1800000 - j7);
            b(3, 3600000 - f56184b);
        } else if (j7 < 3600000) {
            b(3, 3600000 - j7);
        } else {
            L.d("Vm2StatusUpload", "reach running long");
            e(true);
        }
    }

    public void d() {
        e(false);
    }

    public void e(boolean z6) {
        if (!z6) {
            f56184b += SystemClock.uptimeMillis() - f56185c;
            L.d("Vm2StatusUpload", "stop: " + f56184b);
        }
        Handler handler = this.f56187a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f56187a.getLooper().quit();
            this.f56187a = null;
        }
    }
}
