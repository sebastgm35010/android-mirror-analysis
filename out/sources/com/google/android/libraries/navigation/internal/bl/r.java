package com.google.android.libraries.navigation.internal.bl;

import com.google.android.libraries.navigation.internal.acn.y;
import com.google.android.libraries.navigation.internal.acn.z;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.cq;
import com.google.android.libraries.navigation.internal.aco.fw;
import com.google.android.libraries.navigation.internal.aco.gb;
import com.google.android.libraries.navigation.internal.aco.gc;
import com.google.android.libraries.navigation.internal.aco.kx;
import com.google.android.libraries.navigation.internal.aco.ky;
import com.google.android.libraries.navigation.internal.aco.lf;
import com.google.android.libraries.navigation.internal.aco.lh;
import com.google.android.libraries.navigation.internal.aco.ll;
import com.google.android.libraries.navigation.internal.aco.ln;
import com.google.android.libraries.navigation.internal.aco.lp;
import com.google.android.libraries.navigation.internal.aco.lq;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.ca;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.aef.gy;
import com.google.android.libraries.navigation.internal.aef.hm;
import com.google.android.libraries.navigation.internal.aef.hn;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.aef.ia;
import com.google.android.libraries.navigation.internal.aef.ic;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.il;
import com.google.android.libraries.navigation.internal.aef.in;
import com.google.android.libraries.navigation.internal.bs.cc;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f20561a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bl.r");

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.bl.q
    public final id a(com.google.android.libraries.navigation.internal.bv.b bVar, in inVar, List list, hx hxVar, boolean z6, boolean z7) {
        hm hmVar = (hm) hn.f17108a.q();
        fw fwVar = fw.TURN_BY_TURN;
        if (!hmVar.f15117b.G()) {
            hmVar.x();
        }
        bi biVar = hmVar.f15117b;
        hn hnVar = (hn) biVar;
        hnVar.f17113e = fwVar.f13911g;
        hnVar.f17110b |= 2;
        com.google.android.libraries.navigation.internal.acv.h hVar = bVar.f21319c;
        if (!biVar.G()) {
            hmVar.x();
        }
        hn hnVar2 = (hn) hmVar.f15117b;
        hVar.getClass();
        hnVar2.f17124p = hVar;
        hnVar2.f17110b |= 32768;
        hv hvVar = bVar.f21317a;
        if (!hmVar.f15117b.G()) {
            hmVar.x();
        }
        hn hnVar3 = (hn) hmVar.f15117b;
        hvVar.getClass();
        hnVar3.f17115g = hvVar;
        hnVar3.f17110b |= 4;
        for (Map.Entry entry : bVar.f21329m.entrySet()) {
            gb gbVar = (gb) gc.f13924a.q();
            al alVar = (al) entry.getKey();
            if (!gbVar.f15117b.G()) {
                gbVar.x();
            }
            gc gcVar = (gc) gbVar.f15117b;
            gcVar.f13927c = alVar.f14776k;
            gcVar.f13926b = 1 | gcVar.f13926b;
            fw fwVar2 = (fw) entry.getValue();
            if (!gbVar.f15117b.G()) {
                gbVar.x();
            }
            gc gcVar2 = (gc) gbVar.f15117b;
            gcVar2.f13928d = fwVar2.f13911g;
            gcVar2.f13926b |= 2;
            if (!hmVar.f15117b.G()) {
                hmVar.x();
            }
            hn hnVar4 = (hn) hmVar.f15117b;
            gc gcVar3 = (gc) gbVar.v();
            gcVar3.getClass();
            bz bzVar = hnVar4.f17114f;
            if (!bzVar.c()) {
                hnVar4.f17114f = bi.y(bzVar);
            }
            hnVar4.f17114f.add(gcVar3);
        }
        if (bVar.f21321e != null) {
            int i7 = 0;
            while (i7 < bVar.f21321e.size()) {
                cg cgVar = (cg) bVar.f21321e.get(i7);
                boolean z8 = i7 > 10 && z7;
                lf lfVar = (lf) lq.f14461a.q();
                com.google.android.libraries.geo.mapcore.api.model.r rVarN = cgVar.n();
                if (cgVar.X()) {
                    lh lhVar = lh.ENTITY_TYPE_MY_LOCATION;
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    bi biVar2 = lfVar.f15117b;
                    lq lqVar = (lq) biVar2;
                    lqVar.f14472k = lhVar.f14440h;
                    lqVar.f14463b |= 512;
                    int i8 = ln.f14456d;
                    if (!biVar2.G()) {
                        lfVar.x();
                    }
                    lq lqVar2 = (lq) lfVar.f15117b;
                    int i9 = i8 - 1;
                    if (i8 == 0) {
                        throw null;
                    }
                    lqVar2.f14464c = i9;
                    lqVar2.f14463b |= 1;
                    if (cgVar.u() != null) {
                        String strU = cgVar.u();
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        lq lqVar3 = (lq) lfVar.f15117b;
                        strU.getClass();
                        lqVar3.f14463b |= 16384;
                        lqVar3.f14475n = strU;
                    }
                } else if (!cgVar.V() && rVarN != null) {
                    z zVarB = rVarN.b();
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar4 = (lq) lfVar.f15117b;
                    zVarB.getClass();
                    lqVar4.f14467f = zVarB;
                    lqVar4.f14463b |= 8;
                    String strY = cgVar.y();
                    if (cgVar.s() != lh.ENTITY_TYPE_NICKNAME || aq.c(strY)) {
                        int i10 = cgVar.C() ? ln.f14454b : ln.f14455c;
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        lq lqVar5 = (lq) lfVar.f15117b;
                        int i11 = i10 - 1;
                        if (i10 == 0) {
                            throw null;
                        }
                        lqVar5.f14464c = i11;
                        lqVar5.f14463b |= 1;
                    } else {
                        int i12 = ln.f14455c;
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        bi biVar3 = lfVar.f15117b;
                        lq lqVar6 = (lq) biVar3;
                        int i13 = i12 - 1;
                        if (i12 == 0) {
                            throw null;
                        }
                        lqVar6.f14464c = i13;
                        lqVar6.f14463b |= 1;
                        if (strY != null) {
                            if (!biVar3.G()) {
                                lfVar.x();
                            }
                            lq lqVar7 = (lq) lfVar.f15117b;
                            lqVar7.f14463b |= 256;
                            lqVar7.f14471j = strY;
                        }
                    }
                    lh lhVarS = cgVar.s();
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar8 = (lq) lfVar.f15117b;
                    lqVar8.f14472k = lhVarS.f14440h;
                    lqVar8.f14463b |= 512;
                } else if (cgVar.w() != null) {
                    String strW = cgVar.w();
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar9 = (lq) lfVar.f15117b;
                    strW.getClass();
                    lqVar9.f14463b |= 16;
                    lqVar9.f14468g = strW;
                } else {
                    String strX = cgVar.x();
                    if (strX != null) {
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        lq lqVar10 = (lq) lfVar.f15117b;
                        lqVar10.f14463b |= 2;
                        lqVar10.f14465d = strX;
                    }
                    if (cgVar.V()) {
                        String strF = cgVar.m().f();
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        lq lqVar11 = (lq) lfVar.f15117b;
                        lqVar11.f14463b |= 4;
                        lqVar11.f14466e = strF;
                    }
                    if (rVarN != null) {
                        z zVarB2 = rVarN.b();
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        lq lqVar12 = (lq) lfVar.f15117b;
                        zVarB2.getClass();
                        lqVar12.f14467f = zVarB2;
                        lqVar12.f14463b |= 8;
                    }
                    com.google.android.libraries.navigation.internal.pb.d dVarO = cgVar.o();
                    if (dVarO != null) {
                        com.google.android.libraries.navigation.internal.acn.h hVarD = dVarO.d();
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        lq lqVar13 = (lq) lfVar.f15117b;
                        hVarD.getClass();
                        lqVar13.f14473l = hVarD;
                        lqVar13.f14463b |= 1024;
                    }
                    String strY2 = cgVar.y();
                    if ((z8 || cgVar.s() == lh.ENTITY_TYPE_NICKNAME) && !aq.c(strY2)) {
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        lq lqVar14 = (lq) lfVar.f15117b;
                        strY2.getClass();
                        lqVar14.f14463b |= 256;
                        lqVar14.f14471j = strY2;
                    }
                    lh lhVarS2 = cgVar.s();
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar15 = (lq) lfVar.f15117b;
                    lqVar15.f14472k = lhVarS2.f14440h;
                    lqVar15.f14463b |= 512;
                    x xVarT = x.t(cgVar.F());
                    if (!xVarT.A()) {
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        lq lqVar16 = (lq) lfVar.f15117b;
                        lqVar16.f14474m = xVarT.x(ca.f15142a);
                        lqVar16.f14463b |= 4096;
                    }
                }
                if (cgVar.t() != null) {
                    Boolean boolT = cgVar.t();
                    boolean zBooleanValue = boolT != null ? boolT.booleanValue() : false;
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar17 = (lq) lfVar.f15117b;
                    lqVar17.f14463b |= 65536;
                    lqVar17.f14476o = zBooleanValue;
                }
                if (cgVar.h() != null) {
                    com.google.android.libraries.navigation.internal.ht.b bVarH = cgVar.h();
                    cq cqVar = cq.f13589a;
                    cq cqVar2 = (cq) com.google.android.libraries.navigation.internal.ht.b.e(bVarH, (dg) cqVar.H(7), cqVar);
                    ar.q(cqVar2);
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar18 = (lq) lfVar.f15117b;
                    lqVar18.f14481t = cqVar2;
                    lqVar18.f14463b |= 2097152;
                }
                if (cgVar.B()) {
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar19 = (lq) lfVar.f15117b;
                    lqVar19.f14463b |= 64;
                    lqVar19.f14469h = true;
                    if (cgVar.b() != -1) {
                        int iB = cgVar.b();
                        if (!lfVar.f15117b.G()) {
                            lfVar.x();
                        }
                        lq lqVar20 = (lq) lfVar.f15117b;
                        lqVar20.f14463b |= 128;
                        lqVar20.f14470i = iB;
                    }
                }
                ll llVarR = cgVar.R();
                if (llVarR != null) {
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar21 = (lq) lfVar.f15117b;
                    lqVar21.f14477p = llVarR;
                    lqVar21.f14463b |= 131072;
                }
                int iK = cgVar.K();
                if (iK != 0) {
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar22 = (lq) lfVar.f15117b;
                    lqVar22.f14479r = iK - 1;
                    lqVar22.f14463b |= 524288;
                }
                if (cgVar.a() > 0) {
                    int iA = cgVar.a();
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar23 = (lq) lfVar.f15117b;
                    lqVar23.f14463b |= 1048576;
                    lqVar23.f14480s = iA;
                }
                if (cgVar.k() != null) {
                    com.google.android.libraries.navigation.internal.ht.b bVarK = cgVar.k();
                    lp lpVar = lp.f14459a;
                    lp lpVar2 = (lp) com.google.android.libraries.navigation.internal.ht.b.e(bVarK, (dg) lpVar.H(7), lpVar);
                    ar.q(lpVar2);
                    if (!lfVar.f15117b.G()) {
                        lfVar.x();
                    }
                    lq lqVar24 = (lq) lfVar.f15117b;
                    lqVar24.f14482u = lpVar2;
                    lqVar24.f14463b |= 4194304;
                }
                lq lqVar25 = (lq) lfVar.v();
                if (lqVar25 != null) {
                    if (!hmVar.f15117b.G()) {
                        hmVar.x();
                    }
                    hn hnVar5 = (hn) hmVar.f15117b;
                    bz bzVar2 = hnVar5.f17111c;
                    if (!bzVar2.c()) {
                        hnVar5.f17111c = bi.y(bzVar2);
                    }
                    hnVar5.f17111c.add(lqVar25);
                }
                i7++;
            }
        }
        er erVar = bVar.f21322f;
        int size = erVar.size();
        for (int i14 = 0; i14 < size; i14++) {
            cc ccVar = (cc) erVar.get(i14);
            kx kxVar = (kx) ky.f14407a.q();
            int iA2 = ccVar.a();
            if (!kxVar.f15117b.G()) {
                kxVar.x();
            }
            ky kyVar = (ky) kxVar.f15117b;
            kyVar.f14409b |= 1;
            kyVar.f14410c = iA2;
            y yVar = (y) z.f13326a.q();
            double d7 = ccVar.c().f3765a;
            if (!yVar.f15117b.G()) {
                yVar.x();
            }
            z zVar = (z) yVar.f15117b;
            zVar.f13328b |= 1;
            zVar.f13329c = d7;
            double d8 = ccVar.c().f3766b;
            if (!yVar.f15117b.G()) {
                yVar.x();
            }
            z zVar2 = (z) yVar.f15117b;
            zVar2.f13328b |= 2;
            zVar2.f13330d = d8;
            if (!kxVar.f15117b.G()) {
                kxVar.x();
            }
            ky kyVar2 = (ky) kxVar.f15117b;
            z zVar3 = (z) yVar.v();
            zVar3.getClass();
            kyVar2.f14411d = zVar3;
            kyVar2.f14409b |= 2;
            ky kyVar3 = (ky) kxVar.v();
            if (!hmVar.f15117b.G()) {
                hmVar.x();
            }
            hn hnVar6 = (hn) hmVar.f15117b;
            kyVar3.getClass();
            bz bzVar3 = hnVar6.f17117i;
            if (!bzVar3.c()) {
                hnVar6.f17117i = bi.y(bzVar3);
            }
            hnVar6.f17117i.add(kyVar3);
        }
        com.google.android.libraries.navigation.internal.aba.b bVar2 = bVar.f21323g;
        if (bVar2 != null) {
            if (!hmVar.f15117b.G()) {
                hmVar.x();
            }
            hn hnVar7 = (hn) hmVar.f15117b;
            hnVar7.f17112d = bVar2;
            hnVar7.f17110b |= 1;
        }
        bm.a aVar = bVar.f21320d;
        if (aVar != null) {
            if (!hmVar.f15117b.G()) {
                hmVar.x();
            }
            hn hnVar8 = (hn) hmVar.f15117b;
            hnVar8.f17116h = aVar.f13475e;
            hnVar8.f17110b |= 8;
        }
        if (!hmVar.f15117b.G()) {
            hmVar.x();
        }
        bi biVar4 = hmVar.f15117b;
        hn hnVar9 = (hn) biVar4;
        hnVar9.f17110b |= 128;
        hnVar9.f17118j = false;
        boolean z9 = bVar.f21325i;
        if (!biVar4.G()) {
            hmVar.x();
        }
        bi biVar5 = hmVar.f15117b;
        hn hnVar10 = (hn) biVar5;
        hnVar10.f17110b |= 8192;
        hnVar10.f17123o = z9;
        if (!bVar.f21327k) {
            if (!biVar5.G()) {
                hmVar.x();
            }
            bi biVar6 = hmVar.f15117b;
            hn hnVar11 = (hn) biVar6;
            hnVar11.f17110b |= 1024;
            hnVar11.f17121m = true;
            if (!biVar6.G()) {
                hmVar.x();
            }
            hn hnVar12 = (hn) hmVar.f15117b;
            hnVar12.f17110b |= 256;
            hnVar12.f17119k = true;
        }
        if (inVar != null) {
            if (!hmVar.f15117b.G()) {
                hmVar.x();
            }
            hn hnVar13 = (hn) hmVar.f15117b;
            hnVar13.f17122n = inVar;
            hnVar13.f17110b |= 4096;
        }
        ia iaVar = (ia) id.f17193a.q();
        if (!iaVar.f15117b.G()) {
            iaVar.x();
        }
        id idVar = (id) iaVar.f15117b;
        hn hnVar14 = (hn) hmVar.v();
        hnVar14.getClass();
        idVar.f17196c = hnVar14;
        idVar.f17195b |= 1;
        if (!iaVar.f15117b.G()) {
            iaVar.x();
        }
        bi biVar7 = iaVar.f15117b;
        id idVar2 = (id) biVar7;
        idVar2.f17195b |= 8;
        idVar2.f17201h = true;
        if (list != null) {
            if (!biVar7.G()) {
                iaVar.x();
            }
            id idVar3 = (id) iaVar.f15117b;
            bq bqVar = idVar3.f17197d;
            if (!bqVar.c()) {
                idVar3.f17197d = bi.w(bqVar);
            }
            nk it = ((er) list).iterator();
            while (it.hasNext()) {
                idVar3.f17197d.h(((gy) it.next()).f17053t);
            }
        }
        com.google.android.libraries.navigation.internal.ado.h hVar2 = bVar.f21324h;
        if (hVar2 != null) {
            if (!iaVar.f15117b.G()) {
                iaVar.x();
            }
            id idVar4 = (id) iaVar.f15117b;
            idVar4.f17199f = hVar2;
            idVar4.f17195b |= 2;
        }
        if (!iaVar.f15117b.G()) {
            iaVar.x();
        }
        id idVar5 = (id) iaVar.f15117b;
        idVar5.f17195b |= 4;
        idVar5.f17200g = true;
        al alVarA = bVar.a();
        if (alVarA == al.WALK || alVarA == al.BICYCLE) {
            iaVar.c(ic.f17188a);
        } else if (alVarA == al.TRANSIT) {
            iaVar.c(ic.f17190c);
            il ilVar = bVar.f21317a.f17151g;
            if (ilVar == null) {
                ilVar = il.f17226a;
            }
            if (!ilVar.f17228b) {
                ((com.google.android.libraries.navigation.internal.ye.h) f20561a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('%')).p("TransitSummary deprecated fields not suppressed.");
            }
        }
        if (hxVar != null) {
            if (!iaVar.f15117b.G()) {
                iaVar.x();
            }
            id idVar6 = (id) iaVar.f15117b;
            idVar6.f17202i = hxVar;
            idVar6.f17195b |= 32;
        }
        if (z6) {
            if (!iaVar.f15117b.G()) {
                iaVar.x();
            }
            id idVar7 = (id) iaVar.f15117b;
            idVar7.f17195b |= 64;
            idVar7.f17203j = true;
        }
        return (id) iaVar.v();
    }
}
