package com.google.android.libraries.navigation.internal.tz;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import com.google.android.libraries.navigation.internal.aco.bk;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ah extends aa<com.google.android.libraries.navigation.internal.sn.x> {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final long f37055z = TimeUnit.SECONDS.toMillis(30);
    private final com.google.android.libraries.navigation.internal.qh.h A;
    private final com.google.android.libraries.navigation.internal.hw.c B;
    private final at C;
    private final com.google.android.libraries.navigation.internal.rc.n D;
    private final com.google.android.libraries.navigation.internal.eg.h E;
    private final ag F;
    private final bl G;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f37056y;

    public ah(Context context, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rp.d dVar, com.google.android.libraries.navigation.internal.rr.h hVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.tx.m mVar, com.google.android.libraries.navigation.internal.qh.h hVar3, com.google.android.libraries.navigation.internal.hw.c cVar, at atVar, com.google.android.libraries.navigation.internal.gk.d dVar2, com.google.android.libraries.navigation.internal.sn.x xVar, com.google.android.libraries.navigation.internal.cq.a aVar, com.google.android.libraries.navigation.internal.rc.n nVar2, com.google.android.libraries.navigation.internal.eg.h hVar4) {
        super(xVar, context, eVar, dVar2, dVar, hVar, context.getResources(), bVar, nVar, hVar2, blVar, executor, mVar, f37055z, aVar);
        this.F = new ag(this);
        this.A = hVar3;
        this.B = cVar;
        this.f37056y = 0;
        this.C = atVar;
        this.G = blVar;
        this.D = nVar2;
        this.E = hVar4;
    }

    private static com.google.android.libraries.navigation.internal.ju.ab aa(cf cfVar, com.google.android.libraries.navigation.internal.sx.d dVar) {
        com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
        yVar.f27003c = cfVar;
        com.google.android.libraries.navigation.internal.yt.i iVar = (com.google.android.libraries.navigation.internal.yt.i) com.google.android.libraries.navigation.internal.yt.l.f40919a.q();
        int i7 = com.google.android.libraries.navigation.internal.yt.k.f40917c;
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.yt.l lVar = (com.google.android.libraries.navigation.internal.yt.l) iVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        lVar.f40922c = i8;
        lVar.f40921b |= 1;
        yVar.e((com.google.android.libraries.navigation.internal.yt.l) iVar.v());
        yVar.d(dVar.z());
        return yVar.a();
    }

    public final void Y() {
        this.C.a(this);
    }

    public final CharSequence[] Z(int i7) {
        int i8;
        ArrayList arrayList = new ArrayList();
        ((com.google.android.libraries.navigation.internal.sn.x) this.f37200a).f35923b.v();
        com.google.android.libraries.navigation.internal.eg.a aVar = this.E.f23892b;
        String strS = ((com.google.android.libraries.navigation.internal.sn.x) this.f37200a).f35923b.s();
        bm bmVarI = ((com.google.android.libraries.navigation.internal.sn.x) this.f37200a).f35923b.I();
        if (bmVarI != null) {
            bm bmVar = null;
            if ((bmVarI.f13467b & 1) != 0 && (i8 = bmVarI.f13468c - i7) > 0) {
                bk bkVar = (bk) bm.f13465a.q();
                bm.a aVarB = bm.a.b(bmVarI.f13469d);
                if (aVarB == null) {
                    aVarB = bm.a.REGIONAL;
                }
                if (!bkVar.f15117b.G()) {
                    bkVar.x();
                }
                bi biVar = bkVar.f15117b;
                bm bmVar2 = (bm) biVar;
                bmVar2.f13469d = aVarB.f13475e;
                bmVar2.f13467b |= 4;
                if (!biVar.G()) {
                    bkVar.x();
                }
                bm bmVar3 = (bm) bkVar.f15117b;
                bmVar3.f13467b |= 1;
                bmVar3.f13468c = i8;
                bmVar = (bm) bkVar.v();
            }
            if (bmVar != null) {
                String string = this.f37206g.getString(com.google.android.libraries.navigation.internal.qa.e.f33214b, this.B.h(bmVar));
                if (strS != null) {
                    strS = strS + "  •  " + string;
                } else {
                    strS = string;
                }
            }
        }
        if (strS != null) {
            arrayList.add(strS);
        }
        if (com.google.android.libraries.navigation.internal.jd.a.c(((com.google.android.libraries.navigation.internal.sn.x) this.f37200a).f35923b.J()).booleanValue()) {
            Resources resources = this.f37206g;
            com.google.android.libraries.navigation.internal.hw.m mVar = new com.google.android.libraries.navigation.internal.hw.m(resources);
            Spannable spannableA = mVar.a(resources.getDrawable(com.google.android.libraries.navigation.internal.je.a.f26837d), 1.0f);
            com.google.android.libraries.navigation.internal.hw.k kVarE = mVar.e(com.google.android.libraries.navigation.internal.je.b.f26839b);
            com.google.android.libraries.navigation.internal.hw.l lVar = new com.google.android.libraries.navigation.internal.hw.l(spannableA);
            lVar.f(" ");
            lVar.e(kVarE);
            arrayList.add(lVar.b());
        }
        return (CharSequence[]) arrayList.toArray(new CharSequence[0]);
    }

    @Override // com.google.android.libraries.navigation.internal.tz.aa, com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public synchronized void b() {
        super.b();
        this.D.a(this.F, this.G);
    }

    @Override // com.google.android.libraries.navigation.internal.tz.aa, com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public synchronized void c() {
        this.D.b(this.F);
        super.c();
    }

    @Override // com.google.android.libraries.navigation.internal.tz.aa
    protected final void g() {
        com.google.android.libraries.navigation.internal.sn.x xVar = (com.google.android.libraries.navigation.internal.sn.x) this.f37200a;
        if (xVar.f35924c) {
            this.f37212m = this.f37206g.getText(com.google.android.libraries.navigation.internal.je.b.f26843f);
        } else {
            com.google.android.libraries.navigation.internal.sx.d dVar = xVar.f35923b;
            String strT = dVar.t();
            if (strT != null) {
                M(com.google.android.libraries.navigation.internal.jd.a.b(com.google.android.libraries.navigation.internal.jd.a.d(strT), this.A, new com.google.android.libraries.navigation.internal.qi.g() { // from class: com.google.android.libraries.navigation.internal.tz.af
                    @Override // com.google.android.libraries.navigation.internal.qi.g
                    public final void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
                        ah ahVar = this.f37053a;
                        ahVar.M(com.google.android.libraries.navigation.internal.jd.a.a(kVar));
                        ahVar.Y();
                    }
                }));
            }
            this.f37212m = dVar.p();
            Q(Z(this.f37056y));
        }
        com.google.android.libraries.navigation.internal.sx.d dVar2 = xVar.f35923b;
        this.f37216q = aa(com.google.android.libraries.navigation.internal.adz.i.D, dVar2);
        m mVarX = X();
        mVarX.f37177f = aa(com.google.android.libraries.navigation.internal.adz.i.G, dVar2);
        J(mVarX.a());
    }
}
