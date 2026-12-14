package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: loaded from: classes5.dex */
public final class Ya {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[][] f44276a = {new int[0], new int[]{6, 18}, new int[]{6, 22}, new int[]{6, 26}, new int[]{6, 30}, new int[]{6, 34}, new int[]{6, 22, 38}, new int[]{6, 24, 42}, new int[]{6, 26, 46}, new int[]{6, 28, 50}, new int[]{6, 30, 54}, new int[]{6, 32, 58}, new int[]{6, 34, 62}, new int[]{6, 26, 46, 66}, new int[]{6, 26, 48, 70}, new int[]{6, 26, 50, 74}, new int[]{6, 30, 54, 78}, new int[]{6, 30, 56, 82}, new int[]{6, 30, 58, 86}, new int[]{6, 34, 62, 90}, new int[]{6, 28, 50, 72, 94}, new int[]{6, 26, 50, 74, 98}, new int[]{6, 30, 54, 78, 102}, new int[]{6, 28, 54, 80, 106}, new int[]{6, 32, 58, 84, 110}, new int[]{6, 30, 58, 86, 114}, new int[]{6, 34, 62, 90, 118}, new int[]{6, 26, 50, 74, 98, 122}, new int[]{6, 30, 54, 78, 102, 126}, new int[]{6, 26, 52, 78, 104, 130}, new int[]{6, 30, 56, 82, 108, 134}, new int[]{6, 34, 60, 86, 112, 138}, new int[]{6, 30, 58, 86, 114, 142}, new int[]{6, 34, 62, 90, 118, 146}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[][][] f44277b = {new int[][]{new int[]{7}, new int[]{1, 19}}, new int[][]{new int[]{10}, new int[]{1, 16}}, new int[][]{new int[]{13}, new int[]{1, 13}}, new int[][]{new int[]{17}, new int[]{1, 9}}, new int[][]{new int[]{10}, new int[]{1, 34}}, new int[][]{new int[]{16}, new int[]{1, 28}}, new int[][]{new int[]{22}, new int[]{1, 22}}, new int[][]{new int[]{28}, new int[]{1, 16}}, new int[][]{new int[]{15}, new int[]{1, 55}}, new int[][]{new int[]{26}, new int[]{1, 44}}, new int[][]{new int[]{18}, new int[]{2, 17}}, new int[][]{new int[]{22}, new int[]{2, 13}}, new int[][]{new int[]{20}, new int[]{1, 80}}, new int[][]{new int[]{18}, new int[]{2, 32}}, new int[][]{new int[]{26}, new int[]{2, 24}}, new int[][]{new int[]{16}, new int[]{4, 9}}, new int[][]{new int[]{26}, new int[]{1, 108}}, new int[][]{new int[]{24}, new int[]{2, 43}}, new int[][]{new int[]{18}, new int[]{2, 15}, new int[]{2, 16}}, new int[][]{new int[]{22}, new int[]{2, 11}, new int[]{2, 12}}, new int[][]{new int[]{18}, new int[]{2, 68}}, new int[][]{new int[]{16}, new int[]{4, 27}}, new int[][]{new int[]{24}, new int[]{4, 19}}, new int[][]{new int[]{28}, new int[]{4, 15}}, new int[][]{new int[]{20}, new int[]{2, 78}}, new int[][]{new int[]{18}, new int[]{4, 31}}, new int[][]{new int[]{18}, new int[]{2, 14}, new int[]{4, 15}}, new int[][]{new int[]{26}, new int[]{4, 13}, new int[]{1, 14}}, new int[][]{new int[]{24}, new int[]{2, 97}}, new int[][]{new int[]{22}, new int[]{2, 38}, new int[]{2, 39}}, new int[][]{new int[]{22}, new int[]{4, 18}, new int[]{2, 19}}, new int[][]{new int[]{26}, new int[]{4, 14}, new int[]{2, 15}}, new int[][]{new int[]{30}, new int[]{2, 116}}, new int[][]{new int[]{22}, new int[]{3, 36}, new int[]{2, 37}}, new int[][]{new int[]{20}, new int[]{4, 16}, new int[]{4, 17}}, new int[][]{new int[]{24}, new int[]{4, 12}, new int[]{4, 13}}, new int[][]{new int[]{18}, new int[]{2, 68}, new int[]{2, 69}}, new int[][]{new int[]{26}, new int[]{4, 43}, new int[]{1, 44}}, new int[][]{new int[]{24}, new int[]{6, 19}, new int[]{2, 20}}, new int[][]{new int[]{28}, new int[]{6, 15}, new int[]{2, 16}}, new int[][]{new int[]{20}, new int[]{4, 81}}, new int[][]{new int[]{30}, new int[]{1, 50}, new int[]{4, 51}}, new int[][]{new int[]{28}, new int[]{4, 22}, new int[]{4, 23}}, new int[][]{new int[]{24}, new int[]{3, 12}, new int[]{8, 13}}, new int[][]{new int[]{24}, new int[]{2, 92}, new int[]{2, 93}}, new int[][]{new int[]{22}, new int[]{6, 36}, new int[]{2, 37}}, new int[][]{new int[]{26}, new int[]{4, 20}, new int[]{6, 21}}, new int[][]{new int[]{28}, new int[]{7, 14}, new int[]{4, 15}}, new int[][]{new int[]{26}, new int[]{4, 107}}, new int[][]{new int[]{22}, new int[]{8, 37}, new int[]{1, 38}}, new int[][]{new int[]{24}, new int[]{8, 20}, new int[]{4, 21}}, new int[][]{new int[]{22}, new int[]{12, 11}, new int[]{4, 12}}, new int[][]{new int[]{30}, new int[]{3, 115}, new int[]{1, 116}}, new int[][]{new int[]{24}, new int[]{4, 40}, new int[]{5, 41}}, new int[][]{new int[]{20}, new int[]{11, 16}, new int[]{5, 17}}, new int[][]{new int[]{24}, new int[]{11, 12}, new int[]{5, 13}}, new int[][]{new int[]{22}, new int[]{5, 87}, new int[]{1, 88}}, new int[][]{new int[]{24}, new int[]{5, 41}, new int[]{5, 42}}, new int[][]{new int[]{30}, new int[]{5, 24}, new int[]{7, 25}}, new int[][]{new int[]{24}, new int[]{11, 12}, new int[]{7, 13}}, new int[][]{new int[]{24}, new int[]{5, 98}, new int[]{1, 99}}, new int[][]{new int[]{28}, new int[]{7, 45}, new int[]{3, 46}}, new int[][]{new int[]{24}, new int[]{15, 19}, new int[]{2, 20}}, new int[][]{new int[]{30}, new int[]{3, 15}, new int[]{13, 16}}, new int[][]{new int[]{28}, new int[]{1, 107}, new int[]{5, 108}}, new int[][]{new int[]{28}, new int[]{10, 46}, new int[]{1, 47}}, new int[][]{new int[]{28}, new int[]{1, 22}, new int[]{15, 23}}, new int[][]{new int[]{28}, new int[]{2, 14}, new int[]{17, 15}}, new int[][]{new int[]{30}, new int[]{5, 120}, new int[]{1, 121}}, new int[][]{new int[]{26}, new int[]{9, 43}, new int[]{4, 44}}, new int[][]{new int[]{28}, new int[]{17, 22}, new int[]{1, 23}}, new int[][]{new int[]{28}, new int[]{2, 14}, new int[]{19, 15}}, new int[][]{new int[]{28}, new int[]{3, 113}, new int[]{4, 114}}, new int[][]{new int[]{26}, new int[]{3, 44}, new int[]{11, 45}}, new int[][]{new int[]{26}, new int[]{17, 21}, new int[]{4, 22}}, new int[][]{new int[]{26}, new int[]{9, 13}, new int[]{16, 14}}, new int[][]{new int[]{28}, new int[]{3, 107}, new int[]{5, 108}}, new int[][]{new int[]{26}, new int[]{3, 41}, new int[]{13, 42}}, new int[][]{new int[]{30}, new int[]{15, 24}, new int[]{5, 25}}, new int[][]{new int[]{28}, new int[]{15, 15}, new int[]{10, 16}}, new int[][]{new int[]{28}, new int[]{4, 116}, new int[]{4, 117}}, new int[][]{new int[]{26}, new int[]{17, 42}}, new int[][]{new int[]{28}, new int[]{17, 22}, new int[]{6, 23}}, new int[][]{new int[]{30}, new int[]{19, 16}, new int[]{6, 17}}, new int[][]{new int[]{28}, new int[]{2, 111}, new int[]{7, 112}}, new int[][]{new int[]{28}, new int[]{17, 46}}, new int[][]{new int[]{30}, new int[]{7, 24}, new int[]{16, 25}}, new int[][]{new int[]{24}, new int[]{34, 13}}, new int[][]{new int[]{30}, new int[]{4, 121}, new int[]{5, 122}}, new int[][]{new int[]{28}, new int[]{4, 47}, new int[]{14, 48}}, new int[][]{new int[]{30}, new int[]{11, 24}, new int[]{14, 25}}, new int[][]{new int[]{30}, new int[]{16, 15}, new int[]{14, 16}}, new int[][]{new int[]{30}, new int[]{6, 117}, new int[]{4, 118}}, new int[][]{new int[]{28}, new int[]{6, 45}, new int[]{14, 46}}, new int[][]{new int[]{30}, new int[]{11, 24}, new int[]{16, 25}}, new int[][]{new int[]{30}, new int[]{30, 16}, new int[]{2, 17}}, new int[][]{new int[]{26}, new int[]{8, 106}, new int[]{4, 107}}, new int[][]{new int[]{28}, new int[]{8, 47}, new int[]{13, 48}}, new int[][]{new int[]{30}, new int[]{7, 24}, new int[]{22, 25}}, new int[][]{new int[]{30}, new int[]{22, 15}, new int[]{13, 16}}, new int[][]{new int[]{28}, new int[]{10, 114}, new int[]{2, 115}}, new int[][]{new int[]{28}, new int[]{19, 46}, new int[]{4, 47}}, new int[][]{new int[]{28}, new int[]{28, 22}, new int[]{6, 23}}, new int[][]{new int[]{30}, new int[]{33, 16}, new int[]{4, 17}}, new int[][]{new int[]{30}, new int[]{8, 122}, new int[]{4, 123}}, new int[][]{new int[]{28}, new int[]{22, 45}, new int[]{3, 46}}, new int[][]{new int[]{30}, new int[]{8, 23}, new int[]{26, 24}}, new int[][]{new int[]{30}, new int[]{12, 15}, new int[]{28, 16}}, new int[][]{new int[]{30}, new int[]{3, 117}, new int[]{10, 118}}, new int[][]{new int[]{28}, new int[]{3, 45}, new int[]{23, 46}}, new int[][]{new int[]{30}, new int[]{4, 24}, new int[]{31, 25}}, new int[][]{new int[]{30}, new int[]{11, 15}, new int[]{31, 16}}, new int[][]{new int[]{30}, new int[]{7, 116}, new int[]{7, 117}}, new int[][]{new int[]{28}, new int[]{21, 45}, new int[]{7, 46}}, new int[][]{new int[]{30}, new int[]{1, 23}, new int[]{37, 24}}, new int[][]{new int[]{30}, new int[]{19, 15}, new int[]{26, 16}}, new int[][]{new int[]{30}, new int[]{5, 115}, new int[]{10, 116}}, new int[][]{new int[]{28}, new int[]{19, 47}, new int[]{10, 48}}, new int[][]{new int[]{30}, new int[]{15, 24}, new int[]{25, 25}}, new int[][]{new int[]{30}, new int[]{23, 15}, new int[]{25, 16}}, new int[][]{new int[]{30}, new int[]{13, 115}, new int[]{3, 116}}, new int[][]{new int[]{28}, new int[]{2, 46}, new int[]{29, 47}}, new int[][]{new int[]{30}, new int[]{42, 24}, new int[]{1, 25}}, new int[][]{new int[]{30}, new int[]{23, 15}, new int[]{28, 16}}, new int[][]{new int[]{30}, new int[]{17, 115}}, new int[][]{new int[]{28}, new int[]{10, 46}, new int[]{23, 47}}, new int[][]{new int[]{30}, new int[]{10, 24}, new int[]{35, 25}}, new int[][]{new int[]{30}, new int[]{19, 15}, new int[]{35, 16}}, new int[][]{new int[]{30}, new int[]{17, 115}, new int[]{1, 116}}, new int[][]{new int[]{28}, new int[]{14, 46}, new int[]{21, 47}}, new int[][]{new int[]{30}, new int[]{29, 24}, new int[]{19, 25}}, new int[][]{new int[]{30}, new int[]{11, 15}, new int[]{46, 16}}, new int[][]{new int[]{30}, new int[]{13, 115}, new int[]{6, 116}}, new int[][]{new int[]{28}, new int[]{14, 46}, new int[]{23, 47}}, new int[][]{new int[]{30}, new int[]{44, 24}, new int[]{7, 25}}, new int[][]{new int[]{30}, new int[]{59, 16}, new int[]{1, 17}}, new int[][]{new int[]{30}, new int[]{12, 121}, new int[]{7, 122}}, new int[][]{new int[]{28}, new int[]{12, 47}, new int[]{26, 48}}, new int[][]{new int[]{30}, new int[]{39, 24}, new int[]{14, 25}}, new int[][]{new int[]{30}, new int[]{22, 15}, new int[]{41, 16}}, new int[][]{new int[]{30}, new int[]{6, 121}, new int[]{14, 122}}, new int[][]{new int[]{28}, new int[]{6, 47}, new int[]{34, 48}}, new int[][]{new int[]{30}, new int[]{46, 24}, new int[]{10, 25}}, new int[][]{new int[]{30}, new int[]{2, 15}, new int[]{64, 16}}, new int[][]{new int[]{30}, new int[]{17, 122}, new int[]{4, 123}}, new int[][]{new int[]{28}, new int[]{29, 46}, new int[]{14, 47}}, new int[][]{new int[]{30}, new int[]{49, 24}, new int[]{10, 25}}, new int[][]{new int[]{30}, new int[]{24, 15}, new int[]{46, 16}}, new int[][]{new int[]{30}, new int[]{4, 122}, new int[]{18, 123}}, new int[][]{new int[]{28}, new int[]{13, 46}, new int[]{32, 47}}, new int[][]{new int[]{30}, new int[]{48, 24}, new int[]{14, 25}}, new int[][]{new int[]{30}, new int[]{42, 15}, new int[]{32, 16}}, new int[][]{new int[]{30}, new int[]{20, 117}, new int[]{4, 118}}, new int[][]{new int[]{28}, new int[]{40, 47}, new int[]{7, 48}}, new int[][]{new int[]{30}, new int[]{43, 24}, new int[]{22, 25}}, new int[][]{new int[]{30}, new int[]{10, 15}, new int[]{67, 16}}, new int[][]{new int[]{30}, new int[]{19, 118}, new int[]{6, 119}}, new int[][]{new int[]{28}, new int[]{18, 47}, new int[]{31, 48}}, new int[][]{new int[]{30}, new int[]{34, 24}, new int[]{34, 25}}, new int[][]{new int[]{30}, new int[]{20, 15}, new int[]{61, 16}}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f44278c = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Ya[] f44279d = f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f44280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f44281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b[] f44282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f44283h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f44285b;

