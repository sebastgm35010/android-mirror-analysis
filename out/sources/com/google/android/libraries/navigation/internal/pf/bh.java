package com.google.android.libraries.navigation.internal.pf;

import android.util.SparseArray;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.hc;
import com.google.android.libraries.navigation.internal.ace.hk;
import com.google.android.libraries.navigation.internal.ace.ia;
import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.afa.fb;
import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.jd;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f31497a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pf.bh");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final da f31498b = di.f31717a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pk.g f31499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ql.f f31501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f31502f = new j();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f31503g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f31504h = new HashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31505i;

    public bh(com.google.android.libraries.navigation.internal.pk.g gVar, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.ql.f fVar) {
        this.f31499c = gVar;
        this.f31500d = aVar;
        this.f31505i = aVar2;
        this.f31501e = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:104:0x01df  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0201  */
    /* JADX WARN: Code duplicated, block: B:113:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x020f A[LOOP:2: B:106:0x01e7->B:115:0x020f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:123:0x0231  */
    /* JADX WARN: Code duplicated, block: B:124:0x0234  */
    /* JADX WARN: Code duplicated, block: B:127:0x023b  */
    /* JADX WARN: Code duplicated, block: B:129:0x023f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0245  */
    /* JADX WARN: Code duplicated, block: B:135:0x0255  */
    /* JADX WARN: Code duplicated, block: B:137:0x0261  */
    /* JADX WARN: Code duplicated, block: B:138:0x0265  */
    /* JADX WARN: Code duplicated, block: B:142:0x0279  */
    /* JADX WARN: Code duplicated, block: B:147:0x0296  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:154:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:156:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:158:0x02db  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x043f  */
    /* JADX WARN: Code duplicated, block: B:225:0x044d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0450  */
    /* JADX WARN: Code duplicated, block: B:229:0x0457  */
    /* JADX WARN: Code duplicated, block: B:270:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:272:0x050f  */
    /* JADX WARN: Code duplicated, block: B:275:0x052e  */
    /* JADX WARN: Code duplicated, block: B:307:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:309:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:313:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:314:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:317:0x05fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:321:0x0602  */
    /* JADX WARN: Code duplicated, block: B:324:0x060c  */
    /* JADX WARN: Code duplicated, block: B:325:0x0611  */
    /* JADX WARN: Code duplicated, block: B:327:0x0615  */
    /* JADX WARN: Code duplicated, block: B:330:0x061b  */
    /* JADX WARN: Code duplicated, block: B:333:0x0627  */
    /* JADX WARN: Code duplicated, block: B:336:0x0636  */
    /* JADX WARN: Code duplicated, block: B:340:0x0651  */
    /* JADX WARN: Code duplicated, block: B:342:0x0655  */
    /* JADX WARN: Code duplicated, block: B:346:0x065f  */
    /* JADX WARN: Code duplicated, block: B:351:0x0669  */
    /* JADX WARN: Code duplicated, block: B:354:0x0673  */
    /* JADX WARN: Code duplicated, block: B:356:0x0677  */
    /* JADX WARN: Code duplicated, block: B:359:0x067d  */
    /* JADX WARN: Code duplicated, block: B:362:0x0687  */
    /* JADX WARN: Code duplicated, block: B:364:0x068b  */
    /* JADX WARN: Code duplicated, block: B:367:0x0695  */
    /* JADX WARN: Code duplicated, block: B:368:0x069a  */
    /* JADX WARN: Code duplicated, block: B:370:0x069e  */
    /* JADX WARN: Code duplicated, block: B:373:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:376:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:379:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:382:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:385:0x06eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:386:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:387:0x0703  */
    /* JADX WARN: Code duplicated, block: B:390:0x070a  */
    /* JADX WARN: Code duplicated, block: B:393:0x0710  */
    /* JADX WARN: Code duplicated, block: B:395:0x0716  */
    /* JADX WARN: Code duplicated, block: B:397:0x071b  */
    /* JADX WARN: Code duplicated, block: B:399:0x072b  */
    /* JADX WARN: Code duplicated, block: B:402:0x074c  */
    /* JADX WARN: Code duplicated, block: B:405:0x0760  */
    /* JADX WARN: Code duplicated, block: B:408:0x077e  */
    /* JADX WARN: Code duplicated, block: B:409:0x078d  */
    /* JADX WARN: Code duplicated, block: B:417:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:422:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:424:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:428:0x081b  */
    /* JADX WARN: Code duplicated, block: B:436:0x07a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x029e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:64:0x0108  */
    /* JADX WARN: Code duplicated, block: B:65:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0122  */
    /* JADX WARN: Code duplicated, block: B:68:0x0125  */
    /* JADX WARN: Code duplicated, block: B:71:0x013d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0149  */
    /* JADX WARN: Code duplicated, block: B:75:0x015b  */
    /* JADX WARN: Code duplicated, block: B:77:0x015f  */
    /* JADX WARN: Code duplicated, block: B:79:0x016d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0189  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d5  */
    private final ej c(ej ejVar, SparseArray sparseArray, int i7, ey eyVar, ey eyVar2) {
        be beVar;
        com.google.android.libraries.navigation.internal.ace.ed edVarN;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS;
        Object objK;
        Object objC;
        com.google.android.libraries.navigation.internal.ace.r rVar;
        com.google.android.libraries.navigation.internal.acl.j jVarQ;
        com.google.android.libraries.navigation.internal.acl.i iVar;
        com.google.android.libraries.navigation.internal.acl.j jVar;
        com.google.android.libraries.navigation.internal.acn.ae aeVar;
        Iterator it;
        com.google.android.libraries.navigation.internal.ace.dw dwVar;
        com.google.android.libraries.navigation.internal.ace.ab abVar;
        boolean z6;
        com.google.android.libraries.navigation.internal.ace.r rVar2;
        com.google.android.libraries.navigation.internal.acl.i iVar2;
        com.google.android.libraries.navigation.internal.ace.ab abVar2;
        com.google.android.libraries.navigation.internal.acn.ah ahVar;
        com.google.android.libraries.navigation.internal.ace.ed edVar;
        int iIntValue;
        hc hcVar;
        char c7;
        com.google.android.libraries.navigation.internal.ace.df dfVar;
        com.google.android.libraries.navigation.internal.ace.df dfVar2;
        com.google.android.libraries.navigation.internal.ace.df dfVar3;
        com.google.android.libraries.navigation.internal.ace.df dfVar4;
        com.google.android.libraries.navigation.internal.acl.i iVar3;
        int i8;
        com.google.android.libraries.navigation.internal.ace.ab abVar3;
        boolean z7;
        boolean zA;
        com.google.android.libraries.navigation.internal.ace.df dfVar5;
        com.google.android.libraries.navigation.internal.ace.df dfVar6;
        com.google.android.libraries.navigation.internal.ace.df dfVar7;
        com.google.android.libraries.navigation.internal.ace.df dfVar8;
        com.google.android.libraries.navigation.internal.ace.df dfVar9;
        com.google.android.libraries.navigation.internal.ace.df dfVar10;
        char c8;
        com.google.android.libraries.navigation.internal.ace.al alVar;
        com.google.android.libraries.navigation.internal.ace.r rVar3;
        com.google.android.libraries.navigation.internal.ace.s sVar;
        com.google.android.libraries.navigation.internal.adh.bz bzVar;
        com.google.android.libraries.navigation.internal.ace.df dfVar11;
        com.google.android.libraries.navigation.internal.ace.ac acVar;
        com.google.android.libraries.navigation.internal.ace.df dfVar12;
        com.google.android.libraries.navigation.internal.ace.ak akVar;
        com.google.android.libraries.navigation.internal.ace.df dfVar13;
        com.google.android.libraries.navigation.internal.ace.df dfVar14;
        com.google.android.libraries.navigation.internal.ace.ed edVar2;
        com.google.android.libraries.navigation.internal.adh.bz bzVar2;
        bf bfVar;
        com.google.android.libraries.navigation.internal.ace.ak akVar2;
        com.google.android.libraries.navigation.internal.ace.df dfVar15;
        com.google.android.libraries.navigation.internal.ace.ak akVar3;
        com.google.android.libraries.navigation.internal.ace.ed edVar3;
        com.google.android.libraries.navigation.internal.adh.bq bqVar;
        bf bfVar2;
        com.google.android.libraries.navigation.internal.acn.d dVar;
        bf bfVarA;
        com.google.android.libraries.navigation.internal.ace.dq dqVar;
        bf bfVar3;
        Cdo cdo;
        com.google.android.libraries.navigation.internal.pk.g gVar;
        com.google.android.libraries.navigation.internal.ace.dd ddVar;
        int iX;
        com.google.android.libraries.navigation.internal.za.e eVarE;
        int i9;
        int i10;
        int iIntValue2;
        int i11;
        ez ezVar;
        com.google.android.libraries.navigation.internal.za.e eVarE2;
        int iA;
        com.google.android.libraries.navigation.internal.ace.df dfVar16;
        com.google.android.libraries.navigation.internal.ace.ak akVar4;
        Iterator it2;
        Integer num;
        Iterator it3;
        int iIntValue3;
        int i12;
        int i13;
        int iIntValue4;
        int i14;
        int i15;
        com.google.android.libraries.navigation.internal.acn.ah ahVar2;
        this = this;
        sparseArray = sparseArray;
        int i16 = i7;
        eyVar = eyVar;
        eyVar2.clear();
        for (int i17 = 0; i17 < sparseArray.size(); i17++) {
            hc hcVar2 = (hc) sparseArray.valueAt(i17);
            com.google.android.libraries.navigation.internal.ace.df dfVar17 = hcVar2.f12206d;
            if (dfVar17 == null) {
                dfVar17 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
            }
            if ((dfVar17.f11781b & 4) != 0 && !com.google.android.libraries.navigation.internal.oi.a.b(hcVar2, eyVar)) {
                com.google.android.libraries.navigation.internal.ace.df dfVar18 = hcVar2.f12206d;
                if (dfVar18 == null) {
                    dfVar18 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                }
                com.google.android.libraries.navigation.internal.ace.ak akVar5 = dfVar18.f11784e;
                if (akVar5 == null) {
                    akVar5 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                }
                eyVar2.addAll(akVar5.f11479b);
            }
        }
        if (ejVar.c() != -1) {
            ey eyVarA = eh.a(ejVar.n());
            eyVarA.e(eyVar2);
            fb fbVar = new fb(eyVarA);
            com.google.android.libraries.navigation.internal.ps.ai aiVarD = this.f31499c.d(ejVar, fbVar, i16);
            com.google.android.libraries.navigation.internal.ace.ai aiVar = aiVarD.f32394v;
            if (aiVar == null) {
                ejVar.n();
            } else {
                int i18 = aiVarD.f32395w;
                com.google.android.libraries.navigation.internal.ace.el elVar = aiVarD.f32393u;
                bg bgVar = bg.NONE;
                com.google.android.libraries.navigation.internal.ace.dt dtVar = ejVar.n().f11870d;
                if (dtVar == null) {
                    dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                }
                Iterator it4 = dtVar.f11818c.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        com.google.android.libraries.navigation.internal.ace.dt dtVar2 = ejVar.n().f11869c;
                        if (dtVar2 == null) {
                            dtVar2 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                        }
                        for (com.google.android.libraries.navigation.internal.ace.dp dpVar : dtVar2.f11818c) {
                            com.google.android.libraries.navigation.internal.ps.ai aiVarB = this.f31499c.b(dpVar, ejVar, fbVar, i16);
                            if (aiVarB.q() && !((com.google.android.libraries.navigation.internal.ps.o) aiVarB.f32390r).f32763h && (dpVar.f11802b & 1) != 0 && !aiVarB.i()) {
                                bgVar = bg.ON_PRIMARY;
                                break;
                            }
                        }
                        break;
                    }
                    com.google.android.libraries.navigation.internal.ace.dp dpVar2 = (com.google.android.libraries.navigation.internal.ace.dp) it4.next();
                    com.google.android.libraries.navigation.internal.ps.ai aiVarB2 = this.f31499c.b(dpVar2, ejVar, fbVar, i16);
                    if ((aiVarB2.q() && !((com.google.android.libraries.navigation.internal.ps.o) aiVarB2.f32390r).f32763h && (dpVar2.f11802b & 1) != 0) || aiVarB2.i()) {
                        bgVar = bg.ON_SECONDARY;
                        break;
                    }
                }
                beVar = new be(ejVar, fbVar, aiVar, elVar, bgVar, i18);
            }
            if (beVar != null) {
                if (beVar.f31486c.f11476b.isEmpty()) {
                    edVar = null;
                } else {
                    edVarN = ejVar.n();
                    bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.ac);
                    edVarN.h(bhVarS);
                    objK = edVarN.A.k(bhVarS.f15126d);
                    if (objK == null) {
                        objC = bhVarS.f15124b;
                    } else {
                        objC = bhVarS.c(objK);
                    }
                    com.google.android.libraries.navigation.internal.ace.s sVar2 = (com.google.android.libraries.navigation.internal.ace.s) objC;
                    com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) sVar2.H(5);
                    bbVar.z(sVar2);
                    rVar = (com.google.android.libraries.navigation.internal.ace.r) bbVar;
                    jVarQ = ejVar.q();
                    if (jVarQ != null) {
                        com.google.android.libraries.navigation.internal.adh.bb bbVar2 = (com.google.android.libraries.navigation.internal.adh.bb) jVarQ.H(5);
                        bbVar2.z(jVarQ);
                        iVar = (com.google.android.libraries.navigation.internal.acl.i) bbVar2;
                    } else {
                        iVar = (com.google.android.libraries.navigation.internal.acl.i) com.google.android.libraries.navigation.internal.acl.j.f13067a.q();
                    }
                    jVar = (com.google.android.libraries.navigation.internal.acl.j) iVar.f15117b;
                    if ((jVar.f13069b & 1) != 0) {
                        ahVar2 = jVar.f13070c;
                        if (ahVar2 == null) {
                            ahVar2 = com.google.android.libraries.navigation.internal.acn.ah.f13160a;
                        }
                        com.google.android.libraries.navigation.internal.adh.bb bbVar3 = (com.google.android.libraries.navigation.internal.adh.bb) ahVar2.H(5);
                        bbVar3.z(ahVar2);
                        aeVar = (com.google.android.libraries.navigation.internal.acn.ae) bbVar3;
                    } else {
                        aeVar = (com.google.android.libraries.navigation.internal.acn.ae) com.google.android.libraries.navigation.internal.acn.ah.f13160a.q();
                    }
                    it = beVar.f31486c.f11476b.iterator();
                    dwVar = null;
                    int i19 = 0;
                    abVar = null;
                    z6 = false;
                    while (it.hasNext()) {
                        iIntValue = ((Integer) it.next()).intValue();
                        hcVar = (hc) sparseArray.get(iIntValue);
                        it = it;
                        if (hcVar != null) {
                            if (dwVar == null) {
                                com.google.android.libraries.navigation.internal.adh.bb bbVar4 = (com.google.android.libraries.navigation.internal.adh.bb) edVarN.H(5);
                                bbVar4.z(edVarN);
                                dwVar = (com.google.android.libraries.navigation.internal.ace.dw) bbVar4;
                            }
                            if (com.google.android.libraries.navigation.internal.oi.a.b(hcVar, eyVar)) {
                                edVarN = edVarN;
                                c7 = 5;
                            } else {
                                dfVar = hcVar.f12206d;
                                if (dfVar == null) {
                                    dfVar2 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                } else {
                                    dfVar2 = dfVar;
                                }
                                if ((dfVar2.f11781b & 4) != 0) {
                                    if (dfVar == null) {
                                        dfVar = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    if (dfVar.f11786g.size() == 0) {
                                        dfVar16 = hcVar.f12206d;
                                        if (dfVar16 == null) {
                                            dfVar16 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        akVar4 = dfVar16.f11784e;
                                        if (akVar4 == null) {
                                            akVar4 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                        }
                                        it2 = akVar4.f11479b.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                num = (Integer) it2.next();
                                                it3 = it2;
                                                iIntValue3 = num.intValue();
                                                i12 = ia.D;
                                                i13 = i12 - 1;
                                                if (i12 != 0) {
                                                    throw null;
                                                }
                                                if (iIntValue3 != i13) {
                                                    iIntValue4 = num.intValue();
                                                    i14 = ia.J;
                                                    i15 = i14 - 1;
                                                    if (i14 != 0) {
                                                        throw null;
                                                    }
                                                    if (iIntValue4 == i15) {
                                                        it2 = it3;
                                                    }
                                                }
                                                ((com.google.android.libraries.navigation.internal.ye.h) f31497a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 887)).p("Photopin annotation received without data-bound value.");
                                                c7 = 5;
                                            }
                                        }
                                    }
                                }
                                dfVar3 = hcVar.f12206d;
                                if (dfVar3 == null) {
                                    dfVar4 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                } else {
                                    dfVar4 = dfVar3;
                                }
                                if ((dfVar4.f11781b & 8) != 0) {
                                    gVar = this.f31499c;
                                    if (dfVar3 == null) {
                                        dfVar3 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    ddVar = dfVar3.f11785f;
                                    if (ddVar == null) {
                                        ddVar = com.google.android.libraries.navigation.internal.ace.dd.f11775a;
                                    }
                                    iX = ejVar.X();
                                    eVarE = gVar.e(ejVar);
                                    if (ejVar.ab() != null) {
                                        iVar3 = iVar;
                                        eVarE2 = gVar.e(ejVar);
                                        if (eVarE2.e()) {
                                            iA = 0;
                                        } else {
                                            iA = eVarE2.a(0);
                                        }
                                        i8 = iIntValue;
                                        abVar3 = abVar;
                                        i9 = 1;
                                        while (true) {
                                            if (i9 < eVarE2.b()) {
                                                if (((com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b).f11875i < eVarE2.a(i9) && ((com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b).f11875i < iA) {
                                                    break;
                                                }
                                                iA = eVarE2.a(i9);
                                                i9++;
                                            }
                                        }
                                        i10 = ddVar.f11777b;
                                        if (gVar.e(ejVar).b() > i9) {
                                            if (ejVar.j() != null) {
                                                ezVar = ejVar.j().f32781f;
                                            } else {
                                                ezVar = lw.f40155b;
                                            }
                                            z7 = false;
                                            iIntValue2 = ((Integer) ezVar.getOrDefault(Integer.valueOf(i10), 0)).intValue();
                                        } else {
                                            z7 = false;
                                            iIntValue2 = 0;
                                        }
                                        if (iIntValue2 != 0) {
                                            i11 = i9 - iIntValue2;
                                            if (eVarE.b() <= Math.max(iX, i11) && i11 >= 0) {
                                                int iA2 = eVarE.a(i11) - eVarE.a(i9);
                                                int i20 = (i11 - iX) * 8;
                                                if (!dwVar.f15117b.G()) {
                                                    dwVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.adh.bi biVar = dwVar.f15117b;
                                                com.google.android.libraries.navigation.internal.ace.ed edVar4 = (com.google.android.libraries.navigation.internal.ace.ed) biVar;
                                                edVar4.f11868b |= 512;
                                                edVar4.f11876j = i20;
                                                int iB = com.google.android.libraries.navigation.internal.yy.e.b(((com.google.android.libraries.navigation.internal.ace.ed) biVar).f11875i, iA2);
                                                if (!dwVar.f15117b.G()) {
                                                    dwVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.ace.ed edVar5 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                                edVar5.f11868b |= 256;
                                                edVar5.f11875i = iB;
                                                com.google.android.libraries.navigation.internal.ace.df dfVar19 = hcVar.f12206d;
                                                if (dfVar19 == null) {
                                                    dfVar19 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                                }
                                                com.google.android.libraries.navigation.internal.ace.dd ddVar2 = dfVar19.f11785f;
                                                if (ddVar2 == null) {
                                                    ddVar2 = com.google.android.libraries.navigation.internal.ace.dd.f11775a;
                                                }
                                                int i21 = ddVar2.f11777b;
                                                if (hcVar.f12215m) {
                                                    int i22 = com.google.android.libraries.navigation.internal.acn.ag.f13154p;
                                                    if (!aeVar.f15117b.G()) {
                                                        aeVar.x();
                                                    }
                                                    com.google.android.libraries.navigation.internal.acn.ah ahVar3 = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.f15117b;
                                                    if (i22 == 0) {
                                                        throw null;
                                                    }
                                                    com.google.android.libraries.navigation.internal.adh.bq bqVar2 = ahVar3.f13164d;
                                                    if (!bqVar2.c()) {
                                                        ahVar3.f13164d = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar2);
                                                    }
                                                    com.google.android.libraries.navigation.internal.adh.bq bqVar3 = ahVar3.f13164d;
                                                    if (i22 == 0) {
                                                        throw null;
                                                    }
                                                    bqVar3.h(i22);
                                                    com.google.android.libraries.navigation.internal.acn.c cVar = (com.google.android.libraries.navigation.internal.acn.c) com.google.android.libraries.navigation.internal.acn.d.f13238a.q();
                                                    com.google.android.libraries.navigation.internal.acn.e eVar = (com.google.android.libraries.navigation.internal.acn.e) com.google.android.libraries.navigation.internal.acn.f.f13244a.q();
                                                    com.google.android.libraries.navigation.internal.ace.df dfVar20 = hcVar.f12206d;
                                                    if (dfVar20 == null) {
                                                        dfVar20 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                                    }
                                                    int i23 = dfVar20.f11782c;
                                                    if (!eVar.f15117b.G()) {
                                                        eVar.x();
                                                    }
                                                    com.google.android.libraries.navigation.internal.adh.bi biVar2 = eVar.f15117b;
                                                    com.google.android.libraries.navigation.internal.acn.f fVar = (com.google.android.libraries.navigation.internal.acn.f) biVar2;
                                                    fVar.f13246b |= 4;
                                                    fVar.f13248d = i23;
                                                    if (!biVar2.G()) {
                                                        eVar.x();
                                                    }
                                                    com.google.android.libraries.navigation.internal.acn.f fVar2 = (com.google.android.libraries.navigation.internal.acn.f) eVar.f15117b;
                                                    fVar2.f13246b |= 16;
                                                    fVar2.f13250f = i21;
                                                    if (!cVar.f15117b.G()) {
                                                        cVar.x();
                                                    }
                                                    com.google.android.libraries.navigation.internal.acn.d dVar2 = (com.google.android.libraries.navigation.internal.acn.d) cVar.f15117b;
                                                    com.google.android.libraries.navigation.internal.acn.f fVar3 = (com.google.android.libraries.navigation.internal.acn.f) eVar.v();
                                                    fVar3.getClass();
                                                    dVar2.f13242d = fVar3;
                                                    dVar2.f13240b |= 2;
                                                    aeVar.c(cVar);
                                                } else {
                                                    aeVar.e(com.google.android.libraries.navigation.internal.acn.ad.H);
                                                    com.google.android.libraries.navigation.internal.acn.d dVar3 = com.google.android.libraries.navigation.internal.acn.d.f13238a;
                                                    com.google.android.libraries.navigation.internal.acn.c cVar2 = (com.google.android.libraries.navigation.internal.acn.c) dVar3.q();
                                                    com.google.android.libraries.navigation.internal.acn.e eVar2 = (com.google.android.libraries.navigation.internal.acn.e) com.google.android.libraries.navigation.internal.acn.f.f13244a.q();
                                                    if (!eVar2.f15117b.G()) {
                                                        eVar2.x();
                                                    }
                                                    com.google.android.libraries.navigation.internal.acn.f fVar4 = (com.google.android.libraries.navigation.internal.acn.f) eVar2.f15117b;
                                                    fVar4.f13246b |= 8;
                                                    fVar4.f13249e = i21;
                                                    if (!cVar2.f15117b.G()) {
                                                        cVar2.x();
                                                    }
                                                    com.google.android.libraries.navigation.internal.acn.d dVar4 = (com.google.android.libraries.navigation.internal.acn.d) cVar2.f15117b;
                                                    com.google.android.libraries.navigation.internal.acn.f fVar5 = (com.google.android.libraries.navigation.internal.acn.f) eVar2.v();
                                                    fVar5.getClass();
                                                    dVar4.f13242d = fVar5;
                                                    dVar4.f13240b |= 2;
                                                    aeVar.c(cVar2);
                                                    if ((hcVar.f12204b & 128) != 0) {
                                                        com.google.android.libraries.navigation.internal.acn.d dVar5 = hcVar.f12212j;
                                                        if ((dVar5 == null ? dVar3 : dVar5).f13241c != 0) {
                                                            if (dVar5 != null) {
                                                                dVar3 = dVar5;
                                                            }
                                                            aeVar.d(dVar3);
                                                        }
                                                    }
                                                }
                                                zA = true;
                                            }
                                        }
                                        dfVar5 = hcVar.f12206d;
                                        if (dfVar5 == null) {
                                            dfVar6 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        } else {
                                            dfVar6 = dfVar5;
                                        }
                                        if ((dfVar6.f11781b & 2) != 0 || beVar.f31489f <= i19) {
                                            i7 = i7;
                                            if (dfVar5 == null) {
                                                dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            int i24 = dfVar5.f11781b;
                                        } else {
                                            com.google.android.libraries.navigation.internal.ace.el elVar2 = beVar.f31487d;
                                            if (elVar2 != null && elVar2.ordinal() == 1) {
                                                if (beVar.f31488e.a()) {
                                                    com.google.android.libraries.navigation.internal.ace.dt dtVar3 = ((com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b).f11870d;
                                                    if (dtVar3 == null) {
                                                        dtVar3 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                                                    }
                                                    com.google.android.libraries.navigation.internal.adh.bb bbVar5 = (com.google.android.libraries.navigation.internal.adh.bb) dtVar3.H(5);
                                                    bbVar5.z(dtVar3);
                                                    dqVar = (com.google.android.libraries.navigation.internal.ace.dq) bbVar5;
                                                } else if (beVar.f31488e == bg.ON_PRIMARY) {
                                                    com.google.android.libraries.navigation.internal.ace.dt dtVar4 = ((com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b).f11869c;
                                                    if (dtVar4 == null) {
                                                        dtVar4 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                                                    }
                                                    com.google.android.libraries.navigation.internal.adh.bb bbVar6 = (com.google.android.libraries.navigation.internal.adh.bb) dtVar4.H(5);
                                                    bbVar6.z(dtVar4);
                                                    dqVar = (com.google.android.libraries.navigation.internal.ace.dq) bbVar6;
                                                } else {
                                                    bfVarA = bf.a();
                                                }
                                                com.google.android.libraries.navigation.internal.ace.df dfVar21 = hcVar.f12206d;
                                                if (dfVar21 == null) {
                                                    dfVar21 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                                }
                                                com.google.android.libraries.navigation.internal.ace.dh dhVar = dfVar21.f11783d;
                                                if (dhVar == null) {
                                                    dhVar = com.google.android.libraries.navigation.internal.ace.dh.f11789a;
                                                }
                                                int i25 = 1;
                                                boolean z8 = true;
                                                for (com.google.android.libraries.navigation.internal.ace.dp dpVar3 : dhVar.f11791b) {
                                                    com.google.android.libraries.navigation.internal.ps.ai aiVarB3 = this.f31499c.b(dpVar3, beVar.f31484a, beVar.f31485b, i7);
                                                    if ((dpVar3.f11802b & 1) != 0) {
                                                        if (aiVarB3.q() && !((com.google.android.libraries.navigation.internal.ps.o) aiVarB3.f32390r).f32763h) {
                                                            if (z8) {
                                                                com.google.android.libraries.navigation.internal.adh.bb bbVar7 = (com.google.android.libraries.navigation.internal.adh.bb) dpVar3.H(5);
                                                                bbVar7.z(dpVar3);
                                                                cdo = (Cdo) bbVar7;
                                                                if (!cdo.f15117b.G()) {
                                                                    cdo.x();
                                                                }
                                                                com.google.android.libraries.navigation.internal.ace.dp dpVar4 = (com.google.android.libraries.navigation.internal.ace.dp) cdo.f15117b;
                                                                dpVar4.f11802b |= 32;
                                                                dpVar4.f11808h = true;
                                                                dqVar.e((com.google.android.libraries.navigation.internal.ace.dp) cdo.v());
                                                            } else {
                                                                dqVar.e(dpVar3);
                                                            }
                                                            i25 = 2;
                                                            z8 = false;
                                                        }
                                                    } else if (aiVarB3.i()) {
                                                        if (z8) {
                                                            com.google.android.libraries.navigation.internal.adh.bb bbVar8 = (com.google.android.libraries.navigation.internal.adh.bb) dpVar3.H(5);
                                                            bbVar8.z(dpVar3);
                                                            cdo = (Cdo) bbVar8;
                                                            if (!cdo.f15117b.G()) {
                                                                cdo.x();
                                                            }
                                                            com.google.android.libraries.navigation.internal.ace.dp dpVar5 = (com.google.android.libraries.navigation.internal.ace.dp) cdo.f15117b;
                                                            dpVar5.f11802b |= 32;
                                                            dpVar5.f11808h = true;
                                                            dqVar.e((com.google.android.libraries.navigation.internal.ace.dp) cdo.v());
                                                        } else {
                                                            dqVar.e(dpVar3);
                                                        }
                                                        i25 = 2;
                                                        z8 = false;
                                                    }
                                                }
                                                if (beVar.f31488e.a()) {
                                                    if (!dwVar.f15117b.G()) {
                                                        dwVar.x();
                                                    }
                                                    com.google.android.libraries.navigation.internal.ace.ed edVar6 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                                    com.google.android.libraries.navigation.internal.ace.dt dtVar5 = (com.google.android.libraries.navigation.internal.ace.dt) dqVar.v();
                                                    dtVar5.getClass();
                                                    edVar6.f11870d = dtVar5;
                                                    edVar6.f11868b |= 2;
                                                    bfVar3 = new bf(i25, beVar.f31488e);
                                                } else {
                                                    if (!dwVar.f15117b.G()) {
                                                        dwVar.x();
                                                    }
                                                    com.google.android.libraries.navigation.internal.ace.ed edVar7 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                                    com.google.android.libraries.navigation.internal.ace.dt dtVar6 = (com.google.android.libraries.navigation.internal.ace.dt) dqVar.v();
                                                    dtVar6.getClass();
                                                    edVar7.f11869c = dtVar6;
                                                    edVar7.f11868b |= 1;
                                                    bfVar3 = new bf(i25, beVar.f31488e);
                                                }
                                                bfVarA = bfVar3;
                                            } else {
                                                bfVarA = bf.a();
                                            }
                                            if (bc.a(bfVarA.f31491b)) {
                                                i19++;
                                                if (hcVar.f12215m || (hcVar.f12204b & 32) == 0) {
                                                    zA = true;
                                                } else {
                                                    com.google.android.libraries.navigation.internal.acn.d dVar6 = hcVar.f12210h;
                                                    if (dVar6 == null) {
                                                        dVar6 = com.google.android.libraries.navigation.internal.acn.d.f13238a;
                                                    }
                                                    com.google.android.libraries.navigation.internal.adh.bb bbVar9 = (com.google.android.libraries.navigation.internal.adh.bb) dVar6.H(5);
                                                    bbVar9.z(dVar6);
                                                    bg bgVar2 = bfVarA.f31490a;
                                                    com.google.android.libraries.navigation.internal.acn.c cVar3 = (com.google.android.libraries.navigation.internal.acn.c) bbVar9;
                                                    if (!cVar3.f15117b.G()) {
                                                        cVar3.x();
                                                    }
                                                    int i26 = bgVar2.f31496d;
                                                    com.google.android.libraries.navigation.internal.acn.d dVar7 = (com.google.android.libraries.navigation.internal.acn.d) cVar3.f15117b;
                                                    int i27 = i26 - 1;
                                                    if (i26 == 0) {
                                                        throw null;
                                                    }
                                                    dVar7.f13243e = i27;
                                                    dVar7.f13240b |= 4;
                                                    aeVar.c(cVar3);
                                                    zA = true;
                                                }
                                            }
                                        }
                                        dfVar7 = hcVar.f12206d;
                                        if (dfVar7 == null) {
                                            dfVar8 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        } else {
                                            dfVar8 = dfVar7;
                                        }
                                        if ((dfVar8.f11781b & 4) != 0) {
                                            if (dfVar7 == null) {
                                                dfVar7 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            akVar2 = dfVar7.f11784e;
                                            if (akVar2 == null) {
                                                akVar2 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                            }
                                            if (akVar2.f11479b.size() == 0) {
                                                bfVar2 = bf.a();
                                            } else {
                                                dfVar15 = hcVar.f12206d;
                                                if (dfVar15 == null) {
                                                    dfVar15 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                                }
                                                akVar3 = dfVar15.f11784e;
                                                if (akVar3 == null) {
                                                    akVar3 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                                }
                                                com.google.android.libraries.navigation.internal.adh.bq bqVar4 = akVar3.f11479b;
                                                if (!dwVar.f15117b.G()) {
                                                    dwVar.x();
                                                }
                                                edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                                bqVar = edVar3.f11882p;
                                                if (!bqVar.c()) {
                                                    edVar3.f11882p = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
                                                }
                                                com.google.android.libraries.navigation.internal.adh.b.n(bqVar4, edVar3.f11882p);
                                                bfVar2 = new bf(2, bg.NONE);
                                            }
                                            if (bc.a(bfVar2.f31491b)) {
                                                if (!hcVar.f12215m && (hcVar.f12204b & 64) != 0) {
                                                    dVar = hcVar.f12211i;
                                                    if (dVar == null) {
                                                        dVar = com.google.android.libraries.navigation.internal.acn.d.f13238a;
                                                    }
                                                    aeVar.d(dVar);
                                                }
                                                zA = true;
                                            }
                                        }
                                        dfVar9 = hcVar.f12206d;
                                        if (dfVar9 == null) {
                                            dfVar9 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        if (dfVar9.f11786g.size() > 0) {
                                            dfVar12 = hcVar.f12206d;
                                            if (dfVar12 == null) {
                                                dfVar12 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            akVar = dfVar12.f11784e;
                                            if (akVar == null) {
                                                akVar = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                            }
                                            if (akVar.f11479b.size() > 0) {
                                                dfVar13 = hcVar.f12206d;
                                                if (dfVar13 == null) {
                                                    dfVar13 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                                }
                                                if (dfVar13.f11786g.size() == 0) {
                                                    bfVar = bf.a();
                                                } else {
                                                    dfVar14 = hcVar.f12206d;
                                                    if (dfVar14 == null) {
                                                        dfVar14 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                                    }
                                                    com.google.android.libraries.navigation.internal.adh.bz bzVar3 = dfVar14.f11786g;
                                                    if (!dwVar.f15117b.G()) {
                                                        dwVar.x();
                                                    }
                                                    edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                                    bzVar2 = edVar2.f11886t;
                                                    if (!bzVar2.c()) {
                                                        edVar2.f11886t = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar2);
                                                    }
                                                    com.google.android.libraries.navigation.internal.adh.b.n(bzVar3, edVar2.f11886t);
                                                    bfVar = new bf(2, bg.NONE);
                                                }
                                                zA |= bc.a(bfVar.f31491b);
                                            } else {
                                                ((com.google.android.libraries.navigation.internal.ye.h) f31497a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 886)).p("Unexpected data-bound values received without style transform.");
                                            }
                                        }
                                        dfVar10 = hcVar.f12206d;
                                        if (dfVar10 == null) {
                                            dfVar10 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        if ((dfVar10.f11781b & 16) != 0) {
                                            if (abVar3 == null) {
                                                com.google.android.libraries.navigation.internal.ace.ac acVar2 = (com.google.android.libraries.navigation.internal.ace.ac) dwVar.i(com.google.android.libraries.navigation.internal.ace.bh.af);
                                                c8 = 5;
                                                com.google.android.libraries.navigation.internal.adh.bb bbVar10 = (com.google.android.libraries.navigation.internal.adh.bb) acVar2.H(5);
                                                bbVar10.z(acVar2);
                                                abVar = (com.google.android.libraries.navigation.internal.ace.ab) bbVar10;
                                            } else {
                                                c8 = 5;
                                                abVar = abVar3;
                                            }
                                            dfVar11 = hcVar.f12206d;
                                            if (dfVar11 == null) {
                                                dfVar11 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            acVar = dfVar11.f11787h;
                                            if (acVar == null) {
                                                acVar = com.google.android.libraries.navigation.internal.ace.ac.f11461a;
                                            }
                                            abVar.z(acVar);
                                        } else {
                                            c8 = 5;
                                            abVar = abVar3;
                                        }
                                        if (zA) {
                                            alVar = (com.google.android.libraries.navigation.internal.ace.al) com.google.android.libraries.navigation.internal.ace.am.f11480a.q();
                                            if (!alVar.f15117b.G()) {
                                                alVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.ace.am amVar = (com.google.android.libraries.navigation.internal.ace.am) alVar.f15117b;
                                            amVar.f11482b |= 1;
                                            amVar.f11483c = i8;
                                            com.google.android.libraries.navigation.internal.ace.am amVar2 = (com.google.android.libraries.navigation.internal.ace.am) alVar.v();
                                            rVar3 = rVar;
                                            if (!rVar3.f15117b.G()) {
                                                rVar3.x();
                                            }
                                            sVar = (com.google.android.libraries.navigation.internal.ace.s) rVar3.f15117b;
                                            com.google.android.libraries.navigation.internal.ace.s sVar3 = com.google.android.libraries.navigation.internal.ace.s.f12472a;
                                            amVar2.getClass();
                                            bzVar = sVar.f12474b;
                                            if (!bzVar.c()) {
                                                sVar.f12474b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                                            }
                                            sVar.f12474b.add(amVar2);
                                            i16 = i7;
                                            rVar = rVar3;
                                            edVarN = edVarN;
                                            iVar = iVar3;
                                            z6 = true;
                                        } else {
                                            i16 = i7;
                                            edVarN = edVarN;
                                            iVar = iVar3;
                                            rVar = rVar;
                                        }
                                    } else {
                                        rVar = rVar;
                                        iVar3 = iVar;
                                        i8 = iIntValue;
                                        abVar3 = abVar;
                                    }
                                    i9 = iX + (((com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b).f11876j / 8);
                                    i10 = ddVar.f11777b;
                                    if (gVar.e(ejVar).b() > i9) {
                                        if (ejVar.j() != null) {
                                            ezVar = ejVar.j().f32781f;
                                        } else {
                                            ezVar = lw.f40155b;
                                        }
                                        z7 = false;
                                        iIntValue2 = ((Integer) ezVar.getOrDefault(Integer.valueOf(i10), 0)).intValue();
                                    } else {
                                        z7 = false;
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 != 0) {
                                        i11 = i9 - iIntValue2;
                                        if (eVarE.b() <= Math.max(iX, i11)) {
                                        }
                                    }
                                    dfVar5 = hcVar.f12206d;
                                    if (dfVar5 == null) {
                                        dfVar6 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    } else {
                                        dfVar6 = dfVar5;
                                    }
                                    if ((dfVar6.f11781b & 2) != 0) {
                                        i7 = i7;
                                        if (dfVar5 == null) {
                                            dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        int i28 = dfVar5.f11781b;
                                    } else {
                                        i7 = i7;
                                        if (dfVar5 == null) {
                                            dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        int i29 = dfVar5.f11781b;
                                    }
                                    dfVar7 = hcVar.f12206d;
                                    if (dfVar7 == null) {
                                        dfVar8 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    } else {
                                        dfVar8 = dfVar7;
                                    }
                                    if ((dfVar8.f11781b & 4) != 0) {
                                        if (dfVar7 == null) {
                                            dfVar7 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        akVar2 = dfVar7.f11784e;
                                        if (akVar2 == null) {
                                            akVar2 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                        }
                                        if (akVar2.f11479b.size() == 0) {
                                            bfVar2 = bf.a();
                                        } else {
                                            dfVar15 = hcVar.f12206d;
                                            if (dfVar15 == null) {
                                                dfVar15 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            akVar3 = dfVar15.f11784e;
                                            if (akVar3 == null) {
                                                akVar3 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                            }
                                            com.google.android.libraries.navigation.internal.adh.bq bqVar5 = akVar3.f11479b;
                                            if (!dwVar.f15117b.G()) {
                                                dwVar.x();
                                            }
                                            edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                            bqVar = edVar3.f11882p;
                                            if (!bqVar.c()) {
                                                edVar3.f11882p = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
                                            }
                                            com.google.android.libraries.navigation.internal.adh.b.n(bqVar5, edVar3.f11882p);
                                            bfVar2 = new bf(2, bg.NONE);
                                        }
                                        if (bc.a(bfVar2.f31491b)) {
                                            if (!hcVar.f12215m) {
                                                dVar = hcVar.f12211i;
                                                if (dVar == null) {
                                                    dVar = com.google.android.libraries.navigation.internal.acn.d.f13238a;
                                                }
                                                aeVar.d(dVar);
                                            }
                                            zA = true;
                                        }
                                    }
                                    dfVar9 = hcVar.f12206d;
                                    if (dfVar9 == null) {
                                        dfVar9 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    if (dfVar9.f11786g.size() > 0) {
                                        dfVar12 = hcVar.f12206d;
                                        if (dfVar12 == null) {
                                            dfVar12 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        akVar = dfVar12.f11784e;
                                        if (akVar == null) {
                                            akVar = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                        }
                                        if (akVar.f11479b.size() > 0) {
                                            dfVar13 = hcVar.f12206d;
                                            if (dfVar13 == null) {
                                                dfVar13 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            if (dfVar13.f11786g.size() == 0) {
                                                bfVar = bf.a();
                                            } else {
                                                dfVar14 = hcVar.f12206d;
                                                if (dfVar14 == null) {
                                                    dfVar14 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                                }
                                                com.google.android.libraries.navigation.internal.adh.bz bzVar4 = dfVar14.f11786g;
                                                if (!dwVar.f15117b.G()) {
                                                    dwVar.x();
                                                }
                                                edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                                bzVar2 = edVar2.f11886t;
                                                if (!bzVar2.c()) {
                                                    edVar2.f11886t = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar2);
                                                }
                                                com.google.android.libraries.navigation.internal.adh.b.n(bzVar4, edVar2.f11886t);
                                                bfVar = new bf(2, bg.NONE);
                                            }
                                            zA |= bc.a(bfVar.f31491b);
                                        } else {
                                            ((com.google.android.libraries.navigation.internal.ye.h) f31497a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 886)).p("Unexpected data-bound values received without style transform.");
                                        }
                                    }
                                    dfVar10 = hcVar.f12206d;
                                    if (dfVar10 == null) {
                                        dfVar10 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    if ((dfVar10.f11781b & 16) != 0) {
                                        if (abVar3 == null) {
                                            com.google.android.libraries.navigation.internal.ace.ac acVar3 = (com.google.android.libraries.navigation.internal.ace.ac) dwVar.i(com.google.android.libraries.navigation.internal.ace.bh.af);
                                            c8 = 5;
                                            com.google.android.libraries.navigation.internal.adh.bb bbVar11 = (com.google.android.libraries.navigation.internal.adh.bb) acVar3.H(5);
                                            bbVar11.z(acVar3);
                                            abVar = (com.google.android.libraries.navigation.internal.ace.ab) bbVar11;
                                        } else {
                                            c8 = 5;
                                            abVar = abVar3;
                                        }
                                        dfVar11 = hcVar.f12206d;
                                        if (dfVar11 == null) {
                                            dfVar11 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        acVar = dfVar11.f11787h;
                                        if (acVar == null) {
                                            acVar = com.google.android.libraries.navigation.internal.ace.ac.f11461a;
                                        }
                                        abVar.z(acVar);
                                    } else {
                                        c8 = 5;
                                        abVar = abVar3;
                                    }
                                    if (zA) {
                                        alVar = (com.google.android.libraries.navigation.internal.ace.al) com.google.android.libraries.navigation.internal.ace.am.f11480a.q();
                                        if (!alVar.f15117b.G()) {
                                            alVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.ace.am amVar3 = (com.google.android.libraries.navigation.internal.ace.am) alVar.f15117b;
                                        amVar3.f11482b |= 1;
                                        amVar3.f11483c = i8;
                                        com.google.android.libraries.navigation.internal.ace.am amVar4 = (com.google.android.libraries.navigation.internal.ace.am) alVar.v();
                                        rVar3 = rVar;
                                        if (!rVar3.f15117b.G()) {
                                            rVar3.x();
                                        }
                                        sVar = (com.google.android.libraries.navigation.internal.ace.s) rVar3.f15117b;
                                        com.google.android.libraries.navigation.internal.ace.s sVar4 = com.google.android.libraries.navigation.internal.ace.s.f12472a;
                                        amVar4.getClass();
                                        bzVar = sVar.f12474b;
                                        if (!bzVar.c()) {
                                            sVar.f12474b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                                        }
                                        sVar.f12474b.add(amVar4);
                                        i16 = i7;
                                        rVar = rVar3;
                                        edVarN = edVarN;
                                        iVar = iVar3;
                                        z6 = true;
                                    } else {
                                        i16 = i7;
                                        edVarN = edVarN;
                                        iVar = iVar3;
                                        rVar = rVar;
                                    }
                                } else {
                                    rVar = rVar;
                                    iVar3 = iVar;
                                    i8 = iIntValue;
                                    abVar3 = abVar;
                                    z7 = false;
                                }
                                zA = z7;
                                dfVar5 = hcVar.f12206d;
                                if (dfVar5 == null) {
                                    dfVar6 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                } else {
                                    dfVar6 = dfVar5;
                                }
                                if ((dfVar6.f11781b & 2) != 0) {
                                    i7 = i7;
                                    if (dfVar5 == null) {
                                        dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    int i210 = dfVar5.f11781b;
                                } else {
                                    i7 = i7;
                                    if (dfVar5 == null) {
                                        dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    int i211 = dfVar5.f11781b;
                                }
                                dfVar7 = hcVar.f12206d;
                                if (dfVar7 == null) {
                                    dfVar8 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                } else {
                                    dfVar8 = dfVar7;
                                }
                                if ((dfVar8.f11781b & 4) != 0) {
                                    if (dfVar7 == null) {
                                        dfVar7 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    akVar2 = dfVar7.f11784e;
                                    if (akVar2 == null) {
                                        akVar2 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                    }
                                    if (akVar2.f11479b.size() == 0) {
                                        bfVar2 = bf.a();
                                    } else {
                                        dfVar15 = hcVar.f12206d;
                                        if (dfVar15 == null) {
                                            dfVar15 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        akVar3 = dfVar15.f11784e;
                                        if (akVar3 == null) {
                                            akVar3 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                        }
                                        com.google.android.libraries.navigation.internal.adh.bq bqVar6 = akVar3.f11479b;
                                        if (!dwVar.f15117b.G()) {
                                            dwVar.x();
                                        }
                                        edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                        bqVar = edVar3.f11882p;
                                        if (!bqVar.c()) {
                                            edVar3.f11882p = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
                                        }
                                        com.google.android.libraries.navigation.internal.adh.b.n(bqVar6, edVar3.f11882p);
                                        bfVar2 = new bf(2, bg.NONE);
                                    }
                                    if (bc.a(bfVar2.f31491b)) {
                                        if (!hcVar.f12215m) {
                                            dVar = hcVar.f12211i;
                                            if (dVar == null) {
                                                dVar = com.google.android.libraries.navigation.internal.acn.d.f13238a;
                                            }
                                            aeVar.d(dVar);
                                        }
                                        zA = true;
                                    }
                                }
                                dfVar9 = hcVar.f12206d;
                                if (dfVar9 == null) {
                                    dfVar9 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                if (dfVar9.f11786g.size() > 0) {
                                    dfVar12 = hcVar.f12206d;
                                    if (dfVar12 == null) {
                                        dfVar12 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    akVar = dfVar12.f11784e;
                                    if (akVar == null) {
                                        akVar = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                    }
                                    if (akVar.f11479b.size() > 0) {
                                        dfVar13 = hcVar.f12206d;
                                        if (dfVar13 == null) {
                                            dfVar13 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        if (dfVar13.f11786g.size() == 0) {
                                            bfVar = bf.a();
                                        } else {
                                            dfVar14 = hcVar.f12206d;
                                            if (dfVar14 == null) {
                                                dfVar14 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            com.google.android.libraries.navigation.internal.adh.bz bzVar5 = dfVar14.f11786g;
                                            if (!dwVar.f15117b.G()) {
                                                dwVar.x();
                                            }
                                            edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                            bzVar2 = edVar2.f11886t;
                                            if (!bzVar2.c()) {
                                                edVar2.f11886t = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar2);
                                            }
                                            com.google.android.libraries.navigation.internal.adh.b.n(bzVar5, edVar2.f11886t);
                                            bfVar = new bf(2, bg.NONE);
                                        }
                                        zA |= bc.a(bfVar.f31491b);
                                    } else {
                                        ((com.google.android.libraries.navigation.internal.ye.h) f31497a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 886)).p("Unexpected data-bound values received without style transform.");
                                    }
                                }
                                dfVar10 = hcVar.f12206d;
                                if (dfVar10 == null) {
                                    dfVar10 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                if ((dfVar10.f11781b & 16) != 0) {
                                    if (abVar3 == null) {
                                        com.google.android.libraries.navigation.internal.ace.ac acVar4 = (com.google.android.libraries.navigation.internal.ace.ac) dwVar.i(com.google.android.libraries.navigation.internal.ace.bh.af);
                                        c8 = 5;
                                        com.google.android.libraries.navigation.internal.adh.bb bbVar12 = (com.google.android.libraries.navigation.internal.adh.bb) acVar4.H(5);
                                        bbVar12.z(acVar4);
                                        abVar = (com.google.android.libraries.navigation.internal.ace.ab) bbVar12;
                                    } else {
                                        c8 = 5;
                                        abVar = abVar3;
                                    }
                                    dfVar11 = hcVar.f12206d;
                                    if (dfVar11 == null) {
                                        dfVar11 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    acVar = dfVar11.f11787h;
                                    if (acVar == null) {
                                        acVar = com.google.android.libraries.navigation.internal.ace.ac.f11461a;
                                    }
                                    abVar.z(acVar);
                                } else {
                                    c8 = 5;
                                    abVar = abVar3;
                                }
                                if (zA) {
                                    alVar = (com.google.android.libraries.navigation.internal.ace.al) com.google.android.libraries.navigation.internal.ace.am.f11480a.q();
                                    if (!alVar.f15117b.G()) {
                                        alVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.ace.am amVar5 = (com.google.android.libraries.navigation.internal.ace.am) alVar.f15117b;
                                    amVar5.f11482b |= 1;
                                    amVar5.f11483c = i8;
                                    com.google.android.libraries.navigation.internal.ace.am amVar6 = (com.google.android.libraries.navigation.internal.ace.am) alVar.v();
                                    rVar3 = rVar;
                                    if (!rVar3.f15117b.G()) {
                                        rVar3.x();
                                    }
                                    sVar = (com.google.android.libraries.navigation.internal.ace.s) rVar3.f15117b;
                                    com.google.android.libraries.navigation.internal.ace.s sVar5 = com.google.android.libraries.navigation.internal.ace.s.f12472a;
                                    amVar6.getClass();
                                    bzVar = sVar.f12474b;
                                    if (!bzVar.c()) {
                                        sVar.f12474b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                                    }
                                    sVar.f12474b.add(amVar6);
                                    i16 = i7;
                                    rVar = rVar3;
                                    edVarN = edVarN;
                                    iVar = iVar3;
                                    z6 = true;
                                } else {
                                    i16 = i7;
                                    edVarN = edVarN;
                                    iVar = iVar3;
                                    rVar = rVar;
                                }
                            }
                            i16 = i16;
                            rVar = rVar;
                            edVarN = edVarN;
                            iVar = iVar;
                            abVar = abVar;
                        } else {
                            sparseArray = sparseArray;
                            eyVar = eyVar;
                            it = it;
                        }
                    }
                    rVar2 = rVar;
                    iVar2 = iVar;
                    abVar2 = abVar;
                    if (dwVar != null && abVar2 != null) {
                        dwVar.E(com.google.android.libraries.navigation.internal.ace.bh.af, (com.google.android.libraries.navigation.internal.ace.ac) abVar2.v());
                    }
                    if (dwVar == null && z6) {
                        ahVar = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.v();
                        if (!ahVar.equals(com.google.android.libraries.navigation.internal.acn.ah.f13160a)) {
                            if (!iVar2.f15117b.G()) {
                                iVar2.x();
                            }
                            com.google.android.libraries.navigation.internal.acl.j jVar2 = (com.google.android.libraries.navigation.internal.acl.j) iVar2.f15117b;
                            jVar2.f13070c = ahVar;
                            jVar2.f13069b |= 1;
                            com.google.android.libraries.navigation.internal.acl.j jVar3 = (com.google.android.libraries.navigation.internal.acl.j) iVar2.v();
                            int i30 = com.google.android.libraries.navigation.internal.qk.a.f33757a;
                            dwVar.E(com.google.android.libraries.navigation.internal.ace.bh.M, jVar3);
                        }
                        dwVar.E(com.google.android.libraries.navigation.internal.ace.bh.ac, (com.google.android.libraries.navigation.internal.ace.s) rVar2.v());
                        edVar = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.v();
                    } else {
                        edVar = null;
                    }
                }
                if (edVar != null) {
                    return ejVar.Z(edVar);
                }
            }
            return ejVar;
        }
        ejVar.n();
        beVar = null;
        if (beVar != null) {
            if (beVar.f31486c.f11476b.isEmpty()) {
                edVar = null;
            } else {
                edVarN = ejVar.n();
                bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.ac);
                edVarN.h(bhVarS);
                objK = edVarN.A.k(bhVarS.f15126d);
                if (objK == null) {
                    objC = bhVarS.f15124b;
                } else {
                    objC = bhVarS.c(objK);
                }
                com.google.android.libraries.navigation.internal.ace.s sVar6 = (com.google.android.libraries.navigation.internal.ace.s) objC;
                com.google.android.libraries.navigation.internal.adh.bb bbVar13 = (com.google.android.libraries.navigation.internal.adh.bb) sVar6.H(5);
                bbVar13.z(sVar6);
                rVar = (com.google.android.libraries.navigation.internal.ace.r) bbVar13;
                jVarQ = ejVar.q();
                if (jVarQ != null) {
                    com.google.android.libraries.navigation.internal.adh.bb bbVar14 = (com.google.android.libraries.navigation.internal.adh.bb) jVarQ.H(5);
                    bbVar14.z(jVarQ);
                    iVar = (com.google.android.libraries.navigation.internal.acl.i) bbVar14;
                } else {
                    iVar = (com.google.android.libraries.navigation.internal.acl.i) com.google.android.libraries.navigation.internal.acl.j.f13067a.q();
                }
                jVar = (com.google.android.libraries.navigation.internal.acl.j) iVar.f15117b;
                if ((jVar.f13069b & 1) != 0) {
                    ahVar2 = jVar.f13070c;
                    if (ahVar2 == null) {
                        ahVar2 = com.google.android.libraries.navigation.internal.acn.ah.f13160a;
                    }
                    com.google.android.libraries.navigation.internal.adh.bb bbVar15 = (com.google.android.libraries.navigation.internal.adh.bb) ahVar2.H(5);
                    bbVar15.z(ahVar2);
                    aeVar = (com.google.android.libraries.navigation.internal.acn.ae) bbVar15;
                } else {
                    aeVar = (com.google.android.libraries.navigation.internal.acn.ae) com.google.android.libraries.navigation.internal.acn.ah.f13160a.q();
                }
                it = beVar.f31486c.f11476b.iterator();
                dwVar = null;
                int i110 = 0;
                abVar = null;
                z6 = false;
                while (it.hasNext()) {
                    iIntValue = ((Integer) it.next()).intValue();
                    hcVar = (hc) sparseArray.get(iIntValue);
                    it = it;
                    if (hcVar != null) {
                        if (dwVar == null) {
                            com.google.android.libraries.navigation.internal.adh.bb bbVar16 = (com.google.android.libraries.navigation.internal.adh.bb) edVarN.H(5);
                            bbVar16.z(edVarN);
                            dwVar = (com.google.android.libraries.navigation.internal.ace.dw) bbVar16;
                        }
                        if (com.google.android.libraries.navigation.internal.oi.a.b(hcVar, eyVar)) {
                            dfVar = hcVar.f12206d;
                            if (dfVar == null) {
                                dfVar2 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                            } else {
                                dfVar2 = dfVar;
                            }
                            if ((dfVar2.f11781b & 4) != 0) {
                                if (dfVar == null) {
                                    dfVar = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                if (dfVar.f11786g.size() == 0) {
                                    dfVar16 = hcVar.f12206d;
                                    if (dfVar16 == null) {
                                        dfVar16 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    akVar4 = dfVar16.f11784e;
                                    if (akVar4 == null) {
                                        akVar4 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                    }
                                    it2 = akVar4.f11479b.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            num = (Integer) it2.next();
                                            it3 = it2;
                                            iIntValue3 = num.intValue();
                                            i12 = ia.D;
                                            i13 = i12 - 1;
                                            if (i12 != 0) {
                                                throw null;
                                            }
                                            if (iIntValue3 != i13) {
                                                iIntValue4 = num.intValue();
                                                i14 = ia.J;
                                                i15 = i14 - 1;
                                                if (i14 != 0) {
                                                    throw null;
                                                }
                                                if (iIntValue4 == i15) {
                                                    it2 = it3;
                                                }
                                            }
                                            ((com.google.android.libraries.navigation.internal.ye.h) f31497a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 887)).p("Photopin annotation received without data-bound value.");
                                            c7 = 5;
                                        }
                                    }
                                }
                            }
                            dfVar3 = hcVar.f12206d;
                            if (dfVar3 == null) {
                                dfVar4 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                            } else {
                                dfVar4 = dfVar3;
                            }
                            if ((dfVar4.f11781b & 8) != 0) {
                                gVar = this.f31499c;
                                if (dfVar3 == null) {
                                    dfVar3 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                ddVar = dfVar3.f11785f;
                                if (ddVar == null) {
                                    ddVar = com.google.android.libraries.navigation.internal.ace.dd.f11775a;
                                }
                                iX = ejVar.X();
                                eVarE = gVar.e(ejVar);
                                if (ejVar.ab() != null) {
                                    iVar3 = iVar;
                                    eVarE2 = gVar.e(ejVar);
                                    if (eVarE2.e()) {
                                        iA = 0;
                                    } else {
                                        iA = eVarE2.a(0);
                                    }
                                    i8 = iIntValue;
                                    abVar3 = abVar;
                                    i9 = 1;
                                    while (true) {
                                        if (i9 < eVarE2.b()) {
                                            if (((com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b).f11875i < eVarE2.a(i9)) {
                                            }
                                            iA = eVarE2.a(i9);
                                            i9++;
                                        }
                                    }
                                    i10 = ddVar.f11777b;
                                    if (gVar.e(ejVar).b() > i9) {
                                        if (ejVar.j() != null) {
                                            ezVar = ejVar.j().f32781f;
                                        } else {
                                            ezVar = lw.f40155b;
                                        }
                                        z7 = false;
                                        iIntValue2 = ((Integer) ezVar.getOrDefault(Integer.valueOf(i10), 0)).intValue();
                                    } else {
                                        z7 = false;
                                        iIntValue2 = 0;
                                    }
                                    if (iIntValue2 != 0) {
                                        i11 = i9 - iIntValue2;
                                        if (eVarE.b() <= Math.max(iX, i11)) {
                                        }
                                    }
                                    dfVar5 = hcVar.f12206d;
                                    if (dfVar5 == null) {
                                        dfVar6 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    } else {
                                        dfVar6 = dfVar5;
                                    }
                                    if ((dfVar6.f11781b & 2) != 0) {
                                        i7 = i7;
                                        if (dfVar5 == null) {
                                            dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        int i212 = dfVar5.f11781b;
                                    } else {
                                        i7 = i7;
                                        if (dfVar5 == null) {
                                            dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        int i213 = dfVar5.f11781b;
                                    }
                                    dfVar7 = hcVar.f12206d;
                                    if (dfVar7 == null) {
                                        dfVar8 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    } else {
                                        dfVar8 = dfVar7;
                                    }
                                    if ((dfVar8.f11781b & 4) != 0) {
                                        if (dfVar7 == null) {
                                            dfVar7 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        akVar2 = dfVar7.f11784e;
                                        if (akVar2 == null) {
                                            akVar2 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                        }
                                        if (akVar2.f11479b.size() == 0) {
                                            bfVar2 = bf.a();
                                        } else {
                                            dfVar15 = hcVar.f12206d;
                                            if (dfVar15 == null) {
                                                dfVar15 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            akVar3 = dfVar15.f11784e;
                                            if (akVar3 == null) {
                                                akVar3 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                            }
                                            com.google.android.libraries.navigation.internal.adh.bq bqVar7 = akVar3.f11479b;
                                            if (!dwVar.f15117b.G()) {
                                                dwVar.x();
                                            }
                                            edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                            bqVar = edVar3.f11882p;
                                            if (!bqVar.c()) {
                                                edVar3.f11882p = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
                                            }
                                            com.google.android.libraries.navigation.internal.adh.b.n(bqVar7, edVar3.f11882p);
                                            bfVar2 = new bf(2, bg.NONE);
                                        }
                                        if (bc.a(bfVar2.f31491b)) {
                                            if (!hcVar.f12215m) {
                                                dVar = hcVar.f12211i;
                                                if (dVar == null) {
                                                    dVar = com.google.android.libraries.navigation.internal.acn.d.f13238a;
                                                }
                                                aeVar.d(dVar);
                                            }
                                            zA = true;
                                        }
                                    }
                                    dfVar9 = hcVar.f12206d;
                                    if (dfVar9 == null) {
                                        dfVar9 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    if (dfVar9.f11786g.size() > 0) {
                                        dfVar12 = hcVar.f12206d;
                                        if (dfVar12 == null) {
                                            dfVar12 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        akVar = dfVar12.f11784e;
                                        if (akVar == null) {
                                            akVar = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                        }
                                        if (akVar.f11479b.size() > 0) {
                                            dfVar13 = hcVar.f12206d;
                                            if (dfVar13 == null) {
                                                dfVar13 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            if (dfVar13.f11786g.size() == 0) {
                                                bfVar = bf.a();
                                            } else {
                                                dfVar14 = hcVar.f12206d;
                                                if (dfVar14 == null) {
                                                    dfVar14 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                                }
                                                com.google.android.libraries.navigation.internal.adh.bz bzVar6 = dfVar14.f11786g;
                                                if (!dwVar.f15117b.G()) {
                                                    dwVar.x();
                                                }
                                                edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                                bzVar2 = edVar2.f11886t;
                                                if (!bzVar2.c()) {
                                                    edVar2.f11886t = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar2);
                                                }
                                                com.google.android.libraries.navigation.internal.adh.b.n(bzVar6, edVar2.f11886t);
                                                bfVar = new bf(2, bg.NONE);
                                            }
                                            zA |= bc.a(bfVar.f31491b);
                                        } else {
                                            ((com.google.android.libraries.navigation.internal.ye.h) f31497a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 886)).p("Unexpected data-bound values received without style transform.");
                                        }
                                    }
                                    dfVar10 = hcVar.f12206d;
                                    if (dfVar10 == null) {
                                        dfVar10 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    if ((dfVar10.f11781b & 16) != 0) {
                                        if (abVar3 == null) {
                                            com.google.android.libraries.navigation.internal.ace.ac acVar5 = (com.google.android.libraries.navigation.internal.ace.ac) dwVar.i(com.google.android.libraries.navigation.internal.ace.bh.af);
                                            c8 = 5;
                                            com.google.android.libraries.navigation.internal.adh.bb bbVar17 = (com.google.android.libraries.navigation.internal.adh.bb) acVar5.H(5);
                                            bbVar17.z(acVar5);
                                            abVar = (com.google.android.libraries.navigation.internal.ace.ab) bbVar17;
                                        } else {
                                            c8 = 5;
                                            abVar = abVar3;
                                        }
                                        dfVar11 = hcVar.f12206d;
                                        if (dfVar11 == null) {
                                            dfVar11 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        acVar = dfVar11.f11787h;
                                        if (acVar == null) {
                                            acVar = com.google.android.libraries.navigation.internal.ace.ac.f11461a;
                                        }
                                        abVar.z(acVar);
                                    } else {
                                        c8 = 5;
                                        abVar = abVar3;
                                    }
                                    if (zA) {
                                        alVar = (com.google.android.libraries.navigation.internal.ace.al) com.google.android.libraries.navigation.internal.ace.am.f11480a.q();
                                        if (!alVar.f15117b.G()) {
                                            alVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.ace.am amVar7 = (com.google.android.libraries.navigation.internal.ace.am) alVar.f15117b;
                                        amVar7.f11482b |= 1;
                                        amVar7.f11483c = i8;
                                        com.google.android.libraries.navigation.internal.ace.am amVar8 = (com.google.android.libraries.navigation.internal.ace.am) alVar.v();
                                        rVar3 = rVar;
                                        if (!rVar3.f15117b.G()) {
                                            rVar3.x();
                                        }
                                        sVar = (com.google.android.libraries.navigation.internal.ace.s) rVar3.f15117b;
                                        com.google.android.libraries.navigation.internal.ace.s sVar7 = com.google.android.libraries.navigation.internal.ace.s.f12472a;
                                        amVar8.getClass();
                                        bzVar = sVar.f12474b;
                                        if (!bzVar.c()) {
                                            sVar.f12474b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                                        }
                                        sVar.f12474b.add(amVar8);
                                        i16 = i7;
                                        rVar = rVar3;
                                        edVarN = edVarN;
                                        iVar = iVar3;
                                        z6 = true;
                                    } else {
                                        i16 = i7;
                                        edVarN = edVarN;
                                        iVar = iVar3;
                                        rVar = rVar;
                                    }
                                } else {
                                    rVar = rVar;
                                    iVar3 = iVar;
                                    i8 = iIntValue;
                                    abVar3 = abVar;
                                }
                                i9 = iX + (((com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b).f11876j / 8);
                                i10 = ddVar.f11777b;
                                if (gVar.e(ejVar).b() > i9) {
                                    if (ejVar.j() != null) {
                                        ezVar = ejVar.j().f32781f;
                                    } else {
                                        ezVar = lw.f40155b;
                                    }
                                    z7 = false;
                                    iIntValue2 = ((Integer) ezVar.getOrDefault(Integer.valueOf(i10), 0)).intValue();
                                } else {
                                    z7 = false;
                                    iIntValue2 = 0;
                                }
                                if (iIntValue2 != 0) {
                                    i11 = i9 - iIntValue2;
                                    if (eVarE.b() <= Math.max(iX, i11)) {
                                    }
                                }
                                dfVar5 = hcVar.f12206d;
                                if (dfVar5 == null) {
                                    dfVar6 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                } else {
                                    dfVar6 = dfVar5;
                                }
                                if ((dfVar6.f11781b & 2) != 0) {
                                    i7 = i7;
                                    if (dfVar5 == null) {
                                        dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    int i214 = dfVar5.f11781b;
                                } else {
                                    i7 = i7;
                                    if (dfVar5 == null) {
                                        dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    int i215 = dfVar5.f11781b;
                                }
                                dfVar7 = hcVar.f12206d;
                                if (dfVar7 == null) {
                                    dfVar8 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                } else {
                                    dfVar8 = dfVar7;
                                }
                                if ((dfVar8.f11781b & 4) != 0) {
                                    if (dfVar7 == null) {
                                        dfVar7 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    akVar2 = dfVar7.f11784e;
                                    if (akVar2 == null) {
                                        akVar2 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                    }
                                    if (akVar2.f11479b.size() == 0) {
                                        bfVar2 = bf.a();
                                    } else {
                                        dfVar15 = hcVar.f12206d;
                                        if (dfVar15 == null) {
                                            dfVar15 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        akVar3 = dfVar15.f11784e;
                                        if (akVar3 == null) {
                                            akVar3 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                        }
                                        com.google.android.libraries.navigation.internal.adh.bq bqVar8 = akVar3.f11479b;
                                        if (!dwVar.f15117b.G()) {
                                            dwVar.x();
                                        }
                                        edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                        bqVar = edVar3.f11882p;
                                        if (!bqVar.c()) {
                                            edVar3.f11882p = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
                                        }
                                        com.google.android.libraries.navigation.internal.adh.b.n(bqVar8, edVar3.f11882p);
                                        bfVar2 = new bf(2, bg.NONE);
                                    }
                                    if (bc.a(bfVar2.f31491b)) {
                                        if (!hcVar.f12215m) {
                                            dVar = hcVar.f12211i;
                                            if (dVar == null) {
                                                dVar = com.google.android.libraries.navigation.internal.acn.d.f13238a;
                                            }
                                            aeVar.d(dVar);
                                        }
                                        zA = true;
                                    }
                                }
                                dfVar9 = hcVar.f12206d;
                                if (dfVar9 == null) {
                                    dfVar9 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                if (dfVar9.f11786g.size() > 0) {
                                    dfVar12 = hcVar.f12206d;
                                    if (dfVar12 == null) {
                                        dfVar12 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    akVar = dfVar12.f11784e;
                                    if (akVar == null) {
                                        akVar = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                    }
                                    if (akVar.f11479b.size() > 0) {
                                        dfVar13 = hcVar.f12206d;
                                        if (dfVar13 == null) {
                                            dfVar13 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        if (dfVar13.f11786g.size() == 0) {
                                            bfVar = bf.a();
                                        } else {
                                            dfVar14 = hcVar.f12206d;
                                            if (dfVar14 == null) {
                                                dfVar14 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                            }
                                            com.google.android.libraries.navigation.internal.adh.bz bzVar7 = dfVar14.f11786g;
                                            if (!dwVar.f15117b.G()) {
                                                dwVar.x();
                                            }
                                            edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                            bzVar2 = edVar2.f11886t;
                                            if (!bzVar2.c()) {
                                                edVar2.f11886t = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar2);
                                            }
                                            com.google.android.libraries.navigation.internal.adh.b.n(bzVar7, edVar2.f11886t);
                                            bfVar = new bf(2, bg.NONE);
                                        }
                                        zA |= bc.a(bfVar.f31491b);
                                    } else {
                                        ((com.google.android.libraries.navigation.internal.ye.h) f31497a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 886)).p("Unexpected data-bound values received without style transform.");
                                    }
                                }
                                dfVar10 = hcVar.f12206d;
                                if (dfVar10 == null) {
                                    dfVar10 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                if ((dfVar10.f11781b & 16) != 0) {
                                    if (abVar3 == null) {
                                        com.google.android.libraries.navigation.internal.ace.ac acVar6 = (com.google.android.libraries.navigation.internal.ace.ac) dwVar.i(com.google.android.libraries.navigation.internal.ace.bh.af);
                                        c8 = 5;
                                        com.google.android.libraries.navigation.internal.adh.bb bbVar18 = (com.google.android.libraries.navigation.internal.adh.bb) acVar6.H(5);
                                        bbVar18.z(acVar6);
                                        abVar = (com.google.android.libraries.navigation.internal.ace.ab) bbVar18;
                                    } else {
                                        c8 = 5;
                                        abVar = abVar3;
                                    }
                                    dfVar11 = hcVar.f12206d;
                                    if (dfVar11 == null) {
                                        dfVar11 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    acVar = dfVar11.f11787h;
                                    if (acVar == null) {
                                        acVar = com.google.android.libraries.navigation.internal.ace.ac.f11461a;
                                    }
                                    abVar.z(acVar);
                                } else {
                                    c8 = 5;
                                    abVar = abVar3;
                                }
                                if (zA) {
                                    alVar = (com.google.android.libraries.navigation.internal.ace.al) com.google.android.libraries.navigation.internal.ace.am.f11480a.q();
                                    if (!alVar.f15117b.G()) {
                                        alVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.ace.am amVar9 = (com.google.android.libraries.navigation.internal.ace.am) alVar.f15117b;
                                    amVar9.f11482b |= 1;
                                    amVar9.f11483c = i8;
                                    com.google.android.libraries.navigation.internal.ace.am amVar10 = (com.google.android.libraries.navigation.internal.ace.am) alVar.v();
                                    rVar3 = rVar;
                                    if (!rVar3.f15117b.G()) {
                                        rVar3.x();
                                    }
                                    sVar = (com.google.android.libraries.navigation.internal.ace.s) rVar3.f15117b;
                                    com.google.android.libraries.navigation.internal.ace.s sVar8 = com.google.android.libraries.navigation.internal.ace.s.f12472a;
                                    amVar10.getClass();
                                    bzVar = sVar.f12474b;
                                    if (!bzVar.c()) {
                                        sVar.f12474b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                                    }
                                    sVar.f12474b.add(amVar10);
                                    i16 = i7;
                                    rVar = rVar3;
                                    edVarN = edVarN;
                                    iVar = iVar3;
                                    z6 = true;
                                } else {
                                    i16 = i7;
                                    edVarN = edVarN;
                                    iVar = iVar3;
                                    rVar = rVar;
                                }
                            } else {
                                rVar = rVar;
                                iVar3 = iVar;
                                i8 = iIntValue;
                                abVar3 = abVar;
                                z7 = false;
                            }
                            zA = z7;
                            dfVar5 = hcVar.f12206d;
                            if (dfVar5 == null) {
                                dfVar6 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                            } else {
                                dfVar6 = dfVar5;
                            }
                            if ((dfVar6.f11781b & 2) != 0) {
                                i7 = i7;
                                if (dfVar5 == null) {
                                    dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                int i216 = dfVar5.f11781b;
                            } else {
                                i7 = i7;
                                if (dfVar5 == null) {
                                    dfVar5 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                int i217 = dfVar5.f11781b;
                            }
                            dfVar7 = hcVar.f12206d;
                            if (dfVar7 == null) {
                                dfVar8 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                            } else {
                                dfVar8 = dfVar7;
                            }
                            if ((dfVar8.f11781b & 4) != 0) {
                                if (dfVar7 == null) {
                                    dfVar7 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                akVar2 = dfVar7.f11784e;
                                if (akVar2 == null) {
                                    akVar2 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                }
                                if (akVar2.f11479b.size() == 0) {
                                    bfVar2 = bf.a();
                                } else {
                                    dfVar15 = hcVar.f12206d;
                                    if (dfVar15 == null) {
                                        dfVar15 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    akVar3 = dfVar15.f11784e;
                                    if (akVar3 == null) {
                                        akVar3 = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                    }
                                    com.google.android.libraries.navigation.internal.adh.bq bqVar9 = akVar3.f11479b;
                                    if (!dwVar.f15117b.G()) {
                                        dwVar.x();
                                    }
                                    edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                    bqVar = edVar3.f11882p;
                                    if (!bqVar.c()) {
                                        edVar3.f11882p = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
                                    }
                                    com.google.android.libraries.navigation.internal.adh.b.n(bqVar9, edVar3.f11882p);
                                    bfVar2 = new bf(2, bg.NONE);
                                }
                                if (bc.a(bfVar2.f31491b)) {
                                    if (!hcVar.f12215m) {
                                        dVar = hcVar.f12211i;
                                        if (dVar == null) {
                                            dVar = com.google.android.libraries.navigation.internal.acn.d.f13238a;
                                        }
                                        aeVar.d(dVar);
                                    }
                                    zA = true;
                                }
                            }
                            dfVar9 = hcVar.f12206d;
                            if (dfVar9 == null) {
                                dfVar9 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                            }
                            if (dfVar9.f11786g.size() > 0) {
                                dfVar12 = hcVar.f12206d;
                                if (dfVar12 == null) {
                                    dfVar12 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                akVar = dfVar12.f11784e;
                                if (akVar == null) {
                                    akVar = com.google.android.libraries.navigation.internal.ace.ak.f11477a;
                                }
                                if (akVar.f11479b.size() > 0) {
                                    dfVar13 = hcVar.f12206d;
                                    if (dfVar13 == null) {
                                        dfVar13 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    if (dfVar13.f11786g.size() == 0) {
                                        bfVar = bf.a();
                                    } else {
                                        dfVar14 = hcVar.f12206d;
                                        if (dfVar14 == null) {
                                            dfVar14 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                        }
                                        com.google.android.libraries.navigation.internal.adh.bz bzVar8 = dfVar14.f11786g;
                                        if (!dwVar.f15117b.G()) {
                                            dwVar.x();
                                        }
                                        edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
                                        bzVar2 = edVar2.f11886t;
                                        if (!bzVar2.c()) {
                                            edVar2.f11886t = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar2);
                                        }
                                        com.google.android.libraries.navigation.internal.adh.b.n(bzVar8, edVar2.f11886t);
                                        bfVar = new bf(2, bg.NONE);
                                    }
                                    zA |= bc.a(bfVar.f31491b);
                                } else {
                                    ((com.google.android.libraries.navigation.internal.ye.h) f31497a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 886)).p("Unexpected data-bound values received without style transform.");
                                }
                            }
                            dfVar10 = hcVar.f12206d;
                            if (dfVar10 == null) {
                                dfVar10 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                            }
                            if ((dfVar10.f11781b & 16) != 0) {
                                if (abVar3 == null) {
                                    com.google.android.libraries.navigation.internal.ace.ac acVar7 = (com.google.android.libraries.navigation.internal.ace.ac) dwVar.i(com.google.android.libraries.navigation.internal.ace.bh.af);
                                    c8 = 5;
                                    com.google.android.libraries.navigation.internal.adh.bb bbVar19 = (com.google.android.libraries.navigation.internal.adh.bb) acVar7.H(5);
                                    bbVar19.z(acVar7);
                                    abVar = (com.google.android.libraries.navigation.internal.ace.ab) bbVar19;
                                } else {
                                    c8 = 5;
                                    abVar = abVar3;
                                }
                                dfVar11 = hcVar.f12206d;
                                if (dfVar11 == null) {
                                    dfVar11 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                }
                                acVar = dfVar11.f11787h;
                                if (acVar == null) {
                                    acVar = com.google.android.libraries.navigation.internal.ace.ac.f11461a;
                                }
                                abVar.z(acVar);
                            } else {
                                c8 = 5;
                                abVar = abVar3;
                            }
                            if (zA) {
                                alVar = (com.google.android.libraries.navigation.internal.ace.al) com.google.android.libraries.navigation.internal.ace.am.f11480a.q();
                                if (!alVar.f15117b.G()) {
                                    alVar.x();
                                }
                                com.google.android.libraries.navigation.internal.ace.am amVar11 = (com.google.android.libraries.navigation.internal.ace.am) alVar.f15117b;
                                amVar11.f11482b |= 1;
                                amVar11.f11483c = i8;
                                com.google.android.libraries.navigation.internal.ace.am amVar12 = (com.google.android.libraries.navigation.internal.ace.am) alVar.v();
                                rVar3 = rVar;
                                if (!rVar3.f15117b.G()) {
                                    rVar3.x();
                                }
                                sVar = (com.google.android.libraries.navigation.internal.ace.s) rVar3.f15117b;
                                com.google.android.libraries.navigation.internal.ace.s sVar9 = com.google.android.libraries.navigation.internal.ace.s.f12472a;
                                amVar12.getClass();
                                bzVar = sVar.f12474b;
                                if (!bzVar.c()) {
                                    sVar.f12474b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                                }
                                sVar.f12474b.add(amVar12);
                                i16 = i7;
                                rVar = rVar3;
                                edVarN = edVarN;
                                iVar = iVar3;
                                z6 = true;
                            } else {
                                i16 = i7;
                                edVarN = edVarN;
                                iVar = iVar3;
                                rVar = rVar;
                            }
                        } else {
                            edVarN = edVarN;
                            c7 = 5;
                        }
                        i16 = i16;
                        rVar = rVar;
                        edVarN = edVarN;
                        iVar = iVar;
                        abVar = abVar;
                    } else {
                        sparseArray = sparseArray;
                        eyVar = eyVar;
                        it = it;
                    }
                }
                rVar2 = rVar;
                iVar2 = iVar;
                abVar2 = abVar;
                if (dwVar != null) {
                    dwVar.E(com.google.android.libraries.navigation.internal.ace.bh.af, (com.google.android.libraries.navigation.internal.ace.ac) abVar2.v());
                }
                if (dwVar == null) {
                    edVar = null;
                } else {
                    ahVar = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.v();
                    if (!ahVar.equals(com.google.android.libraries.navigation.internal.acn.ah.f13160a)) {
                        if (!iVar2.f15117b.G()) {
                            iVar2.x();
                        }
                        com.google.android.libraries.navigation.internal.acl.j jVar4 = (com.google.android.libraries.navigation.internal.acl.j) iVar2.f15117b;
                        jVar4.f13070c = ahVar;
                        jVar4.f13069b |= 1;
                        com.google.android.libraries.navigation.internal.acl.j jVar5 = (com.google.android.libraries.navigation.internal.acl.j) iVar2.v();
                        int i31 = com.google.android.libraries.navigation.internal.qk.a.f33757a;
                        dwVar.E(com.google.android.libraries.navigation.internal.ace.bh.M, jVar5);
                    }
                    dwVar.E(com.google.android.libraries.navigation.internal.ace.bh.ac, (com.google.android.libraries.navigation.internal.ace.s) rVar2.v());
                    edVar = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.v();
                }
            }
            if (edVar != null) {
                return ejVar.Z(edVar);
            }
        }
        return ejVar;
    }

    private final boolean d(com.google.android.libraries.navigation.internal.nv.n nVar) {
        return nVar.j();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d0 A[PHI: r19 r20 r21
  0x00d0: PHI (r19v4 java.lang.Object) = (r19v1 java.lang.Object), (r19v5 java.lang.Object) binds: [B:102:0x01b4, B:46:0x00ce] A[DONT_GENERATE, DONT_INLINE]
  0x00d0: PHI (r20v8 int) = (r20v0 int), (r20v9 int) binds: [B:102:0x01b4, B:46:0x00ce] A[DONT_GENERATE, DONT_INLINE]
  0x00d0: PHI (r21v6 com.google.android.libraries.navigation.internal.afa.dh) = 
  (r21v0 com.google.android.libraries.navigation.internal.afa.dh)
  (r21v7 com.google.android.libraries.navigation.internal.afa.dh)
 binds: [B:102:0x01b4, B:46:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x016b  */
    /* JADX WARN: Code duplicated, block: B:85:0x016f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0175  */
    /* JADX WARN: Code duplicated, block: B:91:0x017b  */
    /* JADX WARN: Code duplicated, block: B:92:0x017d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0184  */
    /* JADX WARN: Code duplicated, block: B:98:0x018a  */
    public final void a(ArrayList arrayList, float f7, f fVar) {
        fu fuVarN;
        SparseArray sparseArray;
        Object obj;
        com.google.android.libraries.navigation.internal.afa.dh dhVar;
        int i7;
        int i8;
        boolean zA;
        com.google.android.libraries.navigation.internal.afa.dh dhVar2;
        SparseArray sparseArray2;
        com.google.android.libraries.navigation.internal.ace.df dfVar;
        com.google.android.libraries.navigation.internal.ace.dd ddVar;
        ej ejVarC;
        bd bdVar;
        int i9;
        ey eyVar;
        int i10;
        ArrayList arrayList2 = arrayList;
        Object objA = this.f31500d.a();
        com.google.android.libraries.navigation.internal.nv.n nVar = (com.google.android.libraries.navigation.internal.nv.n) objA;
        if (nVar.g()) {
            return;
        }
        ey eyVarD = nVar.d();
        int i11 = (int) f7;
        synchronized (this) {
            fuVarN = fu.n(this.f31504h);
        }
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LabelAnnotationApplier.buildAnnotationMatcher");
        try {
            j jVar = this.f31502f;
            com.google.android.libraries.navigation.internal.ps.v vVar = ((com.google.android.libraries.navigation.internal.ow.cq) this.f31499c).f30528b;
            bd bdVar2 = new bd(jVar, fVar, vVar == null ? new com.google.android.libraries.navigation.internal.ow.co() : new com.google.android.libraries.navigation.internal.ow.cp(vVar), eyVarD, fuVarN, i11, ((com.google.android.libraries.navigation.internal.nv.n) objA).u());
            if (dVarB != null) {
                Trace.endSection();
            }
            com.google.android.libraries.navigation.internal.afa.dh dhVar3 = new com.google.android.libraries.navigation.internal.afa.dh(2);
            int i12 = 0;
            while (i12 < arrayList.size()) {
                ej ejVar = (ej) arrayList2.get(i12);
                boolean zAc = ejVar.ac(bdVar2.f31482f);
                long jE = ejVar.e();
                if (jE != 0) {
                    sparseArray = (SparseArray) bdVar2.f31477a.h(jE);
                    if (!zAc && sparseArray != null) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            com.google.android.libraries.navigation.internal.ace.df dfVar2 = ((hc) sparseArray.valueAt(i13)).f12206d;
                            if (dfVar2 == null) {
                                dfVar2 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                            }
                            com.google.android.libraries.navigation.internal.ace.dd ddVar2 = dfVar2.f11785f;
                            if (ddVar2 == null) {
                                ddVar2 = com.google.android.libraries.navigation.internal.ace.dd.f11775a;
                            }
                            if (ddVar2.f11777b != 0) {
                                zAc = true;
                                break;
                            }
                        }
                    }
                } else {
                    sparseArray = null;
                }
                if (bdVar2.f31483g || ejVar.n().f11883q.size() != 0) {
                    Iterator it = bdVar2.f31478b.iterator();
                    boolean z6 = false;
                    while (it.hasNext()) {
                        hc hcVar = (hc) it.next();
                        j jVar2 = bdVar2.f31480d;
                        it = it;
                        int iS = ejVar.S();
                        objA = objA;
                        i iVar = jVar2.f31807b;
                        iVar.f31804a = iS;
                        iVar.f31805b = hcVar;
                        h hVar = (h) jVar2.f31806a.get(iVar);
                        if (hVar == null) {
                            i8 = 1;
                        } else {
                            hVar.f31802a = jVar2.f31808c;
                            i8 = hVar.f31803b;
                        }
                        int i14 = i8 - 1;
                        if (i14 != 0) {
                            dhVar2 = dhVar3;
                            i12 = i12;
                            if (i14 != 1) {
                                i12 = i12;
                                dhVar3 = dhVar2;
                            } else {
                                if (zAc) {
                                    zAc = true;
                                } else {
                                    dfVar = hcVar.f12206d;
                                    if (dfVar == null) {
                                        dfVar = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    ddVar = dfVar.f11785f;
                                    if (ddVar == null) {
                                        ddVar = com.google.android.libraries.navigation.internal.ace.dd.f11775a;
                                    }
                                    if (ddVar.f11777b != 0) {
                                        zAc = true;
                                    } else {
                                        zAc = false;
                                    }
                                }
                                if (z6 || sparseArray == null) {
                                    if (sparseArray != null) {
                                        sparseArray2 = sparseArray.clone();
                                    } else {
                                        sparseArray2 = new SparseArray();
                                    }
                                    sparseArray = sparseArray2;
                                }
                                bd.a(bdVar2.f31479c, sparseArray, hcVar);
                                i12 = i12;
                                dhVar3 = dhVar2;
                                z6 = true;
                            }
                        } else {
                            if (bdVar2.f31483g) {
                                com.google.android.libraries.navigation.internal.pk.f fVar2 = bdVar2.f31481e;
                                hk hkVar = hcVar.f12205c;
                                if (hkVar == null) {
                                    hkVar = hk.f12232a;
                                }
                                com.google.android.libraries.navigation.internal.ace.ae aeVar = hkVar.f12236d;
                                if (aeVar == null) {
                                    aeVar = com.google.android.libraries.navigation.internal.ace.ae.f11464a;
                                }
                                zA = fVar2.a(ejVar, aeVar);
                            } else {
                                com.google.android.libraries.navigation.internal.adh.bz bzVar = ejVar.n().f11883q;
                                hk hkVar2 = hcVar.f12205c;
                                if (hkVar2 == null) {
                                    hkVar2 = hk.f12232a;
                                }
                                com.google.android.libraries.navigation.internal.ace.ae aeVar2 = hkVar2.f12236d;
                                if (aeVar2 == null) {
                                    aeVar2 = com.google.android.libraries.navigation.internal.ace.ae.f11464a;
                                }
                                zA = com.google.android.libraries.navigation.internal.ps.f.a(bzVar, aeVar2);
                            }
                            j jVar3 = bdVar2.f31480d;
                            dhVar2 = dhVar3;
                            jVar3.f31806a.put(new i(ejVar.S(), hcVar), new h(jVar3.f31808c, true != zA ? 3 : 2));
                            if (zA) {
                                if (zAc) {
                                    zAc = true;
                                } else {
                                    dfVar = hcVar.f12206d;
                                    if (dfVar == null) {
                                        dfVar = com.google.android.libraries.navigation.internal.ace.df.f11779a;
                                    }
                                    ddVar = dfVar.f11785f;
                                    if (ddVar == null) {
                                        ddVar = com.google.android.libraries.navigation.internal.ace.dd.f11775a;
                                    }
                                    if (ddVar.f11777b != 0) {
                                        zAc = true;
                                    } else {
                                        zAc = false;
                                    }
                                }
                                if (z6) {
                                    if (sparseArray != null) {
                                        sparseArray2 = sparseArray.clone();
                                    } else {
                                        sparseArray2 = new SparseArray();
                                    }
                                    sparseArray = sparseArray2;
                                } else {
                                    if (sparseArray != null) {
                                        sparseArray2 = sparseArray.clone();
                                    } else {
                                        sparseArray2 = new SparseArray();
                                    }
                                    sparseArray = sparseArray2;
                                }
                                bd.a(bdVar2.f31479c, sparseArray, hcVar);
                                i12 = i12;
                                dhVar3 = dhVar2;
                                z6 = true;
                            } else {
                                i12 = i12;
                                dhVar3 = dhVar2;
                            }
                        }
                    }
                    obj = objA;
                    dhVar = dhVar3;
                    i7 = i12;
                    if (!zAc) {
                        sparseArray = null;
                    }
                } else {
                    obj = objA;
                    dhVar = dhVar3;
                    i7 = i12;
                    if (!zAc) {
                        sparseArray = null;
                    }
                }
                if (sparseArray == null) {
                    arrayList2 = arrayList;
                    bdVar = bdVar2;
                    i9 = i11;
                    eyVar = eyVarD;
                    i10 = i7;
                } else {
                    ejVar.n();
                    sparseArray.size();
                    ArrayList arrayListF = ht.f(sparseArray.size());
                    for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                        arrayListF.add((hc) sparseArray.valueAt(i15));
                    }
                    com.google.android.libraries.navigation.internal.oi.a.a(arrayListF, eyVarD, this.f31501e);
                    if (!d(nVar)) {
                        ejVarC = null;
                        break;
                    }
                    d dVar = this.f31503g;
                    c cVar = (c) dVar.f31702a.get(ejVar);
                    if (cVar == null) {
                        dVar.f31706e++;
                    } else if (arrayListF.size() == cVar.f31587b.f20098b) {
                        Iterator it2 = arrayListF.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                dVar.f31704c++;
                                cVar.f31588c = dVar.f31703b;
                                ejVarC = cVar.f31586a;
                                break;
                            }
                            if (!cVar.f31587b.contains((hc) it2.next())) {
                                dVar.f31705d++;
                            }
                        }
                    } else {
                        dVar.f31705d++;
                    }
                    ejVarC = null;
                    break;
                    if (ejVarC == null) {
                        bdVar = bdVar2;
                        i9 = i11;
                        eyVar = eyVarD;
                        ejVarC = c(ejVar, sparseArray, i11, eyVarD, dhVar);
                        if (d(nVar)) {
                            d dVar2 = this.f31503g;
                            c cVar2 = (c) dVar2.f31702a.get(ejVar);
                            if (cVar2 == null) {
                                dVar2.f31702a.put(ejVar, new c(ejVarC, arrayListF, dVar2.f31703b));
                            } else {
                                int i16 = dVar2.f31703b;
                                cVar2.f31586a = ejVarC;
                                cVar2.f31587b.clear();
                                cVar2.f31587b.addAll(arrayListF);
                                cVar2.f31588c = i16;
                            }
                        }
                    } else {
                        bdVar = bdVar2;
                        i9 = i11;
                        eyVar = eyVarD;
                    }
                    arrayList2 = arrayList;
                    i10 = i7;
                    arrayList2.set(i10, ejVarC);
                }
                i12 = i10 + 1;
                bdVar2 = bdVar;
                i11 = i9;
                eyVarD = eyVar;
                objA = obj;
                dhVar3 = dhVar;
            }
            Object obj2 = objA;
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("LabelAnnotationApplier.endPassForCache");
            try {
                j jVar4 = this.f31502f;
                gi giVarListIterator = jVar4.f31806a.values().listIterator();
                while (giVarListIterator.hasNext()) {
                    if (((h) giVarListIterator.next()).f31802a != jVar4.f31808c) {
                        giVarListIterator.remove();
                    }
                }
                jVar4.f31808c++;
                if (d((com.google.android.libraries.navigation.internal.nv.n) obj2)) {
                    d dVar3 = this.f31503g;
                    gi giVarA = dVar3.f31702a.d().a();
                    while (giVarA.hasNext()) {
                        if (((c) ((jd) giVarA).next().getValue()).f31588c != dVar3.f31703b) {
                            giVarA.remove();
                        }
                    }
                    dVar3.f31703b++;
                }
                if (dVarB2 != null) {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                if (dVarB2 == null) {
                    throw th;
                }
                try {
                    Trace.endSection();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Throwable th3) {
            if (dVarB == null) {
                throw th3;
            }
            try {
                Trace.endSection();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public final void b() {
        this.f31502f.f31806a.clear();
        this.f31503g.f31702a.clear();
    }
}
