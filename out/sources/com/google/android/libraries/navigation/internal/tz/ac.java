package com.google.android.libraries.navigation.internal.tz;

import android.annotation.SuppressLint;
import android.content.Context;
import com.google.android.libraries.navigation.internal.aco.es;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.ez;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Executor;
import javax.jmdns.impl.constants.DNSConstants;

/* JADX INFO: loaded from: classes4.dex */
public class ac extends y<com.google.android.libraries.navigation.internal.sn.w> {
    public ac(Context context, com.google.android.libraries.navigation.internal.sn.w wVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.rp.d dVar2, com.google.android.libraries.navigation.internal.rr.h hVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.tx.m mVar, com.google.android.libraries.navigation.internal.cq.a aVar) {
        super(wVar, context, eVar, dVar, dVar2, hVar, context.getResources(), bVar, nVar, hVar2, blVar, executor, DNSConstants.SERVICE_INFO_TIMEOUT, aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y
    @SuppressLint({"ClientParametersUsage"})
    protected final com.google.android.libraries.navigation.internal.rs.d a() {
        if (this.f37203d.b().B().f16673d && ((com.google.android.libraries.navigation.internal.sx.b) ((com.google.android.libraries.navigation.internal.sn.w) this.f37200a).f35922a).D == es.f13788b) {
            return new com.google.android.libraries.navigation.internal.rs.d(com.google.android.libraries.navigation.internal.rs.c.PREROLL_SOUND_ONLY, null, "", null, null, com.google.android.libraries.navigation.internal.ef.g.f23828i);
        }
        com.google.android.libraries.navigation.internal.rr.h hVar = this.f37205f;
        com.google.android.libraries.navigation.internal.sn.s sVar = this.f37200a;
        int i7 = com.google.android.libraries.navigation.internal.ef.g.f23828i;
        com.google.android.libraries.navigation.internal.ht.b bVarE = ((com.google.android.libraries.navigation.internal.sn.w) sVar).f35922a.e();
        com.google.android.libraries.navigation.internal.aco.n nVar = com.google.android.libraries.navigation.internal.aco.n.f14512a;
        com.google.android.libraries.navigation.internal.aco.n nVar2 = (com.google.android.libraries.navigation.internal.aco.n) com.google.android.libraries.navigation.internal.ht.b.e(bVarE, (dg) nVar.H(7), nVar);
        ar.q(nVar2);
        return hVar.c(i7, er.q(nVar2), -1, null);
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public void b() {
        super.b();
        com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
        com.google.android.libraries.navigation.internal.sx.b bVar = (com.google.android.libraries.navigation.internal.sx.b) ((com.google.android.libraries.navigation.internal.sn.w) this.f37200a).f35922a;
        yVar.f27002b = bVar.f36225j;
        yVar.d(bVar.f36226k);
        yVar.f27005e = ez.DIRECTIONS;
        yVar.f27003c = com.google.android.libraries.navigation.internal.adz.i.f15873d;
        this.f37216q = yVar.a();
    }
}
