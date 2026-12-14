package com.google.android.libraries.navigation.internal.qg;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aeg.ah;
import com.google.android.libraries.navigation.internal.aeg.ai;
import com.google.android.libraries.navigation.internal.kd.ao;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.bj;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class s implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w f33651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qi.k f33653c;

    public s(w wVar, String str, com.google.android.libraries.navigation.internal.qi.k kVar) {
        this.f33651a = wVar;
        this.f33652b = str;
        this.f33653c = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        if (am.a(oVar, com.google.android.libraries.navigation.internal.gs.o.f25214b)) {
            this.f33653c.n(2);
        } else {
            this.f33653c.n(1);
        }
        this.f33653c.i(false);
        this.f33653c.h();
        com.google.android.libraries.navigation.internal.gs.n nVar = iVar.f25157b;
        ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.b) this.f33651a.f33669c.a()).a(com.google.android.libraries.navigation.internal.kd.q.ay)).a(nVar.f25211c - nVar.f25210b);
        ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f33651a.f33669c.a()).a(com.google.android.libraries.navigation.internal.kd.q.az)).b(oVar.e().f27465y);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        com.google.android.libraries.navigation.internal.gv.f fVar = (com.google.android.libraries.navigation.internal.gv.f) obj;
        ah ahVar = (ah) ai.f17704a.q();
        if (!ahVar.f15117b.G()) {
            ahVar.x();
        }
        bi biVar = ahVar.f15117b;
        ai aiVar = (ai) biVar;
        aiVar.f17706b |= 4;
        aiVar.f17709e = 0L;
        if (!biVar.G()) {
            ahVar.x();
        }
        bi biVar2 = ahVar.f15117b;
        ai aiVar2 = (ai) biVar2;
        aiVar2.f17706b |= 2;
        aiVar2.f17708d = 200;
        String str = this.f33652b;
        if (!biVar2.G()) {
            ahVar.x();
        }
        ai aiVar3 = (ai) ahVar.f15117b;
        str.getClass();
        aiVar3.f17706b |= 1;
        aiVar3.f17707c = str;
        com.google.android.libraries.navigation.internal.adh.x xVar = fVar.f25276c;
        if (!ahVar.f15117b.G()) {
            ahVar.x();
        }
        ai aiVar4 = (ai) ahVar.f15117b;
        xVar.getClass();
        aiVar4.f17706b |= 8;
        aiVar4.f17710f = xVar;
        String str2 = fVar.f25277d;
        if ((fVar.f25275b & 2) != 0 && !str2.isEmpty()) {
            List listI = bj.b(';').i(str2);
            if (!listI.isEmpty()) {
                String str3 = (String) listI.get(0);
                if (!ahVar.f15117b.G()) {
                    ahVar.x();
                }
                ai aiVar5 = (ai) ahVar.f15117b;
                str3.getClass();
                aiVar5.f17706b |= 16;
                aiVar5.f17711g = str3;
            }
        }
        final ai aiVar6 = (ai) ahVar.v();
        synchronized (this.f33653c) {
            try {
                boolean zQ = this.f33653c.q(aiVar6);
                if (this.f33651a.f33679m != null && zQ && this.f33653c.f33736c) {
                    this.f33651a.f33673g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qg.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            s sVar = this.f33649a;
                            if (sVar.f33651a.f33679m != null) {
                                sVar.f33651a.f33679m.a(aiVar6);
                            }
                        }
                    });
                }
                this.f33653c.i(false);
                this.f33653c.h();
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.libraries.navigation.internal.gs.n nVar = iVar.f25157b;
        ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.b) this.f33651a.f33669c.a()).a(com.google.android.libraries.navigation.internal.kd.q.ay)).a(nVar.f25211c - nVar.f25210b);
        ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f33651a.f33669c.a()).a(com.google.android.libraries.navigation.internal.kd.q.az)).b(ao.SUCCESS.f27465y);
    }
}
