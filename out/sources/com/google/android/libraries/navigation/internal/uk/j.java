package com.google.android.libraries.navigation.internal.uk;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.acd.m;
import com.google.android.libraries.navigation.internal.acd.n;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.acn.ad;
import com.google.android.libraries.navigation.internal.acn.ae;
import com.google.android.libraries.navigation.internal.acn.ah;
import com.google.android.libraries.navigation.internal.cs.t;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ir.l;
import com.google.android.libraries.navigation.internal.ow.ab;
import com.google.android.libraries.navigation.internal.ow.di;
import com.google.android.libraries.navigation.internal.pt.af;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends l {
    public j(Class cls, i iVar, ap apVar) {
        super(cls, iVar, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        i iVar = (i) this.f26733b;
        com.google.android.libraries.navigation.internal.ul.a aVar2 = (com.google.android.libraries.navigation.internal.ul.a) aVar;
        com.google.android.libraries.navigation.internal.un.b bVarD = aVar2.d();
        z zVarC = aVar2.c();
        String strE = aVar2.e();
        if (iVar.f37597m == null) {
            iVar.f37598n = iVar.f37586b.C();
            iVar.f37597m = new t(iVar.f37587c, iVar.f37586b.b().V(), null, iVar.f37598n, false, iVar.f37592h, iVar.f37593i, iVar.f37594j, iVar.f37595k);
        }
        t tVar = iVar.f37597m;
        ar.q(tVar);
        com.google.android.libraries.navigation.internal.nt.c cVarC = tVar.c();
        t tVar2 = iVar.f37597m;
        ar.q(tVar2);
        if (tVar2.m(cVarC, 1L, iVar.f37598n ? ((com.google.android.libraries.navigation.internal.un.a) bVarD).f37647b : ((com.google.android.libraries.navigation.internal.un.a) bVarD).f37646a, zVarC, null)) {
            ar.q(cVarC);
            dw dwVarC = cVarC.c();
            int i7 = ((com.google.android.libraries.navigation.internal.ady.a) i.f37585a).f15794a;
            com.google.android.libraries.navigation.internal.acl.i iVar2 = (com.google.android.libraries.navigation.internal.acl.i) com.google.android.libraries.navigation.internal.acl.j.f13067a.q();
            ae aeVar = (ae) ah.f13160a.q();
            aeVar.e(ad.f13130s);
            ah ahVar = (ah) aeVar.v();
            if (!iVar2.f15117b.G()) {
                iVar2.x();
            }
            com.google.android.libraries.navigation.internal.acl.j jVar = (com.google.android.libraries.navigation.internal.acl.j) iVar2.f15117b;
            ahVar.getClass();
            jVar.f13070c = ahVar;
            jVar.f13069b |= 1;
            com.google.android.libraries.navigation.internal.qv.c.g(dwVarC, (com.google.android.libraries.navigation.internal.acl.j) iVar2.v());
            m mVar = (m) n.f11450a.q();
            if (!mVar.f15117b.G()) {
                mVar.x();
            }
            n nVar = (n) mVar.f15117b;
            nVar.f11452b |= 8;
            nVar.f11454d = i7;
            com.google.android.libraries.navigation.internal.qv.c.f(dwVarC, (n) mVar.v());
            ab abVarL = ((di) iVar.f37588d).l(((com.google.android.libraries.navigation.internal.nt.a) cVarC).e(), jn.WORLD_ENCODING_LAT_LNG_E7);
            if (strE != null) {
                abVarL.o(new h(iVar, bVarD, strE));
            }
            iVar.f37596l.add(abVarL);
            com.google.android.libraries.navigation.internal.pt.h hVar = iVar.f37589e;
            com.google.android.libraries.navigation.internal.pt.f fVarG = com.google.android.libraries.navigation.internal.pt.g.g();
            fVarG.b(abVarL);
            ((com.google.android.libraries.navigation.internal.pt.a) fVarG).f32783a = iVar.f37590f;
            fVarG.e(af.JAMCIDENTS);
            fVarG.c(0);
            fVarG.d(com.google.android.libraries.navigation.internal.cs.ah.f21897b);
            hVar.b(fVarG.f());
        }
    }
}
