package net.easyconn.carman.sdk_communication;

import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public class f0 extends z {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f56927v = "PXCForRV";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f56928p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f56929q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f56930r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f56931s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f56932t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f56933u;

    public f0(Context context, q qVar) {
        super(context, "PXCForRV", qVar);
        this.f56933u = -1;
        w(new m4.a(qVar));
        w(new m4.b(qVar));
        w(new m4.c(qVar));
        w(new m4.d(qVar));
        w(new m4.e(qVar));
    }

    public int D() {
        return this.f56933u;
    }

    public int E() {
        return this.f56929q;
    }

    public int F() {
        return this.f56928p;
    }

    public int G() {
        return this.f56932t;
    }

    public boolean H() {
        return this.f56931s;
    }

    public void I(int i7) {
        this.f56933u = i7;
    }

    void J(int i7, int i8) {
        this.f56928p = i7;
        this.f56929q = i8;
    }

    public void K(boolean z6) {
        boolean z7 = this.f56930r && !z6;
        if (z6) {
            this.f56930r = z6;
            this.f57155m.q0(this.f56928p, this.f56929q);
        } else if (z7) {
            this.f57155m.d();
        }
        this.f56930r = z6;
    }

    public void L(int i7) {
        this.f56932t = i7;
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void s() {
        super.s();
        this.f57155m.q(true);
    }

    public String toString() {
        return f56927v;
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void v() {
        super.v();
        this.f57155m.q(false);
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void x() {
        super.x();
        K(false);
    }
}
