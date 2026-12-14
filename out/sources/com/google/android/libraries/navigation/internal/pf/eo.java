package com.google.android.libraries.navigation.internal.pf;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.libraries.navigation.internal.ace.fn;
import com.google.android.libraries.navigation.internal.ace.fo;
import com.google.android.libraries.navigation.internal.ace.fp;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class eo implements ej {
    public static eo ar(com.google.android.libraries.navigation.internal.ace.ed edVar, com.google.android.libraries.navigation.internal.ps.v vVar, int i7, ch chVar) {
        return as(edVar, null, vVar, i7, chVar, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:108:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:117:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:118:0x0300  */
    /* JADX WARN: Code duplicated, block: B:121:0x030a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0315  */
    /* JADX WARN: Code duplicated, block: B:126:0x031a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0322  */
    /* JADX WARN: Code duplicated, block: B:131:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x035a  */
    /* JADX WARN: Code duplicated, block: B:136:0x037e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0381  */
    /* JADX WARN: Code duplicated, block: B:140:0x0389  */
    /* JADX WARN: Code duplicated, block: B:142:0x038d  */
    /* JADX WARN: Code duplicated, block: B:143:0x038f  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:151:0x03da  */
    /* JADX WARN: Code duplicated, block: B:153:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:156:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:158:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:160:0x0401  */
    /* JADX WARN: Code duplicated, block: B:43:0x0139  */
    /* JADX WARN: Code duplicated, block: B:75:0x0227  */
    /* JADX WARN: Code duplicated, block: B:76:0x0229  */
    /* JADX WARN: Code duplicated, block: B:79:0x0247  */
    /* JADX WARN: Code duplicated, block: B:81:0x0258  */
    /* JADX WARN: Code duplicated, block: B:82:0x025b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0267  */
    /* JADX WARN: Code duplicated, block: B:87:0x026b  */
    /* JADX WARN: Code duplicated, block: B:88:0x026e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0284  */
    /* JADX WARN: Code duplicated, block: B:94:0x0295  */
    /* JADX WARN: Code duplicated, block: B:95:0x0298  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a6  */
    public static eo as(com.google.android.libraries.navigation.internal.ace.ed edVar, com.google.android.libraries.navigation.internal.ps.av avVar, com.google.android.libraries.navigation.internal.ps.v vVar, int i7, ch chVar, com.google.android.libraries.navigation.internal.ace.ed edVar2, ei eiVar) {
        long j7;
        boolean z6;
        com.google.android.libraries.navigation.internal.adh.bh bhVar;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS;
        com.google.android.libraries.navigation.internal.acl.j jVar;
        com.google.android.libraries.navigation.internal.acn.ah ahVar;
        com.google.android.libraries.navigation.internal.adh.bh bhVar2;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS2;
        boolean z7;
        com.google.android.libraries.navigation.internal.adh.bh bhVar3;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS3;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS4;
        Object objK;
        Object objC;
        fn fnVar;
        long j8;
        boolean z8;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS5;
        Object objK2;
        Object objC2;
        com.google.android.libraries.navigation.internal.ace.eq eqVar;
        int i8;
        com.google.android.libraries.navigation.internal.yc.er erVarAt;
        com.google.android.libraries.navigation.internal.adh.bh bhVar4;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS6;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS7;
        Object objK3;
        Object objC3;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS8;
        Object objK4;
        Object objC4;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS9;
        Object objK5;
        Object objC5;
        boolean z9;
        long jA = com.google.android.libraries.navigation.internal.qk.a.a(edVar);
        String strG = com.google.android.libraries.navigation.internal.qk.a.g(edVar);
        a aVar = new a();
        if (edVar == null) {
            throw new NullPointerException("Null renderOp");
        }
        aVar.f31285a = edVar;
        aVar.f31287c = i7;
        int i9 = aVar.C;
        aVar.f31288d = jA;
        aVar.C = i9 | 3;
        if (strG == null) {
            throw new NullPointerException("Null mid");
        }
        aVar.f31290f = strG;
        aVar.f31294j = chVar;
        aVar.f31286b = edVar2;
        aVar.f31291g = eiVar;
        com.google.android.libraries.navigation.internal.adh.bh bhVar5 = com.google.android.libraries.navigation.internal.acj.k.f12999a;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS10 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar5);
        edVar.h(bhVarS10);
        if (edVar.A.n(bhVarS10.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS11 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar5);
            edVar.h(bhVarS11);
            Object objK6 = edVar.A.k(bhVarS11.f15126d);
            com.google.android.libraries.navigation.internal.acj.x xVar = (com.google.android.libraries.navigation.internal.acj.x) (objK6 == null ? bhVarS11.f15124b : bhVarS11.c(objK6));
            aVar.b(com.google.android.libraries.navigation.internal.acj.w.a(xVar.f13034c));
            aVar.l((xVar.f13034c == 2 ? (com.google.android.libraries.navigation.internal.acj.aj) xVar.f13035d : com.google.android.libraries.navigation.internal.acj.aj.f12947a).f12950c);
            aVar.m(xVar.f13038g);
            aVar.i(xVar.f13046o);
            aVar.e(xVar.f13043l);
            aVar.o(xVar.f13044m);
            aVar.g(xVar.f13037f);
            aVar.p(xVar.f13042k);
            aVar.h(xVar.f13041j);
        } else {
            aVar.b(1);
            aVar.l(false);
            aVar.m(false);
            aVar.i(false);
            aVar.e(false);
            aVar.o(false);
            aVar.g(false);
            aVar.p(false);
            aVar.h(false);
        }
        int i10 = -1;
        if (avVar != null) {
            com.google.android.libraries.navigation.internal.acg.an anVarB = com.google.android.libraries.navigation.internal.acg.an.b(avVar.f32472f);
            if (anVarB == null) {
                anVarB = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
            }
            if (anVarB.equals(com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE)) {
                i10 = avVar.f32471e;
            }
        }
        aVar.f31304t = i10;
        aVar.C |= 524288;
        com.google.android.libraries.navigation.internal.adh.bh bhVar6 = com.google.android.libraries.navigation.internal.ace.bh.V;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS12 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar6);
        edVar.h(bhVarS12);
        if (edVar.A.n(bhVarS12.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS13 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar6);
            edVar.h(bhVarS13);
            Object objK7 = edVar.A.k(bhVarS13.f15126d);
            com.google.android.libraries.navigation.internal.ace.cx cxVar = (com.google.android.libraries.navigation.internal.ace.cx) (objK7 == null ? bhVarS13.f15124b : bhVarS13.c(objK7));
            aVar.d(true);
            aVar.n(cxVar.f11746m);
            aVar.f31289e = new com.google.android.libraries.geo.mapcore.api.model.j(cxVar.f11739f, cxVar.f11740g);
            int i11 = cxVar.f11735b;
            aVar.f(((i11 & 1) == 0 || (i11 & 2) == 0) ? false : true);
            if ((cxVar.f11735b & 65536) != 0) {
                if (eiVar != null) {
                    z9 = ((z) eiVar).f31870a == cxVar.f11748o;
                }
            }
            aVar.k(z9);
        } else {
            aVar.d(false);
            aVar.n(false);
            com.google.android.libraries.navigation.internal.adh.bh bhVarS14 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.F);
            edVar.h(bhVarS14);
            Object objK8 = edVar.A.k(bhVarS14.f15126d);
            com.google.android.libraries.navigation.internal.acn.r rVar = ((com.google.android.libraries.navigation.internal.acl.f) (objK8 == null ? bhVarS14.f15124b : bhVarS14.c(objK8))).f13063b;
            if (rVar == null) {
                rVar = com.google.android.libraries.navigation.internal.acn.r.f13283a;
            }
            aVar.f31289e = (rVar.f13285b & 2) != 0 ? com.google.android.libraries.geo.mapcore.api.model.j.d(rVar.f13287d) : com.google.android.libraries.geo.mapcore.api.model.j.f3754a;
            aVar.f(false);
            aVar.k(true);
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS15 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.K);
        edVar.h(bhVarS15);
        aVar.f31309y = edVar.A.n(bhVarS15.f15126d);
        aVar.C |= 16777216;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS16 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.O);
        edVar.h(bhVarS16);
        boolean zN = edVar.A.n(bhVarS16.f15126d);
        aVar.f31307w = zN;
        aVar.C |= 4194304;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS17 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.E);
        edVar.h(bhVarS17);
        Object objK9 = edVar.A.k(bhVarS17.f15126d);
        boolean z10 = !((com.google.android.libraries.navigation.internal.acm.b) (objK9 == null ? bhVarS17.f15124b : bhVarS17.c(objK9))).equals(com.google.android.libraries.navigation.internal.acm.b.f13098a);
        aVar.f31306v = z10;
        aVar.C |= 2097152;
        com.google.android.libraries.navigation.internal.adh.bh bhVar7 = com.google.android.libraries.navigation.internal.ace.bh.J;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS18 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar7);
        edVar.h(bhVarS18);
        if (edVar.A.n(bhVarS18.f15126d)) {
            aVar.c(true);
            com.google.android.libraries.navigation.internal.adh.bh bhVarS19 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar7);
            edVar.h(bhVarS19);
            Object objK10 = edVar.A.k(bhVarS19.f15126d);
            com.google.android.libraries.navigation.internal.aea.b bVar = (com.google.android.libraries.navigation.internal.aea.b) (objK10 == null ? bhVarS19.f15124b : bhVarS19.c(objK10));
            if ((bVar.f16018b & 1) != 0) {
                j7 = bVar.f16019c;
            }
            if (j7 != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            aVar.f31310z = z6;
            aVar.C |= 67108864;
            bhVar = com.google.android.libraries.navigation.internal.ace.bh.M;
            bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            edVar.h(bhVarS);
            if (edVar.A.n(bhVarS.f15126d)) {
                bhVarS9 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                edVar.h(bhVarS9);
                objK5 = edVar.A.k(bhVarS9.f15126d);
                if (objK5 == null) {
                    objC5 = bhVarS9.f15124b;
                } else {
                    objC5 = bhVarS9.c(objK5);
                }
                jVar = (com.google.android.libraries.navigation.internal.acl.j) objC5;
                if ((jVar.f13069b & 1) != 0) {
                    ahVar = jVar.f13070c;
                    if (ahVar == null) {
                        ahVar = com.google.android.libraries.navigation.internal.acn.ah.f13160a;
                    }
                }
                bhVar2 = com.google.android.libraries.navigation.internal.acj.k.f13003e;
                bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
                edVar.h(bhVarS2);
                if (edVar.A.n(bhVarS2.f15126d)) {
                    bhVarS8 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
                    edVar.h(bhVarS8);
                    objK4 = edVar.A.k(bhVarS8.f15126d);
                    if (objK4 == null) {
                        objC4 = bhVarS8.f15124b;
                    } else {
                        objC4 = bhVarS8.c(objK4);
                    }
                    aVar.A = (com.google.android.libraries.navigation.internal.acj.aq) objC4;
                } else {
                    aVar.A = null;
                }
                if (ahVar == null && ahVar.f13165e) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                aVar.f31300p = z7;
                aVar.C |= 131072;
                aVar.f31302r = ahVar;
                aVar.f31308x = jVar;
                if (chVar.h()) {
                    strG = "";
                } else if (z6) {
                    strG = Long.toHexString(j7);
                } else if (jA != 0) {
                    bhVar3 = com.google.android.libraries.navigation.internal.ace.bh.Q;
                    bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
                    edVar.h(bhVarS3);
                    if (edVar.A.n(bhVarS3.f15126d)) {
                        bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
                        edVar.h(bhVarS4);
                        objK = edVar.A.k(bhVarS4.f15126d);
                        if (objK == null) {
                            objC = bhVarS4.f15124b;
                        } else {
                            objC = bhVarS4.c(objK);
                        }
                        fnVar = ((fo) objC).f12059b;
                        if (fnVar == null) {
                            fnVar = fn.f12053a;
                        }
                        j8 = fnVar.f12055b;
                        if (j8 == 0) {
                            strG = "";
                        } else {
                            strG = Long.toHexString(j8);
                        }
                    } else if (strG.isEmpty()) {
                        strG = "";
                    }
                } else if (z7) {
                    strG = "";
                } else {
                    strG = Long.toHexString(jA);
                }
                if (strG != null) {
                    throw new NullPointerException("Null placeResolverKey");
                }
                aVar.f31293i = strG;
                com.google.android.libraries.navigation.internal.adh.bh bhVarS20 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.Q);
                edVar.h(bhVarS20);
                aVar.f31301q = edVar.A.n(bhVarS20.f15126d);
                aVar.C |= 262144;
                aVar.f31298n = com.google.android.libraries.navigation.internal.qk.a.i(edVar);
                aVar.C |= 32768;
                aVar.f31297m = com.google.android.libraries.navigation.internal.qk.a.c(edVar).f11745l;
                int i12 = aVar.C;
                if (!z10 || zN) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                aVar.f31299o = z8;
                aVar.C = 66560 | i12;
                aVar.B = avVar;
                aVar.f31303s = vVar;
                bhVarS5 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11941c);
                edVar.h(bhVarS5);
                objK2 = edVar.A.k(bhVarS5.f15126d);
                if (objK2 == null) {
                    objC2 = bhVarS5.f15124b;
                } else {
                    objC2 = bhVarS5.c(objK2);
                }
                eqVar = (com.google.android.libraries.navigation.internal.ace.eq) objC2;
                if (eqVar != null) {
                    throw new NullPointerException("Null topLevelNamedStyle");
                }
                aVar.f31305u = eqVar;
                if (avVar == null) {
                    i8 = 0;
                } else {
                    i8 = avVar.f32471e;
                }
                aVar.f31295k = com.google.android.libraries.navigation.internal.ps.ay.d(i8, edVar.f11876j);
                int i13 = aVar.C;
                aVar.C = i13 | 8;
                aVar.f31296l = com.google.android.libraries.navigation.internal.ps.ay.b(i8, edVar.f11877k);
                aVar.C = i13 | 24;
                erVarAt = at(edVar, avVar, vVar, i7, chVar);
                if (erVarAt != null) {
                    throw new NullPointerException("Null multiRepresentationInstances");
                }
                aVar.f31292h = erVarAt;
                bhVar4 = com.google.android.libraries.navigation.internal.acj.k.f13004f;
                bhVarS6 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
                edVar.h(bhVarS6);
                if (edVar.A.n(bhVarS6.f15126d)) {
                    bhVarS7 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
                    edVar.h(bhVarS7);
                    objK3 = edVar.A.k(bhVarS7.f15126d);
                    if (objK3 == null) {
                        objC3 = bhVarS7.f15124b;
                    } else {
                        objC3 = bhVarS7.c(objK3);
                    }
                    aVar.j(((Boolean) objC3).booleanValue());
                } else {
                    aVar.j(false);
                }
                return aVar.a();
            }
            jVar = null;
            ahVar = null;
            bhVar2 = com.google.android.libraries.navigation.internal.acj.k.f13003e;
            bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
            edVar.h(bhVarS2);
            if (edVar.A.n(bhVarS2.f15126d)) {
                bhVarS8 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
                edVar.h(bhVarS8);
                objK4 = edVar.A.k(bhVarS8.f15126d);
                if (objK4 == null) {
                    objC4 = bhVarS8.f15124b;
                } else {
                    objC4 = bhVarS8.c(objK4);
                }
                aVar.A = (com.google.android.libraries.navigation.internal.acj.aq) objC4;
            } else {
                aVar.A = null;
            }
            if (ahVar == null) {
                z7 = false;
            } else {
                z7 = false;
            }
            aVar.f31300p = z7;
            aVar.C |= 131072;
            aVar.f31302r = ahVar;
            aVar.f31308x = jVar;
            if (chVar.h()) {
                strG = "";
            } else if (z6) {
                strG = Long.toHexString(j7);
            } else if (jA != 0) {
                bhVar3 = com.google.android.libraries.navigation.internal.ace.bh.Q;
                bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
                edVar.h(bhVarS3);
                if (edVar.A.n(bhVarS3.f15126d)) {
                    bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
                    edVar.h(bhVarS4);
                    objK = edVar.A.k(bhVarS4.f15126d);
                    if (objK == null) {
                        objC = bhVarS4.f15124b;
                    } else {
                        objC = bhVarS4.c(objK);
                    }
                    fnVar = ((fo) objC).f12059b;
                    if (fnVar == null) {
                        fnVar = fn.f12053a;
                    }
                    j8 = fnVar.f12055b;
                    if (j8 == 0) {
                        strG = "";
                    } else {
                        strG = Long.toHexString(j8);
                    }
                } else if (strG.isEmpty()) {
                    strG = "";
                }
            } else if (z7) {
                strG = "";
            } else {
                strG = Long.toHexString(jA);
            }
            if (strG != null) {
                throw new NullPointerException("Null placeResolverKey");
            }
            aVar.f31293i = strG;
            com.google.android.libraries.navigation.internal.adh.bh bhVarS21 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.Q);
            edVar.h(bhVarS21);
            aVar.f31301q = edVar.A.n(bhVarS21.f15126d);
            aVar.C |= 262144;
            aVar.f31298n = com.google.android.libraries.navigation.internal.qk.a.i(edVar);
            aVar.C |= 32768;
            aVar.f31297m = com.google.android.libraries.navigation.internal.qk.a.c(edVar).f11745l;
            int i14 = aVar.C;
            if (z10) {
                z8 = true;
            } else {
                z8 = true;
            }
            aVar.f31299o = z8;
            aVar.C = 66560 | i14;
            aVar.B = avVar;
            aVar.f31303s = vVar;
            bhVarS5 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11941c);
            edVar.h(bhVarS5);
            objK2 = edVar.A.k(bhVarS5.f15126d);
            if (objK2 == null) {
                objC2 = bhVarS5.f15124b;
            } else {
                objC2 = bhVarS5.c(objK2);
            }
            eqVar = (com.google.android.libraries.navigation.internal.ace.eq) objC2;
            if (eqVar != null) {
                throw new NullPointerException("Null topLevelNamedStyle");
            }
            aVar.f31305u = eqVar;
            if (avVar == null) {
                i8 = 0;
            } else {
                i8 = avVar.f32471e;
            }
            aVar.f31295k = com.google.android.libraries.navigation.internal.ps.ay.d(i8, edVar.f11876j);
            int i15 = aVar.C;
            aVar.C = i15 | 8;
            aVar.f31296l = com.google.android.libraries.navigation.internal.ps.ay.b(i8, edVar.f11877k);
            aVar.C = i15 | 24;
            erVarAt = at(edVar, avVar, vVar, i7, chVar);
            if (erVarAt != null) {
                throw new NullPointerException("Null multiRepresentationInstances");
            }
            aVar.f31292h = erVarAt;
            bhVar4 = com.google.android.libraries.navigation.internal.acj.k.f13004f;
            bhVarS6 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
            edVar.h(bhVarS6);
            if (edVar.A.n(bhVarS6.f15126d)) {
                bhVarS7 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
                edVar.h(bhVarS7);
                objK3 = edVar.A.k(bhVarS7.f15126d);
                if (objK3 == null) {
                    objC3 = bhVarS7.f15124b;
                } else {
                    objC3 = bhVarS7.c(objK3);
                }
                aVar.j(((Boolean) objC3).booleanValue());
            } else {
                aVar.j(false);
            }
            return aVar.a();
        }
        aVar.c(false);
        j7 = 0;
        if (j7 != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        aVar.f31310z = z6;
        aVar.C |= 67108864;
        bhVar = com.google.android.libraries.navigation.internal.ace.bh.M;
        bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        edVar.h(bhVarS);
        if (edVar.A.n(bhVarS.f15126d)) {
            bhVarS9 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            edVar.h(bhVarS9);
            objK5 = edVar.A.k(bhVarS9.f15126d);
            if (objK5 == null) {
                objC5 = bhVarS9.f15124b;
            } else {
                objC5 = bhVarS9.c(objK5);
            }
            jVar = (com.google.android.libraries.navigation.internal.acl.j) objC5;
            if ((jVar.f13069b & 1) != 0) {
                ahVar = jVar.f13070c;
                if (ahVar == null) {
                    ahVar = com.google.android.libraries.navigation.internal.acn.ah.f13160a;
                }
            }
            bhVar2 = com.google.android.libraries.navigation.internal.acj.k.f13003e;
            bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
            edVar.h(bhVarS2);
            if (edVar.A.n(bhVarS2.f15126d)) {
                bhVarS8 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
                edVar.h(bhVarS8);
                objK4 = edVar.A.k(bhVarS8.f15126d);
                if (objK4 == null) {
                    objC4 = bhVarS8.f15124b;
                } else {
                    objC4 = bhVarS8.c(objK4);
                }
                aVar.A = (com.google.android.libraries.navigation.internal.acj.aq) objC4;
            } else {
                aVar.A = null;
            }
            if (ahVar == null) {
                z7 = false;
            } else {
                z7 = false;
            }
            aVar.f31300p = z7;
            aVar.C |= 131072;
            aVar.f31302r = ahVar;
            aVar.f31308x = jVar;
            if (chVar.h()) {
                strG = "";
            } else if (z6) {
                strG = Long.toHexString(j7);
            } else if (jA != 0) {
                bhVar3 = com.google.android.libraries.navigation.internal.ace.bh.Q;
                bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
                edVar.h(bhVarS3);
                if (edVar.A.n(bhVarS3.f15126d)) {
                    bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
                    edVar.h(bhVarS4);
                    objK = edVar.A.k(bhVarS4.f15126d);
                    if (objK == null) {
                        objC = bhVarS4.f15124b;
                    } else {
                        objC = bhVarS4.c(objK);
                    }
                    fnVar = ((fo) objC).f12059b;
                    if (fnVar == null) {
                        fnVar = fn.f12053a;
                    }
                    j8 = fnVar.f12055b;
                    if (j8 == 0) {
                        strG = "";
                    } else {
                        strG = Long.toHexString(j8);
                    }
                } else if (strG.isEmpty()) {
                    strG = "";
                }
            } else if (z7) {
                strG = "";
            } else {
                strG = Long.toHexString(jA);
            }
            if (strG != null) {
                throw new NullPointerException("Null placeResolverKey");
            }
            aVar.f31293i = strG;
            com.google.android.libraries.navigation.internal.adh.bh bhVarS22 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.Q);
            edVar.h(bhVarS22);
            aVar.f31301q = edVar.A.n(bhVarS22.f15126d);
            aVar.C |= 262144;
            aVar.f31298n = com.google.android.libraries.navigation.internal.qk.a.i(edVar);
            aVar.C |= 32768;
            aVar.f31297m = com.google.android.libraries.navigation.internal.qk.a.c(edVar).f11745l;
            int i16 = aVar.C;
            if (z10) {
                z8 = true;
            } else {
                z8 = true;
            }
            aVar.f31299o = z8;
            aVar.C = 66560 | i16;
            aVar.B = avVar;
            aVar.f31303s = vVar;
            bhVarS5 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11941c);
            edVar.h(bhVarS5);
            objK2 = edVar.A.k(bhVarS5.f15126d);
            if (objK2 == null) {
                objC2 = bhVarS5.f15124b;
            } else {
                objC2 = bhVarS5.c(objK2);
            }
            eqVar = (com.google.android.libraries.navigation.internal.ace.eq) objC2;
            if (eqVar != null) {
                throw new NullPointerException("Null topLevelNamedStyle");
            }
            aVar.f31305u = eqVar;
            if (avVar == null) {
                i8 = 0;
            } else {
                i8 = avVar.f32471e;
            }
            aVar.f31295k = com.google.android.libraries.navigation.internal.ps.ay.d(i8, edVar.f11876j);
            int i17 = aVar.C;
            aVar.C = i17 | 8;
            aVar.f31296l = com.google.android.libraries.navigation.internal.ps.ay.b(i8, edVar.f11877k);
            aVar.C = i17 | 24;
            erVarAt = at(edVar, avVar, vVar, i7, chVar);
            if (erVarAt != null) {
                throw new NullPointerException("Null multiRepresentationInstances");
            }
            aVar.f31292h = erVarAt;
            bhVar4 = com.google.android.libraries.navigation.internal.acj.k.f13004f;
            bhVarS6 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
            edVar.h(bhVarS6);
            if (edVar.A.n(bhVarS6.f15126d)) {
                bhVarS7 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
                edVar.h(bhVarS7);
                objK3 = edVar.A.k(bhVarS7.f15126d);
                if (objK3 == null) {
                    objC3 = bhVarS7.f15124b;
                } else {
                    objC3 = bhVarS7.c(objK3);
                }
                aVar.j(((Boolean) objC3).booleanValue());
            } else {
                aVar.j(false);
            }
            return aVar.a();
        }
        jVar = null;
        ahVar = null;
        bhVar2 = com.google.android.libraries.navigation.internal.acj.k.f13003e;
        bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
        edVar.h(bhVarS2);
        if (edVar.A.n(bhVarS2.f15126d)) {
            bhVarS8 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
            edVar.h(bhVarS8);
            objK4 = edVar.A.k(bhVarS8.f15126d);
            if (objK4 == null) {
                objC4 = bhVarS8.f15124b;
            } else {
                objC4 = bhVarS8.c(objK4);
            }
            aVar.A = (com.google.android.libraries.navigation.internal.acj.aq) objC4;
        } else {
            aVar.A = null;
        }
        if (ahVar == null) {
            z7 = false;
        } else {
            z7 = false;
        }
        aVar.f31300p = z7;
        aVar.C |= 131072;
        aVar.f31302r = ahVar;
        aVar.f31308x = jVar;
        if (chVar.h()) {
            strG = "";
        } else if (z6) {
            strG = Long.toHexString(j7);
        } else if (jA != 0) {
            bhVar3 = com.google.android.libraries.navigation.internal.ace.bh.Q;
            bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
            edVar.h(bhVarS3);
            if (edVar.A.n(bhVarS3.f15126d)) {
                bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
                edVar.h(bhVarS4);
                objK = edVar.A.k(bhVarS4.f15126d);
                if (objK == null) {
                    objC = bhVarS4.f15124b;
                } else {
                    objC = bhVarS4.c(objK);
                }
                fnVar = ((fo) objC).f12059b;
                if (fnVar == null) {
                    fnVar = fn.f12053a;
                }
                j8 = fnVar.f12055b;
                if (j8 == 0) {
                    strG = "";
                } else {
                    strG = Long.toHexString(j8);
                }
            } else if (strG.isEmpty()) {
                strG = "";
            }
        } else if (z7) {
            strG = "";
        } else {
            strG = Long.toHexString(jA);
        }
        if (strG != null) {
            throw new NullPointerException("Null placeResolverKey");
        }
        aVar.f31293i = strG;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS23 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.Q);
        edVar.h(bhVarS23);
        aVar.f31301q = edVar.A.n(bhVarS23.f15126d);
        aVar.C |= 262144;
        aVar.f31298n = com.google.android.libraries.navigation.internal.qk.a.i(edVar);
        aVar.C |= 32768;
        aVar.f31297m = com.google.android.libraries.navigation.internal.qk.a.c(edVar).f11745l;
        int i18 = aVar.C;
        if (z10) {
            z8 = true;
        } else {
            z8 = true;
        }
        aVar.f31299o = z8;
        aVar.C = 66560 | i18;
        aVar.B = avVar;
        aVar.f31303s = vVar;
        bhVarS5 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11941c);
        edVar.h(bhVarS5);
        objK2 = edVar.A.k(bhVarS5.f15126d);
        if (objK2 == null) {
            objC2 = bhVarS5.f15124b;
        } else {
            objC2 = bhVarS5.c(objK2);
        }
        eqVar = (com.google.android.libraries.navigation.internal.ace.eq) objC2;
        if (eqVar != null) {
            throw new NullPointerException("Null topLevelNamedStyle");
        }
        aVar.f31305u = eqVar;
        if (avVar == null) {
            i8 = 0;
        } else {
            i8 = avVar.f32471e;
        }
        aVar.f31295k = com.google.android.libraries.navigation.internal.ps.ay.d(i8, edVar.f11876j);
        int i19 = aVar.C;
        aVar.C = i19 | 8;
        aVar.f31296l = com.google.android.libraries.navigation.internal.ps.ay.b(i8, edVar.f11877k);
        aVar.C = i19 | 24;
        erVarAt = at(edVar, avVar, vVar, i7, chVar);
        if (erVarAt != null) {
            throw new NullPointerException("Null multiRepresentationInstances");
        }
        aVar.f31292h = erVarAt;
        bhVar4 = com.google.android.libraries.navigation.internal.acj.k.f13004f;
        bhVarS6 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
        edVar.h(bhVarS6);
        if (edVar.A.n(bhVarS6.f15126d)) {
            bhVarS7 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
            edVar.h(bhVarS7);
            objK3 = edVar.A.k(bhVarS7.f15126d);
            if (objK3 == null) {
                objC3 = bhVarS7.f15124b;
            } else {
                objC3 = bhVarS7.c(objK3);
            }
            aVar.j(((Boolean) objC3).booleanValue());
        } else {
            aVar.j(false);
        }
        return aVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0382  */
    /* JADX WARN: Code duplicated, block: B:77:0x0223  */
    private static com.google.android.libraries.navigation.internal.yc.er at(com.google.android.libraries.navigation.internal.ace.ed edVar, com.google.android.libraries.navigation.internal.ps.av avVar, com.google.android.libraries.navigation.internal.ps.v vVar, int i7, ch chVar) {
        boolean z6;
        String strF;
        com.google.android.libraries.navigation.internal.ace.cw cwVar;
        com.google.android.libraries.navigation.internal.ace.dw dwVarD;
        boolean z7;
        en enVar;
        com.google.android.libraries.navigation.internal.ace.dw dwVar;
        boolean z8;
        com.google.android.libraries.navigation.internal.ace.dw dwVar2;
        if (edVar.f11885s.isEmpty()) {
            int i8 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
            return lr.f40142a;
        }
        HashMap map = new HashMap();
        Iterator it = edVar.f11884r.iterator();
        while (true) {
            z6 = true;
            if (!it.hasNext()) {
                break;
            }
            com.google.android.libraries.navigation.internal.ace.dy dyVar = (com.google.android.libraries.navigation.internal.ace.dy) it.next();
            if ((dyVar.f11830b & 1) != 0) {
                int i9 = dyVar.f11831c;
                Integer numValueOf = Integer.valueOf(i9);
                if (map.containsKey(numValueOf)) {
                    ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(TypedValues.Custom.TYPE_COLOR)).q("ignoring alternate representation for tag %s because it has multiple occurrences - only the first one will be used", i9);
                } else {
                    map.put(numValueOf, dyVar);
                }
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(TypedValues.Custom.TYPE_STRING)).p("ignoring alternate representation that does not contain the required tag value");
            }
        }
        HashMap map2 = new HashMap();
        for (com.google.android.libraries.navigation.internal.ace.ea eaVar : edVar.f11885s) {
            if ((eaVar.f11842b & 1) != 0) {
                int i10 = eaVar.f11843c;
                Integer numValueOf2 = Integer.valueOf(i10);
                if (map2.containsKey(numValueOf2)) {
                    ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(TypedValues.Custom.TYPE_INT)).q("ignoring representation zoom data for tag %s because it has multiple occurrences - only the first one will be used", i10);
                } else {
                    map2.put(numValueOf2, eaVar);
                }
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(TypedValues.Custom.TYPE_FLOAT)).p("ignoring representation zoom data that does not contain the required tag value");
            }
        }
        en enVar2 = new en(map, map2);
        com.google.android.libraries.navigation.internal.afa.bz bzVar = new com.google.android.libraries.navigation.internal.afa.bz(enVar2.f31782b.size());
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.V);
        edVar.h(bhVarS);
        Object objK = edVar.A.k(bhVarS.f15126d);
        com.google.android.libraries.navigation.internal.ace.cx cxVar = (com.google.android.libraries.navigation.internal.ace.cx) (objK == null ? bhVarS.f15124b : bhVarS.c(objK));
        com.google.android.libraries.navigation.internal.ya.an anVarI = (cxVar.f11735b & 262144) != 0 ? com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(cxVar.f11749p)) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
        for (Map.Entry entry : enVar2.f31782b.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int iIntValue = num.intValue();
            boolean z9 = iIntValue == 0 ? z6 : false;
            com.google.android.libraries.navigation.internal.ace.ea eaVar2 = (com.google.android.libraries.navigation.internal.ace.ea) entry.getValue();
            com.google.android.libraries.navigation.internal.ace.dy dyVar2 = z9 ? null : (com.google.android.libraries.navigation.internal.ace.dy) enVar2.f31781a.get(num);
            if (dyVar2 != null || z9) {
                com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) edVar.H(5);
                bbVar.z(edVar);
                com.google.android.libraries.navigation.internal.ace.dw dwVar3 = (com.google.android.libraries.navigation.internal.ace.dw) bbVar;
                if (!dwVar3.f15117b.G()) {
                    dwVar3.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar = dwVar3.f15117b;
                com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
                ((com.google.android.libraries.navigation.internal.ace.ed) biVar).f11884r = djVar;
                if (!biVar.G()) {
                    dwVar3.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar2 = dwVar3.f15117b;
                ((com.google.android.libraries.navigation.internal.ace.ed) biVar2).f11885s = djVar;
                if (dyVar2 == null) {
                    z7 = z6;
                    enVar = enVar2;
                    dwVar = null;
                } else {
                    if ((dyVar2.f11830b & 128) != 0) {
                        if (!biVar2.G()) {
                            dwVar3.x();
                        }
                        com.google.android.libraries.navigation.internal.adh.bi biVar3 = dwVar3.f15117b;
                        com.google.android.libraries.navigation.internal.ace.ed edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) biVar3;
                        edVar2.f11868b &= -16385;
                        enVar = enVar2;
                        edVar2.f11879m = -1L;
                        if (!biVar3.G()) {
                            dwVar3.x();
                        }
                        com.google.android.libraries.navigation.internal.ace.ed edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                        edVar3.f11868b &= -8193;
                        edVar3.f11878l = -1;
                        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.er.f11941c;
                        dwVar3.D(bhVar);
                        if ((dyVar2.f11830b & 64) == 0) {
                            z8 = false;
                        } else {
                            com.google.android.libraries.navigation.internal.ace.ed edVar4 = dyVar2.f11837i;
                            if (edVar4 == null) {
                                edVar4 = com.google.android.libraries.navigation.internal.ace.ed.f11866a;
                            }
                            com.google.android.libraries.navigation.internal.adh.bb bbVar2 = (com.google.android.libraries.navigation.internal.adh.bb) edVar4.H(5);
                            bbVar2.z(edVar4);
                            com.google.android.libraries.navigation.internal.ace.dw dwVar4 = (com.google.android.libraries.navigation.internal.ace.dw) bbVar2;
                            dwVar4.D(com.google.android.libraries.navigation.internal.ace.bh.V);
                            com.google.android.libraries.navigation.internal.ace.ed edVar5 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar4.v();
                            dwVar3.z(edVar5);
                            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                            edVar5.h(bhVarS2);
                            if (edVar5.A.n(bhVarS2.f15126d)) {
                                com.google.android.libraries.navigation.internal.adh.bh bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                                edVar5.h(bhVarS3);
                                Object objK2 = edVar5.A.k(bhVarS3.f15126d);
                                if ((((com.google.android.libraries.navigation.internal.ace.eq) (objK2 == null ? bhVarS3.f15124b : bhVarS3.c(objK2))).f11937b & 1) != 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                            } else {
                                z8 = false;
                            }
                        }
                        int i11 = dyVar2.f11830b;
                        if (!(z8 ^ ((i11 & 8) != 0))) {
                            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(TypedValues.Custom.TYPE_DIMENSION)).q("ignoring label representation because there is not exactly one of multi_zoom_style_id and extensions_holder.[legend_named_style_for_label].named_style_id set - tag=%s", dyVar2.f11831c);
                            dwVar3 = null;
                            dwVar = null;
                            z7 = true;
                        } else if ((i11 & 2) != 0) {
                            if ((i11 & 128) != 0) {
                                int i12 = dyVar2.f11838j;
                                if (!dwVar3.f15117b.G()) {
                                    dwVar3.x();
                                }
                                com.google.android.libraries.navigation.internal.ace.ed edVar6 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                                edVar6.f11868b |= 256;
                                edVar6.f11875i = i12;
                            }
                            if ((dyVar2.f11830b & 32) != 0) {
                                int i13 = dyVar2.f11835g;
                                if (!dwVar3.f15117b.G()) {
                                    dwVar3.x();
                                }
                                com.google.android.libraries.navigation.internal.ace.ed edVar7 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                                edVar7.f11868b |= 128;
                                edVar7.f11874h = i13;
                            }
                            if ((dyVar2.f11830b & 8) != 0) {
                                long j7 = dyVar2.f11834f;
                                if (!dwVar3.f15117b.G()) {
                                    dwVar3.x();
                                }
                                com.google.android.libraries.navigation.internal.ace.ed edVar8 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                                edVar8.f11868b |= 16384;
                                edVar8.f11879m = j7;
                                dwVar3.D(bhVar);
                            }
                            com.google.android.libraries.navigation.internal.ace.dt dtVar = dyVar2.f11832d;
                            if (dtVar == null) {
                                dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                            }
                            if (!dwVar3.f15117b.G()) {
                                dwVar3.x();
                            }
                            com.google.android.libraries.navigation.internal.ace.ed edVar9 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                            dtVar.getClass();
                            edVar9.f11869c = dtVar;
                            z7 = true;
                            edVar9.f11868b |= 1;
                            if ((dyVar2.f11830b & 4) != 0) {
                                com.google.android.libraries.navigation.internal.ace.dt dtVar2 = dyVar2.f11833e;
                                if (dtVar2 == null) {
                                    dtVar2 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                                }
                                if (!dwVar3.f15117b.G()) {
                                    dwVar3.x();
                                }
                                com.google.android.libraries.navigation.internal.ace.ed edVar10 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                                dtVar2.getClass();
                                edVar10.f11870d = dtVar2;
                                edVar10.f11868b |= 2;
                                dwVar = null;
                            } else {
                                if (!dwVar3.f15117b.G()) {
                                    dwVar3.x();
                                }
                                com.google.android.libraries.navigation.internal.ace.ed edVar11 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                                dwVar = null;
                                edVar11.f11870d = null;
                                edVar11.f11868b &= -3;
                            }
                            if (!dwVar3.f15117b.G()) {
                                dwVar3.x();
                            }
                            com.google.android.libraries.navigation.internal.adh.bi biVar4 = dwVar3.f15117b;
                            ((com.google.android.libraries.navigation.internal.ace.ed) biVar4).f11883q = djVar;
                            com.google.android.libraries.navigation.internal.adh.bz bzVar2 = dyVar2.f11836h;
                            if (!biVar4.G()) {
                                dwVar3.x();
                            }
                            com.google.android.libraries.navigation.internal.ace.ed edVar12 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                            com.google.android.libraries.navigation.internal.adh.bz bzVar3 = edVar12.f11883q;
                            if (!bzVar3.c()) {
                                edVar12.f11883q = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar3);
                            }
                            com.google.android.libraries.navigation.internal.adh.b.n(bzVar2, edVar12.f11883q);
                        } else {
                            dwVar = null;
                            z7 = true;
                            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(TypedValues.Custom.TYPE_BOOLEAN)).q("ignoring label representation for tag %s because it does not have the required primary label group.", dyVar2.f11831c);
                        }
                    } else {
                        z7 = z6;
                        enVar = enVar2;
                        dwVar = null;
                        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(TypedValues.Custom.TYPE_REFERENCE)).q("ignoring label representation because it has no rank - tag=%s", dyVar2.f11831c);
                    }
                    dwVar3 = dwVar;
                }
                if (dwVar3 == null) {
                    dwVar2 = dwVar;
                } else {
                    int i14 = eaVar2.f11842b;
                    if ((i14 & 2) == 0 || (i14 & 8) == 0) {
                        dwVar2 = dwVar;
                    } else {
                        final int i15 = (avVar == null ? 0 : avVar.f32471e) * 8;
                        int iMax = Math.max(eaVar2.f11844d - i15, ((Integer) ((edVar.f11868b & 512) != 0 ? com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(edVar.f11876j)) : com.google.android.libraries.navigation.internal.ya.a.f39427a).e(Integer.MIN_VALUE)).intValue());
                        if (!dwVar3.f15117b.G()) {
                            dwVar3.x();
                        }
                        com.google.android.libraries.navigation.internal.ace.ed edVar13 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                        edVar13.f11868b |= 512;
                        edVar13.f11876j = iMax;
                        com.google.android.libraries.navigation.internal.ya.an anVarI2 = (eaVar2.f11842b & 4) != 0 ? com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(eaVar2.f11845e)) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
                        com.google.android.libraries.navigation.internal.ya.an anVarI3 = (edVar.f11868b & 1024) != 0 ? com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(edVar.f11877k)) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
                        if (anVarI2.g() || anVarI3.g()) {
                            int iMin = Math.min(((Integer) anVarI2.b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.pf.ek
                                @Override // com.google.android.libraries.navigation.internal.ya.aa
                                public final Object a(Object obj) {
                                    return Integer.valueOf(((Integer) obj).intValue() - i15);
                                }
                            }).e(Integer.MAX_VALUE)).intValue(), ((Integer) anVarI3.e(Integer.MAX_VALUE)).intValue());
                            if (!dwVar3.f15117b.G()) {
                                dwVar3.x();
                            }
                            com.google.android.libraries.navigation.internal.ace.ed edVar14 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar3.f15117b;
                            edVar14.f11868b |= 1024;
                            edVar14.f11877k = iMin;
                        }
                        dwVar2 = dwVar3;
                    }
                }
                boolean z10 = (anVarI.g() && ((Integer) anVarI.c()).equals(num)) ? z7 : false;
                if (dwVar2 != null) {
                    bzVar.a(iIntValue, new y(dwVar2, iIntValue, eaVar2.f11846f, z10 ? com.google.android.libraries.navigation.internal.ya.a.f39427a : anVarI));
                } else {
                    ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(907)).q("failed to create multi-representation instance for tag %s", iIntValue);
                }
                z6 = z7;
                enVar2 = enVar;
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.E(TimeUnit.SECONDS)).F(908)).q("ignoring zoom information for non-existent alternate representation for tag %s", iIntValue);
            }
        }
        boolean z11 = z6;
        en enVar3 = enVar2;
        com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
        gi giVarListIterator = bzVar.values().listIterator();
        while (giVarListIterator.hasNext()) {
            em emVar2 = (em) giVarListIterator.next();
            if (emVar2.c().g()) {
                em emVar3 = (em) bzVar.p(((Integer) emVar2.c().c()).intValue());
                if (emVar3 == null) {
                    dwVarD = emVar2.d();
                } else {
                    com.google.android.libraries.navigation.internal.ace.dw dwVarD2 = emVar2.d();
                    com.google.android.libraries.navigation.internal.ace.dw dwVarD3 = emVar3.d();
                    com.google.android.libraries.navigation.internal.ace.cx cxVarC = com.google.android.libraries.navigation.internal.qk.a.c(dwVarD3);
                    com.google.android.libraries.navigation.internal.adh.bh bhVar2 = com.google.android.libraries.navigation.internal.ace.bh.V;
                    if (cxVarC.equals(bhVar2.f15124b) || (cxVarC.f11735b & 512) == 0) {
                        com.google.android.libraries.navigation.internal.ace.dt dtVarC = dwVarD3.c();
                        strF = dtVarC.f11818c.size() > 0 ? com.google.android.libraries.navigation.internal.qk.a.f(dtVarC) : "";
                        if (dwVarD3.e()) {
                            com.google.android.libraries.navigation.internal.ace.dt dtVarD = dwVarD3.d();
                            if (dtVarD.f11818c.size() > 0) {
                                String strF2 = com.google.android.libraries.navigation.internal.qk.a.f(dtVarD);
                                if (strF.length() > 0 && strF2.length() > 0) {
                                    strF = strF.concat("\n");
                                }
                                strF = String.valueOf(strF).concat(String.valueOf(strF2));
                            }
                        }
                    } else {
                        strF = cxVarC.f11742i;
                    }
                    boolean z12 = (!dwVarD3.B(bhVar2) || (((com.google.android.libraries.navigation.internal.ace.cx) dwVarD3.i(bhVar2)).f11735b & 1024) == 0) ? false : z11;
                    if (dwVarD2.B(bhVar2)) {
                        com.google.android.libraries.navigation.internal.ace.cx cxVar2 = (com.google.android.libraries.navigation.internal.ace.cx) dwVarD2.i(bhVar2);
                        com.google.android.libraries.navigation.internal.adh.bb bbVar3 = (com.google.android.libraries.navigation.internal.adh.bb) cxVar2.H(5);
                        bbVar3.z(cxVar2);
                        cwVar = (com.google.android.libraries.navigation.internal.ace.cw) bbVar3;
                    } else {
                        cwVar = (com.google.android.libraries.navigation.internal.ace.cw) com.google.android.libraries.navigation.internal.ace.cx.f11733a.q();
                    }
                    if (z12) {
                        String str = ((com.google.android.libraries.navigation.internal.ace.cx) dwVarD3.i(bhVar2)).f11743j;
                        if (!cwVar.f15117b.G()) {
                            cwVar.x();
                        }
                        com.google.android.libraries.navigation.internal.ace.cx cxVar3 = (com.google.android.libraries.navigation.internal.ace.cx) cwVar.f15117b;
                        str.getClass();
                        cxVar3.f11735b |= 1024;
                        cxVar3.f11743j = str;
                    } else {
                        if (!cwVar.f15117b.G()) {
                            cwVar.x();
                        }
                        com.google.android.libraries.navigation.internal.ace.cx cxVar4 = (com.google.android.libraries.navigation.internal.ace.cx) cwVar.f15117b;
                        cxVar4.f11735b &= -1025;
                        cxVar4.f11743j = com.google.android.libraries.navigation.internal.ace.cx.f11733a.f11743j;
                    }
                    if (!cwVar.f15117b.G()) {
                        cwVar.x();
                    }
                    com.google.android.libraries.navigation.internal.ace.cx cxVar5 = (com.google.android.libraries.navigation.internal.ace.cx) cwVar.f15117b;
                    strF.getClass();
                    cxVar5.f11735b |= 512;
                    cxVar5.f11742i = strF;
                    dwVarD2.E(bhVar2, (com.google.android.libraries.navigation.internal.ace.cx) cwVar.v());
                    dwVarD = dwVarD2;
                }
            } else {
                dwVarD = emVar2.d();
            }
            emVar.h(as((com.google.android.libraries.navigation.internal.ace.ed) dwVarD.v(), avVar, vVar, i7, chVar, edVar, new z(emVar2.b(), emVar2.a())));
        }
        com.google.android.libraries.navigation.internal.yc.er erVarG = emVar.g();
        return (erVarG.isEmpty() && ((!enVar3.f31781a.isEmpty() || !enVar3.f31782b.isEmpty()) ? z11 : false)) ? lr.f40142a : erVarG;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public int S() {
        com.google.android.libraries.navigation.internal.yo.n nVarC = com.google.android.libraries.navigation.internal.yo.h.f40549a.c((n().f11883q.size() * 8) + 12);
        for (com.google.android.libraries.navigation.internal.ace.u uVar : n().f11883q) {
            nVarC.g(uVar.f12477b);
            nVarC.g(uVar.f12478c);
        }
        if ((n().f11868b & 16384) != 0) {
            nVarC.h(n().f11879m);
            nVarC.g(W());
        } else if ((n().f11868b & 8192) == 0) {
            nVarC.h(o().f11938c);
        }
        return nVarC.n().a();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public int T() {
        com.google.android.libraries.navigation.internal.yo.n nVarE = com.google.android.libraries.navigation.internal.yo.h.f40549a.e();
        com.google.android.libraries.navigation.internal.ace.dt dtVar = n().f11869c;
        if (dtVar == null) {
            dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        for (com.google.android.libraries.navigation.internal.ace.dp dpVar : dtVar.f11818c) {
            nVarE.a(dpVar.f11803c.getBytes());
            nVarE.h(dpVar.f11805e);
        }
        if ((n().f11868b & 2) != 0) {
            com.google.android.libraries.navigation.internal.ace.dt dtVar2 = n().f11870d;
            if (dtVar2 == null) {
                dtVar2 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
            }
            for (com.google.android.libraries.navigation.internal.ace.dp dpVar2 : dtVar2.f11818c) {
                nVarE.a(dpVar2.f11803c.getBytes());
                nVarE.h(dpVar2.f11805e);
            }
        }
        if ((n().f11868b & 16384) != 0) {
            nVarE.h(n().f11879m);
            nVarE.g(W());
        }
        return nVarE.n().a();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public fq U() {
        com.google.android.libraries.navigation.internal.ace.ed edVarN = n();
        fq fqVar = edVarN.f11887u;
        if (fqVar == null) {
            fqVar = fq.f12061a;
        }
        com.google.android.libraries.navigation.internal.ou.f fVar = new com.google.android.libraries.navigation.internal.ou.f(edVarN, fqVar);
        fVar.a();
        fp fpVar = fVar.f30203b;
        return fpVar == null ? fVar.f30202a : (fq) fpVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final int V() {
        return n().f11874h;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final int W() {
        com.google.android.libraries.navigation.internal.ps.av avVarK = k();
        if (avVarK == null || (avVarK.f32468b & 16) == 0) {
            return -1;
        }
        return avVarK.f32473g;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final int X() {
        com.google.android.libraries.navigation.internal.ps.av avVarK = k();
        if (avVarK == null) {
            return 0;
        }
        return avVarK.f32471e;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final ej Y(com.google.android.libraries.navigation.internal.ace.ed edVar, int i7, ch chVar) {
        return as(edVar, k(), j(), i7, chVar, null, h());
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final ej Z(com.google.android.libraries.navigation.internal.ace.ed edVar) {
        com.google.android.libraries.navigation.internal.ace.ed edVarM = m();
        com.google.android.libraries.navigation.internal.ps.av avVarK = k();
        com.google.android.libraries.navigation.internal.ps.v vVarJ = j();
        int iC = c();
        ch chVarG = g();
        if (edVarM == null) {
            edVarM = n();
        }
        return as(edVar, avVarK, vVarJ, iC, chVarG, edVarM, h());
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final ej aa() {
        el elVarI = i();
        ((a) elVarI).f31303s = null;
        return elVarI.a();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.navigation.internal.acg.an ab() {
        com.google.android.libraries.navigation.internal.ps.av avVarK = k();
        if (avVarK == null) {
            return null;
        }
        com.google.android.libraries.navigation.internal.acg.an anVarB = com.google.android.libraries.navigation.internal.acg.an.b(avVarK.f32472f);
        return anVarB == null ? com.google.android.libraries.navigation.internal.acg.an.UNKNOWN : anVarB;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean ac(float f7) {
        return f7 >= b() && f7 < a();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean ad() {
        return com.google.android.libraries.navigation.internal.qk.a.h(V(), 8);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean ae() {
        return R() == 20;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean af() {
        return R() == 23;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean ag() {
        return ah() || w() || D() || O() || v() || u() || ai() || R() == 2 || R() == 5 || E() || y();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean ah() {
        return k() == null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean ai() {
        return R() == 6;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean aj() {
        return R() == 3;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean ak() {
        return am() && !com.google.android.libraries.navigation.internal.qk.a.h(V(), 16);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean al() {
        return (am() && com.google.android.libraries.navigation.internal.qk.a.h(V(), 2)) ? false : true;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean am() {
        return com.google.android.libraries.navigation.internal.qk.a.h(V(), 1);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean an() {
        return am() && !com.google.android.libraries.navigation.internal.qk.a.h(V(), 2);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean ao() {
        return com.google.android.libraries.navigation.internal.qk.a.h(V(), 16);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean ap() {
        return R() == 17;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean aq() {
        return R() == 19;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ej)) {
            return false;
        }
        ej ejVar = (ej) obj;
        return e() == ejVar.e() && n().equals(ejVar.n());
    }

    public final int hashCode() {
        int iN;
        long jE = e() ^ (e() >>> 32);
        com.google.android.libraries.navigation.internal.ace.ed edVarN = n();
        if (edVarN.G()) {
            iN = edVarN.n();
        } else {
            int iN2 = edVarN.ak;
            if (iN2 == 0) {
                iN2 = edVarN.n();
                edVarN.ak = iN2;
            }
            iN = iN2;
        }
        return (((int) jE) * 31) + iN;
    }

    public abstract el i();

    public abstract com.google.android.libraries.navigation.internal.ps.av k();
}
