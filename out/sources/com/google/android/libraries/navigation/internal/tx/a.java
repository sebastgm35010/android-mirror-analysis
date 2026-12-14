package com.google.android.libraries.navigation.internal.tx;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aco.kn;
import com.google.android.libraries.navigation.internal.sn.s;
import com.google.android.libraries.navigation.internal.sn.w;
import com.google.android.libraries.navigation.internal.sn.y;
import com.google.android.libraries.navigation.internal.tz.ac;
import com.google.android.libraries.navigation.internal.tz.ad;
import com.google.android.libraries.navigation.internal.tz.al;
import com.google.android.libraries.navigation.internal.tz.am;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import javax.jmdns.impl.constants.DNSConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f36961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final am f36962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ad f36963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tz.c f36964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final an f36965e;

    public a(com.google.android.libraries.navigation.internal.gk.d dVar, am amVar, ad adVar, com.google.android.libraries.navigation.internal.tz.c cVar, an anVar) {
        this.f36961a = dVar;
        this.f36962b = amVar;
        this.f36963c = adVar;
        this.f36964d = cVar;
        this.f36965e = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.tx.l
    public final com.google.android.libraries.navigation.internal.ua.d a(Context context, s sVar, com.google.android.libraries.navigation.internal.ua.d.a aVar, boolean z6) {
        boolean z7 = sVar instanceof y;
        long millis = DNSConstants.SERVICE_INFO_TIMEOUT;
        if (z7) {
            am amVar = this.f36962b;
            y yVar = (y) sVar;
            if (true == z6) {
                millis = 30000;
            }
            long j7 = millis;
            context.getClass();
            com.google.android.libraries.navigation.internal.ir.e eVar = (com.google.android.libraries.navigation.internal.ir.e) amVar.f37080a.a();
            eVar.getClass();
            com.google.android.libraries.navigation.internal.gk.d dVar = (com.google.android.libraries.navigation.internal.gk.d) amVar.f37081b.a();
            dVar.getClass();
            com.google.android.libraries.navigation.internal.rp.d dVar2 = (com.google.android.libraries.navigation.internal.rp.d) amVar.f37082c.a();
            dVar2.getClass();
            com.google.android.libraries.navigation.internal.rr.h hVar = (com.google.android.libraries.navigation.internal.rr.h) amVar.f37083d.a();
            hVar.getClass();
            com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) amVar.f37084e.a();
            bVar.getClass();
            com.google.android.libraries.navigation.internal.jp.n nVar = (com.google.android.libraries.navigation.internal.jp.n) amVar.f37085f.a();
            nVar.getClass();
            com.google.android.libraries.navigation.internal.jp.h hVar2 = (com.google.android.libraries.navigation.internal.jp.h) amVar.f37086g.a();
            hVar2.getClass();
            com.google.android.libraries.navigation.internal.bq.d dVar3 = (com.google.android.libraries.navigation.internal.bq.d) amVar.f37087h.a();
            dVar3.getClass();
            bl blVar = (bl) amVar.f37088i.a();
            blVar.getClass();
            Executor executor = (Executor) amVar.f37089j.a();
            executor.getClass();
            m mVar = (m) amVar.f37090k.a();
            mVar.getClass();
            com.google.android.libraries.navigation.internal.rp.k kVar = (com.google.android.libraries.navigation.internal.rp.k) amVar.f37091l.a();
            kVar.getClass();
            com.google.android.libraries.navigation.internal.cq.a aVar2 = (com.google.android.libraries.navigation.internal.cq.a) amVar.f37092m.a();
            aVar2.getClass();
            return new al(context, yVar, aVar, j7, eVar, dVar, dVar2, hVar, bVar, nVar, hVar2, dVar3, blVar, executor, mVar, kVar, aVar2);
        }
        if (sVar instanceof w) {
            ad adVar = this.f36963c;
            context.getClass();
            com.google.android.libraries.navigation.internal.ir.e eVar2 = (com.google.android.libraries.navigation.internal.ir.e) adVar.f37031a.a();
            eVar2.getClass();
            com.google.android.libraries.navigation.internal.gk.d dVar4 = (com.google.android.libraries.navigation.internal.gk.d) adVar.f37032b.a();
            dVar4.getClass();
            com.google.android.libraries.navigation.internal.rp.d dVar5 = (com.google.android.libraries.navigation.internal.rp.d) adVar.f37033c.a();
            dVar5.getClass();
            com.google.android.libraries.navigation.internal.rr.h hVar3 = (com.google.android.libraries.navigation.internal.rr.h) adVar.f37034d.a();
            hVar3.getClass();
            com.google.android.libraries.navigation.internal.mb.b bVar2 = (com.google.android.libraries.navigation.internal.mb.b) adVar.f37035e.a();
            bVar2.getClass();
            com.google.android.libraries.navigation.internal.jp.n nVar2 = (com.google.android.libraries.navigation.internal.jp.n) adVar.f37036f.a();
            nVar2.getClass();
            com.google.android.libraries.navigation.internal.jp.h hVar4 = (com.google.android.libraries.navigation.internal.jp.h) adVar.f37037g.a();
            hVar4.getClass();
            bl blVar2 = (bl) adVar.f37038h.a();
            blVar2.getClass();
            Executor executor2 = (Executor) adVar.f37039i.a();
            executor2.getClass();
            m mVar2 = (m) adVar.f37040j.a();
            mVar2.getClass();
            com.google.android.libraries.navigation.internal.cq.a aVar3 = (com.google.android.libraries.navigation.internal.cq.a) adVar.f37041k.a();
            aVar3.getClass();
            return new ac(context, (w) sVar, eVar2, dVar4, dVar5, hVar3, bVar2, nVar2, hVar4, blVar2, executor2, mVar2, aVar3);
        }
        if (!(sVar instanceof com.google.android.libraries.navigation.internal.sn.b)) {
            return null;
        }
        com.google.android.libraries.navigation.internal.tz.c cVar = this.f36964d;
        com.google.android.libraries.navigation.internal.sn.b bVar3 = (com.google.android.libraries.navigation.internal.sn.b) sVar;
        int iA = kn.a(bVar3.f35844a.f14383d);
        if (iA == 0) {
            iA = kn.f14375a;
        }
        if (iA != kn.f14377c) {
            millis = TimeUnit.SECONDS.toMillis(this.f36961a.b().b());
        }
        long j8 = millis;
        an anVar = this.f36965e;
        context.getClass();
        anVar.getClass();
        com.google.android.libraries.navigation.internal.ir.e eVar3 = (com.google.android.libraries.navigation.internal.ir.e) cVar.f37109a.a();
        eVar3.getClass();
        com.google.android.libraries.navigation.internal.rp.d dVar6 = (com.google.android.libraries.navigation.internal.rp.d) cVar.f37110b.a();
        dVar6.getClass();
        com.google.android.libraries.navigation.internal.rr.h hVar5 = (com.google.android.libraries.navigation.internal.rr.h) cVar.f37111c.a();
        hVar5.getClass();
        com.google.android.libraries.navigation.internal.mb.b bVar4 = (com.google.android.libraries.navigation.internal.mb.b) cVar.f37112d.a();
        bVar4.getClass();
        com.google.android.libraries.navigation.internal.gk.d dVar7 = (com.google.android.libraries.navigation.internal.gk.d) cVar.f37113e.a();
        dVar7.getClass();
        com.google.android.libraries.navigation.internal.jp.n nVar3 = (com.google.android.libraries.navigation.internal.jp.n) cVar.f37114f.a();
        nVar3.getClass();
        com.google.android.libraries.navigation.internal.jp.h hVar6 = (com.google.android.libraries.navigation.internal.jp.h) cVar.f37115g.a();
        hVar6.getClass();
        com.google.android.libraries.navigation.internal.au.k kVar2 = (com.google.android.libraries.navigation.internal.au.k) cVar.f37116h.a();
        kVar2.getClass();
        bl blVar3 = (bl) cVar.f37117i.a();
        blVar3.getClass();
        Executor executor3 = (Executor) cVar.f37118j.a();
        executor3.getClass();
        m mVar3 = (m) cVar.f37119k.a();
        mVar3.getClass();
        com.google.android.libraries.navigation.internal.bq.d dVar8 = (com.google.android.libraries.navigation.internal.bq.d) cVar.f37120l.a();
        dVar8.getClass();
        com.google.android.libraries.navigation.internal.cq.a aVar4 = (com.google.android.libraries.navigation.internal.cq.a) cVar.f37121m.a();
        aVar4.getClass();
        com.google.android.libraries.navigation.internal.hi.d dVar9 = (com.google.android.libraries.navigation.internal.hi.d) cVar.f37122n.a();
        dVar9.getClass();
        return new com.google.android.libraries.navigation.internal.tz.b(context, bVar3, aVar, j8, anVar, eVar3, dVar6, hVar5, bVar4, dVar7, nVar3, hVar6, kVar2, blVar3, executor3, mVar3, dVar8, aVar4, dVar9);
    }
}
