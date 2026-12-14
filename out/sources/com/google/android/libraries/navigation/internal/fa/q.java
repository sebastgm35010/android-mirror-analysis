package com.google.android.libraries.navigation.internal.fa;

import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.di.ar;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class q implements com.google.android.libraries.navigation.internal.fb.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24345c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.fa.q");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f24346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.fd.a f24347b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vv.m f24348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f24349e;

    public q(s sVar, com.google.android.libraries.navigation.internal.vv.m mVar, br brVar, com.google.android.libraries.navigation.internal.fd.a aVar) {
        this.f24349e = sVar;
        this.f24348d = mVar;
        this.f24346a = brVar;
        this.f24347b = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.fb.b
    public final com.google.android.libraries.navigation.internal.gs.b a(final id idVar, com.google.android.libraries.navigation.internal.gt.e eVar, com.google.android.libraries.navigation.internal.gs.e eVar2, Executor executor) {
        final br brVar = new br() { // from class: com.google.android.libraries.navigation.internal.fa.k
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.apps.gmm.offline.routing.e eVar3 = (com.google.android.apps.gmm.offline.routing.e) this.f24332a.f24346a.a();
                Objects.requireNonNull(eVar3);
                return new m(eVar3);
            }
        };
        final dg dgVar = (dg) ij.f17216a.H(7);
        s sVar = this.f24349e;
        final com.google.android.libraries.navigation.internal.abn.b bVarA = s.a(sVar.f24356a, ((com.google.android.libraries.navigation.internal.dd.a) sVar.f24358c.a()).b(), sVar.f24357b.g());
        com.google.android.libraries.navigation.internal.gs.h hVar = new com.google.android.libraries.navigation.internal.gs.h();
        hVar.f25150a = idVar;
        hVar.f25152c = eVar.f25253e;
        hVar.f25154e = new com.google.android.libraries.navigation.internal.gs.n(null);
        hVar.a(1);
        com.google.android.libraries.navigation.internal.ado.h hVar2 = bVarA.f10806e;
        if (hVar2 == null) {
            hVar2 = com.google.android.libraries.navigation.internal.ado.h.f15459a;
        }
        com.google.android.libraries.navigation.internal.vv.m mVar = this.f24348d;
        hVar.f25153d = new ar(hVar2);
        com.google.android.libraries.navigation.internal.gs.i iVar = new com.google.android.libraries.navigation.internal.gs.i(hVar);
        bh bhVarA = mVar.a("getDirections", new com.google.android.libraries.navigation.internal.vv.l() { // from class: com.google.android.libraries.navigation.internal.fa.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                cy cyVar = idVar;
                com.google.android.libraries.navigation.internal.abn.b bVar = bVarA;
                byte[] bArrA = ((m) brVar.a()).a(bVar.m(), cyVar.m());
                dg dgVar2 = dgVar;
                if (bArrA == null) {
                    throw new p(com.google.android.libraries.navigation.internal.gs.o.f25224l);
                }
                try {
                    return dgVar2.i(bArrA, com.google.android.libraries.navigation.internal.adh.ar.b());
                } catch (cc e7) {
                    throw new p(com.google.android.libraries.navigation.internal.gs.o.f25219g.c(e7));
                }
            }
        });
        com.google.android.libraries.navigation.internal.xw.c.c(bhVarA, new n(this, idVar, eVar2, iVar, mVar), executor);
        return new o(bhVarA);
    }
}
