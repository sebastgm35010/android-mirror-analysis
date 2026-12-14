package com.google.android.libraries.navigation.internal.fa;

import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.aef.eh;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.xt.ak;
import com.google.android.libraries.navigation.internal.xt.at;
import com.google.android.libraries.navigation.internal.xt.au;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bv;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bk;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.fb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f24327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vv.m f24328b;

    public c(com.google.android.libraries.navigation.internal.vv.m mVar, br brVar) {
        this.f24328b = mVar;
        this.f24327a = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.fb.a
    public final bh a(final com.google.android.libraries.navigation.internal.abn.b bVar, final eh ehVar, final id idVar, final ij ijVar, final int i7) {
        com.google.android.libraries.navigation.internal.xw.a aVarA = com.google.android.libraries.navigation.internal.xw.a.a(this.f24328b.a("getReroute", new com.google.android.libraries.navigation.internal.vv.l() { // from class: com.google.android.libraries.navigation.internal.fa.a
            @Override // java.util.concurrent.Callable
            public final Object call() throws com.google.android.libraries.navigation.internal.ez.a {
                Object obj = ((bv) this.f24321a.f24327a).f39519a;
                ij ijVar2 = ijVar;
                id idVar2 = idVar;
                byte[] bArrF = ((com.google.android.apps.gmm.offline.routing.l) obj).f(bVar.m(), ehVar.m(), idVar2.m(), ijVar2.m(), i7);
                if (bArrF == null) {
                    throw new com.google.android.libraries.navigation.internal.ez.a(com.google.android.libraries.navigation.internal.ade.a.INTERNAL, "null response from backend");
                }
                try {
                    bi biVarV = bi.v(ij.f17216a, bArrF, 0, bArrF.length, ar.b());
                    bi.I(biVarV);
                    return (ij) biVarV;
                } catch (cc e7) {
                    throw new com.google.android.libraries.navigation.internal.ez.a(com.google.android.libraries.navigation.internal.ade.a.INTERNAL, e7);
                }
            }
        }));
        com.google.android.libraries.navigation.internal.ze.t tVar = new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.fa.b
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) throws com.google.android.libraries.navigation.internal.ez.a {
                throw new com.google.android.libraries.navigation.internal.ez.a(com.google.android.libraries.navigation.internal.ade.a.UNAVAILABLE, "too busy");
            }
        };
        bh bhVar = aVarA.f42311a;
        boolean zD = at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        bk bkVar = this.f24328b.f38112a;
        return new com.google.android.libraries.navigation.internal.xw.a(zD ? com.google.android.libraries.navigation.internal.ze.c.i(bhVar, com.google.android.libraries.navigation.internal.vv.i.class, ak.d(tVar), bkVar) : com.google.android.libraries.navigation.internal.ze.c.i(bhVar, com.google.android.libraries.navigation.internal.vv.i.class, tVar, bkVar));
    }
}
