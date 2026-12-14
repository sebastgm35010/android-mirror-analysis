package com.google.android.libraries.navigation.internal.jw;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements com.google.android.libraries.navigation.internal.jp.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.jp.n f27167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f27168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f27169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f27170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final an f27171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final br f27172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f27173g = new c();

    public r(com.google.android.libraries.navigation.internal.mb.b bVar, m mVar, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.jp.n nVar, an anVar) {
        new HashSet();
        this.f27167a = nVar;
        this.f27168b = bVar;
        this.f27169c = mVar;
        this.f27170d = aVar;
        this.f27172f = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.jw.q
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.ju.x xVar = new com.google.android.libraries.navigation.internal.ju.x(com.google.android.libraries.navigation.internal.adz.c.f15805a);
                r rVar = this.f27166a;
                p pVar = new p(rVar, xVar, rVar.f27167a.f(xVar), rVar.f27167a, rVar.f27168b, rVar.f27170d);
                final m mVar2 = rVar.f27169c;
                if (mVar2.f27148d == null) {
                    synchronized (mVar2) {
                        try {
                            if (mVar2.f27148d == null) {
                                int i7 = ((com.google.android.libraries.navigation.internal.ig.aa) mVar2.f27146b).b().f16549j;
                                if (i7 <= 0) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) m.f27145a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(730)).q("Flush period is %d, must be > 0. Using 60 instead", i7);
                                    i7 = 60;
                                }
                                long j7 = i7;
                                mVar2.f27148d = mVar2.f27147c.scheduleAtFixedRate(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jw.l
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Iterator it = mVar2.f27149e.iterator();
                                        while (it.hasNext()) {
                                            com.google.android.libraries.navigation.internal.jp.g gVar = (com.google.android.libraries.navigation.internal.jp.g) ((WeakReference) it.next()).get();
                                            if (gVar != null) {
                                                gVar.e();
                                            }
                                        }
                                    }
                                }, j7, j7, TimeUnit.SECONDS);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                mVar2.f27149e.add(new WeakReference(pVar));
                return pVar;
            }
        });
        this.f27171e = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jp.a
    public final List a() {
        em emVar = new em();
        synchronized (this) {
            emVar.j(er.o(this.f27173g.f27131a));
        }
        return emVar.g();
    }

    @Override // com.google.android.libraries.navigation.internal.jp.h
    public final com.google.android.libraries.navigation.internal.jp.g b(View view) {
        com.google.android.libraries.navigation.internal.jp.g gVarB;
        com.google.android.libraries.navigation.internal.jp.g gVarB2 = com.google.android.libraries.navigation.internal.jn.d.b(view);
        if (gVarB2 != null) {
            return gVarB2;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if ((parent instanceof ViewGroup) && (gVarB = com.google.android.libraries.navigation.internal.jn.d.b((ViewGroup) parent)) != null) {
                return gVarB;
            }
        }
        return c();
    }

    @Override // com.google.android.libraries.navigation.internal.jp.h
    public final com.google.android.libraries.navigation.internal.jp.g c() {
        return (com.google.android.libraries.navigation.internal.jp.g) this.f27172f.a();
    }
}