        a(int i7, int i8) {
            this.f44284a = i7;
            this.f44285b = i8;
        }

        public int a() {
            return this.f44284a;
        }

        public int b() {
            return this.f44285b;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a[] f44287b;

        b(int i7, a... aVarArr) {
            this.f44286a = i7;
            this.f44287b = aVarArr;
        }

        public a[] a() {
            return this.f44287b;
        }

        public int b() {
            return this.f44286a;
        }

        public int c() {
            int iA = 0;
            for (a aVar : this.f44287b) {
                iA += aVar.a();
            }
            return iA;
        }

        public int d() {
            return this.f44286a * c();
        }
    }

    private Ya(int i7, int[] iArr, b... bVarArr) {
        this.f44280e = i7;
        this.f44281f = iArr;
        this.f44282g = bVarArr;
        int iB = bVarArr[0].b();
        int iA = 0;
        for (a aVar : bVarArr[0].a()) {
            iA += aVar.a() * (aVar.b() + iB);
        }
        this.f44283h = iA;
    }

    private static Ya[] f() {
        Ya[] yaArr = new Ya[40];
        int i7 = 0;
        while (i7 < 40) {
            b[] bVarArr = new b[4];
            for (int i8 = 0; i8 < 4; i8++) {
                int[][] iArr = f44277b[(i7 * 4) + i8];
                if (iArr.length == 2) {
                    int i9 = iArr[0][0];
                    int[] iArr2 = iArr[1];
                    bVarArr[i8] = new b(i9, new a(iArr2[0], iArr2[1]));
                } else if (iArr.length == 3) {
                    int i10 = iArr[0][0];
                    int[] iArr3 = iArr[1];
                    a aVar = new a(iArr3[0], iArr3[1]);
                    int[] iArr4 = iArr[2];
                    bVarArr[i8] = new b(i10, aVar, new a(iArr4[0], iArr4[1]));
                }
            }
            int i11 = i7 + 1;
            yaArr[i7] = new Ya(i11, f44276a[i7], bVarArr);
            i7 = i11;
        }
        return yaArr;
    }

