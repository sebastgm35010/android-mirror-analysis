package com.google.android.libraries.navigation.internal.pf;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class cx implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ai aiVar = (ai) obj;
        ai aiVar2 = (ai) obj2;
        com.google.android.libraries.navigation.internal.ace.ed edVar = ((b) aiVar.A()).f31448a;
        int i7 = edVar.f11888v;
        int i8 = edVar.f11880n;
        int i9 = edVar.f11881o;
        com.google.android.libraries.navigation.internal.ace.ed edVar2 = ((b) aiVar2.A()).f31448a;
        int i10 = edVar2.f11888v;
        int i11 = edVar2.f11880n;
        int i12 = edVar2.f11881o;
        com.google.android.libraries.navigation.internal.yc.cg cgVar = com.google.android.libraries.navigation.internal.yc.cg.f39791b;
        int iA = cgVar.c(i7, i10).c(i8, i11).c(i9, i12).b(aiVar.d(), aiVar2.d()).a();
        if (iA == 0) {
            com.google.android.libraries.navigation.internal.ace.ed edVar3 = ((b) aiVar.A()).f31448a;
            com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.acj.k.f13002d;
            com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            edVar3.h(bhVarS);
            Object objK = edVar3.A.k(bhVarS.f15126d);
            int iIntValue = ((Integer) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).intValue();
            com.google.android.libraries.navigation.internal.ace.ed edVar4 = ((b) aiVar2.A()).f31448a;
            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            edVar4.h(bhVarS2);
            Object objK2 = edVar4.A.k(bhVarS2.f15126d);
            iA = Integer.compare(iIntValue, ((Integer) (objK2 == null ? bhVarS2.f15124b : bhVarS2.c(objK2))).intValue());
            if (iA == 0) {
                return cgVar.c(aiVar.z(), aiVar2.z()).c(aiVar.hashCode(), aiVar2.hashCode()).a();
            }
        }
        return iA;
    }
}
