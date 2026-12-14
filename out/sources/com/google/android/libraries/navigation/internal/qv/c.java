package com.google.android.libraries.navigation.internal.qv;

import com.google.android.libraries.navigation.internal.acd.m;
import com.google.android.libraries.navigation.internal.acd.n;
import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.ds;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ec;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.eg;
import com.google.android.libraries.navigation.internal.acj.aa;
import com.google.android.libraries.navigation.internal.acj.ab;
import com.google.android.libraries.navigation.internal.acj.k;
import com.google.android.libraries.navigation.internal.acj.v;
import com.google.android.libraries.navigation.internal.acj.x;
import com.google.android.libraries.navigation.internal.acj.y;
import com.google.android.libraries.navigation.internal.acj.z;
import com.google.android.libraries.navigation.internal.acl.j;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.be;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ab f33897a;

    static {
        ab abVar = ab.f12934a;
        aa aaVar = (aa) abVar.q();
        z zVar = z.f13047a;
        y yVar = (y) zVar.q();
        ec ecVar = ec.CENTER_RIGHT_TO_CENTER_LEFT;
        if (!yVar.f15117b.G()) {
            yVar.x();
        }
        bi biVar = yVar.f15117b;
        z zVar2 = (z) biVar;
        zVar2.f13050c = ecVar.f11865q;
        zVar2.f13049b |= 1;
        int i7 = ds.f11813c;
        if (!biVar.G()) {
            yVar.x();
        }
        z zVar3 = (z) yVar.f15117b;
        if (i7 == 0) {
            throw null;
        }
        zVar3.f13051d = i7;
        zVar3.f13049b |= 2;
        aaVar.c(yVar);
        y yVar2 = (y) zVar.q();
        ec ecVar2 = ec.CENTER_LEFT_TO_CENTER_RIGHT;
        if (!yVar2.f15117b.G()) {
            yVar2.x();
        }
        bi biVar2 = yVar2.f15117b;
        z zVar4 = (z) biVar2;
        zVar4.f13050c = ecVar2.f11865q;
        zVar4.f13049b |= 1;
        int i8 = ds.f11812b;
        if (!biVar2.G()) {
            yVar2.x();
        }
        z zVar5 = (z) yVar2.f15117b;
        if (i8 == 0) {
            throw null;
        }
        zVar5.f13051d = i8;
        zVar5.f13049b |= 2;
        aaVar.c(yVar2);
        y yVar3 = (y) zVar.q();
        ec ecVar3 = ec.BOTTOM_RIGHT_TO_TOP_RIGHT;
        if (!yVar3.f15117b.G()) {
            yVar3.x();
        }
        bi biVar3 = yVar3.f15117b;
        z zVar6 = (z) biVar3;
        zVar6.f13050c = ecVar3.f11865q;
        zVar6.f13049b |= 1;
        if (!biVar3.G()) {
            yVar3.x();
        }
        z zVar7 = (z) yVar3.f15117b;
        if (i7 == 0) {
            throw null;
        }
        zVar7.f13051d = i7;
        zVar7.f13049b |= 2;
        aaVar.c(yVar3);
        y yVar4 = (y) zVar.q();
        ec ecVar4 = ec.BOTTOM_LEFT_TO_TOP_LEFT;
        if (!yVar4.f15117b.G()) {
            yVar4.x();
        }
        bi biVar4 = yVar4.f15117b;
        z zVar8 = (z) biVar4;
        zVar8.f13050c = ecVar4.f11865q;
        zVar8.f13049b |= 1;
        if (!biVar4.G()) {
            yVar4.x();
        }
        z zVar9 = (z) yVar4.f15117b;
        if (i8 == 0) {
            throw null;
        }
        zVar9.f13051d = i8;
        zVar9.f13049b |= 2;
        aaVar.c(yVar4);
        f33897a = (ab) aaVar.v();
        aa aaVar2 = (aa) abVar.q();
        y yVar5 = (y) zVar.q();
        if (!yVar5.f15117b.G()) {
            yVar5.x();
        }
        bi biVar5 = yVar5.f15117b;
        z zVar10 = (z) biVar5;
        zVar10.f13050c = ecVar2.f11865q;
        zVar10.f13049b |= 1;
        if (!biVar5.G()) {
            yVar5.x();
        }
        z zVar11 = (z) yVar5.f15117b;
        if (i8 == 0) {
            throw null;
        }
        zVar11.f13051d = i8;
        zVar11.f13049b |= 2;
        aaVar2.c(yVar5);
        y yVar6 = (y) zVar.q();
        if (!yVar6.f15117b.G()) {
            yVar6.x();
        }
        bi biVar6 = yVar6.f15117b;
        z zVar12 = (z) biVar6;
        zVar12.f13050c = ecVar.f11865q;
        zVar12.f13049b |= 1;
        if (!biVar6.G()) {
            yVar6.x();
        }
        z zVar13 = (z) yVar6.f15117b;
        if (i7 == 0) {
            throw null;
        }
        zVar13.f13051d = i7;
        zVar13.f13049b |= 2;
        aaVar2.c(yVar6);
        y yVar7 = (y) zVar.q();
        ec ecVar5 = ec.BOTTOM_CENTER_TO_TOP_CENTER;
        if (!yVar7.f15117b.G()) {
            yVar7.x();
        }
        bi biVar7 = yVar7.f15117b;
        z zVar14 = (z) biVar7;
        zVar14.f13050c = ecVar5.f11865q;
        zVar14.f13049b |= 1;
        int i9 = ds.f11811a;
        if (!biVar7.G()) {
            yVar7.x();
        }
        z zVar15 = (z) yVar7.f15117b;
        if (i9 == 0) {
            throw null;
        }
        zVar15.f13051d = i9;
        zVar15.f13049b |= 2;
        aaVar2.c(yVar7);
        y yVar8 = (y) zVar.q();
        ec ecVar6 = ec.TOP_CENTER_TO_BOTTOM_CENTER;
        if (!yVar8.f15117b.G()) {
            yVar8.x();
        }
        bi biVar8 = yVar8.f15117b;
        z zVar16 = (z) biVar8;
        zVar16.f13050c = ecVar6.f11865q;
        zVar16.f13049b |= 1;
        if (!biVar8.G()) {
            yVar8.x();
        }
        z zVar17 = (z) yVar8.f15117b;
        if (i9 == 0) {
            throw null;
        }
        zVar17.f13051d = i9;
        zVar17.f13049b |= 2;
        aaVar2.c(yVar8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static cx a(eg egVar) {
        bh bhVarS = bi.s(com.google.android.libraries.navigation.internal.ace.bh.V);
        be beVar = (be) egVar;
        beVar.h(bhVarS);
        Object objK = beVar.A.k(bhVarS.f15126d);
        return (cx) (objK == null ? bhVarS.f15124b : bhVarS.c(objK));
    }

    public static v b(dw dwVar) {
        x xVar = (x) dwVar.i(k.f12999a);
        bb bbVar = (bb) xVar.H(5);
        bbVar.z(xVar);
        return (v) bbVar;
    }

    public static String c(eg egVar) {
        cx cxVarA = a(egVar);
        if (!cxVarA.equals(com.google.android.libraries.navigation.internal.ace.bh.V.f15124b) && (cxVarA.f11735b & 512) != 0) {
            return cxVarA.f11742i;
        }
        ed edVar = (ed) egVar;
        dt dtVar = edVar.f11869c;
        if (dtVar == null) {
            dtVar = dt.f11815a;
        }
        String strH = dtVar.f11818c.size() > 0 ? h(dtVar) : "";
        if ((edVar.f11868b & 2) == 0) {
            return strH;
        }
        dt dtVar2 = edVar.f11870d;
        if (dtVar2 == null) {
            dtVar2 = dt.f11815a;
        }
        if (dtVar2.f11818c.size() <= 0) {
            return strH;
        }
        String strH2 = h(dtVar2);
        if (strH.length() > 0 && strH2.length() > 0) {
            strH = strH.concat("\n");
        }
        return String.valueOf(strH).concat(String.valueOf(strH2));
    }

    public static void d(dw dwVar, String str) {
        e(dwVar, str, new com.google.android.libraries.navigation.internal.hr.a() { // from class: com.google.android.libraries.navigation.internal.qv.a
            @Override // com.google.android.libraries.navigation.internal.hr.a
            public final void a(Object obj, Object obj2) {
                String str2 = (String) obj2;
                bb bbVar = (bb) obj;
                if (!bbVar.f15117b.G()) {
                    bbVar.x();
                }
                n nVar = (n) ((m) obj).f15117b;
                n nVar2 = n.f11450a;
                str2.getClass();
                nVar.f11452b |= 2;
                nVar.f11453c = str2;
            }
        });
    }

    public static void e(dw dwVar, Object obj, com.google.android.libraries.navigation.internal.hr.a aVar) {
        bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.N;
        n nVar = (n) dwVar.i(bhVar);
        bb bbVar = (bb) nVar.H(5);
        bbVar.z(nVar);
        m mVar = (m) bbVar;
        aVar.a(mVar, obj);
        dwVar.E(bhVar, (n) mVar.v());
    }

    public static void f(dw dwVar, n nVar) {
        dwVar.E(com.google.android.libraries.navigation.internal.ace.bh.N, nVar);
    }

    public static void g(dw dwVar, j jVar) {
        dwVar.E(com.google.android.libraries.navigation.internal.ace.bh.M, jVar);
    }

    private static String h(dt dtVar) {
        StringBuilder sb = new StringBuilder();
        for (dp dpVar : dtVar.f11818c) {
            if (dpVar.f11808h) {
                sb.append('\n');
            }
            if ((dpVar.f11802b & 1) != 0) {
                sb.append(dpVar.f11803c);
            }
        }
        return sb.toString();
    }
}
