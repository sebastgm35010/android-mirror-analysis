package com.google.android.libraries.navigation.internal.ro;

import com.google.maps.android.BuildConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class db extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f34476e;

    public db(int i7, Class cls, cz czVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, czVar, apVar);
        this.f34476e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        int i7 = this.f34476e;
        if (i7 != 0) {
            if (i7 != 1) {
                cz czVar = (cz) this.f26733b;
                com.google.android.libraries.navigation.internal.dd.d dVar = (com.google.android.libraries.navigation.internal.dd.d) aVar;
                if (czVar.f34460g && !dVar.f22431a) {
                    ((com.google.android.libraries.navigation.internal.rp.d) czVar.f34454a.a()).i(new com.google.android.libraries.navigation.internal.rs.d(com.google.android.libraries.navigation.internal.rs.c.ERROR, null, czVar.c().f34758a.getString(com.google.android.libraries.navigation.internal.ef.h.D), new com.google.android.libraries.navigation.internal.bs.y(12), null, -1), com.google.android.libraries.navigation.internal.rp.g.f34671e, null);
                }
                czVar.f34460g = dVar.f22431a;
                return;
            }
            cz czVar2 = (cz) this.f26733b;
            com.google.android.libraries.navigation.internal.rf.b bVar = (com.google.android.libraries.navigation.internal.rf.b) aVar;
            com.google.android.libraries.navigation.internal.rs.d dVarD = czVar2.c().d(bVar.f34034a, bVar.f34039f, bVar.f34035b, bVar.f34038e);
            com.google.android.libraries.navigation.internal.bs.bn bnVarA = bVar.f34034a.a();
            int i8 = bVar.f34036c;
            int i9 = bVar.f34037d;
            String strC = dVarD == null ? null : dVarD.c();
            com.google.android.libraries.navigation.internal.rs.a aVar2 = dVarD != null ? dVarD.f34797f : null;
            ((com.google.android.libraries.navigation.internal.rp.d) czVar2.f34454a.a()).i(dVarD, com.google.android.libraries.navigation.internal.rp.g.f34667a, new cx(czVar2, bnVarA, i8, i9, strC));
            czVar2.f34456c.a(new com.google.android.libraries.navigation.internal.rq.d(bnVarA, strC));
            if (aVar2 != null) {
                com.google.android.libraries.navigation.internal.di.w wVar = bVar.f34038e;
                String strF = wVar == null ? BuildConfig.TRAVIS : wVar.f();
                com.google.android.libraries.navigation.internal.ir.b bVar2 = (com.google.android.libraries.navigation.internal.ir.b) czVar2.f34458e.a();
                com.google.android.libraries.navigation.internal.bs.bv bvVar = aVar2.f34768b;
                bVar2.c(new com.google.android.libraries.navigation.internal.rq.b(aVar2.f34767a, bvVar.b(), bvVar.a(), i8, aVar2.f34769c, bvVar.e(), strF));
                return;
            }
            return;
        }
        cz czVar3 = (cz) this.f26733b;
        com.google.android.libraries.navigation.internal.rf.a aVar3 = (com.google.android.libraries.navigation.internal.rf.a) aVar;
        com.google.android.libraries.navigation.internal.rr.h hVarC = czVar3.c();
        com.google.android.libraries.navigation.internal.bs.bs bsVar = aVar3.f34030a;
        com.google.android.libraries.navigation.internal.di.w wVar2 = aVar3.f34032c;
        long j7 = aVar3.f34033d;
        int i10 = aVar3.f34031b;
        ArrayList arrayList = new ArrayList();
        com.google.android.libraries.navigation.internal.ya.ao aoVarE = com.google.android.libraries.navigation.internal.rr.h.e(j7, bsVar, wVar2, i10);
        com.google.android.libraries.navigation.internal.rs.d dVarB = hVarC.b(bsVar, (com.google.android.libraries.navigation.internal.bs.bv) aoVarE.f39444a, ((Double) aoVarE.f39445b).doubleValue(), i10);
        if (dVarB != null) {
            hVarC.f34759b.put(bsVar, Integer.valueOf(i10));
            arrayList.add(dVarB);
        }
        com.google.android.libraries.navigation.internal.rr.g gVar = new com.google.android.libraries.navigation.internal.rr.g(bsVar);
        gVar.next();
        for (int i11 = 0; i11 < 10 && gVar.hasNext(); i11++) {
            com.google.android.libraries.navigation.internal.bs.bs next = gVar.next();
            if (!hVarC.f34760c.contains(next)) {
                if (next.f21073a == com.google.android.libraries.navigation.internal.aco.df.PREPARE) {
                    next.a();
                }
                boolean z6 = false;
                for (com.google.android.libraries.navigation.internal.bs.bv bvVar2 : next.c()) {
                    com.google.android.libraries.navigation.internal.bs.bk bkVarA = com.google.android.libraries.navigation.internal.rr.h.a(bvVar2.c());
                    if (bvVar2.d() && bkVarA != null) {
                        arrayList.add(com.google.android.libraries.navigation.internal.rs.d.b(next, bkVarA.f21004a, com.google.android.libraries.navigation.internal.bs.z.b(bkVarA.f21005b), bkVarA.f21006c));
                        bvVar2.a();
                        z6 = true;
                    }
                }
                if (z6) {
                    hVarC.f34760c.add(next);
                }
            }
        }
        ((com.google.android.libraries.navigation.internal.rp.d) czVar3.f34454a.a()).t(arrayList);
    }
}
