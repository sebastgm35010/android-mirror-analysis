package com.google.android.libraries.navigation.internal.yg;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class ac extends ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f40313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f40315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f40316d;

    public ac(n nVar, n nVar2) {
        int iH;
        this.f40315c = nVar;
        com.google.android.libraries.navigation.internal.ym.b.c(nVar2, "logged metadata");
        this.f40316d = nVar2;
        int iB = nVar2.b();
        int i7 = 0;
        com.google.android.libraries.navigation.internal.ym.b.a(iB <= 28, "metadata size too large");
        int[] iArr = new int[iB];
        this.f40313a = iArr;
        long j7 = 0;
        int i8 = 0;
        while (i7 < iArr.length) {
            com.google.android.libraries.navigation.internal.ye.ac acVarE = e(i7);
            long j8 = acVarE.f40247d | j7;
            if (j8 != j7 || (iH = h(acVarE, iArr, i8)) == -1) {
                iArr[i8] = i7;
                i8++;
            } else {
                iArr[iH] = acVarE.f40245b ? iArr[iH] | (1 << (i7 + 4)) : i7;
            }
            i7++;
            j7 = j8;
        }
        this.f40314b = i8;
    }

    private final int h(com.google.android.libraries.navigation.internal.ye.ac acVar, int[] iArr, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            if (acVar.equals(e(iArr[i8] & 31))) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ae
    public final int a() {
        return this.f40314b;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ae
    public final Object b(com.google.android.libraries.navigation.internal.ye.ac acVar) {
        com.google.android.libraries.navigation.internal.ym.b.a(!acVar.f40245b, "key must be single valued");
        int iH = h(acVar, this.f40313a, this.f40314b);
        if (iH >= 0) {
            return acVar.c(f(this.f40313a[iH]));
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ae
    public final Set c() {
        return new aa(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yg.ae
    public final void d(u uVar, Object obj) {
        for (int i7 = 0; i7 < this.f40314b; i7++) {
            int i8 = this.f40313a[i7];
            com.google.android.libraries.navigation.internal.ye.ac acVarE = e(i8 & 31);
            if (acVarE.f40245b) {
                uVar.b(acVarE, new ab(this, acVarE, i8), obj);
            } else {
                uVar.a(acVarE, acVarE.c(f(i8)), obj);
            }
        }
    }

    public final com.google.android.libraries.navigation.internal.ye.ac e(int i7) {
        int iB = this.f40315c.b();
        return i7 >= iB ? this.f40316d.c(i7 - iB) : this.f40315c.c(i7);
    }

    public final Object f(int i7) {
        int iB = this.f40315c.b();
        return i7 >= iB ? this.f40316d.e(i7 - iB) : this.f40315c.e(i7);
    }
}
