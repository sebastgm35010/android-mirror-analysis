package com.google.android.libraries.navigation.internal.bs;

import android.content.res.Resources;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aco.df;
import com.google.android.libraries.navigation.internal.aco.dh;
import com.google.android.libraries.navigation.internal.aco.dj;
import com.google.android.libraries.navigation.internal.aco.dk;
import com.google.android.libraries.navigation.internal.aco.dp;
import com.google.android.libraries.navigation.internal.aco.dq;
import com.google.android.libraries.navigation.internal.aco.dt;
import com.google.android.libraries.navigation.internal.aco.du;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.el;
import com.google.android.libraries.navigation.internal.aco.fn;
import com.google.android.libraries.navigation.internal.aco.ft;
import com.google.android.libraries.navigation.internal.aco.gl;
import com.google.android.libraries.navigation.internal.aco.gw;
import com.google.android.libraries.navigation.internal.aco.gz;
import com.google.android.libraries.navigation.internal.aco.hb;
import com.google.android.libraries.navigation.internal.aco.hc;
import com.google.android.libraries.navigation.internal.aco.ho;
import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;
import com.google.android.libraries.navigation.internal.aco.ht;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lk;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f21083a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final fu f21084b = fu.s(com.google.android.libraries.navigation.internal.zp.l.DEPART, com.google.android.libraries.navigation.internal.zp.l.TURN, com.google.android.libraries.navigation.internal.zp.l.NAME_CHANGE, com.google.android.libraries.navigation.internal.zp.l.STRAIGHT, com.google.android.libraries.navigation.internal.zp.l.UTURN, com.google.android.libraries.navigation.internal.zp.l.FORK, com.google.android.libraries.navigation.internal.zp.l.MERGE, com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_EXIT, com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_ENTER_AND_EXIT);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final fu f21085c = fu.p(com.google.android.libraries.navigation.internal.aco.bg.TYPE_TO_ROAD_NAME, com.google.android.libraries.navigation.internal.aco.bg.TYPE_FOLLOW_ROAD_NAME);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.z f21086d = com.google.android.libraries.geo.mapcore.api.model.z.A(0.0d, 0.0d);

    /* JADX WARN: Code duplicated, block: B:152:0x0243  */
    /* JADX WARN: Code duplicated, block: B:319:0x0246 A[SYNTHETIC] */
    public static bm a(ht htVar, int i7, com.google.android.libraries.geo.mapcore.api.model.z zVar, cg cgVar) {
        String string;
        int i8;
        int i9;
        String str;
        String str2;
        hq hqVar;
        boolean z6;
        com.google.android.libraries.navigation.internal.acn.h hVar;
        boolean z7;
        el elVarB;
        String strE;
        k kVar;
        ArrayList arrayList;
        int i10;
        int i11;
        ao aoVar;
        int size;
        aq aqVar;
        bs bsVar;
        if ((htVar.f14084b & 2) != 0) {
            id idVar = htVar.f14086d;
            if (idVar == null) {
                idVar = id.f14135a;
            }
            StringBuilder sb = new StringBuilder();
            for (int i12 = 0; i12 < idVar.f14148m.size(); i12++) {
                gl glVar = (gl) idVar.f14148m.get(i12);
                if ((glVar.f13979b & 2) != 0) {
                    com.google.android.libraries.navigation.internal.aco.aj ajVar = glVar.f13981d;
                    if (ajVar == null) {
                        ajVar = com.google.android.libraries.navigation.internal.aco.aj.f13356a;
                    }
                    sb.append(ajVar.f13359c);
                }
            }
            string = sb.toString();
        } else {
            string = "";
        }
        int i13 = (htVar.f14084b & 8192) != 0 ? htVar.f14101s : 0;
        id idVar2 = htVar.f14086d;
        com.google.android.libraries.navigation.internal.aco.bm bmVar = (idVar2 == null ? id.f14135a : idVar2).f14140e;
        if (bmVar == null) {
            bmVar = com.google.android.libraries.navigation.internal.aco.bm.f13465a;
        }
        if ((bmVar.f13467b & 1) != 0) {
            com.google.android.libraries.navigation.internal.aco.bm bmVar2 = (idVar2 == null ? id.f14135a : idVar2).f14140e;
            if (bmVar2 == null) {
                bmVar2 = com.google.android.libraries.navigation.internal.aco.bm.f13465a;
            }
            i8 = bmVar2.f13468c;
        } else {
            i8 = 0;
        }
        com.google.android.libraries.navigation.internal.zp.d dVar = (idVar2 == null ? id.f14135a : idVar2).f14141f;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        if ((dVar.f42552b & 1) != 0) {
            if (idVar2 == null) {
                idVar2 = id.f14135a;
            }
            com.google.android.libraries.navigation.internal.zp.d dVar2 = idVar2.f14141f;
            if (dVar2 == null) {
                dVar2 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
            }
            i9 = dVar2.f42553c;
        } else {
            i9 = 0;
        }
        com.google.android.libraries.navigation.internal.zp.l lVarB = com.google.android.libraries.navigation.internal.zp.l.b(htVar.f14091i);
        if (lVarB == null) {
            lVarB = com.google.android.libraries.navigation.internal.zp.l.MANEUVER_UNKNOWN;
        }
        hq hqVarB = hq.b(htVar.f14093k);
        if (hqVarB == null) {
            hqVarB = hq.SIDE_UNSPECIFIED;
        }
        hs hsVarB = hs.b(htVar.f14092j);
        if (hsVarB == null) {
            hsVarB = hs.TURN_UNKNOWN;
        }
        com.google.android.libraries.navigation.internal.zp.l lVar = com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_ENTER_AND_EXIT;
        com.google.android.libraries.navigation.internal.zp.l lVarB2 = com.google.android.libraries.navigation.internal.zp.l.b(htVar.f14091i);
        if (lVarB2 == null) {
            lVarB2 = com.google.android.libraries.navigation.internal.zp.l.MANEUVER_UNKNOWN;
        }
        int i14 = -1;
        int i15 = (lVar != lVarB2 || (htVar.f14084b & 2048) == 0) ? -1 : htVar.f14096n;
        com.google.android.libraries.navigation.internal.zp.l lVarB3 = com.google.android.libraries.navigation.internal.zp.l.b(htVar.f14091i);
        if (lVarB3 == null) {
            lVarB3 = com.google.android.libraries.navigation.internal.zp.l.MANEUVER_UNKNOWN;
        }
        if (lVar == lVarB3 && (htVar.f14084b & 1024) != 0) {
            i14 = htVar.f14095m;
        }
        id idVar3 = htVar.f14086d;
        if (idVar3 == null) {
            idVar3 = id.f14135a;
        }
        com.google.android.libraries.navigation.internal.adh.bz bzVar = idVar3.f14143h;
        el elVarB2 = el.b(htVar.f14105w);
        if (elVarB2 == null) {
            elVarB2 = el.NONE;
        }
        id idVar4 = htVar.f14086d;
        if (idVar4 == null) {
            idVar4 = id.f14135a;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = zVar == null ? f21086d : zVar;
        if ((htVar.f14084b & 8) != 0) {
            ho hoVar = htVar.f14088f;
            if (hoVar == null) {
                hoVar = ho.f14060a;
            }
            str = hoVar.f14063c ? "" : hoVar.f14064d;
        } else {
            str = null;
        }
        com.google.android.libraries.navigation.internal.adh.bz bzVar2 = htVar.f14100r;
        hq hqVar2 = hqVarB;
        ArrayList arrayList2 = new ArrayList(bzVar2.size());
        Iterator it = bzVar2.iterator();
        int i16 = i7;
        while (it.hasNext()) {
            Iterator it2 = it;
            dk dkVar = (dk) it.next();
            el elVar = elVarB2;
            if ((dkVar.f13641b & 1) != 0) {
                br brVar = new br();
                df dfVarB = df.b(dkVar.f13642c);
                if (dfVarB == null) {
                    dfVarB = df.PREPARE;
                }
                brVar.f21064a = dfVarB;
                brVar.f21065b = dkVar.f13643d;
                brVar.f21066c = dkVar.f13644e;
                brVar.f21067d = dkVar.f13645f;
                brVar.f21068e = dkVar.f13646g;
                brVar.f21069f = i16;
                brVar.f21070g = (dkVar.f13641b & 32) != 0 ? dkVar.f13647h : null;
                Iterator it3 = dkVar.f13648i.iterator();
                while (it3.hasNext()) {
                    final dj djVar = (dj) it3.next();
                    Iterator it4 = it3;
                    com.google.android.libraries.navigation.internal.ya.br brVarA = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.bs.bq
                        @Override // com.google.android.libraries.navigation.internal.ya.br
                        public final Object a() {
                            final dj djVar2 = djVar;
                            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("StepGuidanceWithDistance.fromProtoLite()");
                            try {
                                int i17 = djVar2.f13633b;
                                o oVar = null;
                                if ((i17 & 2) != 0 && (i17 & 1) != 0 && (i17 & 4) != 0) {
                                    n nVar = new n();
                                    nVar.a(0);
                                    nVar.a(0);
                                    nVar.b(false);
                                    nVar.c(false);
                                    nVar.f21132e = null;
                                    nVar.f21132e = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.bs.bt
                                        @Override // com.google.android.libraries.navigation.internal.ya.br
                                        public final Object a() {
                                            y yVar;
                                            dh dhVar = djVar2.f13636e;
                                            if (dhVar == null) {
                                                dhVar = dh.f13625a;
                                            }
                                            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("SpokenText.fromProtoLite()");
                                            try {
                                                bk bkVar = null;
                                                bkVar = null;
                                                if ((dhVar.f13627b & 1) != 0) {
                                                    ArrayList arrayList3 = new ArrayList();
                                                    Iterator it5 = dhVar.f13628c.iterator();
                                                    while (true) {
                                                        if (!it5.hasNext()) {
                                                            com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("CannedMessage.fixupCannedMessageList()");
                                                            int i18 = 0;
                                                            for (int i19 = 0; i19 < arrayList3.size(); i19++) {
                                                                try {
                                                                    int i20 = ((y) arrayList3.get(i19)).f21208a;
                                                                    if (i20 == 0) {
                                                                        ((com.google.android.libraries.navigation.internal.ye.h) z.f21209b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(60)).p("Fixing up UNITLESS_ID_UNKNOWN");
                                                                        arrayList3.subList(i18, arrayList3.size()).clear();
                                                                        break;
                                                                    }
                                                                    if (i20 == 83) {
                                                                        i18 = i19;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    if (dVarB3 != null) {
                                                                        try {
                                                                            Trace.endSection();
                                                                        } catch (Throwable th2) {
                                                                            th.addSuppressed(th2);
                                                                        }
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                            if (arrayList3.isEmpty()) {
                                                                arrayList3.add(new y(0));
                                                            }
                                                            if (dVarB3 != null) {
                                                                Trace.endSection();
                                                            }
                                                            bkVar = new bk(dhVar.f13629d, arrayList3, (dhVar.f13627b & 2) != 0 ? dhVar.f13630e : null);
                                                            break;
                                                        }
                                                        com.google.android.libraries.navigation.internal.aco.v vVar = (com.google.android.libraries.navigation.internal.aco.v) it5.next();
                                                        com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("CannedMessage.fromProtoLite()");
                                                        if (vVar == null) {
                                                            if (dVarB4 != null) {
                                                                Trace.endSection();
                                                            }
                                                            yVar = null;
                                                        } else {
                                                            try {
                                                                if ((vVar.f14536b & 1) != 0) {
                                                                    yVar = new y(vVar.f14537c);
                                                                    if (dVarB4 != null) {
                                                                        Trace.endSection();
                                                                    }
                                                                } else {
                                                                    y yVar2 = new y(0);
                                                                    if (dVarB4 != null) {
                                                                        Trace.endSection();
                                                                    }
                                                                    yVar = yVar2;
                                                                }
                                                            } catch (Throwable th3) {
                                                                if (dVarB4 != null) {
                                                                    try {
                                                                        Trace.endSection();
                                                                    } catch (Throwable th4) {
                                                                        th3.addSuppressed(th4);
                                                                    }
                                                                }
                                                                throw th3;
                                                            }
                                                        }
                                                        if (yVar == null) {
                                                            break;
                                                        }
                                                        arrayList3.add(yVar);
                                                    }
                                                }
                                                if (dVarB2 != null) {
                                                    Trace.endSection();
                                                }
                                                return com.google.android.libraries.navigation.internal.ya.an.h(bkVar);
                                            } catch (Throwable th5) {
                                                if (dVarB2 != null) {
                                                    try {
                                                        Trace.endSection();
                                                    } catch (Throwable th6) {
                                                        th5.addSuppressed(th6);
                                                    }
                                                }
                                                throw th5;
                                            }
                                        }
                                    });
                                    nVar.f21128a = djVar2.f13635d;
                                    nVar.f21133f = (byte) (nVar.f21133f | 1);
                                    nVar.a(djVar2.f13634c);
                                    nVar.b(djVar2.f13637f);
                                    nVar.c(djVar2.f13638g);
                                    if (nVar.f21133f != 15) {
                                        throw new IllegalStateException();
                                    }
                                    oVar = new o(nVar.f21128a, nVar.f21129b, nVar.f21130c, nVar.f21131d, nVar.f21132e);
                                }
                                if (dVarB != null) {
                                    Trace.endSection();
                                }
                                return com.google.android.libraries.navigation.internal.ya.an.h(oVar);
                            } catch (Throwable th) {
                                if (dVarB != null) {
                                    try {
                                        Trace.endSection();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        }
                    });
                    if (brVarA != null) {
                        brVar.a(brVarA);
                    }
                    it3 = it4;
                }
                bsVar = new bs(brVar);
            } else {
                bsVar = null;
            }
            i16++;
            if (bsVar != null) {
                arrayList2.add(bsVar);
            }
            it = it2;
            elVarB2 = elVar;
            str = str;
        }
        String str3 = str;
        el elVar2 = elVarB2;
        int size2 = htVar.f14098p.size();
        ArrayList arrayList3 = new ArrayList(size2);
        int i17 = 0;
        while (i17 < size2) {
            dq dqVar = (dq) htVar.f14098p.get(i17);
            id idVar5 = idVar4;
            if ((dqVar.f13685b & 1) == 0 || (size = dqVar.f13687d.size()) == 0) {
                arrayList = arrayList2;
                i13 = i13;
                i10 = i9;
                i11 = i8;
            } else {
                arrayList = arrayList2;
                ArrayList arrayList4 = new ArrayList(size);
                i10 = i9;
                int i18 = 0;
                while (true) {
                    if (i18 >= size) {
                        i13 = i13;
                        i11 = i8;
                        int iA = dp.a(dqVar.f13686c);
                        if (iA == 0) {
                            iA = dp.f13678a;
                        }
                        aoVar = new ao(iA, arrayList4);
                        break;
                    }
                    int i19 = size;
                    du duVar = (du) dqVar.f13687d.get(i18);
                    i11 = i8;
                    if ((duVar.f13699b & 1) != 0) {
                        dt dtVarB = dt.b(duVar.f13700c);
                        if (dtVarB == null) {
                            dtVarB = dt.STRAIGHT;
                        }
                        aqVar = new aq(dtVarB, duVar.f13701d);
                    } else {
                        aqVar = null;
                    }
                    if (aqVar != null) {
                        arrayList4.add(aqVar);
                        i18++;
                        size = i19;
                        i8 = i11;
                        i13 = i13;
                    }
                }
                if (aoVar != null) {
                    arrayList3.add(aoVar);
                }
                i17++;
                arrayList2 = arrayList;
                idVar4 = idVar5;
                i9 = i10;
                i8 = i11;
                i13 = i13;
            }
            aoVar = null;
            if (aoVar != null) {
                arrayList3.add(aoVar);
            }
            i17++;
            arrayList2 = arrayList;
            idVar4 = idVar5;
            i9 = i10;
            i8 = i11;
            i13 = i13;
        }
        ArrayList arrayList5 = arrayList2;
        id idVar6 = idVar4;
        int i20 = i13;
        int i21 = i9;
        int i22 = i8;
        if (size2 != arrayList3.size()) {
            arrayList3 = new ArrayList();
        }
        com.google.android.libraries.navigation.internal.adh.bz bzVar3 = htVar.f14104v;
        com.google.android.libraries.navigation.internal.adh.bz<com.google.android.libraries.navigation.internal.aco.bh> bzVar4 = htVar.f14097o;
        ArrayList<bo> arrayList6 = new ArrayList();
        for (com.google.android.libraries.navigation.internal.aco.bh bhVar : bzVar4) {
            hq hqVarB2 = hq.b(htVar.f14093k);
            if (hqVarB2 == null) {
                hqVarB2 = hq.SIDE_UNSPECIFIED;
            }
            bo boVarA = bo.a(bhVar, hqVarB2);
            if (boVarA != null) {
                arrayList6.add(boVarA);
            }
        }
        com.google.android.libraries.navigation.internal.adh.bz bzVar5 = htVar.f14108z;
        em emVar = new em();
        Iterator it5 = bzVar5.iterator();
        while (it5.hasNext()) {
            hc hcVar = (hc) it5.next();
            int i23 = hcVar.f14028b;
            if ((i23 & 1) == 0 || (i23 & 2) == 0 || (i23 & 4) == 0) {
                bzVar3 = bzVar3;
                it5 = it5;
                kVar = null;
            } else {
                gz gzVar = hcVar.f14030d;
                long j7 = (gzVar == null ? gz.f14016a : gzVar).f14018b;
                if (gzVar == null) {
                    gzVar = gz.f14016a;
                }
                com.google.android.libraries.geo.mapcore.api.model.j jVar = new com.google.android.libraries.geo.mapcore.api.model.j(j7, gzVar.f14019c);
                hb hbVar = hcVar.f14031e;
                int i24 = (hbVar == null ? hb.f14021a : hbVar).f14023b;
                if (hbVar == null) {
                    hbVar = hb.f14021a;
                }
                kVar = new k(hcVar.f14029c, jVar, com.google.android.libraries.geo.mapcore.api.model.z.x(i24, hbVar.f14024c), hcVar.f14032f, hcVar.f14033g);
            }
            if (kVar != null) {
                emVar.h(kVar);
            }
            bzVar3 = bzVar3;
            it5 = it5;
            i14 = i14;
        }
        com.google.android.libraries.navigation.internal.adh.bz bzVar6 = bzVar3;
        int i25 = i14;
        er erVarG = emVar.g();
        if (lVarB == com.google.android.libraries.navigation.internal.zp.l.DESTINATION) {
            if (com.google.android.libraries.navigation.internal.ya.aq.c(string)) {
                Iterator it6 = arrayList6.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        strE = "";
                        break;
                    }
                    bo boVar = (bo) it6.next();
                    if (boVar.b() == com.google.android.libraries.navigation.internal.aco.bg.TYPE_TITLE && !com.google.android.libraries.navigation.internal.ya.aq.c(boVar.e())) {
                        strE = boVar.e();
                        break;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                for (bo boVar2 : arrayList6) {
                    if (boVar2.b() == com.google.android.libraries.navigation.internal.aco.bg.TYPE_ADDRESS && !com.google.android.libraries.navigation.internal.ya.aq.c(boVar2.e())) {
                        if (sb2.length() > 0) {
                            sb2.append('\n');
                        }
                        sb2.append(boVar2.e());
                    }
                }
                string = sb2.toString();
                int length = strE.length();
                str2 = length > 0 ? string : null;
                if (length > 0) {
                    string = strE;
                }
                if (cgVar != null && com.google.android.libraries.navigation.internal.ya.aq.c(string)) {
                    string = cgVar.T();
                    str2 = null;
                }
                z7 = true;
            } else {
                str2 = null;
                z7 = false;
            }
            lk lkVar = com.google.android.libraries.navigation.internal.bu.l.f21253a;
            if (bzVar == null) {
                elVarB = el.NONE;
                break;
            }
            Iterator it7 = bzVar.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    elVarB = el.NONE;
                    break;
                }
                ej ejVar = (ej) it7.next();
                if ((ejVar.f13730b & 8) != 0) {
                    fn fnVarB = fn.b(ejVar.f13735g);
                    if (fnVarB == null) {
                        fnVarB = fn.UNKNOWN;
                    }
                    if (fnVarB == fn.SIDE_OF_ROAD && (ejVar.f13730b & 262144) != 0) {
                        elVarB = el.b(ejVar.f13752x);
                        if (elVarB != null) {
                            break;
                        }
                        elVarB = el.NONE;
                        break;
                    }
                }
            }
            int iOrdinal = elVarB.ordinal();
            if (iOrdinal == 1) {
                hqVar = hq.SIDE_LEFT;
            } else if (iOrdinal != 2) {
                z6 = z7;
                hqVar = hqVar2;
            } else {
                hqVar = hq.SIDE_RIGHT;
            }
            z6 = z7;
        } else {
            str2 = null;
            hqVar = hqVar2;
            z6 = false;
        }
        if ((htVar.f14084b & 4096) != 0) {
            hVar = htVar.f14099q;
            if (hVar == null) {
                hVar = com.google.android.libraries.navigation.internal.acn.h.f13251a;
            }
        } else {
            hVar = null;
        }
        String str4 = htVar.f14085c;
        bm bmVar3 = new bm();
        bmVar3.f21012f = zVar2;
        bmVar3.f21007a = lVarB;
        bmVar3.f21008b = hqVar;
        bmVar3.f21009c = hsVarB;
        bmVar3.f21010d = i15;
        bmVar3.f21011e = i25;
        bmVar3.f21014h = i20;
        bmVar3.f21018l = i22;
        bmVar3.f21020n = i21;
        bmVar3.f21015i = string;
        bmVar3.f21016j = str2;
        bmVar3.f21017k = z6;
        bmVar3.f21023q = arrayList6;
        bmVar3.f21024r = bzVar;
        bmVar3.f21025s = arrayList5;
        bmVar3.f21026t = arrayList3;
        bmVar3.f21027u = bzVar6;
        bmVar3.f21029w = idVar6;
        bmVar3.f21031y = hVar;
        bmVar3.f21032z = str4;
        bmVar3.C = str3;
        bmVar3.f21028v = elVar2;
        bmVar3.D = htVar.f14103u;
        bmVar3.E = htVar.f14106x;
        bmVar3.F = er.o(htVar.f14107y);
        bmVar3.G = htVar.f14102t;
        bmVar3.H = erVarG;
        StringBuilder sb3 = new StringBuilder();
        ho hoVar2 = htVar.f14088f;
        if (((hoVar2 == null ? ho.f14060a : hoVar2).f14062b & 2) != 0) {
            if (hoVar2 == null) {
                hoVar2 = ho.f14060a;
            }
            sb3.append(hoVar2.f14064d);
        }
        if ((htVar.f14084b & 64) != 0) {
            com.google.android.libraries.navigation.internal.zp.l lVarB4 = com.google.android.libraries.navigation.internal.zp.l.b(htVar.f14091i);
            if (lVarB4 == null) {
                lVarB4 = com.google.android.libraries.navigation.internal.zp.l.MANEUVER_UNKNOWN;
            }
            sb3.append(lVarB4.F);
        }
        if ((htVar.f14084b & 128) != 0) {
            hs hsVarB2 = hs.b(htVar.f14092j);
            if (hsVarB2 == null) {
                hsVarB2 = hs.TURN_UNKNOWN;
            }
            sb3.append(hsVarB2.f14082j);
        }
        if ((htVar.f14084b & 512) != 0) {
            int iA2 = gw.a(htVar.f14094l);
            if (iA2 == 0) {
                iA2 = gw.f14006a;
            }
            int i26 = iA2 - 1;
            if (iA2 == 0) {
                throw null;
            }
            sb3.append(i26);
        }
        for (com.google.android.libraries.navigation.internal.aco.bh bhVar2 : htVar.f14097o) {
            if ((bhVar2.f13451b & 1) != 0) {
                com.google.android.libraries.navigation.internal.aco.bg bgVarB = com.google.android.libraries.navigation.internal.aco.bg.b(bhVar2.f13452c);
                if (bgVarB == null) {
                    bgVarB = com.google.android.libraries.navigation.internal.aco.bg.TYPE_TO_ROAD_NAME;
                }
                sb3.append(bgVarB.f13448o);
            }
            if ((bhVar2.f13451b & 2) != 0) {
                sb3.append(bhVar2.f13453d);
            }
        }
        bmVar3.J = sb3.toString();
        return bmVar3;
    }

    static bn b(Resources resources, com.google.android.libraries.navigation.internal.aco.bq bqVar, bn bnVar) {
        bm bmVarA = bnVar.a();
        com.google.android.libraries.navigation.internal.aco.bo boVar = bqVar.f13486d;
        if (boVar == null) {
            boVar = com.google.android.libraries.navigation.internal.aco.bo.f13476a;
        }
        int i7 = boVar.f13479c;
        bmVarA.f21015i = resources.getString(com.google.android.libraries.navigation.internal.ca.g.f21522k) + " · " + resources.getQuantityString(com.google.android.libraries.navigation.internal.ca.e.f21503a, i7, Integer.valueOf(i7));
        bmVarA.f21016j = null;
        ft ftVar = bqVar.f13485c;
        if (ftVar == null) {
            ftVar = ft.f13896a;
        }
        com.google.android.libraries.navigation.internal.aco.ah ahVar = ftVar.f13900d;
        if (ahVar == null) {
            ahVar = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
        }
        bmVarA.A = ahVar.f13352d;
        int i8 = er.f39868d;
        bmVarA.f21024r = lr.f40142a;
        bmVarA.I = true;
        return new bn(bmVarA);
    }

    public static bo c(bn bnVar) {
        bo boVarE;
        if (bnVar == null) {
            return null;
        }
        com.google.android.libraries.navigation.internal.zp.l lVar = bnVar.f21036d;
        if (lVar == com.google.android.libraries.navigation.internal.zp.l.DEPART && bnVar.f21050r) {
            return bnVar.b();
        }
        com.google.android.libraries.navigation.internal.zp.l lVar2 = com.google.android.libraries.navigation.internal.zp.l.UTURN;
        if (lVar == lVar2 && (boVarE = e(bnVar)) != null) {
            return boVarE;
        }
        bn bnVar2 = bnVar.N;
        if (bnVar2 != null && f21084b.contains(bnVar2.f21036d) && bnVar2.f21050r) {
            bo boVarE2 = bnVar2.f21036d == lVar2 ? e(bnVar2) : bnVar2.b();
            if (boVarE2 != null && f21085c.contains(boVarE2.b())) {
                return boVarE2;
            }
        }
        return null;
    }

    public static boolean d(com.google.android.libraries.navigation.internal.zp.l lVar) {
        return lVar == com.google.android.libraries.navigation.internal.zp.l.TURN || lVar == com.google.android.libraries.navigation.internal.zp.l.UTURN;
    }

    private static bo e(bn bnVar) {
        for (bo boVar : bnVar.f21056x) {
            if (boVar.b() == com.google.android.libraries.navigation.internal.aco.bg.TYPE_TO_ROAD_NAME) {
                return boVar;
            }
        }
        return null;
    }
}
