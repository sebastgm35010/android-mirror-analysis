package com.google.android.libraries.navigation.internal.to;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.aco.lq;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.hn;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.bs.ae;
import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.yc.em;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements com.google.android.libraries.navigation.internal.rc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aa f36736a;

    public x(aa aaVar) {
        this.f36736a = aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.d
    public final void a(com.google.android.libraries.navigation.internal.rc.b bVar) {
        Boolean bool;
        org.joda.time.k.f();
        com.google.android.libraries.navigation.internal.rc.h hVar = (com.google.android.libraries.navigation.internal.rc.h) bVar;
        com.google.android.libraries.navigation.internal.rc.m mVar = hVar.f33975a;
        aa aaVar = this.f36736a;
        aaVar.f36663i = true;
        if (mVar != com.google.android.libraries.navigation.internal.rc.m.GUIDING) {
            af afVar = null;
            ((com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar.f36655b).c(null);
            com.google.android.libraries.navigation.internal.aa.a aVar = (com.google.android.libraries.navigation.internal.aa.a) aaVar.f36660f.f35325a.b(com.google.android.libraries.navigation.internal.ic.q.ARRIVED_AT_PLACEMARK);
            com.google.android.libraries.navigation.internal.tp.a.C0115a c0115a = (com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar.f36655b;
            c0115a.f36752m = aVar;
            c0115a.f36758s = (com.google.android.libraries.navigation.internal.se.a) aaVar.f36662h.f35334a.b(com.google.android.libraries.navigation.internal.ic.q.COMPLETED_NAVIGATION);
            if (aVar == null && ((bool = (Boolean) aaVar.f36661g.f35329d.b(com.google.android.libraries.navigation.internal.ic.q.WAYPOINTS_CHANGED_IN_NAVIGATION)) == null || !bool.booleanValue())) {
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar.f36655b).f36754o = null;
            } else if (aVar != null) {
                com.google.android.libraries.navigation.internal.ej.c cVar = aaVar.f36655b;
                com.google.android.libraries.navigation.internal.sd.b bVar2 = aaVar.f36661g;
                com.google.android.libraries.navigation.internal.by.d dVarA = com.google.android.libraries.navigation.internal.sd.b.f35326a;
                if (dVarA == null) {
                    dVarA = bVar2.f35328c.a(com.google.android.libraries.navigation.internal.cb.c.DIRECTIONS_AS_CHANGED_IN_NAVIGATION);
                    com.google.android.libraries.navigation.internal.sd.b.f35326a = dVarA;
                }
                if (dVarA != null) {
                    Context context = bVar2.f35327b;
                    ij ijVar = dVarA.f21443c;
                    if (ijVar == null) {
                        ijVar = ij.f17216a;
                    }
                    com.google.android.libraries.navigation.internal.bs.ac acVar = new com.google.android.libraries.navigation.internal.bs.ac(ijVar, dVarA.f21446f);
                    id idVar = dVarA.f21442b;
                    if (idVar == null) {
                        idVar = id.f17193a;
                    }
                    hn hnVar = idVar.f17196c;
                    if (hnVar == null) {
                        hnVar = hn.f17108a;
                    }
                    bz bzVar = hnVar.f17111c;
                    if (bzVar.size() >= 2) {
                        ae aeVar = new ae();
                        aeVar.f20887a = acVar;
                        hv hvVar = hnVar.f17115g;
                        if (hvVar == null) {
                            hvVar = hv.f17144a;
                        }
                        jy jyVar = hvVar.f17150f;
                        if (jyVar == null) {
                            jyVar = jy.f14297a;
                        }
                        al alVarB = al.b(jyVar.f14300c);
                        if (alVarB == null) {
                            alVarB = al.MIXED;
                        }
                        aeVar.f20888b = alVarB;
                        if (com.google.android.libraries.navigation.internal.cb.c.SAVE_THIS_ROUTE == null) {
                            aeVar.f20897k = true;
                        }
                        if (acVar.m()) {
                            aeVar.d(com.google.android.libraries.navigation.internal.bw.j.a(acVar, context));
                        } else {
                            em emVar = new em();
                            for (int i7 = 0; i7 < bzVar.size(); i7++) {
                                emVar.h(cg.N((lq) bzVar.get(i7), context));
                            }
                            aeVar.d(emVar.g());
                        }
                        hv hvVar2 = hnVar.f17115g;
                        if (hvVar2 == null) {
                            hvVar2 = hv.f17144a;
                        }
                        aeVar.c(hvVar2);
                        com.google.android.libraries.navigation.internal.by.b bVar3 = dVarA.f21444d;
                        if (bVar3 == null) {
                            bVar3 = com.google.android.libraries.navigation.internal.by.b.f21436a;
                        }
                        aeVar.f20893g = bVar3.f21438b;
                        aeVar.f20896j = dVarA.f21445e;
                        id idVar2 = dVarA.f21442b;
                        if (idVar2 == null) {
                            idVar2 = id.f17193a;
                        }
                        aeVar.b(idVar2);
                        afVar = new af(aeVar);
                    }
                }
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).f36754o = afVar;
            }
        } else {
            com.google.android.libraries.navigation.internal.sn.h hVar2 = hVar.f33976b;
            if (hVar2 != null) {
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar.f36655b).c(hVar2);
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar.f36655b).f36753n = hVar2.f35872h;
            }
        }
        aaVar.q();
        int iOrdinal = hVar.f33975a.ordinal();
        if (iOrdinal == 0) {
            aaVar.f36659e.a();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            aaVar.f36659e.e();
        }
    }
}
