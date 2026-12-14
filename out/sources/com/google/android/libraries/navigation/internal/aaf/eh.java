package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.libraries.navigation.internal.aef.mf;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class eh implements com.google.android.libraries.navigation.internal.nv.q, gu, gt {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f6571c = com.google.android.libraries.navigation.internal.aad.ah.e("scpm");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gx f6572a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile ScheduledFuture f6574d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f6575e = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f6573b = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aef.y f6576f = com.google.android.libraries.navigation.internal.aef.y.f17677a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final eg f6577g = new eg(this);

    public eh(gx gxVar) {
        this.f6572a = gxVar;
        gxVar.f6851s = this;
    }

    private final void l() {
        com.google.android.libraries.navigation.internal.aef.y yVarB = this.f6572a.b();
        if (yVarB == null || !yVarB.equals(this.f6576f)) {
            if (yVarB != null) {
                this.f6576f = yVarB;
            }
            com.google.android.libraries.navigation.internal.aef.y yVar = this.f6576f;
            if (yVar != null) {
                eg egVar = this.f6577g;
                mf mfVar = mf.f17574a;
                com.google.android.libraries.navigation.internal.acg.af afVar = com.google.android.libraries.navigation.internal.acg.af.f12558a;
                com.google.android.libraries.navigation.internal.abd.cg cgVar = com.google.android.libraries.navigation.internal.abd.cg.f10081a;
                for (com.google.android.libraries.navigation.internal.aef.en enVar : yVar.f17680c) {
                    com.google.android.libraries.navigation.internal.aef.em emVarB = com.google.android.libraries.navigation.internal.aef.em.b(enVar.f16804e);
                    if (emVarB == null) {
                        emVarB = com.google.android.libraries.navigation.internal.aef.em.UNKNOWN_TYPE;
                    }
                    if (emVarB == com.google.android.libraries.navigation.internal.aef.em.VECTOR_MAPS && (enVar.f16801b & 256) != 0 && (mfVar = enVar.f16809j) == null) {
                        mfVar = mf.f17574a;
                    }
                    com.google.android.libraries.navigation.internal.aef.em emVarB2 = com.google.android.libraries.navigation.internal.aef.em.b(enVar.f16804e);
                    if (emVarB2 == null) {
                        emVarB2 = com.google.android.libraries.navigation.internal.aef.em.UNKNOWN_TYPE;
                    }
                    if (emVarB2 == com.google.android.libraries.navigation.internal.aef.em.PAINT_PARAMETERS && (enVar.f16802c & 64) != 0 && (afVar = enVar.f16819t) == null) {
                        afVar = com.google.android.libraries.navigation.internal.acg.af.f12558a;
                    }
                    com.google.android.libraries.navigation.internal.aef.em emVarB3 = com.google.android.libraries.navigation.internal.aef.em.b(enVar.f16804e);
                    if (emVarB3 == null) {
                        emVarB3 = com.google.android.libraries.navigation.internal.aef.em.UNKNOWN_TYPE;
                    }
                    if (emVarB3 == com.google.android.libraries.navigation.internal.aef.em.MAPS_API_PARAMETERS && (enVar.f16803d & 262144) != 0 && (cgVar = enVar.Q) == null) {
                        cgVar = com.google.android.libraries.navigation.internal.abd.cg.f10081a;
                    }
                }
                synchronized (egVar) {
                    egVar.f6567a = mfVar;
                    egVar.f6568b = afVar;
                }
                egVar.g(cgVar);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nv.q
    public final com.google.android.libraries.navigation.internal.nv.p a() {
        l();
        return this.f6577g;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.q
    public final void b(int i7) {
        this.f6575e.remove(Integer.valueOf(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.nv.q
    public final void c(int i7) {
        this.f6573b.remove(Integer.valueOf(i7));
    }

    @Override // com.google.android.libraries.navigation.internal.nv.q
    public final void d(String str) {
        i();
        this.f6572a.f(str);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.q
    public final void e(int i7, Runnable runnable) {
        this.f6575e.put(Integer.valueOf(i7), runnable);
        this.f6572a.c(this);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.q
    public final void f(int i7, Runnable runnable) {
        this.f6573b.put(Integer.valueOf(i7), runnable);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.q
    public final boolean g(String str) {
        return this.f6577g.f6569c.e(str);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.q
    public final boolean h(String str) {
        com.google.android.libraries.navigation.internal.nv.t tVar = this.f6577g.f6569c;
        if (tVar.f29658a.containsKey(str)) {
            return ((com.google.android.libraries.navigation.internal.nv.s) tVar.f29658a.get(str)).a();
        }
        return false;
    }

    public final void i() {
        if (this.f6574d != null) {
            this.f6574d.cancel(false);
            this.f6574d = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gt
    public final void j(com.google.android.libraries.navigation.internal.abd.cg cgVar) {
        this.f6577g.g(cgVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gu
    public final void k() {
        l();
        for (Runnable runnable : this.f6575e.values()) {
            if (runnable != null) {
                runnable.run();
            }
        }
        synchronized (this) {
        }
        this.f6574d = f6571c.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ef
            @Override // java.lang.Runnable
            public final void run() {
                eh ehVar = this.f6566a;
                ehVar.f6572a.c(ehVar);
            }
        }, 3L, TimeUnit.HOURS);
    }
}
