package net.easyconn.carman;

/* JADX INFO: loaded from: classes7.dex */
public class f2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f55232b = false;

    @Override // java.lang.Runnable
    public void run() {
        if (this.f55232b) {
            return;
        }
        this.f55232b = true;
        try {
            net.easyconn.carman.sdk_communication.m.a().g(Integer.MAX_VALUE);
        } finally {
            this.f55232b = false;
        }
    }
}
