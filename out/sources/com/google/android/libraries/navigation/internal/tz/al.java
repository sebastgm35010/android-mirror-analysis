package com.google.android.libraries.navigation.internal.tz;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.eq;
import com.google.android.libraries.navigation.internal.aco.iu;
import com.google.android.libraries.navigation.internal.aco.jb;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.aef.ez;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Collections;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class al extends y<com.google.android.libraries.navigation.internal.sn.y> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ua.d.a f37077x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final je f37078y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rp.k f37079z;

    public al(Context context, com.google.android.libraries.navigation.internal.sn.y yVar, com.google.android.libraries.navigation.internal.ua.d.a aVar, long j7, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.rp.d dVar2, com.google.android.libraries.navigation.internal.rr.h hVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, com.google.android.libraries.navigation.internal.bq.d dVar3, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.tx.m mVar, com.google.android.libraries.navigation.internal.rp.k kVar, com.google.android.libraries.navigation.internal.cq.a aVar2) {
        super(yVar, context, eVar, dVar, dVar2, hVar, context.getResources(), bVar, nVar, hVar2, blVar, executor, j7, aVar2);
        this.f37077x = aVar;
        je jeVar = yVar.f35926a;
        ar.r(jeVar, "trafficReportPrompt");
        this.f37078y = jeVar;
        this.f37079z = kVar;
        m mVarX = X();
        com.google.android.libraries.navigation.internal.ju.y yVar2 = new com.google.android.libraries.navigation.internal.ju.y();
        yVar2.f27002b = jeVar.f14245d;
        yVar2.d(jeVar.f14244c);
        yVar2.f27003c = com.google.android.libraries.navigation.internal.adz.i.L;
        mVarX.f37177f = yVar2.a();
        J(mVarX.a());
        com.google.android.libraries.navigation.internal.bu.o oVar = new com.google.android.libraries.navigation.internal.bu.o();
        oVar.f21257a = context;
        int iA = aVar.a();
        if (iA != -1) {
            oVar.f21261e = this.f37206g.getString(com.google.android.libraries.navigation.internal.ef.h.bm, com.google.android.libraries.navigation.internal.hw.t.a(context, ((long) iA) + (bVar.g().toEpochMilli() / 1000)));
        }
        com.google.android.libraries.navigation.internal.bu.p pVar = new com.google.android.libraries.navigation.internal.bu.p(oVar);
        oVar.a();
        com.google.android.libraries.navigation.internal.bu.p pVar2 = new com.google.android.libraries.navigation.internal.bu.p(oVar);
        ej ejVar = jeVar.f14250i;
        ejVar = ejVar == null ? ej.f13728a : ejVar;
        this.f37212m = pVar.a(ejVar.f13742n);
        CharSequence charSequenceA = pVar.a(ejVar.f13744p);
        if (!(ejVar.f13731c == 23 ? (eq) ejVar.f13732d : eq.f13782a).f13784b) {
            CharSequence charSequenceA2 = pVar2.a(ejVar.f13744p);
            Q(charSequenceA);
            R(charSequenceA2);
            TextUtils.isEmpty(pVar.a(ejVar.f13745q).toString());
        }
        this.f37214o = charSequenceA;
        ak.c(jeVar, dVar3, this);
        com.google.android.libraries.navigation.internal.ju.y yVar3 = new com.google.android.libraries.navigation.internal.ju.y();
        yVar3.f27002b = jeVar.f14245d;
        yVar3.d(jeVar.f14244c);
        yVar3.f27005e = ez.DIRECTIONS;
        yVar3.f27003c = com.google.android.libraries.navigation.internal.adz.i.I;
        this.f37216q = yVar3.a();
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y
    protected final com.google.android.libraries.navigation.internal.rs.d a() {
        if (!e() || this.f37079z.a() != com.google.android.libraries.navigation.internal.rp.l.MINIMAL) {
            je jeVar = this.f37078y;
            com.google.android.libraries.navigation.internal.ua.d.a aVar = this.f37077x;
            return ak.b(jeVar, aVar.a(), null, this.f37205f);
        }
        je jeVar2 = this.f37078y;
        com.google.android.libraries.navigation.internal.ua.d.a aVar2 = this.f37077x;
        com.google.android.libraries.navigation.internal.rr.h hVar = this.f37205f;
        int iA = aVar2.a();
        int i7 = ak.f37074a;
        jb jbVarB = jb.b(jeVar2.f14246e);
        if (jbVarB == null) {
            jbVarB = jb.DEFAULT_NONE;
        }
        return hVar.c(ak.a(jbVarB), Collections.emptyList(), iA, null);
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y
    protected final void d() {
        com.google.android.libraries.navigation.internal.jp.g gVarC = this.f37209j.c();
        com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
        je jeVar = this.f37078y;
        yVar.f27002b = jeVar.f14245d;
        yVar.d(jeVar.f14244c);
        yVar.f27005e = ez.DIRECTIONS;
        yVar.f27003c = com.google.android.libraries.navigation.internal.adz.i.R;
        gVarC.b(yVar.a());
    }

    public boolean e() {
        int iA = iu.a(this.f37078y.f14253l);
        if (iA == 0) {
            iA = iu.f14203a;
        }
        return iA == iu.f14205c;
    }
}
