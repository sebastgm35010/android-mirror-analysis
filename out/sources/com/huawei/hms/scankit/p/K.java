package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: loaded from: classes5.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f44058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final K[] f44059b = h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f44062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f44063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f44064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f44065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f44066i;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f44068b;

        int a() {
            return this.f44067a;
        }

        int b() {
            return this.f44068b;
        }

        private a(int i7, int i8) {
            this.f44067a = i7;
            this.f44068b = i8;
        }
    }

    static {
        int[] iArr = new int[8];
        // fill-array-data instruction
        iArr[0] = 14;
        iArr[1] = 48;
        iArr[2] = 48;
        iArr[3] = 22;
        iArr[4] = 22;
        iArr[5] = 68;
        iArr[6] = 1;
        iArr[7] = 174;
        f44058a = new int[][]{new int[]{1, 10, 10, 8, 8, 5, 1, 3}, new int[]{2, 12, 12, 10, 10, 7, 1, 5}, new int[]{3, 14, 14, 12, 12, 10, 1, 8}, new int[]{4, 16, 16, 14, 14, 12, 1, 12}, new int[]{5, 18, 18, 16, 16, 14, 1, 18}, new int[]{6, 20, 20, 18, 18, 18, 1, 22}, new int[]{7, 22, 22, 20, 20, 20, 1, 30}, new int[]{8, 24, 24, 22, 22, 24, 1, 36}, new int[]{9, 26, 26, 24, 24, 28, 1, 44}, new int[]{10, 32, 32, 14, 14, 36, 1, 62}, new int[]{11, 36, 36, 16, 16, 42, 1, 86}, new int[]{12, 40, 40, 18, 18, 48, 1, 114}, new int[]{13, 44, 44, 20, 20, 56, 1, 144}, iArr, new int[]{15, 52, 52, 24, 24, 42, 2, 102}, new int[]{16, 64, 64, 14, 14, 56, 2, 140}, new int[]{17, 72, 72, 16, 16, 36, 4, 92}, new int[]{18, 80, 80, 18, 18, 48, 4, 114}, new int[]{19, 88, 88, 20, 20, 56, 4, 144}, new int[]{20, 96, 96, 22, 22, 68, 4, 174}, new int[]{21, 104, 104, 24, 24, 56, 6, 136}, new int[]{22, 120, 120, 18, 18, 68, 6, 175}, new int[]{23, 132, 132, 20, 20, 62, 8, 163}, new int[]{24, 144, 144, 22, 22, 62, 8, 156, 2, 155}, new int[]{25, 8, 18, 6, 16, 7, 1, 5}, new int[]{26, 8, 32, 6, 14, 11, 1, 10}, new int[]{27, 12, 26, 10, 24, 14, 1, 16}, new int[]{28, 12, 36, 10, 16, 18, 1, 22}, new int[]{29, 16, 36, 14, 16, 24, 1, 32}, new int[]{30, 16, 48, 14, 22, 28, 1, 49}};
    }

    private K(int i7, int i8, int i9, int i10, int i11, b bVar) {
        this.f44060c = i7;
        this.f44061d = i8;
        this.f44062e = i9;
        this.f44063f = i10;
        this.f44064g = i11;
        this.f44065h = bVar;
        int iB = bVar.b();
        int iA = 0;
        for (a aVar : bVar.a()) {
            iA += aVar.a() * (aVar.b() + iB);
        }
        this.f44066i = iA;
    }

    private static K[] h() {
        K[] kArr = new K[f44058a.length];
        int i7 = 0;
        while (true) {
            int[][] iArr = f44058a;
            if (i7 >= iArr.length) {
                return kArr;
            }
            int[] iArr2 = iArr[i7];
            if (i7 == 23) {
                kArr[i7] = new K(iArr2[0], iArr2[1], iArr2[2], iArr2[3], iArr2[4], new b(iArr2[5], new a(iArr2[6], iArr2[7]), new a(iArr2[8], iArr2[9])));
            } else {
                kArr[i7] = new K(iArr2[0], iArr2[1], iArr2[2], iArr2[3], iArr2[4], new b(iArr2[5], new a(iArr2[6], iArr2[7])));
            }
            i7++;
        }
    }

    public int a() {
        return this.f44064g;
    }

    public int b() {
        return this.f44063f;
    }

    b c() {
        return this.f44065h;
    }

    public int d() {
        return this.f44062e;
    }

    public int e() {
        return this.f44061d;
    }

    public int f() {
        return this.f44066i;
    }

    public int g() {
        return this.f44060c;
    }

    public String toString() {
        return String.valueOf(this.f44060c);
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a[] f44070b;

        a[] a() {
            return this.f44070b;
        }

        int b() {
            return this.f44069a;
        }

        private b(int i7, a aVar) {
            this.f44069a = i7;
            this.f44070b = new a[]{aVar};
        }

        private b(int i7, a aVar, a aVar2) {
            this.f44069a = i7;
            this.f44070b = new a[]{aVar, aVar2};
        }
    }

    public static K a(int i7, int i8) throws C0546a {
        if ((i7 & 1) != 0 || (i8 & 1) != 0) {
            throw C0546a.a();
        }
        for (K k7 : f44059b) {
            if (k7.f44061d == i7 && k7.f44062e == i8) {
                return k7;
            }
        }
        throw C0546a.a();
    }
}
