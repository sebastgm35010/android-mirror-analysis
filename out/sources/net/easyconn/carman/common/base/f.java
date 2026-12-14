package net.easyconn.carman.common.base;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static f f54241c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HandlerThread f54242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f54243b;

    public static synchronized f b() {
        try {
            if (f54241c == null) {
                f54241c = new f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54241c;
    }

    private void c() {
        Handler handler = this.f54243b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f54243b = null;
        }
        HandlerThread handlerThread = this.f54242a;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f54242a = null;
        }
    }

    public e a() {
        return null;
    }

    public void d(e eVar) {
        c();
        HandlerThread handlerThread = new HandlerThread("BleMediaDataCacheHandler", 10);
        this.f54242a = handlerThread;
        handlerThread.start();
        this.f54243b = new Handler(this.f54242a.getLooper());
    }
}
