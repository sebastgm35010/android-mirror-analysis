package com.google.android.libraries.navigation.internal.fw;

import com.google.android.libraries.geo.mapcore.api.model.ax;
import com.google.android.libraries.geo.mapcore.api.model.az;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.acg.au;
import com.google.android.libraries.navigation.internal.acg.av;
import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.ps.cd;
import com.google.android.libraries.navigation.internal.ps.ce;
import com.google.android.libraries.navigation.internal.py.ab;
import com.google.android.libraries.navigation.internal.py.ad;
import com.google.android.libraries.navigation.internal.py.v;
import com.google.android.libraries.navigation.internal.qd.aa;
import com.google.android.libraries.navigation.internal.qd.bs;
import com.google.android.libraries.navigation.internal.qd.bt;
import com.google.android.libraries.navigation.internal.qd.cg;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends aa implements d, q {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f24532q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f24533r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final c f24534s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ad f24535t;

    class a implements com.google.android.libraries.navigation.internal.qe.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.ye.j f24536a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.fw.e$a");

        @Override // com.google.android.libraries.navigation.internal.qe.f
        public final ce a(com.google.android.libraries.navigation.internal.dv.s sVar, an anVar, bx bxVar, byte[] bArr, az azVar) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
            unsupportedOperationException.fillInStackTrace();
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f24536a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(unsupportedOperationException)).F((char) 455)).o();
            return new com.google.android.libraries.navigation.internal.ps.q(cd.UNEXPECTED_EXCEPTION, com.google.android.libraries.navigation.internal.ya.a.f39427a);
        }

        @Override // com.google.android.libraries.navigation.internal.qe.f
        public final boolean b(byte[] bArr) {
            throw new UnsupportedOperationException();
        }
    }

    public e(int i7, com.google.android.libraries.navigation.internal.qd.cd cdVar, b bVar, c cVar, v vVar, ad adVar, ba baVar, com.google.android.libraries.navigation.internal.kc.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, Runnable runnable, com.google.android.libraries.navigation.internal.mb.b bVar2, bl blVar, bl blVar2, bt btVar) {
        ax axVar = new ax(baVar);
        an anVar = d.F;
        super(axVar.a(anVar), ca.f32604g, cdVar, new a(), null, vVar, baVar, aVar, aVar2, runnable, bVar2, blVar, blVar2, i7, btVar, new cg(bVar2, anVar));
        this.f24532q = i7;
        this.f24533r = bVar;
        this.f24534s = cVar;
        this.f24535t = adVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.aa
    protected final bw b(bs bsVar, ab abVar, com.google.android.libraries.navigation.internal.hp.a aVar) throws IOException {
        int i7;
        if (abVar.f32967e == au.f12651a) {
            av avVar = abVar.f32963a;
            int i8 = this.f24532q;
            if ((avVar.f12662b & 128) != 0 && (i7 = avVar.f12666f) != i8) {
                i8 = i7;
            }
            byte[] bArrB = avVar.f12664d.B();
            if (i8 != this.f24532q) {
                n(com.google.android.libraries.navigation.internal.kd.q.aa, bsVar);
                this.f24534s.c(this.f24532q);
            }
            this.f24534s.b(i8);
            if (bArrB != null) {
                b bVar = this.f24533r;
                com.google.android.libraries.navigation.internal.dv.r rVar = (com.google.android.libraries.navigation.internal.dv.r) com.google.android.libraries.navigation.internal.dv.s.f23223a.q();
                if (!rVar.f15117b.G()) {
                    rVar.x();
                }
                com.google.android.libraries.navigation.internal.dv.s sVar = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
                sVar.f23225b |= 256;
                sVar.f23234k = i8;
                bVar.o((com.google.android.libraries.navigation.internal.dv.s) rVar.v(), bArrB, aVar);
            }
            bsVar.l();
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.aa
    protected final bw c(com.google.android.libraries.navigation.internal.qe.g gVar, bx bxVar, bs bsVar) {
        if (gVar.h(bxVar)) {
            return gVar.b(bxVar);
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.aa
    protected final void d(bs bsVar) {
        this.f24535t.c(!this.f24533r.i());
        super.d(bsVar);
    }

    @Override // com.google.android.libraries.navigation.internal.qd.aa
    protected final void e(bs bsVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        super.e(bsVar, oVar);
        if (oVar.equals(com.google.android.libraries.navigation.internal.gs.o.f25225m)) {
            this.f24534s.c(this.f24532q);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.fw.q
    public final void f(bx bxVar) {
        g(bxVar, null, com.google.android.libraries.navigation.internal.qk.b.b());
    }

    @Override // com.google.android.libraries.navigation.internal.qd.aa, com.google.android.libraries.navigation.internal.qe.k
    public final void g(bx bxVar, com.google.android.libraries.navigation.internal.qe.i iVar, com.google.android.libraries.navigation.internal.acd.j jVar) {
        int i7 = this.f24532q;
        if (i7 == d.E || i7 != this.f24534s.a()) {
            i(bxVar, iVar, false);
        } else {
            super.g(bxVar, iVar, jVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qd.aa, com.google.android.libraries.navigation.internal.gb.p
    public final void h(float f7) {
    }
}
