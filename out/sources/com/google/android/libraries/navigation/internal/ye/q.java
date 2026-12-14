package com.google.android.libraries.navigation.internal.ye;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import net.easyconn.carman.common.httpapi.HttpConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q implements z, com.google.android.libraries.navigation.internal.yg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f40286a = new String();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f40288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ah f40289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Level f40290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private t f40291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yg.ak f40292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object[] f40293h;

    protected q(Level level) {
        long jB = com.google.android.libraries.navigation.internal.yg.ah.b();
        this.f40288c = null;
        this.f40291f = null;
        this.f40289d = null;
        this.f40292g = null;
        this.f40293h = null;
        com.google.android.libraries.navigation.internal.ym.b.c(level, HttpConstants.LEVEL);
        this.f40290e = level;
        this.f40287b = jB;
    }

    private final void G(String str, Object... objArr) {
        this.f40293h = objArr;
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj instanceof l) {
                objArr[i7] = ((l) obj).a();
            }
        }
        if (str != f40286a) {
            this.f40292g = new com.google.android.libraries.navigation.internal.yg.ak(a(), str);
        }
        com.google.android.libraries.navigation.internal.yj.l lVarK = com.google.android.libraries.navigation.internal.yg.ah.k();
        if (!lVarK.a()) {
            com.google.android.libraries.navigation.internal.yg.n nVarI = i();
            ac acVar = o.f40282h;
            com.google.android.libraries.navigation.internal.yj.l lVar = (com.google.android.libraries.navigation.internal.yj.l) nVarI.d(acVar);
            if (lVar != null && !lVar.a()) {
                lVarK = lVarK.a() ? lVar : new com.google.android.libraries.navigation.internal.yj.l(new com.google.android.libraries.navigation.internal.yj.j(lVarK.f40452c, lVar.f40452c));
            }
            n(acVar, lVarK);
        }
        a aVarC = c();
        try {
            com.google.android.libraries.navigation.internal.ym.d dVar = (com.google.android.libraries.navigation.internal.ym.d) com.google.android.libraries.navigation.internal.ym.d.f40491a.get();
            int i8 = dVar.f40492b + 1;
            dVar.f40492b = i8;
            if (i8 == 0) {
                throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
            }
            try {
                if (i8 <= 100) {
                    aVarC.f40243a.c(this);
                } else {
                    a.b("unbounded recursion in log statement", this);
                }
                dVar.close();
            } catch (Throwable th) {
                try {
                    dVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (RuntimeException e7) {
            try {
                aVarC.f40243a.b(e7, this);
            } catch (com.google.android.libraries.navigation.internal.yg.k e8) {
                throw e8;
            } catch (RuntimeException e9) {
                a.b(e9.getClass().getName() + ": " + e9.getMessage(), this);
                try {
                    e9.printStackTrace(System.err);
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    private final boolean H() {
        if (this.f40291f == null) {
            this.f40291f = com.google.android.libraries.navigation.internal.yg.ah.g().a(q.class, 1);
        }
        u uVarB = this.f40291f;
        if (uVarB != t.f40299a) {
            p pVar = this.f40288c;
            if (pVar != null && pVar.f40285b > 0) {
                com.google.android.libraries.navigation.internal.ym.b.c(uVarB, "logSiteKey");
                int i7 = pVar.f40285b;
                for (int i8 = 0; i8 < i7; i8++) {
                    if (o.f40280f.equals(pVar.c(i8))) {
                        Object objE = pVar.e(i8);
                        uVarB = objE instanceof aa ? ((aa) objE).b() : new al(uVarB, objE);
                    }
                }
            }
        } else {
            uVarB = null;
        }
        boolean zB = b(uVarB);
        ah ahVar = this.f40289d;
        if (ahVar == null) {
            return zB;
        }
        ag agVar = (ag) ag.f40251a.b(uVarB, this.f40288c);
        int iIncrementAndGet = agVar.f40253c.incrementAndGet();
        int i9 = -1;
        if (ahVar != ah.f40254c && agVar.f40252b.compareAndSet(false, true)) {
            try {
                ahVar.a();
                agVar.f40252b.set(false);
                agVar.f40253c.addAndGet(-iIncrementAndGet);
                i9 = (-1) + iIncrementAndGet;
            } catch (Throwable th) {
                agVar.f40252b.set(false);
                throw th;
            }
        }
        if (zB && i9 > 0) {
            this.f40288c.f(o.f40279e, Integer.valueOf(i9));
        }
        return zB & (i9 >= 0);
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void A(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        if (H()) {
            G("PolylineStitcher given polylines with different scales (%s, %s)  or xOffset (%s, %s) or yOffset(%s, %s)", obj, obj2, obj3, obj4, obj5, obj6);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void B(String str, Object[] objArr) {
        if (H()) {
            G(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yg.f
    public final boolean C() {
        p pVar = this.f40288c;
        return pVar != null && Boolean.TRUE.equals(pVar.d(o.f40281g));
    }

    @Override // com.google.android.libraries.navigation.internal.yg.f
    public final Object[] D() {
        if (this.f40292g != null) {
            return this.f40293h;
        }
        throw new IllegalStateException("cannot get arguments unless a template context exists");
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final z E(TimeUnit timeUnit) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final z F(int i7) {
        s sVar = new s(i7);
        if (this.f40291f == null) {
            this.f40291f = sVar;
        }
        return d();
    }

    protected abstract com.google.android.libraries.navigation.internal.yl.d a();

    protected boolean b(u uVar) {
        throw null;
    }

    protected abstract a c();

    protected abstract z d();

    @Override // com.google.android.libraries.navigation.internal.yg.f
    public final long e() {
        return this.f40287b;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.f
    public final t f() {
        t tVar = this.f40291f;
        if (tVar != null) {
            return tVar;
        }
        throw new IllegalStateException("cannot request log site information prior to postProcess()");
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final z g(Throwable th) {
        ac acVar = o.f40275a;
        com.google.android.libraries.navigation.internal.ym.b.c(acVar, "metadata key");
        if (th != null) {
            n(acVar, th);
        }
        return d();
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final z h(an anVar) {
        com.google.android.libraries.navigation.internal.ym.b.c(anVar, "stack size");
        if (anVar != an.NONE) {
            n(o.f40283i, anVar);
        }
        return d();
    }

    @Override // com.google.android.libraries.navigation.internal.yg.f
    public final com.google.android.libraries.navigation.internal.yg.n i() {
        p pVar = this.f40288c;
        return pVar != null ? pVar : com.google.android.libraries.navigation.internal.yg.m.f40368a;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.f
    public final com.google.android.libraries.navigation.internal.yg.ak j() {
        return this.f40292g;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.f
    public final Object k() {
        if (this.f40292g == null) {
            return this.f40293h[0];
        }
        throw new IllegalStateException("cannot get literal argument if a template context exists");
    }

    @Override // com.google.android.libraries.navigation.internal.yg.f
    public final String l() {
        return c().f40243a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.yg.f
    public final Level m() {
        return this.f40290e;
    }

    protected final void n(ac acVar, Object obj) {
        if (this.f40288c == null) {
            this.f40288c = new p();
        }
        this.f40288c.f(acVar, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void o() {
        if (H()) {
            G(f40286a, "");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void p(String str) {
        if (H()) {
            G(f40286a, str);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void q(String str, int i7) {
        if (H()) {
            G(str, Integer.valueOf(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void r(String str, long j7) {
        if (H()) {
            G(str, Long.valueOf(j7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void s(String str, Object obj) {
        if (H()) {
            G(str, obj);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void t(String str, int i7, int i8) {
        if (H()) {
            G(str, Integer.valueOf(i7), Integer.valueOf(i8));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void u(String str, int i7, Object obj) {
        if (H()) {
            G("Legend urls not found (getTableUrl) for epoch = %s, legend = %s", Integer.valueOf(i7), obj);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void v(String str, long j7, Object obj) {
        if (H()) {
            G(str, Long.valueOf(j7), obj);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void w(String str, Object obj, int i7) {
        if (H()) {
            G(str, obj, Integer.valueOf(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void x(String str, Object obj, Object obj2) {
        if (H()) {
            G(str, obj, obj2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void y(String str, Object obj, Object obj2, Object obj3) {
        if (H()) {
            G(str, obj, obj2, obj3);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ye.z
    public final void z(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (H()) {
            G("updateTileMetadata failed: coords= %d,%d,%d , paintRequestTemplateTileType= %s :", obj, obj2, obj3, obj4);
        }
    }
}
