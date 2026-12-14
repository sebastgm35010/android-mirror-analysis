package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0627ra {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0624qa f44541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f44542b;

    C0627ra(C0624qa c0624qa, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f44541a = c0624qa;
        int length = iArr.length;
        int i7 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f44542b = iArr;
            return;
        }
        while (i7 < length && iArr[i7] == 0) {
            i7++;
        }
        if (i7 == length) {
            this.f44542b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i7];
        this.f44542b = iArr2;
        System.arraycopy(iArr, i7, iArr2, 0, iArr2.length);
    }

    int a() {
        return this.f44542b.length - 1;
    }

    boolean b() {
        return this.f44542b[0] == 0;
    }

    C0627ra c(C0627ra c0627ra) {
        if (this.f44541a.equals(c0627ra.f44541a)) {
            return c0627ra.b() ? this : a(c0627ra.c());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(a() * 8);
        for (int iA = a(); iA >= 0; iA--) {
            int iB = b(iA);
            if (iB != 0) {
                if (iB < 0) {
                    sb.append(" - ");
                    iB = -iB;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iA == 0 || iB != 1) {
                    sb.append(iB);
                }
                if (iA != 0) {
                    if (iA == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iA);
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
            for (int i8 : this.f44542b) {
                iA = this.f44541a.a(iA, i8);
            }
            return iA;
        }
        int[] iArr = this.f44542b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i9 = 1; i9 < length; i9++) {
            C0624qa c0624qa = this.f44541a;
            iA2 = c0624qa.a(c0624qa.c(i7, iA2), this.f44542b[i9]);
        }
        return iA2;
    }

    int b(int i7) {
        int[] iArr = this.f44542b;
        return iArr[(iArr.length - 1) - i7];
    }

    C0627ra b(C0627ra c0627ra) {
        if (this.f44541a.equals(c0627ra.f44541a)) {
            if (!b() && !c0627ra.b()) {
                int[] iArr = this.f44542b;
                int length = iArr.length;
                int[] iArr2 = c0627ra.f44542b;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i7 = 0; i7 < length; i7++) {
                    int i8 = iArr[i7];
                    for (int i9 = 0; i9 < length2; i9++) {
                        int i10 = i7 + i9;
                        C0624qa c0624qa = this.f44541a;
                        iArr3[i10] = c0624qa.a(iArr3[i10], c0624qa.c(i8, iArr2[i9]));
                    }
                }
                return new C0627ra(this.f44541a, iArr3);
            }
            return this.f44541a.c();
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    C0627ra c() {
        int length = this.f44542b.length;
        int[] iArr = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            iArr[i7] = this.f44541a.d(0, this.f44542b[i7]);
        }
        return new C0627ra(this.f44541a, iArr);
    }

    C0627ra a(C0627ra c0627ra) {
        if (this.f44541a.equals(c0627ra.f44541a)) {
            if (b()) {
                return c0627ra;
            }
            if (c0627ra.b()) {
                return this;
            }
            int[] iArr = this.f44542b;
            int[] iArr2 = c0627ra.f44542b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i7 = length; i7 < iArr.length; i7++) {
                iArr3[i7] = this.f44541a.a(iArr2[i7 - length], iArr[i7]);
            }
            return new C0627ra(this.f44541a, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    C0627ra c(int i7) {
        if (i7 == 0) {
            return this.f44541a.c();
        }
        if (i7 == 1) {
            return this;
        }
        int length = this.f44542b.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = this.f44541a.c(this.f44542b[i8], i7);
        }
        return new C0627ra(this.f44541a, iArr);
    }

    C0627ra a(int i7, int i8) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
        if (i8 == 0) {
            return this.f44541a.c();
        }
        int length = this.f44542b.length;
        int[] iArr = new int[i7 + length];
        for (int i9 = 0; i9 < length; i9++) {
            iArr[i9] = this.f44541a.c(this.f44542b[i9], i8);
        }
        return new C0627ra(this.f44541a, iArr);
    }
}
