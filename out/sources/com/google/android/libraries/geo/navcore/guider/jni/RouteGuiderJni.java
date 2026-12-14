package com.google.android.libraries.geo.navcore.guider.jni;

import androidx.tracing.Trace;
import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.abi.ac;
import com.google.android.libraries.navigation.internal.abi.af;
import com.google.android.libraries.navigation.internal.abi.ah;
import com.google.android.libraries.navigation.internal.abi.ai;
import com.google.android.libraries.navigation.internal.abi.aj;
import com.google.android.libraries.navigation.internal.abi.ak;
import com.google.android.libraries.navigation.internal.abi.an;
import com.google.android.libraries.navigation.internal.abi.ap;
import com.google.android.libraries.navigation.internal.abi.as;
import com.google.android.libraries.navigation.internal.abi.at;
import com.google.android.libraries.navigation.internal.abi.au;
import com.google.android.libraries.navigation.internal.abi.g;
import com.google.android.libraries.navigation.internal.abi.h;
import com.google.android.libraries.navigation.internal.abi.q;
import com.google.android.libraries.navigation.internal.aco.ab;
import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.hu;
import com.google.android.libraries.navigation.internal.afa.ee;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bs;
import com.google.android.libraries.navigation.internal.bs.cc;
import com.google.android.libraries.navigation.internal.di.o;
import com.google.android.libraries.navigation.internal.nk.d;
import com.google.android.libraries.navigation.internal.nk.e;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.zp.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class RouteGuiderJni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5326a;

    static {
        NativeHelper.c();
        nativeInitClass();
    }

    /* JADX WARN: Code duplicated, block: B:311:0x067c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x068e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:? A[Catch: all -> 0x063c, SYNTHETIC, TRY_LEAVE, TryCatch #14 {all -> 0x063c, blocks: (B:302:0x0685, B:301:0x0682, B:258:0x0638, B:273:0x0652, B:272:0x064f, B:280:0x065e, B:279:0x065b, B:287:0x066a, B:286:0x0667, B:297:0x067c, B:282:0x0661, B:256:0x0630, B:268:0x0649, B:250:0x061b, B:251:0x0620, B:234:0x05b7, B:236:0x05cf, B:239:0x05d9, B:241:0x05f0, B:243:0x05f8, B:244:0x05fb, B:246:0x0607, B:247:0x060d, B:248:0x0612, B:275:0x0655, B:217:0x0548, B:219:0x0558, B:222:0x0562, B:224:0x0576, B:225:0x0579, B:227:0x058d, B:228:0x0590), top: B:318:0x000d, inners: #0, #2, #3, #6, #9, #11, #12 }] */
    /* JADX WARN: Code duplicated, block: B:357:? A[SYNTHETIC] */
    public RouteGuiderJni(bd bdVar, o oVar, double d7) throws Throwable {
        d dVar;
        Throwable th;
        Throwable th2;
        int i7;
        int i8;
        ac acVar;
        com.google.android.libraries.navigation.internal.pb.d dVarA;
        int i9;
        RouteGuiderJni routeGuiderJni = this;
        d dVarB = e.b("RouteGuiderJni");
        try {
            try {
                d dVarB2 = e.b("RouteGuiderJni.serializeTripProto");
                try {
                    an anVar = (an) as.f10568a.q();
                    long j7 = bdVar.W;
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    bi biVar = anVar.f15117b;
                    as asVar = (as) biVar;
                    asVar.f10570b |= 32;
                    asVar.f10577i = j7;
                    al alVar = bdVar.f20980h;
                    if (!biVar.G()) {
                        anVar.x();
                    }
                    as asVar2 = (as) anVar.f15117b;
                    asVar2.f10571c = alVar.f14776k;
                    int i10 = 1;
                    asVar2.f10570b |= 1;
                    boolean zS = bdVar.S();
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    as asVar3 = (as) anVar.f15117b;
                    asVar3.f10570b |= 2;
                    asVar3.f10572d = zS;
                    boolean z6 = bdVar.n() == 2;
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    as asVar4 = (as) anVar.f15117b;
                    asVar4.f10570b |= 16384;
                    asVar4.f10587s = z6;
                    ab abVarO = bdVar.C().c().o();
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    as asVar5 = (as) anVar.f15117b;
                    abVarO.getClass();
                    asVar5.f10574f = abVarO;
                    asVar5.f10570b |= 8;
                    int i11 = bdVar.f20985m;
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    as asVar6 = (as) anVar.f15117b;
                    asVar6.f10570b |= 4;
                    asVar6.f10573e = i11;
                    bn[] bnVarArrZ = bdVar.Z();
                    al alVar2 = bdVar.f20980h;
                    ArrayList arrayList = new ArrayList();
                    int length = bnVarArrZ.length;
                    int i12 = 0;
                    while (i12 < length) {
                        try {
                            bn bnVar = bnVarArrZ[i12];
                            aj ajVar = (aj) ak.f10529a.q();
                            int i13 = bnVar.f21043k;
                            if (!ajVar.f15117b.G()) {
                                ajVar.x();
                            }
                            bi biVar2 = ajVar.f15117b;
                            ak akVar = (ak) biVar2;
                            bn[] bnVarArr = bnVarArrZ;
                            akVar.f10531b |= i10;
                            akVar.f10532c = i13;
                            int i14 = bnVar.f21041i;
                            if (!biVar2.G()) {
                                ajVar.x();
                            }
                            bi biVar3 = ajVar.f15117b;
                            ak akVar2 = (ak) biVar3;
                            akVar2.f10531b |= 2;
                            akVar2.f10533d = i14;
                            int i15 = bnVar.f21044l;
                            if (!biVar3.G()) {
                                ajVar.x();
                            }
                            bi biVar4 = ajVar.f15117b;
                            ak akVar3 = (ak) biVar4;
                            akVar3.f10531b |= 4;
                            akVar3.f10534e = i15;
                            l lVar = bnVar.f21036d;
                            if (!biVar4.G()) {
                                ajVar.x();
                            }
                            bi biVar5 = ajVar.f15117b;
                            ak akVar4 = (ak) biVar5;
                            akVar4.f10536g = lVar.F;
                            akVar4.f10531b |= 8;
                            int i16 = bnVar.f21046n;
                            if (!biVar5.G()) {
                                ajVar.x();
                            }
                            bi biVar6 = ajVar.f15117b;
                            ak akVar5 = (ak) biVar6;
                            akVar5.f10531b |= 16;
                            akVar5.f10537h = i16;
                            hq hqVar = bnVar.f21037e;
                            if (!biVar6.G()) {
                                ajVar.x();
                            }
                            bi biVar7 = ajVar.f15117b;
                            ak akVar6 = (ak) biVar7;
                            akVar6.f10539j = hqVar.f14070d;
                            akVar6.f10531b |= 64;
                            hs hsVar = bnVar.f21038f;
                            if (!biVar7.G()) {
                                ajVar.x();
                            }
                            ak akVar7 = (ak) ajVar.f15117b;
                            akVar7.f10540k = hsVar.f14082j;
                            akVar7.f10531b |= 128;
                            List list = bnVar.A;
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                bs bsVar = (bs) it.next();
                                int iOrdinal = bsVar.f21073a.ordinal();
                                if (iOrdinal == 0) {
                                    i9 = ah.f10516a;
                                } else if (iOrdinal == i10) {
                                    i9 = ah.f10517b;
                                } else {
                                    if (iOrdinal != 2) {
                                        if (iOrdinal != 3) {
                                            throw new IllegalStateException("Unexpected eventTypeEnum value: " + bsVar.f21073a.f13624e);
                                        }
                                        i9 = ah.f10519d;
                                        th2 = th;
                                        if (dVarB2 == null) {
                                            throw th2;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                            throw th2;
                                        }
                                    }
                                    i9 = ah.f10518c;
                                }
                                af afVar = (af) ai.f10521a.q();
                                Iterator it2 = it;
                                int i17 = bsVar.f21076d;
                                int i18 = length;
                                if (!afVar.f15117b.G()) {
                                    afVar.x();
                                }
                                bi biVar8 = afVar.f15117b;
                                dVar = dVarB;
                                try {
                                    ai aiVar = (ai) biVar8;
                                    aiVar.f10523b |= 1;
                                    aiVar.f10524c = i17;
                                    int i19 = bsVar.f21075c;
                                    if (!biVar8.G()) {
                                        afVar.x();
                                    }
                                    bi biVar9 = afVar.f15117b;
                                    ai aiVar2 = (ai) biVar9;
                                    aiVar2.f10523b |= 2;
                                    aiVar2.f10525d = i19;
                                    int i20 = bsVar.f21074b;
                                    if (!biVar9.G()) {
                                        afVar.x();
                                    }
                                    bi biVar10 = afVar.f15117b;
                                    ai aiVar3 = (ai) biVar10;
                                    aiVar3.f10523b |= 4;
                                    aiVar3.f10526e = i20;
                                    if (!biVar10.G()) {
                                        afVar.x();
                                    }
                                    bi biVar11 = afVar.f15117b;
                                    ai aiVar4 = (ai) biVar11;
                                    int i21 = i9 - 1;
                                    if (i9 == 0) {
                                        throw null;
                                    }
                                    aiVar4.f10527f = i21;
                                    aiVar4.f10523b |= 8;
                                    boolean z7 = bsVar.f21077e;
                                    if (!biVar11.G()) {
                                        afVar.x();
                                    }
                                    ai aiVar5 = (ai) afVar.f15117b;
                                    aiVar5.f10523b |= 16;
                                    aiVar5.f10528g = z7;
                                    arrayList2.add((ai) afVar.v());
                                    routeGuiderJni = this;
                                    it = it2;
                                    length = i18;
                                    dVarB = dVar;
                                    i10 = 1;
                                } catch (Throwable th4) {
                                    th = th4;
                                    th2 = th;
                                    if (dVarB2 == null) {
                                        throw th2;
                                    }
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                            d dVar2 = dVarB;
                            int i22 = length;
                            if (!ajVar.f15117b.G()) {
                                ajVar.x();
                            }
                            ak akVar8 = (ak) ajVar.f15117b;
                            bz bzVar = akVar8.f10535f;
                            if (!bzVar.c()) {
                                akVar8.f10535f = bi.y(bzVar);
                            }
                            com.google.android.libraries.navigation.internal.adh.b.n(arrayList2, akVar8.f10535f);
                            if (com.google.android.libraries.navigation.internal.pb.e.a(alVar2) && (dVarA = com.google.android.libraries.navigation.internal.pb.d.a(bnVar.D)) != null) {
                                com.google.android.libraries.navigation.internal.abh.b bVarC = dVarA.c();
                                if (!ajVar.f15117b.G()) {
                                    ajVar.x();
                                }
                                ak akVar9 = (ak) ajVar.f15117b;
                                bVarC.getClass();
                                akVar9.f10538i = bVarC;
                                akVar9.f10531b |= 32;
                            }
                            arrayList.add((ak) ajVar.v());
                            i12++;
                            routeGuiderJni = this;
                            bnVarArrZ = bnVarArr;
                            length = i22;
                            dVarB = dVar2;
                            i10 = 1;
                        } catch (Throwable th5) {
                            th = th5;
                            dVar = dVarB;
                        }
                    }
                    dVar = dVarB;
                    anVar.c(arrayList);
                    boolean z8 = bdVar.f20981i;
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    as asVar7 = (as) anVar.f15117b;
                    asVar7.f10570b |= 16;
                    asVar7.f10576h = z8;
                    er<cc> erVar = bdVar.f20987o;
                    ArrayList arrayList3 = new ArrayList();
                    for (cc ccVar : erVar) {
                        at atVar = (at) au.f10589a.q();
                        com.google.android.libraries.navigation.internal.aed.b bVarC2 = ccVar.c().c();
                        if (!atVar.f15117b.G()) {
                            atVar.x();
                        }
                        au auVar = (au) atVar.f15117b;
                        bVarC2.getClass();
                        auVar.f10592c = bVarC2;
                        auVar.f10591b |= 1;
                        int iB = ccVar.b();
                        if (!atVar.f15117b.G()) {
                            atVar.x();
                        }
                        au auVar2 = (au) atVar.f15117b;
                        auVar2.f10591b |= 2;
                        auVar2.f10593d = iB;
                        arrayList3.add((au) atVar.v());
                    }
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    as asVar8 = (as) anVar.f15117b;
                    bz bzVar2 = asVar8.f10579k;
                    if (!bzVar2.c()) {
                        asVar8.f10579k = bi.y(bzVar2);
                    }
                    com.google.android.libraries.navigation.internal.adh.b.n(arrayList3, asVar8.f10579k);
                    boolean zT = bdVar.T();
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    as asVar9 = (as) anVar.f15117b;
                    asVar9.f10570b |= 128;
                    asVar9.f10580l = zT;
                    r rVarN = bdVar.x().n();
                    ar.q(rVarN);
                    com.google.android.libraries.navigation.internal.aed.b bVarC3 = rVarN.c();
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    as asVar10 = (as) anVar.f15117b;
                    bVarC3.getClass();
                    asVar10.f10581m = bVarC3;
                    asVar10.f10570b |= 256;
                    int i23 = bdVar.N.f17156l;
                    if (!anVar.f15117b.G()) {
                        anVar.x();
                    }
                    as asVar11 = (as) anVar.f15117b;
                    asVar11.f10570b |= 8192;
                    asVar11.f10586r = i23;
                    ig igVar = bdVar.f20991s;
                    if (igVar != null) {
                        if (!anVar.f15117b.G()) {
                            anVar.x();
                        }
                        as asVar12 = (as) anVar.f15117b;
                        asVar12.f10578j = igVar;
                        asVar12.f10570b |= 64;
                    }
                    int iA = hu.a(bdVar.N.f17157m);
                    iA = iA == 0 ? hu.f17140b : iA;
                    int i24 = iA - 1;
                    try {
                        if (iA == 0) {
                            throw null;
                        }
                        if (i24 == 0) {
                            i7 = com.google.android.libraries.navigation.internal.abi.ar.f10563a;
                        } else if (i24 == 1) {
                            i7 = com.google.android.libraries.navigation.internal.abi.ar.f10564b;
                        } else if (i24 == 2) {
                            i7 = com.google.android.libraries.navigation.internal.abi.ar.f10565c;
                        } else {
                            if (i24 != 3) {
                                int iA2 = hu.a(bdVar.N.f17157m);
                                iA2 = iA2 == 0 ? hu.f17140b : iA2;
                                int i25 = iA2 - 1;
                                if (iA2 == 0) {
                                    throw null;
                                }
                                throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(i25, "Unexpected tripOrderEnum value: "));
                            }
                            i7 = com.google.android.libraries.navigation.internal.abi.ar.f10566d;
                        }
                        if (!anVar.f15117b.G()) {
                            anVar.x();
                        }
                        as asVar13 = (as) anVar.f15117b;
                        int i26 = i7 - 1;
                        if (i7 == 0) {
                            throw null;
                        }
                        asVar13.f10584p = i26;
                        asVar13.f10570b |= 2048;
                        int iOrdinal2 = bdVar.O.ordinal();
                        if (iOrdinal2 == 0) {
                            i8 = ap.f10558a;
                        } else if (iOrdinal2 == 1) {
                            i8 = ap.f10559b;
                        } else {
                            if (iOrdinal2 != 2) {
                                throw new IllegalStateException("Unexpected value: ".concat(String.valueOf(bdVar.O)));
                            }
                            i8 = ap.f10560c;
                        }
                        if (!anVar.f15117b.G()) {
                            anVar.x();
                        }
                        as asVar14 = (as) anVar.f15117b;
                        int i27 = i8 - 1;
                        if (i8 == 0) {
                            throw null;
                        }
                        asVar14.f10585q = i27;
                        asVar14.f10570b |= 4096;
                        if (com.google.android.libraries.navigation.internal.pb.e.a(bdVar.f20980h)) {
                            com.google.android.libraries.navigation.internal.pb.d dVarO = bdVar.x().o();
                            if (dVarO == null) {
                                bn[] bnVarArr2 = bdVar.f20982j;
                                dVarO = bnVarArr2.length == 0 ? null : com.google.android.libraries.navigation.internal.pb.d.a(bnVarArr2[0].D);
                            }
                            if (dVarO != null) {
                                com.google.android.libraries.navigation.internal.abh.b bVarC4 = dVarO.c();
                                if (!anVar.f15117b.G()) {
                                    anVar.x();
                                }
                                as asVar15 = (as) anVar.f15117b;
                                bVarC4.getClass();
                                asVar15.f10582n = bVarC4;
                                asVar15.f10570b |= 512;
                            }
                            com.google.android.libraries.navigation.internal.pb.d dVarO2 = bdVar.y().o();
                            if (dVarO2 != null) {
                                com.google.android.libraries.navigation.internal.abh.b bVarC5 = dVarO2.c();
                                if (!anVar.f15117b.G()) {
                                    anVar.x();
                                }
                                as asVar16 = (as) anVar.f15117b;
                                bVarC5.getClass();
                                asVar16.f10583o = bVarC5;
                                asVar16.f10570b |= 1024;
                            }
                        }
                        byte[] bArrM = ((as) anVar.v()).m();
                        if (dVarB2 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th6) {
                                th = th6;
                                th = th;
                                if (dVar != null) {
                                    throw th;
                                }
                                try {
                                    Trace.endSection();
                                    throw th;
                                } catch (Throwable th7) {
                                    th.addSuppressed(th7);
                                    throw th;
                                }
                            }
                        }
                        d dVarB3 = e.b("RouteGuiderJni.serializeGuiderParamsProto");
                        try {
                            g gVar = (g) h.f10614a.q();
                            if (!gVar.f15117b.G()) {
                                gVar.x();
                            }
                            bi biVar12 = gVar.f15117b;
                            h hVar = (h) biVar12;
                            hVar.f10616b |= 1;
                            hVar.f10617c = false;
                            if (!biVar12.G()) {
                                gVar.x();
                            }
                            bi biVar13 = gVar.f15117b;
                            h hVar2 = (h) biVar13;
                            hVar2.f10616b |= 2;
                            hVar2.f10618d = false;
                            if (!biVar13.G()) {
                                gVar.x();
                            }
                            h hVar3 = (h) gVar.f15117b;
                            hVar3.f10616b |= 4;
                            hVar3.f10619e = d7;
                            byte[] bArrM2 = ((h) gVar.v()).m();
                            if (dVarB3 != null) {
                                Trace.endSection();
                            }
                            d dVarB4 = e.b("RouteGuiderJni.serializeRouteFromLocationProto");
                            if (oVar == null) {
                                acVar = null;
                            } else {
                                try {
                                    com.google.android.libraries.navigation.internal.abi.ab abVar = (com.google.android.libraries.navigation.internal.abi.ab) ac.f10508a.q();
                                    com.google.android.libraries.navigation.internal.aed.b bVarC6 = oVar.p().c();
                                    if (!abVar.f15117b.G()) {
                                        abVar.x();
                                    }
                                    ac acVar2 = (ac) abVar.f15117b;
                                    bVarC6.getClass();
                                    acVar2.f10511c = bVarC6;
                                    acVar2.f10510b |= 1;
                                    ee eeVar = oVar.o().A;
                                    if (eeVar != null) {
                                        if (!abVar.f15117b.G()) {
                                            abVar.x();
                                        }
                                        ac acVar3 = (ac) abVar.f15117b;
                                        bq bqVar = acVar3.f10512d;
                                        if (!bqVar.c()) {
                                            acVar3.f10512d = bi.w(bqVar);
                                        }
                                        com.google.android.libraries.navigation.internal.adh.b.n(eeVar, acVar3.f10512d);
                                    }
                                    acVar = (ac) abVar.v();
                                } catch (Throwable th8) {
                                    if (dVarB4 == null) {
                                        throw th8;
                                    }
                                    try {
                                        Trace.endSection();
                                        throw th8;
                                    } catch (Throwable th9) {
                                        th8.addSuppressed(th9);
                                        throw th8;
                                    }
                                }
                            }
                            byte[] bArrM3 = acVar != null ? acVar.m() : new byte[0];
                            if (dVarB4 != null) {
                                Trace.endSection();
                            }
                            d dVarB5 = e.b("RouteGuiderJni.nativeCreateGuider");
                            try {
                                this.f5326a = nativeCreateGuider(bArrM, bArrM2, bArrM3);
                                if (dVarB5 != null) {
                                    Trace.endSection();
                                }
                                if (dVar != null) {
                                    Trace.endSection();
                                }
                            } catch (Throwable th10) {
                                if (dVarB5 == null) {
                                    throw th10;
                                }
                                try {
                                    Trace.endSection();
                                    throw th10;
                                } catch (Throwable th11) {
                                    th10.addSuppressed(th11);
                                    throw th10;
                                }
                            }
                        } catch (Throwable th12) {
                            if (dVarB3 == null) {
                                throw th12;
                            }
                            try {
                                Trace.endSection();
                                throw th12;
                            } catch (Throwable th13) {
                                th12.addSuppressed(th13);
                                throw th12;
                            }
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        th2 = th;
                        if (dVarB2 == null) {
                            throw th2;
                        }
                        Trace.endSection();
                        throw th2;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    dVar = dVarB;
                }
            } catch (Throwable th16) {
                th = th16;
                dVar = dVarB;
            }
        } catch (Throwable th17) {
            th = th17;
            th = th;
            if (dVar != null) {
                throw th;
            }
            Trace.endSection();
            throw th;
        }
    }

    public static q a(byte[] bArr) {
        try {
            bi biVarV = bi.v(q.f10634a, bArr, 0, bArr.length, com.google.android.libraries.navigation.internal.adh.ar.b());
            bi.I(biVarV);
            return (q) biVarV;
        } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    private native void nativeClearTrafficData(long j7);

    private native long nativeCreateGuider(byte[] bArr, byte[] bArr2, byte[] bArr3);

    private native void nativeDeleteGuider(long j7);

    private static native boolean nativeInitClass();

    private native boolean nativeIsOnRoute(long j7);

    private native void nativeUpdateTrafficData(long j7, byte[] bArr, int i7, int i8);

    public final void b() {
        if (this.f5326a == 0) {
            throw new IllegalStateException("Guider is not initialized.");
        }
    }

    public final synchronized void c() {
        long j7 = this.f5326a;
        if (j7 != 0) {
            nativeDeleteGuider(j7);
            this.f5326a = 0L;
        }
    }

    public final void d(ig igVar, int i7, int i8) {
        b();
        if (igVar != null) {
            nativeUpdateTrafficData(this.f5326a, igVar.m(), i7, i8);
        } else {
            nativeClearTrafficData(this.f5326a);
        }
    }

    public final void finalize() {
        c();
    }

    public native byte[] nativeBuildTripGuidanceState(long j7);

    public native byte[] nativeGetCurrentProjection(long j7);

    public native int nativeGetCurrentStepIndex(long j7);

    public native int nativeGetLastPassedViapointIndex(long j7);

    public native double nativeGetMetersFromStart(long j7);

    public native double nativeGetRemainingMetersToNextDestination(long j7);

    public native double nativeGetSecondsToFinalDestination(long j7);

    public native double nativeGetSecondsToNextDestination(long j7);

    public native double nativeGetSecondsUntilNextEventRelevance(long j7);

    public native int nativeGetStepIndexFromLastUpdate(long j7);

    public native boolean nativeHasEverBeenOnRoute(long j7);

    public native boolean nativeIsLastLocationGpsAccurate(long j7);

    public native boolean nativeIsOnRouteWithConfidenceThreshold(long j7, double d7, double d8);

    public native boolean nativeIsViable(long j7);

    public native byte[] nativeOnLocationChanged1(long j7, byte[] bArr, boolean z6);

    public native byte[] nativeOnLocationChanged2(long j7, double d7, double d8, double d9, double d10, double d11, double d12, boolean z6, byte[] bArr, boolean z7);

    public native void nativePauseGeneratingGuidanceEvents(long j7);

    public native byte[] nativeResumeGeneratingGuidanceEvents(long j7);

    public native boolean nativeRouteCompletedSuccessfully(long j7);
}
