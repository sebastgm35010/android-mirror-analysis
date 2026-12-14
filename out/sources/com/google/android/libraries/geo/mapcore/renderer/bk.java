package com.google.android.libraries.geo.mapcore.renderer;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class bk implements bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f4608a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.renderer.bk");
    public dq A;
    public ds B;
    private boolean C;
    private Thread D;
    private final String E;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4618k;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4625r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4628u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ah f4629v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f4630w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final bh f4631x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public dr f4632y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public dp f4633z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f4624q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f4626s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4627t = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4619l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4620m = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4623p = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4621n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4622o = 0;

    public bk(bh bhVar, String str) {
        this.E = str;
        this.f4631x = bhVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void a() {
        this.f4628u = true;
        e();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void b() {
        if (!j() && this.C) {
            this.f4609b = true;
            notifyAll();
            while (this.C && !this.f4610c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            this.f4631x.f();
            this.D = null;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void c() {
        try {
            if (!this.C) {
                bj bjVar = new bj(this, this.E);
                this.D = bjVar;
                this.C = true;
                bjVar.start();
            }
            this.f4611d = false;
            this.f4623p = true;
            this.f4625r = false;
            notifyAll();
            while (this.C && !this.f4610c && this.f4612e && !this.f4625r) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void d() {
        try {
            this.f4611d = true;
            notifyAll();
            while (this.C && !this.f4610c && !this.f4612e) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void e() {
        this.f4623p = true;
        notifyAll();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void f() {
        notifyAll();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void g(Object obj) {
        try {
            this.f4630w = obj;
            this.f4613f = true;
            this.f4618k = false;
            notifyAll();
            while (this.C && this.f4615h && !this.f4618k && !this.f4610c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void h() {
        try {
            this.f4630w = null;
            this.f4613f = false;
            notifyAll();
            while (this.C && !this.f4615h && !this.f4610c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void i(int i7, int i8) {
        try {
            this.f4619l = i7;
            this.f4620m = i8;
            this.f4627t = true;
            this.f4623p = true;
            this.f4625r = false;
            notifyAll();
            while (this.C && !this.f4610c && !this.f4612e && !this.f4625r && this.f4616i && this.f4617j && q()) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized boolean j() {
        return this.f4610c;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final boolean k() {
        return !this.f4624q.get();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bi
    public final synchronized void l() {
        this.f4622o = -1;
    }

    public final void m() {
        ds dsVar;
        ah ahVar = this.f4629v;
        if (ahVar == null || this.f4632y == null || (dsVar = this.B) == null || dsVar == ahVar.g()) {
            return;
        }
        ah ahVar2 = this.f4629v;
        dr drVar = this.f4632y;
        com.google.android.libraries.navigation.internal.ya.ar.q(drVar);
        ahVar2.j(drVar, this.f4629v.g(), this.f4629v.g(), this.f4629v.d());
        ah ahVar3 = this.f4629v;
        dr drVar2 = this.f4632y;
        com.google.android.libraries.navigation.internal.ya.ar.q(drVar2);
        ds dsVar2 = this.B;
        com.google.android.libraries.navigation.internal.ya.ar.q(dsVar2);
        ahVar3.m(drVar2, dsVar2);
        this.B = null;
    }

    public final void n() {
        dr drVar;
        dq dqVar;
        if (this.f4616i) {
            ah ahVar = this.f4629v;
            if (ahVar != null && (drVar = this.f4632y) != null && (dqVar = this.A) != null) {
                if (!ahVar.h(drVar, dqVar)) {
                    throw new RuntimeException("eglDestroyContext failed: " + this.f4629v.a());
                }
                this.A = null;
                this.f4629v.o(this.f4632y);
                this.f4632y = null;
            }
            this.f4616i = false;
        }
    }

    public final void o() {
        if (this.f4617j) {
            this.f4617j = false;
            m();
        }
    }

    public final synchronized boolean p() {
        return this.f4631x.k() && this.f4613f && this.f4616i && this.f4617j;
    }

    public final synchronized boolean q() {
        return !this.f4612e && this.f4613f && !this.f4614g && this.f4619l > 0 && this.f4620m > 0 && this.f4623p;
    }

    public final dp r(int i7, int i8, int i9) {
        ah ahVar = this.f4629v;
        com.google.android.libraries.navigation.internal.ya.ar.q(ahVar);
        dp[] dpVarArr = new dp[1];
        int[] iArr = new int[1];
        dr drVar = this.f4632y;
        com.google.android.libraries.navigation.internal.ya.ar.q(drVar);
        ahVar.l(drVar, new int[]{12324, i7, 12323, i8, 12322, i9, 12321, 0, 12325, 16, 12326, 8, 12352, 4, 12344}, dpVarArr, iArr);
        if (iArr[0] > 0) {
            return dpVarArr[0];
        }
        return null;
    }

    public final dq s(ah ahVar, dp dpVar) {
        dr drVar = this.f4632y;
        com.google.android.libraries.navigation.internal.ya.ar.q(drVar);
        dq dqVarB = ahVar.b(drVar, dpVar, ahVar.d(), new int[]{12440, 2, 12344});
        this.A = dqVarB;
        return dqVarB;
    }
}
