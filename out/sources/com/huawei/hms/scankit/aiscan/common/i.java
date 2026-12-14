package com.huawei.hms.scankit.aiscan.common;

/* JADX INFO: loaded from: classes5.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f43755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f43756b;

    i(h hVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f43755a = hVar;
        int length = iArr.length;
        int i7 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f43756b = iArr;
            return;
        }
        while (i7 < length && iArr[i7] == 0) {
            i7++;
        }
        if (i7 == length) {
            this.f43756b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i7];
        this.f43756b = iArr2;
        System.arraycopy(iArr, i7, iArr2, 0, iArr2.length);
    }

    int[] a() {
        return this.f43756b;
    }

    int b() {
        return this.f43756b.length - 1;
    }

    boolean c() {
        return this.f43756b[0] == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int iB = b(); iB >= 0; iB--) {
            int iB2 = b(iB);
            if (iB2 != 0) {
                if (iB2 < 0) {
                    sb.append(" - ");
                    iB2 = -iB2;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iB == 0 || iB2 != 1) {
                    int iC = this.f43755a.c(iB2);
                    if (iC == 0) {
                        sb.append('1');
                    } else if (iC == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(iC);
                    }
                }
                if (iB != 0) {
                    if (iB == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iB);
                    }
                }
            }
        }
        return sb.toString();
    }

    int a(int i7) {
        if (i7 == 0) {
            return b(0);
        }
        if (i7 == 1) {
            int iA = 0;
            for (int i8 : this.f43756b) {
                iA = h.a(iA, i8);
            }
            return iA;
        }
        int[] iArr = this.f43756b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i9 = 1; i9 < length; i9++) {
            iA2 = h.a(this.f43755a.c(i7, iA2), this.f43756b[i9]);
        }
        return iA2;
    }

    int b(int i7) {
        int[] iArr = this.f43756b;
        return iArr[(iArr.length - 1) - i7];
    }

    i c(i iVar) {
        if (!this.f43755a.equals(iVar.f43755a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c() || iVar.c()) {
            return this.f43755a.d();
        }
        int[] iArr = this.f43756b;
        int length = iArr.length;
        int[] iArr2 = iVar.f43756b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = iArr[i7];
            for (int i9 = 0; i9 < length2; i9++) {
                int i10 = i7 + i9;
                iArr3[i10] = h.a(iArr3[i10], this.f43755a.c(i8, iArr2[i9]));
            }
        }
        return new i(this.f43755a, iArr3);
    }

    i[] b(i iVar) {
        if (this.f43755a.equals(iVar.f43755a)) {
            if (!iVar.c()) {
                i iVarD = this.f43755a.d();
                int iB = this.f43755a.b(iVar.b(iVar.b()));
                i iVarA = this;
                while (iVarA.b() >= iVar.b() && !iVarA.c()) {
                    int iB2 = iVarA.b() - iVar.b();
                    int iC = this.f43755a.c(iVarA.b(iVarA.b()), iB);
                    i iVarA2 = iVar.a(iB2, iC);
                    iVarD = iVarD.a(this.f43755a.b(iB2, iC));
                    iVarA = iVarA.a(iVarA2);
                }
                return new i[]{iVarD, iVarA};
            }
            throw new IllegalArgumentException("Divide by 0");
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    i a(i iVar) {
        if (this.f43755a.equals(iVar.f43755a)) {
            if (c()) {
                return iVar;
            }
            if (iVar.c()) {
                return this;
            }
            int[] iArr = this.f43756b;
            int[] iArr2 = iVar.f43756b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i7 = length; i7 < iArr.length; i7++) {
                iArr3[i7] = h.a(iArr2[i7 - length], iArr[i7]);
            }
            return new i(this.f43755a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    i c(int i7) {
        if (i7 == 0) {
            return this.f43755a.d();
        }
        if (i7 == 1) {
            return this;
        }
        int length = this.f43756b.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = this.f43755a.c(this.f43756b[i8], i7);
        }
        return new i(this.f43755a, iArr);
    }

    i a(int i7, int i8) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
        if (i8 == 0) {
            return this.f43755a.d();
        }
        int length = this.f43756b.length;
        int[] iArr = new int[i7 + length];
        for (int i9 = 0; i9 < length; i9++) {
            iArr[i9] = this.f43755a.c(this.f43756b[i9], i8);
        }
        return new i(this.f43755a, iArr);
    }
}
