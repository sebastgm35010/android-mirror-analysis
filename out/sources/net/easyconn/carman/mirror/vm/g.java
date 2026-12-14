package net.easyconn.carman.mirror.vm;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class g extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f56165b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final LinkedBlockingQueue f56166f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final a f56167g0;

    interface a {
        void a(String str, boolean z6);
    }

    g(LinkedBlockingQueue linkedBlockingQueue, a aVar) {
        this.f56166f0 = linkedBlockingQueue;
        this.f56167g0 = aVar;
    }

    void a() {
        L.d("Vm2AppThread", "quit");
        this.f56165b.get();
        this.f56165b.set(true);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (!this.f56165b.get()) {
            try {
                String str = (String) this.f56166f0.poll(5L, TimeUnit.SECONDS);
                if (str != null) {
                    L.d("Vm2AppThread", "install app: " + str);
                    VM2Bridge.InstallRet installRetInstallApp = VM2Bridge.getImpl().installApp(str);
                    boolean z6 = installRetInstallApp != null && installRetInstallApp.success;
                    if (z6) {
                        L.d("Vm2AppThread", "install app success: " + str);
                    } else {
                        L.d("Vm2AppThread", "install app failed: " + str);
                    }
                    this.f56167g0.a(str, z6);
                } else {
                    L.d("Vm2AppThread", "no app to install, run heart beat");
                }
            } catch (Exception e7) {
                L.e("Vm2AppThread", e7);
            }
        }
    }
}
