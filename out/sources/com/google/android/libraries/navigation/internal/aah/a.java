package com.google.android.libraries.navigation.internal.aah;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f7097a;

    public a(c[] cVarArr) {
        this.f7097a = cVarArr;
        int i7 = cVarArr[0].f7098a;
        for (int i8 = 1; i8 < 4; i8++) {
            int i9 = cVarArr[i8].f7098a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    public final boolean a(c cVar) {
        c[] cVarArr = this.f7097a;
        ?? E = c.e(cVarArr[0], cVarArr[1], cVar);
        c[] cVarArr2 = this.f7097a;
        int i7 = E;
        if (c.e(cVarArr2[1], cVarArr2[2], cVar)) {
            i7 = E + 1;
        }
        c[] cVarArr3 = this.f7097a;
        int i8 = i7;
        if (c.e(cVarArr3[2], cVarArr3[3], cVar)) {
            i8 = i7 + 1;
        }
        c[] cVarArr4 = this.f7097a;
        int i9 = i8;
        if (c.e(cVarArr4[3], cVarArr4[0], cVar)) {
            i9 = i8 + 1;
        }
        return i9 == 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return Arrays.equals(this.f7097a, ((a) obj).f7097a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7097a);
    }

    public final String toString() {
        c[] cVarArr = this.f7097a;
        return "[" + String.valueOf(cVarArr[0]) + "," + String.valueOf(cVarArr[1]) + "," + String.valueOf(cVarArr[2]) + "," + String.valueOf(cVarArr[3]) + "]";
    }
}
