package com.google.android.libraries.navigation.internal.tz;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.aco.kn;
import com.google.android.libraries.navigation.internal.aef.ez;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class b extends e<com.google.android.libraries.navigation.internal.sn.b> {
    private final boolean A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ua.d.a f37106x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.an f37107y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.au.k f37108z;

    public b(Context context, com.google.android.libraries.navigation.internal.sn.b bVar, com.google.android.libraries.navigation.internal.ua.d.a aVar, long j7, com.google.android.libraries.navigation.internal.ya.an<com.google.android.libraries.navigation.internal.to.d> anVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rp.d dVar, com.google.android.libraries.navigation.internal.rr.h hVar, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.gk.d dVar2, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, com.google.android.libraries.navigation.internal.au.k kVar, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.tx.m mVar, com.google.android.libraries.navigation.internal.bq.d dVar3, com.google.android.libraries.navigation.internal.cq.a aVar2, com.google.android.libraries.navigation.internal.hi.d dVar4) {
        super(bVar, context, eVar, dVar2, dVar, hVar, context.getResources(), bVar2, nVar, hVar2, blVar, executor, mVar, j7, aVar2);
        this.f37106x = aVar;
        this.f37107y = anVar;
        this.f37108z = kVar;
        boolean zX = dVar4.x(com.google.android.libraries.navigation.internal.hi.y.cf, false);
        this.A = zX;
        com.google.android.libraries.navigation.internal.l.a aVarA = com.google.android.libraries.navigation.internal.m.b.a(context);
        com.google.android.libraries.navigation.internal.bu.o oVar = new com.google.android.libraries.navigation.internal.bu.o();
        oVar.f21258b = dVar3;
        oVar.f21263g = aVarA;
        oVar.f21257a = this.f37201b;
        com.google.android.libraries.navigation.internal.bu.p pVar = new com.google.android.libraries.navigation.internal.bu.p(oVar);
        oVar.a();
        com.google.android.libraries.navigation.internal.bu.p pVar2 = new com.google.android.libraries.navigation.internal.bu.p(oVar);
        je jeVar = ((com.google.android.libraries.navigation.internal.sn.b) this.f37200a).f35844a.f14384e;
        jeVar = jeVar == null ? je.f14241a : jeVar;
        ej ejVar = jeVar.f14250i;
        ejVar = ejVar == null ? ej.f13728a : ejVar;
        this.f37212m = pVar.a(ejVar.f13742n);
        CharSequence charSequenceA = pVar.a(ejVar.f13744p);
        Q(charSequenceA);
        R(pVar2.a(ejVar.f13744p));
        TextUtils.isEmpty(pVar.a(ejVar.f13745q).toString());
        this.f37214o = charSequenceA;
        ak.c(jeVar, dVar3, this);
        com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
        yVar.f27002b = jeVar.f14245d;
        yVar.d(jeVar.f14244c);
        yVar.f27005e = ez.DIRECTIONS;
        yVar.f27003c = com.google.android.libraries.navigation.internal.adz.i.N;
        this.f37216q = yVar.a();
        if (zX) {
            com.google.android.libraries.navigation.internal.ua.d.b bVarZ = Z(true);
            com.google.android.libraries.navigation.internal.ua.d.b bVarY = Y(false, false);
            J(bVarZ);
            g(bVarY);
            return;
        }
        int iA = kn.a(((com.google.android.libraries.navigation.internal.sn.b) this.f37200a).f35844a.f14383d);
        iA = iA == 0 ? kn.f14375a : iA;
        if (iA == 0) {
            throw null;
        }
        if (iA == 1) {
            com.google.android.libraries.navigation.internal.ua.d.b bVarZ2 = Z(true);
            com.google.android.libraries.navigation.internal.ua.d.b bVarY2 = Y(false, false);
            J(bVarZ2);
            g(bVarY2);
            return;
        }
        if (iA != 2) {
            if (iA != 3) {
                return;
            }
            g(Y(true, true));
        } else {
            com.google.android.libraries.navigation.internal.ua.d.b bVarZ3 = Z(false);
            com.google.android.libraries.navigation.internal.ua.d.b bVarY3 = Y(true, false);
            J(bVarZ3);
            g(bVarY3);
        }
    }

    private final com.google.android.libraries.navigation.internal.ua.d.b Y(boolean z6, boolean z7) {
        m mVarM = m(z6);
        mVarM.f37180i = true;
        mVarM.f37174c = com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.bd);
        mVarM.f37175d = com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.bb);
        mVarM.f37176e = com.google.android.libraries.navigation.internal.ua.d.b.a.ACCEPT;
        mVarM.f37183l = new a(this, true);
        com.google.android.libraries.navigation.internal.ju.ab abVarJ = j();
        if (z7) {
            com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
            yVar.f27002b = abVarJ.f26945e;
            yVar.f27003c = com.google.android.libraries.navigation.internal.adz.i.J;
            mVarM.f37177f = yVar.a();
            com.google.android.libraries.navigation.internal.ju.y yVar2 = new com.google.android.libraries.navigation.internal.ju.y();
            yVar2.f27002b = abVarJ.f26945e;
            yVar2.f27003c = com.google.android.libraries.navigation.internal.adz.i.O;
            mVarM.f37178g = yVar2.a();
        } else {
            com.google.android.libraries.navigation.internal.ju.y yVar3 = new com.google.android.libraries.navigation.internal.ju.y();
            yVar3.f27002b = abVarJ.f26945e;
            yVar3.f27003c = com.google.android.libraries.navigation.internal.adz.i.K;
            mVarM.f37177f = yVar3.a();
            com.google.android.libraries.navigation.internal.ju.y yVar4 = new com.google.android.libraries.navigation.internal.ju.y();
            yVar4.f27002b = abVarJ.f26945e;
            yVar4.f27003c = com.google.android.libraries.navigation.internal.adz.i.P;
            mVarM.f37178g = yVar4.a();
        }
        if (z6) {
            mVarM.f37179h = true;
        }
        return mVarM.a();
    }

    private final com.google.android.libraries.navigation.internal.ua.d.b Z(boolean z6) {
        m mVarM = m(z6);
        mVarM.f37174c = com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.bc);
        mVarM.f37176e = com.google.android.libraries.navigation.internal.ua.d.b.a.DISMISS;
        mVarM.f37183l = new a(this, false);
        com.google.android.libraries.navigation.internal.ju.ab abVarJ = j();
        com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
        yVar.f27002b = abVarJ.f26945e;
        yVar.f27003c = com.google.android.libraries.navigation.internal.adz.i.M;
        mVarM.f37177f = yVar.a();
        com.google.android.libraries.navigation.internal.ju.y yVar2 = new com.google.android.libraries.navigation.internal.ju.y();
        yVar2.f27002b = abVarJ.f26945e;
        yVar2.f27003c = com.google.android.libraries.navigation.internal.adz.i.Q;
        mVarM.f37178g = yVar2.a();
        return mVarM.a();
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y
    protected final com.google.android.libraries.navigation.internal.rs.d a() {
        String string;
        com.google.android.libraries.navigation.internal.sn.s sVar = this.f37200a;
        je jeVar = ((com.google.android.libraries.navigation.internal.sn.b) sVar).f35844a.f14384e;
        if (jeVar == null) {
            jeVar = je.f14241a;
        }
        int iA = this.f37106x.a();
        int iA2 = kn.a(((com.google.android.libraries.navigation.internal.sn.b) sVar).f35844a.f14383d);
        if (iA2 == 0) {
            iA2 = kn.f14375a;
        }
        if (this.f37108z.a().a()) {
            string = "";
        } else {
            if (iA2 == 0) {
                throw null;
            }
            if (iA2 == 1) {
                Resources resources = this.f37206g;
                string = resources.getString(com.google.android.libraries.navigation.internal.ef.h.be, resources.getString(com.google.android.libraries.navigation.internal.ef.h.bd));
            } else if (iA2 != 2) {
                string = null;
            } else {
                Resources resources2 = this.f37206g;
                string = resources2.getString(com.google.android.libraries.navigation.internal.ef.h.bf, resources2.getString(com.google.android.libraries.navigation.internal.ef.h.bc));
            }
        }
        return ak.b(jeVar, iA, string, this.f37205f);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public void b() {
        bb bbVar;
        be beVar;
        bb bbVar2;
        com.google.android.libraries.navigation.internal.bw.e eVar;
        super.b();
        if (this.f37107y.g()) {
            com.google.android.libraries.navigation.internal.sn.b bVar = (com.google.android.libraries.navigation.internal.sn.b) this.f37200a;
            be beVarI = be.i(0, bVar.f35845b, bVar.g());
            com.google.android.libraries.navigation.internal.ej.a aVar = new com.google.android.libraries.navigation.internal.ej.a();
            aVar.a(bb.SHOW_ALL);
            com.google.android.libraries.navigation.internal.bw.e eVar2 = com.google.android.libraries.navigation.internal.bw.e.FIRST_DESTINATION;
            Objects.requireNonNull(eVar2);
            aVar.f23948c = eVar2;
            com.google.android.libraries.navigation.internal.ya.a aVar2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
            Objects.requireNonNull(aVar2);
            aVar.f23949d = aVar2;
            Objects.requireNonNull(aVar2);
            aVar.f23951f = aVar2;
            byte b7 = aVar.f23953h;
            aVar.f23950e = true;
            aVar.f23953h = (byte) (b7 | 31);
            Objects.requireNonNull(aVar2);
            aVar.f23952g = aVar2;
            Objects.requireNonNull(beVarI);
            aVar.f23946a = beVarI;
            com.google.android.libraries.navigation.internal.acv.ad adVarB = com.google.android.libraries.navigation.internal.acv.ad.b(((com.google.android.libraries.navigation.internal.sn.b) this.f37200a).f35844a.f14382c);
            if (adVarB == null) {
                adVarB = com.google.android.libraries.navigation.internal.acv.ad.REROUTE_TYPE_BETTER_ETA;
            }
            int iOrdinal = adVarB.ordinal();
            if (iOrdinal == 1) {
                bbVar = bb.SHOW_AS_NEW_CLOSED;
            } else if (iOrdinal == 2) {
                bbVar = bb.SHOW_AS_NEW_CURRENT;
            } else if (iOrdinal != 3) {
                bbVar = bb.SHOW_AS_CURRENT_FASTER;
            } else {
                bbVar = bb.SHOW_AS_NEW_CLOSED;
            }
            aVar.a(bbVar);
            if (aVar.f23953h != 31 || (beVar = aVar.f23946a) == null || (bbVar2 = aVar.f23947b) == null || (eVar = aVar.f23948c) == null) {
                throw new IllegalStateException();
            }
            ((com.google.android.libraries.navigation.internal.to.d) this.f37107y.c()).k(new com.google.android.libraries.navigation.internal.ej.b(beVar, bbVar2, eVar, aVar.f23949d, aVar.f23950e, aVar.f23951f, aVar.f23952g));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public void c() {
        if (this.f37107y.g()) {
            ((com.google.android.libraries.navigation.internal.to.d) this.f37107y.c()).k(null);
        }
        super.c();
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y
    protected final void d() {
        com.google.android.libraries.navigation.internal.jp.g gVarC = this.f37209j.c();
        com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
        yVar.f27002b = j().f26945e;
        yVar.f27005e = ez.DIRECTIONS;
        yVar.f27003c = com.google.android.libraries.navigation.internal.adz.i.f15871b;
        gVarC.b(yVar.a());
    }
}
