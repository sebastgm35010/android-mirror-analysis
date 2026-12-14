package net.easyconn.carman.sdk_communication;

import android.content.Context;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class e0 extends z {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f56918p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private r4.b f56919q;

    public e0(Context context, q qVar, o oVar) {
        super(context, "PXCForMCULite", qVar);
        this.f56918p = -1L;
        w(new r4.b(qVar, oVar));
        w(new r4.c(qVar));
        w(new r4.a(qVar));
        w(new r4.d(qVar));
    }

    public static boolean F() {
        return (SpUtil.getSupportFunction(0) & 4) == 4;
    }

    public static boolean G() {
        return (SpUtil.getSupportFunction(0) & 2) == 2;
    }

    public r4.b D() {
        return this.f56919q;
    }

    public synchronized void E(r4.b bVar) {
        f();
        this.f56918p = Thread.currentThread().getId();
        this.f56919q = bVar;
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void f() {
        if (this.f56918p > 0) {
            synchronized (this.f57145c) {
                try {
                    for (z0 z0Var : this.f57145c) {
                        if (z0Var.getId() == this.f56918p) {
                            if (!z0Var.isAlive()) {
                                break;
                            }
                            L.e("PXCForMCULite", "disconnect C2P connection!");
                            z0Var.c();
                            break;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void g() {
        try {
            if (this.f57150h != null) {
                L.d("PXCForMCULite", "closeP2C");
                this.f57150h.e();
                this.f57150h = null;
            }
        } catch (Exception e7) {
            L.e("PXCForMCULite", e7);
        }
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public int j() {
        return 4;
    }

    @Override // net.easyconn.carman.sdk_communication.z
    protected synchronized void s() {
        this.f57155m.s0(true);
        super.s();
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void t(long j7) {
        if (this.f56918p == j7) {
            this.f56919q = null;
            this.f56918p = -1L;
            this.f57155m.F0();
            L.d("PXCForMCULite", "clear client info!");
        }
    }

    public String toString() {
        return "PXCForMCULite";
    }

    @Override // net.easyconn.carman.sdk_communication.z
    protected synchronized void v() {
        this.f57155m.s0(false);
        super.v();
    }
}
