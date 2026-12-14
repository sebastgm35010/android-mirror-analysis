package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.internal.aco.gt;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.afa.ee;
import com.google.android.libraries.navigation.internal.afc.cl;
import com.google.android.libraries.navigation.internal.afc.cn;
import com.google.android.libraries.navigation.internal.afc.cu;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f2714a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.v");

    /* JADX WARN: Code duplicated, block: B:194:0x03d5  */
    public static com.google.android.libraries.navigation.internal.di.n a(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.abt.ah ahVar, com.google.android.libraries.navigation.internal.bs.be beVar, long j7) {
        int i7;
        int iA;
        com.google.android.libraries.navigation.internal.di.j jVar = null;
        if ((ahVar.f10854b & 1) == 0) {
            return null;
        }
        com.google.android.libraries.navigation.internal.abt.aj ajVar = ahVar.f10856d;
        if (ajVar == null) {
            ajVar = com.google.android.libraries.navigation.internal.abt.aj.f10879a;
        }
        com.google.android.libraries.navigation.internal.di.n nVar = new com.google.android.libraries.navigation.internal.di.n(bVar);
        nVar.f22678a = "gmfc";
        nVar.r(j7);
        nVar.f22689l = bVar.b();
        nVar.t(true);
        long j8 = ahVar.f10874v;
        com.google.android.libraries.navigation.internal.di.ai aiVarF = nVar.f();
        com.google.android.libraries.navigation.internal.di.ai aiVar = com.google.android.libraries.navigation.internal.di.ai.f22597a;
        aiVarF.f22614r = j8;
        if ((ahVar.f10854b & 8388608) != 0) {
            nVar.f().f22615s = ahVar.f10875w;
            nVar.f().f22616t = ahVar.f10876x;
            nVar.f().f22617u = ahVar.f10877y;
            nVar.f().f22618v = ahVar.f10878z;
        }
        nVar.f().f22619w = ahVar.A;
        nVar.f().G = ajVar;
        if ((ahVar.f10854b & 32768) != 0) {
            nVar.f().f22603g = ahVar.f10870r;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z(ajVar.f10882c, ajVar.f10883d);
        nVar.u(zVar.b(), zVar.d());
        int i8 = ajVar.f10881b;
        if ((i8 & 32) != 0) {
            nVar.f22684g = ajVar.f10887h;
        }
        if ((i8 & 8) != 0) {
            nVar.f22686i = ajVar.f10885f;
        }
        int i9 = ahVar.f10854b;
        if ((i9 & 4) != 0) {
            nVar.f22682e = ahVar.f10858f;
        }
        if ((i8 & 4) != 0) {
            nVar.f22681d = ajVar.f10884e;
        }
        if ((i8 & 16) != 0) {
            nVar.f22687j = ajVar.f10886g;
        }
        if ((i8 & 64) != 0) {
            nVar.f22685h = ajVar.f10888i;
        }
        if ((i9 & 8) != 0) {
            nVar.f22683f = ahVar.f10859g;
        }
        if (ahVar.f10860h) {
            nVar.f().f22604h = true;
        }
        if (ajVar.f10889j) {
            nVar.f().f22599c = true;
        }
        com.google.android.libraries.navigation.internal.abt.bx bxVar = ajVar.f10890k;
        if (bxVar == null) {
            bxVar = com.google.android.libraries.navigation.internal.abt.bx.f11038a;
        }
        if (bxVar.f11041c) {
            nVar.f().f22598b = true;
        }
        int i10 = ahVar.f10854b;
        if ((i10 & 4096) != 0) {
            com.google.android.libraries.navigation.internal.di.ad adVar = new com.google.android.libraries.navigation.internal.di.ad((i10 & 8192) != 0 ? ahVar.f10868p : null, ahVar.f10867o);
            if (!bxVar.f11041c) {
                int i11 = bxVar.f11040b;
                if ((i11 & 2) != 0 && (i11 & 4) != 0 && (i10 & 16384) != 0) {
                    com.google.android.libraries.navigation.internal.di.ag.b(nVar, adVar, new com.google.android.libraries.geo.mapcore.api.model.z(bxVar.f11042d, bxVar.f11043e), ahVar.f10869q);
                }
            } else if ((ajVar.f10881b & 32) != 0) {
                com.google.android.libraries.navigation.internal.di.ag.b(nVar, adVar, zVar, ajVar.f10887h);
            }
        }
        if ((ahVar.f10854b & 2048) != 0) {
            nVar.f().J = ahVar.f10866n;
        }
        if ((ahVar.f10854b & 128) != 0) {
            nVar.f().K = ahVar.f10862j;
        }
        if ((ahVar.f10854b & 256) != 0) {
            nVar.f().L = ahVar.f10863k;
        }
        int i12 = ahVar.f10854b;
        if ((i12 & 512) != 0 && (i12 & 1024) != 0) {
            nVar.f().I = new com.google.android.libraries.geo.mapcore.api.model.z(ahVar.f10864l, ahVar.f10865m);
        }
        if ((ahVar.f10854b & 65536) != 0) {
            com.google.android.libraries.navigation.internal.di.ac acVar = ahVar.f10871s;
            if (acVar == null) {
                acVar = com.google.android.libraries.navigation.internal.di.ac.f22592a;
            }
            nVar.f().C = acVar;
        }
        if ((ahVar.f10854b & 131072) != 0) {
            com.google.android.libraries.navigation.internal.ach.d dVar = ahVar.f10872t;
            if (dVar == null) {
                dVar = com.google.android.libraries.navigation.internal.ach.d.f12899a;
            }
            nVar.f().D = dVar;
        }
        if ((ahVar.f10854b & 262144) != 0) {
            nVar.f().E = ahVar.f10873u;
        }
        if ((ahVar.f10855c & 64) != 0) {
            ca caVar = ahVar.P;
            if (caVar == null) {
                caVar = ca.f2621a;
            }
            nVar.f().F = caVar;
        }
        if ((ahVar.f10854b & 2) != 0) {
            com.google.android.libraries.navigation.internal.di.y yVar = ahVar.f10857e;
            if (yVar == null) {
                yVar = com.google.android.libraries.navigation.internal.di.y.f22740a;
            }
            nVar.f().M = yVar;
        }
        int size = bxVar.f11044f.size();
        if (size > 0) {
            int[] iArr = new int[size];
            for (int i13 = 0; i13 < size; i13++) {
                iArr[i13] = bxVar.f11044f.d(i13);
            }
            nVar.f().A = new ee(iArr);
        }
        nVar.f().f22611o = ahVar.C;
        nVar.f().f22608l = ahVar.D;
        nVar.f().f22609m = ahVar.E;
        nVar.f().f22610n = ahVar.F;
        if ((ahVar.f10854b & 536870912) != 0) {
            nVar.f().f22613q = ahVar.G;
        }
        if ((ahVar.f10854b & Integer.MIN_VALUE) != 0) {
            com.google.android.libraries.navigation.internal.yu.d dVar2 = ahVar.H;
            if (dVar2 == null) {
                dVar2 = com.google.android.libraries.navigation.internal.yu.d.f41229a;
            }
            nVar.f().f22620x = dVar2;
        }
        if ((ahVar.f10855c & 1) != 0) {
            nVar.f().f22621y = ahVar.I;
        }
        com.google.android.libraries.navigation.internal.bs.bd bdVarF = beVar.f();
        if (bdVarF != null) {
            nVar.f().f22606j = bdVarF.W;
        }
        if ((ajVar.f10881b & 512) != 0) {
            com.google.android.libraries.navigation.internal.abt.bg bgVar = ajVar.f10891l;
            if (bgVar == null) {
                bgVar = com.google.android.libraries.navigation.internal.abt.bg.f10973a;
            }
            com.google.android.libraries.navigation.internal.di.v vVar = new com.google.android.libraries.navigation.internal.di.v();
            vVar.f22731a.addAll(bgVar.f10975b);
            Iterator it = beVar.iterator();
            while (it.hasNext()) {
                com.google.android.libraries.navigation.internal.bs.bd bdVar = (com.google.android.libraries.navigation.internal.bs.bd) it.next();
                com.google.android.libraries.navigation.internal.abh.d dVar3 = (com.google.android.libraries.navigation.internal.abh.d) Collections.unmodifiableMap(bgVar.f10977d).get(Long.valueOf(bdVar.W));
                if (dVar3 != null) {
                    int i14 = dVar3.f10499b;
                    if ((i14 & 1) != 0 && (i14 & 2) != 0) {
                        long j9 = bdVar.W;
                        vVar.f22733c.a(j9, dVar3);
                        vVar.f22731a.c(j9);
                        double dC = bdVar.c(dVar3);
                        if (!Double.isNaN(dC)) {
                            long j10 = bdVar.W;
                            vVar.f22732b.b(j10, dC);
                            vVar.f22731a.c(j10);
                        }
                    }
                }
            }
            for (com.google.android.libraries.navigation.internal.abt.bd bdVar2 : bgVar.f10976c) {
                com.google.android.libraries.navigation.internal.afb.ai aiVar2 = new com.google.android.libraries.navigation.internal.afb.ai();
                Iterator it2 = beVar.iterator();
                while (it2.hasNext()) {
                    com.google.android.libraries.navigation.internal.bs.bd bdVar3 = (com.google.android.libraries.navigation.internal.bs.bd) it2.next();
                    com.google.android.libraries.navigation.internal.abh.d dVar4 = (com.google.android.libraries.navigation.internal.abh.d) Collections.unmodifiableMap(bdVar2.f10969i).get(Long.valueOf(bdVar3.W));
                    if (dVar4 != null) {
                        int i15 = dVar4.f10499b;
                        if ((i15 & 1) != 0 && (i15 & 2) != 0) {
                            double dC2 = bdVar3.c(dVar4);
                            if (!Double.isNaN(dC2)) {
                                aiVar2.b(bdVar3.W, dC2);
                            }
                        }
                    }
                }
                int i16 = ((bdVar2.f10962b & 128) == 0 || (iA = com.google.android.libraries.navigation.internal.zw.h.a(bdVar2.f10971k)) == 0) ? com.google.android.libraries.navigation.internal.zw.h.f42764a : iA;
                com.google.android.libraries.navigation.internal.di.a aVar = new com.google.android.libraries.navigation.internal.di.a(bdVar2.f10963c, new com.google.android.libraries.navigation.internal.di.m(bdVar2.f10964d, Math.sqrt(bdVar2.f10965e)), bdVar2.f10966f, aiVar2, bdVar2.f10968h);
                boolean z6 = bdVar2.f10970j;
                aVar.f22590g = z6;
                float f7 = bdVar2.f10967g;
                aVar.f22588e = f7;
                aVar.f22591h = i16;
                com.google.android.libraries.navigation.internal.di.b bVar2 = new com.google.android.libraries.navigation.internal.di.b(aVar.f22584a, aVar.f22585b, aVar.f22586c, aVar.f22587d, f7, aVar.f22589f, z6, i16);
                vVar.f22734d.add(bVar2);
                vVar.f22731a.d(bVar2.c());
            }
            nVar.f().f22605i = new com.google.android.libraries.navigation.internal.di.w(vVar.f22731a, vVar.f22732b, vVar.f22733c, vVar.f22734d);
        }
        com.google.android.libraries.navigation.internal.abt.ad adVar2 = ahVar.K;
        if (adVar2 == null) {
            adVar2 = com.google.android.libraries.navigation.internal.abt.ad.f10842a;
        }
        int size2 = adVar2.f10844b.size();
        if (size2 >= 3) {
            com.google.android.libraries.navigation.internal.di.j jVar2 = new com.google.android.libraries.navigation.internal.di.j();
            com.google.android.libraries.navigation.internal.di.i iVar = null;
            int i17 = 0;
            while (i17 + 2 < size2) {
                int i18 = i17 / 3;
                com.google.android.libraries.navigation.internal.abt.af afVar = adVar2.f10846d.size() > i18 ? (com.google.android.libraries.navigation.internal.abt.af) adVar2.f10846d.get(i18) : com.google.android.libraries.navigation.internal.abt.af.f10847a;
                if (afVar.f10850c) {
                    i7 = afVar.f10849b;
                    if ((i7 & 2) != 0 || (i7 & 4) == 0) {
                        iVar = null;
                    } else {
                        com.google.android.libraries.navigation.internal.abh.d dVar5 = afVar.f10851d;
                        if (dVar5 == null) {
                            dVar5 = com.google.android.libraries.navigation.internal.abh.d.f10497a;
                        }
                        com.google.android.libraries.navigation.internal.abh.d dVar6 = afVar.f10852e;
                        if (dVar6 == null) {
                            dVar6 = com.google.android.libraries.navigation.internal.abh.d.f10497a;
                        }
                        iVar = new com.google.android.libraries.navigation.internal.di.i(dVar5, dVar6);
                    }
                } else if (i17 == 0) {
                    i17 = 0;
                    i7 = afVar.f10849b;
                    if ((i7 & 2) != 0) {
                        iVar = null;
                    } else {
                        iVar = null;
                    }
                }
                int iD = adVar2.f10844b.d(i17);
                int iD2 = adVar2.f10845c.d(i17);
                int i19 = i17 + 1;
                int iD3 = adVar2.f10844b.d(i19);
                int iD4 = adVar2.f10845c.d(i19);
                int i20 = i17 + 2;
                int iD5 = adVar2.f10844b.d(i20);
                int iD6 = adVar2.f10845c.d(i20);
                jVar2.f22669b = new com.google.android.libraries.geo.mapcore.api.model.z(iD, iD2);
                if (iD3 == iD && iD4 == iD2) {
                    jVar2.e(new com.google.android.libraries.geo.mapcore.api.model.z(iD5, iD6), iVar);
                } else {
                    jVar2.d(new com.google.android.libraries.geo.mapcore.api.model.z(iD3, iD4), new com.google.android.libraries.geo.mapcore.api.model.z(iD5, iD6), iVar);
                }
                i17 += 3;
            }
            jVar = jVar2;
        }
        if (jVar != null) {
            com.google.android.libraries.navigation.internal.di.ag.a(nVar, jVar);
        }
        if ((ahVar.f10855c & 4) != 0) {
            com.google.android.libraries.navigation.internal.di.ao aoVar = ahVar.L;
            if (aoVar == null) {
                aoVar = com.google.android.libraries.navigation.internal.di.ao.f22630a;
            }
            nVar.f().B = aoVar;
        }
        for (com.google.android.libraries.navigation.internal.abt.am amVar : ahVar.J) {
            int iA2 = com.google.android.libraries.navigation.internal.abt.ao.a(amVar.f10920b);
            if (iA2 == 0) {
                iA2 = com.google.android.libraries.navigation.internal.abt.ao.f10925a;
            }
            if (iA2 == com.google.android.libraries.navigation.internal.abt.ao.f10929e && amVar.f10921c == 19 && amVar.f10922d > 0) {
                nVar.f().f22612p = true;
            }
        }
        if ((ahVar.f10855c & 128) != 0) {
            com.google.android.libraries.navigation.internal.abt.bv bvVar = ahVar.Q;
            if (bvVar == null) {
                bvVar = com.google.android.libraries.navigation.internal.abt.bv.f11027a;
            }
            nVar.f().H = bvVar;
        }
        return nVar;
    }

    public static com.google.android.libraries.navigation.internal.abt.bp b(com.google.android.libraries.navigation.internal.bs.be beVar, boolean z6, boolean z7) {
        com.google.android.libraries.navigation.internal.abt.bn bnVar = (com.google.android.libraries.navigation.internal.abt.bn) com.google.android.libraries.navigation.internal.abt.bp.f10999a.q();
        com.google.android.libraries.navigation.internal.bs.bd bdVarF = beVar.f();
        if (bdVarF != null) {
            if (!bnVar.f15117b.G()) {
                bnVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.bp bpVar = (com.google.android.libraries.navigation.internal.abt.bp) bnVar.f15117b;
            bpVar.f11001b |= 1;
            bpVar.f11002c = bdVarF.W;
        }
        Iterator it = beVar.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.bs.bd bdVar = (com.google.android.libraries.navigation.internal.bs.bd) it.next();
            com.google.android.libraries.geo.mapcore.api.model.au auVarC = bdVar.C();
            com.google.android.libraries.navigation.internal.bs.bn[] bnVarArrZ = bdVar.Z();
            com.google.android.libraries.navigation.internal.abt.bq bqVar = (com.google.android.libraries.navigation.internal.abt.bq) com.google.android.libraries.navigation.internal.abt.br.f11005a.q();
            com.google.android.libraries.navigation.internal.abh.e eVar = (com.google.android.libraries.navigation.internal.abh.e) com.google.android.libraries.navigation.internal.abh.f.f10502a.q();
            int iA = auVarC.a();
            com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
            for (int i7 = 0; i7 < iA; i7++) {
                auVarC.e(i7, zVar);
                int i8 = zVar.f3783a;
                if (!eVar.f15117b.G()) {
                    eVar.x();
                }
                com.google.android.libraries.navigation.internal.abh.f fVar = (com.google.android.libraries.navigation.internal.abh.f) eVar.f15117b;
                com.google.android.libraries.navigation.internal.adh.bq bqVar2 = fVar.f10504b;
                if (!bqVar2.c()) {
                    fVar.f10504b = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar2);
                }
                fVar.f10504b.h(i8);
                int i9 = zVar.f3784b;
                if (!eVar.f15117b.G()) {
                    eVar.x();
                }
                com.google.android.libraries.navigation.internal.abh.f fVar2 = (com.google.android.libraries.navigation.internal.abh.f) eVar.f15117b;
                com.google.android.libraries.navigation.internal.adh.bq bqVar3 = fVar2.f10505c;
                if (!bqVar3.c()) {
                    fVar2.f10505c = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar3);
                }
                fVar2.f10505c.h(i9);
            }
            if (!bqVar.f15117b.G()) {
                bqVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.br brVar = (com.google.android.libraries.navigation.internal.abt.br) bqVar.f15117b;
            com.google.android.libraries.navigation.internal.abh.f fVar3 = (com.google.android.libraries.navigation.internal.abh.f) eVar.v();
            fVar3.getClass();
            brVar.f11008c = fVar3;
            brVar.f11007b |= 1;
            iMax = Math.max(iMax, bdVar.f20985m);
            if (com.google.android.libraries.navigation.internal.pb.e.a(bdVar.f20980h)) {
                com.google.android.libraries.navigation.internal.pb.d dVarA = null;
                for (com.google.android.libraries.navigation.internal.bs.bn bnVar2 : bnVarArrZ) {
                    int i10 = bnVar2.f21043k;
                    while (((com.google.android.libraries.navigation.internal.abt.br) bqVar.f15117b).f11011f.size() < i10) {
                        if (dVarA == null) {
                            com.google.android.libraries.navigation.internal.abh.a aVar = (com.google.android.libraries.navigation.internal.abh.a) com.google.android.libraries.navigation.internal.abh.b.f10492a.q();
                            if (!aVar.f15117b.G()) {
                                aVar.x();
                            }
                            com.google.android.libraries.navigation.internal.abh.b bVar = (com.google.android.libraries.navigation.internal.abh.b) aVar.f15117b;
                            bVar.f10494b |= 2;
                            bVar.f10496d = true;
                            bqVar.d(aVar);
                        } else {
                            bqVar.e(dVarA.c());
                        }
                    }
                    dVarA = com.google.android.libraries.navigation.internal.pb.d.a(bnVar2.D);
                }
            }
            if (z6) {
                if (bdVar.R()) {
                    ig igVar = bdVar.f20991s;
                    if (igVar != null) {
                        for (gt gtVar : igVar.f14154c) {
                            bqVar.f(gtVar.f14002c);
                            bqVar.c((int) gtVar.f14003d);
                        }
                    }
                } else {
                    int i11 = 0;
                    int i12 = 0;
                    for (com.google.android.libraries.navigation.internal.bs.bn bnVar3 : bnVarArrZ) {
                        i12 += bnVar3.f21044l;
                        i11 += bnVar3.f21046n;
                        bqVar.f(i12);
                        bqVar.c(i11);
                    }
                }
            }
            long j7 = bdVar.W;
            com.google.android.libraries.navigation.internal.abt.br brVar2 = (com.google.android.libraries.navigation.internal.abt.br) bqVar.v();
            brVar2.getClass();
            if (!bnVar.f15117b.G()) {
                bnVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.bp bpVar2 = (com.google.android.libraries.navigation.internal.abt.bp) bnVar.f15117b;
            cs csVar = bpVar2.f11004e;
            if (!csVar.f15185b) {
                bpVar2.f11004e = csVar.a();
            }
            bpVar2.f11004e.put(Long.valueOf(j7), brVar2);
        }
        if (!bnVar.f15117b.G()) {
            bnVar.x();
        }
        com.google.android.libraries.navigation.internal.abt.bp bpVar3 = (com.google.android.libraries.navigation.internal.abt.bp) bnVar.f15117b;
        bpVar3.f11001b |= 2;
        bpVar3.f11003d = iMax;
        return (com.google.android.libraries.navigation.internal.abt.bp) bnVar.v();
    }

    public static void c(com.google.android.libraries.navigation.internal.kc.a aVar, List list) {
        Iterator it = list.iterator();
        com.google.android.libraries.navigation.internal.kd.y yVar = null;
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.abt.am amVar = (com.google.android.libraries.navigation.internal.abt.am) it.next();
            int iA = com.google.android.libraries.navigation.internal.abt.ao.a(amVar.f10920b);
            if (iA == 0) {
                iA = com.google.android.libraries.navigation.internal.abt.ao.f10925a;
            }
            if (iA == 0) {
                throw null;
            }
            switch (iA - 1) {
                case 1:
                    yVar = com.google.android.libraries.navigation.internal.kd.ag.f27337g;
                    break;
                case 2:
                    yVar = com.google.android.libraries.navigation.internal.kd.ag.f27335e;
                    break;
                case 3:
                    yVar = com.google.android.libraries.navigation.internal.kd.ag.f27336f;
                    break;
                case 4:
                    yVar = com.google.android.libraries.navigation.internal.kd.ag.f27342l;
                    break;
                case 5:
                    yVar = com.google.android.libraries.navigation.internal.kd.ag.f27350t;
                    break;
                case 6:
                    yVar = com.google.android.libraries.navigation.internal.kd.ag.f27348r;
                    break;
                case 7:
                    yVar = com.google.android.libraries.navigation.internal.kd.ag.f27349s;
                    break;
            }
            if (yVar != null) {
                ((com.google.android.libraries.navigation.internal.kb.j) aVar.a(yVar)).c(amVar.f10921c, amVar.f10922d);
            }
        }
    }

    public static void d(com.google.android.libraries.navigation.internal.ir.e eVar, List list, cu cuVar, long j7) {
        com.google.android.libraries.navigation.internal.hp.d dVar;
        int i7;
        cl clVar = new cl((cn) cuVar.t());
        while (clVar.hasNext()) {
            if (clVar.next().a() < j7) {
                clVar.remove();
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.abt.l lVar = (com.google.android.libraries.navigation.internal.abt.l) it.next();
            if (!cuVar.containsKey(lVar.f11087c)) {
                int iA = com.google.android.libraries.navigation.internal.abt.j.a(lVar.f11088d);
                if (iA == 0) {
                    iA = com.google.android.libraries.navigation.internal.abt.j.f11079a;
                }
                if (iA == 0) {
                    throw null;
                }
                int i8 = iA - 1;
                if (i8 == 1) {
                    dVar = com.google.android.libraries.navigation.internal.hp.d.DEV;
                } else if (i8 == 2) {
                    dVar = com.google.android.libraries.navigation.internal.hp.d.GOOGLERS;
                } else if (i8 != 3) {
                    com.google.android.libraries.navigation.internal.ye.h hVar = (com.google.android.libraries.navigation.internal.ye.h) f2714a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(FtpReply.REPLY_221_CLOSING_CONTROL_CONNECTION);
                    int iA2 = com.google.android.libraries.navigation.internal.abt.j.a(lVar.f11088d);
                    if (iA2 == 0) {
                        iA2 = com.google.android.libraries.navigation.internal.abt.j.f11079a;
                    }
                    int i9 = iA2 - 1;
                    if (iA2 == 0) {
                        throw null;
                    }
                    hVar.q("Debug toast raised with invalid audience %d", i9);
                    dVar = com.google.android.libraries.navigation.internal.hp.d.DEV;
                } else {
                    dVar = com.google.android.libraries.navigation.internal.hp.d.PARTNERS;
                }
                eVar.a(new com.google.android.libraries.navigation.internal.hp.e(lVar.f11087c, dVar));
                if ((lVar.f11086b & 4) != 0 && (i7 = lVar.f11089e) > 0) {
                    cuVar.b(lVar.f11087c, (((long) i7) * 1000) + j7);
                }
            }
        }
    }
}
