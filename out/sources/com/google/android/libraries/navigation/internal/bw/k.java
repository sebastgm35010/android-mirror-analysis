package com.google.android.libraries.navigation.internal.bw;

import android.content.Context;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.acn.ar;
import com.google.android.libraries.navigation.internal.acn.t;
import com.google.android.libraries.navigation.internal.acn.z;
import com.google.android.libraries.navigation.internal.aco.cq;
import com.google.android.libraries.navigation.internal.aco.lc;
import com.google.android.libraries.navigation.internal.aco.le;
import com.google.android.libraries.navigation.internal.aco.lq;
import com.google.android.libraries.navigation.internal.aco.lt;
import com.google.android.libraries.navigation.internal.aco.lv;
import com.google.android.libraries.navigation.internal.aco.lx;
import com.google.android.libraries.navigation.internal.aco.ly;
import com.google.android.libraries.navigation.internal.acv.ab;
import com.google.android.libraries.navigation.internal.bs.cf;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.bs.q;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static cg a(String str, Context context, cg cgVar, ly lyVar) {
        lc lcVar;
        com.google.android.libraries.geo.mapcore.api.model.j jVarE;
        int iA = lv.a(lyVar.f14503d);
        if (iA == 0) {
            iA = lv.f14489a;
        }
        int i7 = lv.f14489a;
        if (iA != i7) {
            int iA2 = lv.a(lyVar.f14503d);
            if (iA2 != 0) {
                i7 = iA2;
            }
            if (i7 != lv.f14490b) {
                return cgVar;
            }
        }
        if ((lyVar.f14501b & 1) == 0) {
            return c(b(cgVar));
        }
        le leVar = lyVar.f14502c;
        if (leVar == null) {
            leVar = le.f14419a;
        }
        if ((leVar.f14421b & 1) == 0) {
            return c(b(cgVar));
        }
        if (cgVar.X()) {
            if ((lyVar.f14501b & 64) == 0) {
                return c(cgVar);
            }
            cf cfVarC = cgVar.c();
            lx lxVar = lyVar.f14505f;
            if (lxVar == null) {
                lxVar = lx.f14495a;
            }
            return cfVarC.H(lxVar).I();
        }
        cf cfVarC2 = cgVar.c();
        q qVar = (q) cfVarC2;
        qVar.f21148g = str;
        le leVar2 = lyVar.f14502c;
        if (leVar2 == null) {
            leVar2 = le.f14419a;
        }
        qVar.f21149h = leVar2.f14428i;
        if ((lyVar.f14501b & 128) != 0) {
            int iA3 = lt.a(lyVar.f14506g);
            if (iA3 == 0) {
                iA3 = lt.f14484a;
            }
            cfVarC2.f21100j = iA3;
        }
        le leVar3 = lyVar.f14502c;
        if (((leVar3 == null ? le.f14419a : leVar3).f14421b & 1) != 0) {
            if (leVar3 == null) {
                leVar3 = le.f14419a;
            }
            lq lqVar = leVar3.f14422c;
            if (lqVar == null) {
                lqVar = lq.f14461a;
            }
            if ((lqVar.f14463b & 4) != 0 && (jVarE = com.google.android.libraries.geo.mapcore.api.model.j.e(lqVar.f14466e)) != null) {
                qVar.f21143b = jVarE;
            }
            int i8 = lqVar.f14463b;
            if ((i8 & 256) != 0) {
                qVar.f21146e = lqVar.f14471j;
            }
            if ((i8 & 8) != 0) {
                z zVar = lqVar.f14467f;
                if (zVar == null) {
                    zVar = z.f13326a;
                }
                qVar.f21144c = r.a(zVar);
            }
            if ((lqVar.f14463b & 2097152) != 0) {
                cq cqVar = lqVar.f14481t;
                if (cqVar == null) {
                    cqVar = cq.f13589a;
                }
                cfVarC2.L(cqVar);
            }
        }
        le leVar4 = lyVar.f14502c;
        lx lxVar2 = null;
        if (((leVar4 == null ? le.f14419a : leVar4).f14421b & 256) != 0) {
            if (leVar4 == null) {
                leVar4 = le.f14419a;
            }
            lcVar = leVar4.f14424e;
            if (lcVar == null) {
                lcVar = lc.f14417a;
            }
        } else {
            lcVar = null;
        }
        cfVarC2.E(lcVar);
        le leVar5 = lyVar.f14502c;
        if (leVar5 == null) {
            leVar5 = le.f14419a;
        }
        cfVarC2.F(leVar5.f14425f);
        le leVar6 = lyVar.f14502c;
        if (((leVar6 == null ? le.f14419a : leVar6).f14421b & 2) != 0) {
            if (leVar6 == null) {
                leVar6 = le.f14419a;
            }
            com.google.android.libraries.navigation.internal.aco.b bVar = leVar6.f14423d;
            if (bVar == null) {
                bVar = com.google.android.libraries.navigation.internal.aco.b.f13411a;
            }
            cfVarC2.J(bVar);
        }
        if ((lyVar.f14501b & 64) != 0 && (lxVar2 = lyVar.f14505f) == null) {
            lxVar2 = lx.f14495a;
        }
        cfVarC2.H(lxVar2);
        if (!cgVar.D()) {
            j.b(context, cfVarC2, lyVar);
        }
        le leVar7 = lyVar.f14502c;
        if (((leVar7 == null ? le.f14419a : leVar7).f14421b & 2048) != 0) {
            if (leVar7 == null) {
                leVar7 = le.f14419a;
            }
            ar arVarB = ar.b(leVar7.f14426g);
            if (arVarB == null) {
                arVarB = ar.UNKNOWN_PARKING_DIFFICULTY;
            }
            cfVarC2.t(arVarB);
        }
        le leVar8 = lyVar.f14502c;
        if (((leVar8 == null ? le.f14419a : leVar8).f14421b & 8192) != 0) {
            if (leVar8 == null) {
                leVar8 = le.f14419a;
            }
            ab abVar = leVar8.f14427h;
            if (abVar == null) {
                abVar = ab.f14743a;
            }
            cfVarC2.M(abVar);
        }
        le leVar9 = lyVar.f14502c;
        if (leVar9 == null) {
            leVar9 = le.f14419a;
        }
        cfVarC2.q(leVar9.f14429j);
        le leVar10 = lyVar.f14502c;
        if (((leVar10 == null ? le.f14419a : leVar10).f14421b & 131072) != 0) {
            if (leVar10 == null) {
                leVar10 = le.f14419a;
            }
            t tVar = leVar10.f14430k;
            if (tVar == null) {
                tVar = t.f13289a;
            }
            cfVarC2.K(tVar);
        }
        cg cgVarI = cfVarC2.I();
        cgVarI.equals(cgVar);
        return cgVarI;
    }

    private static cg b(cg cgVar) {
        if (cgVar.Q() == null && cgVar.O().isEmpty()) {
            return cgVar;
        }
        cf cfVarE = cgVar.c().E(null);
        int i7 = er.f39868d;
        return cfVarE.F(lr.f40142a).I();
    }

    private static cg c(cg cgVar) {
        return cgVar.S() == null ? cgVar : cgVar.c().H(null).I();
    }
}