    public b a(Pa pa) {
        return this.f44282g[pa.ordinal()];
    }

    public int[] b() {
        return this.f44281f;
    }

    public int c() {
        return (this.f44280e * 4) + 17;
    }

    public int d() {
        return this.f44283h;
    }

    public int e() {
        return this.f44280e;
    }

    public String toString() {
        return String.valueOf(this.f44280e);
    }

    static Ya a(int i7) {
        int i8 = Integer.MAX_VALUE;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = f44278c;
            if (i9 >= iArr.length) {
                if (i8 <= 3) {
                    return c(i10);
                }
                return null;
            }
            int i11 = iArr[i9];
            if (i11 == i7) {
                return c(i9 + 7);
            }
            int iB = Ua.b(i7, i11);
            if (iB < i8) {
                i10 = i9 + 7;
                i8 = iB;
            }
            i9++;
        }
    }

    public static Ya b(int i7) throws C0546a {
        if (i7 % 4 != 1) {
            throw C0546a.a();
        }
        try {
            return c((i7 - 17) / 4);
        } catch (IllegalArgumentException unused) {
            throw C0546a.a();
        }
    }

    public static Ya c(int i7) {
        if (i7 < 1 || i7 > 40) {
            throw new IllegalArgumentException();
        }
        return f44279d[i7 - 1];
    }

    C0654y a() {
        int iC = c();
        C0654y c0654y = new C0654y(iC);
        c0654y.a(0, 0, 9, 9);
        int i7 = iC - 8;
        c0654y.a(i7, 0, 8, 9);
        c0654y.a(0, i7, 9, 8);
        int length = this.f44281f.length;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = this.f44281f[i8] - 2;
            for (int i10 = 0; i10 < length; i10++) {
                if ((i8 != 0 || (i10 != 0 && i10 != length - 1)) && (i8 != length - 1 || i10 != 0)) {
                    c0654y.a(this.f44281f[i10] - 2, i9, 5, 5);
                }
            }
        }
        int i11 = iC - 17;
        c0654y.a(6, 9, 1, i11);
        c0654y.a(9, 6, i11, 1);
        if (this.f44280e > 6) {
            int i12 = iC - 11;
            c0654y.a(i12, 0, 3, 6);
            c0654y.a(0, i12, 6, 3);
        }
        return c0654y;
    }
}
