package com.google.android.libraries.navigation.internal.ie;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aef.em;
import com.google.android.libraries.navigation.internal.aef.en;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.ze.ci;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.android.libraries.navigation.internal.gk.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.gk.d f26230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final fu f26231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f26232g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CountDownLatch f26227b = new CountDownLatch(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.an f26226a = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    public c(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.mb.b bVar, Set set) {
        this.f26228c = aVar;
        this.f26229d = aVar2;
        this.f26232g = bVar;
        this.f26231f = fu.n(set);
    }

    private final com.google.android.libraries.navigation.internal.gk.d af(final em emVar) {
        if (this.f26230e == null) {
            com.google.android.libraries.navigation.internal.nk.d dVarA = com.google.android.libraries.navigation.internal.nk.e.a(new com.google.android.libraries.navigation.internal.nk.c() { // from class: com.google.android.libraries.navigation.internal.ie.b
                @Override // com.google.android.libraries.navigation.internal.nk.c
                public final com.google.android.libraries.navigation.internal.wo.b a() {
                    em emVar2 = emVar;
                    return com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.d("ClientParametersBlockingReference.getDelegate: "), emVar2 == null ? com.google.android.libraries.navigation.internal.wo.b.d("NO_GROUP") : com.google.android.libraries.navigation.internal.wo.b.e(emVar2));
                }
            });
            try {
                if (com.google.android.libraries.navigation.internal.io.ap.i(com.google.android.libraries.navigation.internal.io.ap.UI_THREAD)) {
                    long jC = this.f26232g.c();
                    ci.b(this.f26227b);
                    this.f26226a = com.google.android.libraries.navigation.internal.ya.an.i(Long.valueOf(this.f26232g.c() - jC));
                } else {
                    ci.b(this.f26227b);
                }
                if (dVarA != null) {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                if (dVarA != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        return this.f26230e;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final en I(em emVar) {
        return af(emVar).I(emVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final Map U() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final long V() {
        return ab().V();
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final com.google.android.libraries.navigation.internal.adh.x W() {
        return ab().W();
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final String X() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final List Y() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final int Z() {
        if (this.f26230e != null) {
            return ab().Z();
        }
        return 1;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final com.google.android.libraries.navigation.internal.gk.c a(com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        return ab().a(aaVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.g
    public final com.google.android.libraries.navigation.internal.ih.g aa() {
        return ((d) ab()).f26233a;
    }

    public final com.google.android.libraries.navigation.internal.gk.d ab() {
        return af(null);
    }

    public final synchronized d ac() {
        com.google.android.libraries.navigation.internal.gk.d dVar;
        try {
            if (this.f26230e == null) {
                ci.b(this.f26227b);
            }
            if (this.f26230e instanceof d) {
                dVar = this.f26230e;
            } else {
                synchronized (this) {
                    dVar = new d(ab().X(), W(), V(), ab().Z(), new ArrayList(ab().U().values()), this.f26228c, this.f26231f);
                    ad(dVar);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (d) dVar;
    }

    final synchronized void ad(com.google.android.libraries.navigation.internal.gk.d dVar) {
        this.f26230e = dVar;
        this.f26227b.countDown();
    }

    public final synchronized boolean ae(String str, com.google.android.libraries.navigation.internal.adh.x xVar, long j7, int i7, List list) {
        if (this.f26230e == null) {
            ad(new d(str, xVar, j7, i7, list, this.f26228c, this.f26231f));
            return true;
        }
        return ac().af(str, xVar, j7, i7, list);
    }

    @Override // com.google.android.libraries.navigation.internal.gk.d
    public final com.google.android.libraries.navigation.internal.gk.q b() {
        return ab().b();
    }
}
