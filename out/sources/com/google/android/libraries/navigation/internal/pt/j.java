package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class j implements com.google.android.libraries.navigation.internal.nu.ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f32875a;

    public j(k kVar) {
        this.f32875a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ac
    public final void a(com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        boolean z6;
        boolean z7;
        j jVar = this;
        com.google.android.libraries.navigation.internal.qj.c.f33754e.f();
        synchronized (jVar.f32875a.f32881f.f32893c) {
            jVar.f32875a.f32879d.clear();
            k kVar = jVar.f32875a;
            kVar.f32879d.addAll(kVar.f32881f.f32894d.entrySet());
        }
        ev evVarH = ez.h(jVar.f32875a.f32879d.size());
        Iterator it = jVar.f32875a.f32879d.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.nu.n nVar = (com.google.android.libraries.navigation.internal.nu.n) ((Map.Entry) it.next()).getKey();
            evVarH.e(nVar.d(), nVar.e());
        }
        ay ayVar = new ay(evVarH.c());
        jVar.f32875a.f32881f.f32895e.a();
        Collections.sort(jVar.f32875a.f32879d, m.f32891a);
        com.google.android.libraries.navigation.internal.qo.c cVar = new com.google.android.libraries.navigation.internal.qo.c(com.google.android.libraries.navigation.internal.ol.d.b(tVar.u()), tVar.q(), tVar.p(), tVar.l());
        for (Iterator it2 = jVar.f32875a.f32879d.iterator(); it2.hasNext(); it2 = it2) {
            Map.Entry entry = (Map.Entry) it2.next();
            com.google.android.libraries.navigation.internal.nu.n nVar2 = (com.google.android.libraries.navigation.internal.nu.n) entry.getKey();
            l lVar = (l) entry.getValue();
            nVar2.ao();
            k kVar2 = jVar.f32875a;
            q qVar = kVar2.f32878c;
            if (qVar == null) {
                af afVar = lVar.f32883b;
                z6 = true;
                kVar2.f32878c = new q(afVar, lVar.f32886e ? lVar.f32885d : null, lVar.f32887f, tVar, cVar, kVar2.f32881f.f32895e, ayVar, lVar.f32888g);
                z7 = false;
            } else {
                z6 = true;
                qVar.f32906a = lVar.f32883b;
                com.google.android.libraries.geo.mapcore.api.model.z zVar = lVar.f32886e ? lVar.f32885d : null;
                if (zVar != null) {
                    qVar.f32907b.U(zVar);
                    qVar.f32908c = true;
                    z7 = false;
                } else {
                    z7 = false;
                    qVar.f32908c = false;
                }
                q qVar2 = kVar2.f32878c;
                qVar2.f32909d = lVar.f32887f;
                qVar2.f32910e = tVar;
                qVar2.f32913h = cVar;
                qVar2.f32911f = kVar2.f32881f.f32895e;
                qVar2.f32914i = ayVar;
                qVar2.f32912g = lVar.f32888g;
            }
            r rVar = lVar.f32882a;
            com.google.android.libraries.navigation.internal.ny.f fVarD = nVar2.d();
            boolean z8 = z6;
            jVar = this;
            k kVar3 = jVar.f32875a;
            if (rVar.a(fVarD, kVar3.f32878c, kVar3.f32876a)) {
                k kVar4 = jVar.f32875a;
                kVar4.f32877b.b(kVar4.f32876a.f32904a);
                k kVar5 = jVar.f32875a;
                com.google.android.libraries.navigation.internal.nu.m mVar = kVar5.f32877b;
                mVar.f29521b = kVar5.f32876a.f32905b;
                nVar2.i(mVar, z7);
                if (!lVar.f32889h) {
                    lVar.f32890i;
                    lVar.f32890i;
                    jVar.f32875a.f32881f.f32892b.k(nVar2);
                    lVar.f32889h = z8;
                }
                lVar.f32885d.U(jVar.f32875a.f32876a.f32904a);
                lVar.f32886e = z8;
                lVar.f32887f = jVar.f32875a.f32876a.f32905b;
            } else if (lVar.f32889h) {
                jVar.f32875a.f32881f.f32892b.h(nVar2);
                lVar.f32889h = z7;
            }
        }
    }
}
