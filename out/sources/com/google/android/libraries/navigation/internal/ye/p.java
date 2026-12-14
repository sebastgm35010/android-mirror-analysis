package com.google.android.libraries.navigation.internal.ye;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class p extends com.google.android.libraries.navigation.internal.yg.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f40284a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40285b = 0;

    public final int a(ac acVar) {
        for (int i7 = 0; i7 < this.f40285b; i7++) {
            if (this.f40284a[i7 + i7].equals(acVar)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.n
    public final int b() {
        return this.f40285b;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.n
    public final ac c(int i7) {
        if (i7 < this.f40285b) {
            return (ac) this.f40284a[i7 + i7];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.libraries.navigation.internal.yg.n
    public final Object d(ac acVar) {
        int iA = a(acVar);
        if (iA != -1) {
            return acVar.c(this.f40284a[iA + iA + 1]);
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.n
    public final Object e(int i7) {
        if (i7 < this.f40285b) {
            return this.f40284a[i7 + i7 + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    final void f(ac acVar, Object obj) {
        int iA;
        if (!acVar.f40245b && (iA = a(acVar)) != -1) {
            com.google.android.libraries.navigation.internal.ym.b.c(obj, "metadata value");
            this.f40284a[iA + iA + 1] = obj;
            return;
        }
        int i7 = this.f40285b + 1;
        Object[] objArr = this.f40284a;
        int length = objArr.length;
        if (i7 + i7 > length) {
            this.f40284a = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.f40284a;
        int i8 = this.f40285b;
        com.google.android.libraries.navigation.internal.ym.b.c(acVar, "metadata key");
        objArr2[i8 + i8] = acVar;
        Object[] objArr3 = this.f40284a;
        int i9 = this.f40285b;
        com.google.android.libraries.navigation.internal.ym.b.c(obj, "metadata value");
        objArr3[i9 + i9 + 1] = obj;
        this.f40285b++;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i7 = 0; i7 < this.f40285b; i7++) {
            sb.append(" '");
            sb.append(c(i7));
            sb.append("': ");
            sb.append(e(i7));
        }
        sb.append(" }");
        return sb.toString();
    }
}
