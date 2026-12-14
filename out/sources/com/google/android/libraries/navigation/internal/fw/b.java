package com.google.android.libraries.navigation.internal.fw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.ps.cb;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements com.google.android.libraries.navigation.internal.qe.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24528c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.fw.b");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.apps.gmm.offline.routing.m f24529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24530b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.ach.b f24531d;

    public b(com.google.android.apps.gmm.offline.routing.m mVar, int i7) {
        this.f24529a = mVar;
        this.f24530b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final com.google.android.libraries.navigation.internal.dv.s a(bx bxVar) {
        if (!h(bxVar)) {
            return null;
        }
        com.google.android.libraries.navigation.internal.dv.r rVar = (com.google.android.libraries.navigation.internal.dv.r) com.google.android.libraries.navigation.internal.dv.s.f23223a.q();
        com.google.android.libraries.navigation.internal.dv.o oVarA = cb.a(d.G, ca.f32604g, bxVar, "", "");
        if (!rVar.f15117b.G()) {
            rVar.x();
        }
        com.google.android.libraries.navigation.internal.dv.s sVar = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
        oVarA.getClass();
        sVar.f23226c = oVarA;
        sVar.f23225b |= 1;
        return (com.google.android.libraries.navigation.internal.dv.s) rVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public bw b(bx bxVar) {
        throw null;
    }

    protected final Object c(br brVar) {
        return this.f24529a.e(brVar);
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void e(bx bxVar, bw bwVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void f(bx bxVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void g(com.google.android.libraries.navigation.internal.dv.s sVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final boolean h(bx bxVar) {
        int i7 = com.google.android.apps.gmm.offline.routing.m.f2729c - bxVar.f32585a;
        ar.b(i7 >= 0, Integer.valueOf(i7));
        com.google.android.libraries.navigation.internal.ach.g gVar = (com.google.android.libraries.navigation.internal.ach.g) com.google.android.libraries.navigation.internal.ach.h.f12907a.q();
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        int i8 = this.f24530b;
        com.google.android.libraries.navigation.internal.ach.h hVar = (com.google.android.libraries.navigation.internal.ach.h) gVar.f15117b;
        hVar.f12909b |= 1;
        hVar.f12911d = i8;
        com.google.android.libraries.navigation.internal.ach.k kVar = (com.google.android.libraries.navigation.internal.ach.k) com.google.android.libraries.navigation.internal.ach.l.f12915a.q();
        com.google.android.libraries.navigation.internal.ach.f fVar = com.google.android.libraries.navigation.internal.ach.f.f12902a;
        com.google.android.libraries.navigation.internal.ach.e eVar = (com.google.android.libraries.navigation.internal.ach.e) fVar.q();
        if (!eVar.f15117b.G()) {
            eVar.x();
        }
        int i9 = bxVar.f32586b << i7;
        bi biVar = eVar.f15117b;
        com.google.android.libraries.navigation.internal.ach.f fVar2 = (com.google.android.libraries.navigation.internal.ach.f) biVar;
        fVar2.f12904b |= 1;
        fVar2.f12905c = i9;
        if (!biVar.G()) {
            eVar.x();
        }
        int i10 = bxVar.f32587c << i7;
        com.google.android.libraries.navigation.internal.ach.f fVar3 = (com.google.android.libraries.navigation.internal.ach.f) eVar.f15117b;
        fVar3.f12904b |= 2;
        fVar3.f12906d = i10;
        if (!kVar.f15117b.G()) {
            kVar.x();
        }
        com.google.android.libraries.navigation.internal.ach.l lVar = (com.google.android.libraries.navigation.internal.ach.l) kVar.f15117b;
        com.google.android.libraries.navigation.internal.ach.f fVar4 = (com.google.android.libraries.navigation.internal.ach.f) eVar.v();
        fVar4.getClass();
        lVar.f12918c = fVar4;
        lVar.f12917b |= 1;
        com.google.android.libraries.navigation.internal.ach.e eVar2 = (com.google.android.libraries.navigation.internal.ach.e) fVar.q();
        int i11 = i9 + 1;
        if (!eVar2.f15117b.G()) {
            eVar2.x();
        }
        bi biVar2 = eVar2.f15117b;
        com.google.android.libraries.navigation.internal.ach.f fVar5 = (com.google.android.libraries.navigation.internal.ach.f) biVar2;
        fVar5.f12904b |= 1;
        fVar5.f12905c = i11;
        int i12 = i10 + 1;
        if (!biVar2.G()) {
            eVar2.x();
        }
        com.google.android.libraries.navigation.internal.ach.f fVar6 = (com.google.android.libraries.navigation.internal.ach.f) eVar2.f15117b;
        fVar6.f12904b |= 2;
        fVar6.f12906d = i12;
        if (!kVar.f15117b.G()) {
            kVar.x();
        }
        com.google.android.libraries.navigation.internal.ach.l lVar2 = (com.google.android.libraries.navigation.internal.ach.l) kVar.f15117b;
        com.google.android.libraries.navigation.internal.ach.f fVar7 = (com.google.android.libraries.navigation.internal.ach.f) eVar2.v();
        fVar7.getClass();
        lVar2.f12919d = fVar7;
        lVar2.f12917b |= 2;
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        com.google.android.libraries.navigation.internal.ach.h hVar2 = (com.google.android.libraries.navigation.internal.ach.h) gVar.f15117b;
        com.google.android.libraries.navigation.internal.ach.l lVar3 = (com.google.android.libraries.navigation.internal.ach.l) kVar.v();
        lVar3.getClass();
        bz bzVar = hVar2.f12910c;
        if (!bzVar.c()) {
            hVar2.f12910c = bi.y(bzVar);
        }
        hVar2.f12910c.add(lVar3);
        final com.google.android.libraries.navigation.internal.ach.h hVar3 = (com.google.android.libraries.navigation.internal.ach.h) gVar.v();
        byte[] bArr = (byte[]) c(new br() { // from class: com.google.android.libraries.navigation.internal.fw.a
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return this.f24526a.f24529a.g(hVar3.m());
            }
        });
        if (bArr != null) {
            try {
                com.google.android.libraries.navigation.internal.adh.ar arVar = com.google.android.libraries.navigation.internal.adh.ar.f15069a;
                di diVar = di.f15213a;
                bi biVarV = bi.v(com.google.android.libraries.navigation.internal.ach.j.f12912a, bArr, 0, bArr.length, com.google.android.libraries.navigation.internal.adh.ar.f15069a);
                bi.I(biVarV);
                return ((com.google.android.libraries.navigation.internal.ach.j) biVarV).f12914b.size() > 0;
            } catch (cc e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f24528c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 454)).o();
            }
        }
        return false;
    }

    public final boolean i() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final boolean j(bw bwVar) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final /* synthetic */ boolean k() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final boolean l() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final byte[] m(bx bxVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void n(bx bxVar, String str, String str2, int i7, int i8) {
        throw new UnsupportedOperationException();
    }
}
