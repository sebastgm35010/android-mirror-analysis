package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class eh extends ef {
    static final eg t(Object obj) {
        return ((bi) obj).an;
    }

    static final void u(Object obj, eg egVar) {
        ((bi) obj).an = egVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* synthetic */ int a(Object obj) {
        return ((eg) obj).a();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* synthetic */ int b(Object obj) {
        eg egVar = (eg) obj;
        int i7 = egVar.f15269e;
        if (i7 != -1) {
            return i7;
        }
        int iV = 0;
        for (int i8 = 0; i8 < egVar.f15266b; i8++) {
            int iA = eu.a(egVar.f15267c[i8]);
            x xVar = (x) egVar.f15268d[i8];
            int iU = ai.U(1);
            iV += iU + iU + ai.V(2, iA) + ai.B(3, xVar);
        }
        egVar.f15269e = iV;
        return iV;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        eg egVarT = t(obj);
        if (egVarT != eg.f15265a) {
            return egVarT;
        }
        eg egVar = new eg();
        u(obj, egVar);
        return egVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* bridge */ /* synthetic */ Object d(Object obj) {
        return t(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2) {
        eg egVar = eg.f15265a;
        if (egVar.equals(obj2)) {
            return obj;
        }
        if (egVar.equals(obj)) {
            eg egVar2 = (eg) obj;
            eg egVar3 = (eg) obj2;
            int i7 = egVar2.f15266b + egVar3.f15266b;
            int[] iArrCopyOf = Arrays.copyOf(egVar2.f15267c, i7);
            System.arraycopy(egVar3.f15267c, 0, iArrCopyOf, egVar2.f15266b, egVar3.f15266b);
            Object[] objArrCopyOf = Arrays.copyOf(egVar2.f15268d, i7);
            System.arraycopy(egVar3.f15268d, 0, objArrCopyOf, egVar2.f15266b, egVar3.f15266b);
            return new eg(i7, iArrCopyOf, objArrCopyOf, true);
        }
        eg egVar4 = (eg) obj2;
        if (egVar4.equals(egVar)) {
            return obj;
        }
        eg egVar5 = (eg) obj;
        egVar5.b();
        int i8 = egVar5.f15266b + egVar4.f15266b;
        egVar5.c(i8);
        System.arraycopy(egVar4.f15267c, 0, egVar5.f15267c, egVar5.f15266b, egVar4.f15266b);
        System.arraycopy(egVar4.f15268d, 0, egVar5.f15268d, egVar5.f15266b, egVar4.f15266b);
        egVar5.f15266b = i8;
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* synthetic */ Object f() {
        return new eg();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* synthetic */ Object g(Object obj) {
        ((eg) obj).d();
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* bridge */ /* synthetic */ void h(Object obj, int i7, int i8) {
        ((eg) obj).e(eu.c(i7, 5), Integer.valueOf(i8));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* bridge */ /* synthetic */ void i(Object obj, int i7, long j7) {
        ((eg) obj).e(eu.c(i7, 1), Long.valueOf(j7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* bridge */ /* synthetic */ void j(Object obj, int i7, Object obj2) {
        ((eg) obj).e(eu.c(i7, 3), obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* bridge */ /* synthetic */ void k(Object obj, int i7, x xVar) {
        ((eg) obj).e(eu.c(i7, 2), xVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* bridge */ /* synthetic */ void l(Object obj, int i7, long j7) {
        ((eg) obj).e(eu.c(i7, 0), Long.valueOf(j7));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final void m(Object obj) {
        t(obj).d();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* synthetic */ void n(Object obj, Object obj2) {
        u(obj, (eg) obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* bridge */ /* synthetic */ void o(Object obj, Object obj2) {
        u(obj, (eg) obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* synthetic */ void p(Object obj, ev evVar) throws IOException {
        int i7 = 0;
        while (true) {
            eg egVar = (eg) obj;
            if (i7 >= egVar.f15266b) {
                return;
            }
            evVar.m(eu.a(egVar.f15267c[i7]), egVar.f15268d[i7]);
            i7++;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final /* synthetic */ void q(Object obj, ev evVar) throws IOException {
        ((eg) obj).f(evVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ef
    public final void s() {
    }
}
