package com.google.android.libraries.navigation.internal.ow;

import androidx.tracing.Trace;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class gt implements com.google.android.libraries.navigation.internal.ox.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f30835g = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.gt");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.afb.ez f30836a = new com.google.android.libraries.navigation.internal.afb.fp();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f30837b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final he f30841f;

    public gt(he heVar, String str, int i7, boolean z6) {
        this.f30841f = heVar;
        this.f30838c = str;
        this.f30839d = i7;
        this.f30840e = z6;
    }

    private final dr i(long j7) {
        dr drVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("getStyleInternal");
        try {
            synchronized (this.f30836a) {
                try {
                    if (this.f30836a.c(j7)) {
                        drVar = (dr) this.f30836a.h(j7);
                        if (drVar == null) {
                            ((com.google.android.libraries.navigation.internal.ye.h) f30835g.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(852)).p("namespaceStyles contains a key mapped to a null style.");
                        }
                    } else {
                        drVar = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return drVar;
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.as
    public final int a() {
        return this.f30839d;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.as
    public final com.google.android.libraries.navigation.internal.nu.s b(com.google.android.libraries.navigation.internal.ace.fy fyVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("createStyle");
        try {
            ba baVar = new ba(this.f30841f, this, fyVar, this.f30837b.getAndIncrement());
            this.f30841f.w(baVar, false);
            synchronized (this.f30836a) {
                this.f30836a.a(baVar.a(), baVar);
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return baVar;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.as
    public final com.google.android.libraries.navigation.internal.nu.an c(long j7) {
        dr drVarI = i(j7);
        return drVarI == null ? he.f30858b : drVarI;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn d(int i7, com.google.android.libraries.navigation.internal.afa.ey eyVar) {
        com.google.android.libraries.navigation.internal.ps.v vVarR = this.f30841f.r();
        return vVarR != null ? he.z(i7, vVarR, eyVar) : com.google.android.libraries.navigation.internal.ps.bn.f32553a;
    }

    public final dr e(com.google.android.libraries.navigation.internal.ps.ai aiVar, int i7, com.google.android.libraries.navigation.internal.yc.fu fuVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("createMapStyleAndAddToNamespace-textures");
        try {
            dr drVar = new dr(this, com.google.android.libraries.navigation.internal.ps.bn.i(aiVar, this.f30840e), i7, fuVar);
            synchronized (this.f30836a) {
                this.f30836a.a(drVar.f30632e, drVar);
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return drVar;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    protected final com.google.android.libraries.navigation.internal.ps.bn f(long j7) {
        dr drVarI = i(j7);
        return drVarI == null ? com.google.android.libraries.navigation.internal.ps.bn.f32553a : drVarI.g();
    }

    final dr g(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar, int i7) {
        return h(nVar, 0, i7, null);
    }

    final dr h(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar, int i7, int i8, com.google.android.libraries.navigation.internal.nu.an anVar) {
        int andIncrement = this.f30837b.getAndIncrement();
        com.google.android.libraries.navigation.internal.ps.ah ahVar = new com.google.android.libraries.navigation.internal.ps.ah();
        ahVar.f32348b = true;
        ahVar.f32368v = i8;
        com.google.android.libraries.navigation.internal.yc.fs fsVar = new com.google.android.libraries.navigation.internal.yc.fs();
        if (nVar != null) {
            ahVar.f32347a = true;
            ahVar.A = nVar;
            fsVar.c(nVar);
        } else {
            ahVar.f32347a = false;
            ahVar.f32353g = i7;
        }
        if (anVar instanceof dr) {
            ahVar.f32356j = ((dr) anVar).g().d().f32387o;
            ahVar.f32348b = false;
        }
        dr drVarE = e(new com.google.android.libraries.navigation.internal.ps.ai(ahVar), andIncrement, fsVar.i());
        this.f30841f.w(drVarE, false);
        return drVarE;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn j(long j7) {
        return this.f30841f.t(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn k(int i7) {
        return f(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bc
    public final com.google.android.libraries.navigation.internal.ps.bn l(int i7) {
        return d(i7, com.google.android.libraries.navigation.internal.afa.fc.f19260a);
    }
}
