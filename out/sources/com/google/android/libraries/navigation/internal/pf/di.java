package com.google.android.libraries.navigation.internal.pf;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.ace.hc;
import com.google.android.libraries.navigation.internal.ace.hk;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public final class di extends da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final di f31717a = new di();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final dh f31718b = new dh();

    private di() {
        lx lxVar = lx.f40159a;
        new dg(lxVar, lxVar);
    }

    public static com.google.android.libraries.navigation.internal.ya.an a(List list, fu fuVar) {
        if (!fuVar.isEmpty()) {
            String strF = f(list);
            nj njVarListIterator = fuVar.listIterator();
            while (njVarListIterator.hasNext()) {
                String str = (String) njVarListIterator.next();
                if (strF.contains(str)) {
                    return com.google.android.libraries.navigation.internal.ya.an.i(str);
                }
            }
        }
        return com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    public static String b(hc hcVar, com.google.android.libraries.navigation.internal.ya.an anVar) {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(hcVar);
        akVarB.h();
        com.google.android.libraries.navigation.internal.ace.df dfVar = hcVar.f12206d;
        if (dfVar == null) {
            dfVar = com.google.android.libraries.navigation.internal.ace.df.f11779a;
        }
        com.google.android.libraries.navigation.internal.ya.ak akVarC = akVarB.c("use_case", dfVar.f11782c);
        com.google.android.libraries.navigation.internal.ace.df dfVar2 = hcVar.f12206d;
        if (((dfVar2 == null ? com.google.android.libraries.navigation.internal.ace.df.f11779a : dfVar2).f11781b & 2) != 0) {
            if (dfVar2 == null) {
                dfVar2 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
            }
            com.google.android.libraries.navigation.internal.ace.dh dhVar = dfVar2.f11783d;
            if (dhVar == null) {
                dhVar = com.google.android.libraries.navigation.internal.ace.dh.f11789a;
            }
            String strF = f(dhVar.f11791b);
            akVarC.g("subtitle", anVar.g() ? e(strF, (String) anVar.c()) : g(strF));
        }
        com.google.android.libraries.navigation.internal.ace.df dfVar3 = hcVar.f12206d;
        if (((dfVar3 == null ? com.google.android.libraries.navigation.internal.ace.df.f11779a : dfVar3).f11781b & 8) != 0) {
            if (dfVar3 == null) {
                dfVar3 = com.google.android.libraries.navigation.internal.ace.df.f11779a;
            }
            com.google.android.libraries.navigation.internal.ace.dd ddVar = dfVar3.f11785f;
            if (ddVar == null) {
                ddVar = com.google.android.libraries.navigation.internal.ace.dd.f11775a;
            }
            akVarC.c("boost", ddVar.f11777b);
        }
        hk hkVar = hcVar.f12205c;
        if (((hkVar == null ? hk.f12232a : hkVar).f12234b & 1) != 0) {
            if (hkVar == null) {
                hkVar = hk.f12232a;
            }
            akVarC.g("fprint", Long.toHexString(hkVar.f12235c));
        } else {
            if (hkVar == null) {
                hkVar = hk.f12232a;
            }
            if ((hkVar.f12234b & 2) != 0) {
                akVarC.e("hasPredicate", true);
            }
        }
        return akVarC.toString();
    }

    public static String c(com.google.android.libraries.navigation.internal.ace.ed edVar, com.google.android.libraries.navigation.internal.ya.an anVar) {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(edVar);
        akVarB.h();
        com.google.android.libraries.navigation.internal.ace.dt dtVar = edVar.f11869c;
        if (dtVar == null) {
            dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        String strF = f(dtVar.f11818c);
        com.google.android.libraries.navigation.internal.ace.dt dtVar2 = edVar.f11870d;
        if (dtVar2 == null) {
            dtVar2 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        String strF2 = f(dtVar2.f11818c);
        if (!com.google.android.libraries.navigation.internal.ya.bp.c(strF2)) {
            if (com.google.android.libraries.navigation.internal.ya.bp.c(strF)) {
                strF = strF2;
            } else {
                strF = strF + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + strF2;
            }
        }
        akVarB.g("text", anVar.g() ? e(strF, (String) anVar.c()) : g(strF));
        com.google.android.libraries.navigation.internal.ya.ak akVarC = akVarB.c("identityHash", System.identityHashCode(edVar));
        akVarC.g("fprint", Long.toHexString(com.google.android.libraries.navigation.internal.qk.a.a(edVar)));
        com.google.android.libraries.navigation.internal.ya.ak akVarC2 = akVarC.c("minZoom", edVar.f11876j).c("rank", edVar.f11875i);
        akVarC2.g("isRequired", h(com.google.android.libraries.navigation.internal.qk.a.h(1, edVar.f11874h)));
        akVarC2.g("isSearchResult", h(com.google.android.libraries.navigation.internal.qk.a.i(edVar)));
        com.google.android.libraries.navigation.internal.acl.j jVarE = com.google.android.libraries.navigation.internal.qk.a.e(edVar);
        if (jVarE != null && (jVarE.f13069b & 1) != 0) {
            com.google.android.libraries.navigation.internal.acn.ah ahVar = jVarE.f13070c;
            if (ahVar == null) {
                ahVar = com.google.android.libraries.navigation.internal.acn.ah.f13160a;
            }
            if (ahVar.f13165e) {
                akVarB.e("counterFactual", true);
            }
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.ac);
        edVar.h(bhVarS);
        Object objK = edVar.A.k(bhVarS.f15126d);
        com.google.android.libraries.navigation.internal.ace.s sVar = (com.google.android.libraries.navigation.internal.ace.s) (objK == null ? bhVarS.f15124b : bhVarS.c(objK));
        if (sVar.f12474b.size() > 0) {
            TreeSet treeSet = new TreeSet();
            Iterator it = sVar.f12474b.iterator();
            while (it.hasNext()) {
                treeSet.add(Integer.valueOf(((com.google.android.libraries.navigation.internal.ace.am) it.next()).f11483c));
            }
            akVarB.g("use_cases", treeSet);
        }
        return akVarB.toString();
    }

    public static boolean d(long j7, fu fuVar) {
        if (fuVar.isEmpty()) {
            return false;
        }
        nj njVarListIterator = fuVar.listIterator();
        while (njVarListIterator.hasNext()) {
            String str = (String) njVarListIterator.next();
            if (Long.toHexString(j7).contains(str.toLowerCase(Locale.ROOT)) || Long.toString(j7).contains(str)) {
                return true;
            }
        }
        return false;
    }

    static String e(String str, String str2) {
        int i7;
        StringBuilder sb = new StringBuilder(22);
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf == -1) {
            return str.length() > 20 ? String.valueOf(str.substring(0, 19)).concat("…") : str;
        }
        int length = str2.length() + iIndexOf;
        int iD = com.google.android.libraries.navigation.internal.za.i.d(3, (20 - str2.length()) / 2, (20 - (str.length() - length)) - str2.length());
        if (iIndexOf - iD <= 0) {
            i7 = iIndexOf;
        } else {
            sb.append("…");
            i7 = iD - 1;
        }
        sb.append((CharSequence) str, iIndexOf - i7, iIndexOf);
        sb.append('|');
        sb.append(str2);
        sb.append('|');
        int iMax = Math.max(3, 20 - (sb.length() - 2)) + length;
        if (iMax >= str.length()) {
            sb.append((CharSequence) str, length, str.length());
        } else {
            sb.append((CharSequence) str, length, iMax - 1);
            sb.append("…");
        }
        return sb.toString();
    }

    private static String f(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.ace.dp dpVar = (com.google.android.libraries.navigation.internal.ace.dp) it.next();
            if ((dpVar.f11802b & 32) != 0) {
                sb.append(' ');
            }
            if ((dpVar.f11802b & 1) != 0) {
                sb.append(dpVar.f11803c);
            }
        }
        return sb.toString();
    }

    private static String g(String str) {
        return str.length() > 20 ? String.valueOf(str.substring(0, 19)).concat("…") : str;
    }

    private static String h(boolean z6) {
        return true != z6 ? "N" : "Y";
    }
}
