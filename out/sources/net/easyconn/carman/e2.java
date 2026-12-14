package net.easyconn.carman;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class e2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55193b = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f55194f0;

    public e2(int i7) {
        this.f55194f0 = i7;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f55193b) {
            return;
        }
        this.f55193b = true;
        try {
            boolean zK = l2.z.k();
            L.d("StopOverlayRunnable", "StopOverlayRunnable run() screenOffOrLocked: " + zK + " level: " + this.f55194f0);
            if (!zK) {
                net.easyconn.carman.sdk_communication.m.a().g(this.f55194f0);
            }
        } finally {
            this.f55193b = false;
        }
    }
}
