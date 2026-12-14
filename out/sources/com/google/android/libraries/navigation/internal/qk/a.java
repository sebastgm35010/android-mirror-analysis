package com.google.android.libraries.navigation.internal.qk;

import com.google.android.libraries.geo.mapcore.api.model.j;
import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.ds;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.ec;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.eg;
import com.google.android.libraries.navigation.internal.acj.aa;
import com.google.android.libraries.navigation.internal.acj.ab;
import com.google.android.libraries.navigation.internal.acj.k;
import com.google.android.libraries.navigation.internal.acj.x;
import com.google.android.libraries.navigation.internal.acj.y;
import com.google.android.libraries.navigation.internal.acj.z;
import com.google.android.libraries.navigation.internal.acl.f;
import com.google.android.libraries.navigation.internal.acl.q;
import com.google.android.libraries.navigation.internal.acn.r;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f33757a = 0;

    static {
        aa aaVar = (aa) ab.f12934a.q();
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
        y yVar5 = (y) zVar.q();
        ec ecVar5 = ec.TOP_RIGHT_TO_BOTTOM_RIGHT;
        if (!yVar5.f15117b.G()) {
            yVar5.x();
        }
        bi biVar5 = yVar5.f15117b;
        z zVar10 = (z) biVar5;
        zVar10.f13050c = ecVar5.f11865q;
        zVar10.f13049b |= 1;
        if (!biVar5.G()) {
            yVar5.x();
        }
        z zVar11 = (z) yVar5.f15117b;
        if (i7 == 0) {
            throw null;
        }
        zVar11.f13051d = i7;
        zVar11.f13049b |= 2;
        aaVar.c(yVar5);
        y yVar6 = (y) zVar.q();
        ec ecVar6 = ec.TOP_LEFT_TO_BOTTOM_LEFT;
        if (!yVar6.f15117b.G()) {
            yVar6.x();
        }
        bi biVar6 = yVar6.f15117b;
        z zVar12 = (z) biVar6;
        zVar12.f13050c = ecVar6.f11865q;
        zVar12.f13049b |= 1;
        if (!biVar6.G()) {
            yVar6.x();
        }
        z zVar13 = (z) yVar6.f15117b;
        if (i8 == 0) {
            throw null;
        }
        zVar13.f13051d = i8;
        zVar13.f13049b |= 2;
        aaVar.c(yVar6);
    }

    public static long a(ed edVar) {
        if (edVar == null) {
            return 0L;
        }
        bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.V;
        bh bhVarS = bi.s(bhVar);
        edVar.h(bhVarS);
        if (edVar.A.n(bhVarS.f15126d)) {
            bh bhVarS2 = bi.s(bhVar);
            edVar.h(bhVarS2);
            Object objK = edVar.A.k(bhVarS2.f15126d);
            return ((cx) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).f11740g;
        }
        bh bhVarS3 = bi.s(com.google.android.libraries.navigation.internal.ace.bh.F);
        edVar.h(bhVarS3);
        Object objK2 = edVar.A.k(bhVarS3.f15126d);
        r rVar = ((f) (objK2 == null ? bhVarS3.f15124b : bhVarS3.c(objK2))).f13063b;
        if (rVar == null) {
            rVar = r.f13283a;
        }
        if ((rVar.f13285b & 2) != 0) {
            return j.d(rVar.f13287d).f3756c;
        }
        return 0L;
    }

    public static com.google.android.libraries.navigation.internal.abv.j b(ed edVar) {
        bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.W;
        bh bhVarS = bi.s(bhVar);
        edVar.h(bhVarS);
        if (!edVar.A.n(bhVarS.f15126d)) {
            return null;
        }
        bh bhVarS2 = bi.s(bhVar);
        edVar.h(bhVarS2);
        Object objK = edVar.A.k(bhVarS2.f15126d);
        return (com.google.android.libraries.navigation.internal.abv.j) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK));
    }

    public static cx c(eg egVar) {
        return (cx) egVar.i(com.google.android.libraries.navigation.internal.ace.bh.V);
    }

    public static x d(ed edVar) {
        bh bhVarS = bi.s(k.f12999a);
        edVar.h(bhVarS);
        Object objK = edVar.A.k(bhVarS.f15126d);
        return (x) (objK == null ? bhVarS.f15124b : bhVarS.c(objK));
    }

    public static com.google.android.libraries.navigation.internal.acl.j e(ed edVar) {
        bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.M;
        bh bhVarS = bi.s(bhVar);
        edVar.h(bhVarS);
        if (!edVar.A.n(bhVarS.f15126d)) {
            return null;
        }
        bh bhVarS2 = bi.s(bhVar);
        edVar.h(bhVarS2);
        Object objK = edVar.A.k(bhVarS2.f15126d);
        return (com.google.android.libraries.navigation.internal.acl.j) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK));
    }

    public static String f(dt dtVar) {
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

    public static String g(ed edVar) {
        if (edVar == null) {
            return "";
        }
        bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.V;
        bh bhVarS = bi.s(bhVar);
        edVar.h(bhVarS);
        if (edVar.A.n(bhVarS.f15126d)) {
            bh bhVarS2 = bi.s(bhVar);
            edVar.h(bhVarS2);
            Object objK = edVar.A.k(bhVarS2.f15126d);
            com.google.android.libraries.navigation.internal.acy.b bVar = ((cx) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).f11741h;
            if (bVar == null) {
                bVar = com.google.android.libraries.navigation.internal.acy.b.f14905a;
            }
            com.google.android.libraries.navigation.internal.zv.b bVar2 = bVar.f14907b;
            if (bVar2 == null) {
                bVar2 = com.google.android.libraries.navigation.internal.zv.b.f42710a;
            }
            String str = bVar2.f42712b;
            if (!str.isEmpty()) {
                return str;
            }
        }
        bh bhVarS3 = bi.s(com.google.android.libraries.navigation.internal.ace.bh.F);
        edVar.h(bhVarS3);
        Object objK2 = edVar.A.k(bhVarS3.f15126d);
        r rVar = ((f) (objK2 == null ? bhVarS3.f15124b : bhVarS3.c(objK2))).f13063b;
        if (rVar == null) {
            rVar = r.f13283a;
        }
        com.google.android.libraries.navigation.internal.acy.b bVar3 = rVar.f13286c;
        if (bVar3 == null) {
            bVar3 = com.google.android.libraries.navigation.internal.acy.b.f14905a;
        }
        com.google.android.libraries.navigation.internal.zv.b bVar4 = bVar3.f14907b;
        if (bVar4 == null) {
            bVar4 = com.google.android.libraries.navigation.internal.zv.b.f42710a;
        }
        String str2 = bVar4.f42712b;
        return !str2.isEmpty() ? str2 : "";
    }

    public static boolean h(int i7, int i8) {
        return (i7 & i8) != 0;
    }

    public static boolean i(ed edVar) {
        cx cxVarC = c(edVar);
        if (!cxVarC.equals(com.google.android.libraries.navigation.internal.ace.bh.V.f15124b) && cxVarC.f11744k) {
            return true;
        }
        bh bhVarS = bi.s(com.google.android.libraries.navigation.internal.ace.bh.R);
        edVar.h(bhVarS);
        if (edVar.A.n(bhVarS.f15126d)) {
            return true;
        }
        return d(edVar).f13036e;
    }

    public static boolean j(ed edVar) {
        bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.H;
        bh bhVarS = bi.s(bhVar);
        edVar.h(bhVarS);
        if (edVar.A.n(bhVarS.f15126d)) {
            bh bhVarS2 = bi.s(bhVar);
            edVar.h(bhVarS2);
            Object objK = edVar.A.k(bhVarS2.f15126d);
            com.google.android.libraries.navigation.internal.acl.r rVar = (com.google.android.libraries.navigation.internal.acl.r) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK));
            if ((rVar.f13085b & 1) != 0) {
                int iA = q.a(rVar.f13086c);
                if (iA == 0) {
                    iA = q.f13081a;
                }
                if (iA == q.f13081a) {
                    return true;
                }
            }
        }
        return false;
    }
}
