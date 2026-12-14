package com.huawei.hms.scankit.p;

import java.util.Arrays;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0654y implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f44614d;

    public C0654y(int i7) {
        this(i7, i7);
    }

    public void a(int i7, int i8) {
        int i9 = (i8 * this.f44613c) + (i7 / 32);
        if (com.huawei.hms.scankit.util.b.a(this.f44614d, i9)) {
            int[] iArr = this.f44614d;
            iArr[i9] = (1 << (i7 & 31)) ^ iArr[i9];
        }
    }

    public boolean b(int i7, int i8) {
        int i9 = (i8 * this.f44613c) + (i7 / 32);
        return com.huawei.hms.scankit.util.b.a(this.f44614d, i9) && ((this.f44614d[i9] >>> (i7 & 31)) & 1) != 0;
    }

    public void c(int i7, int i8) {
        int i9 = (i8 * this.f44613c) + (i7 / 32);
        if (com.huawei.hms.scankit.util.b.a(this.f44614d, i9)) {
            int[] iArr = this.f44614d;
            iArr[i9] = (1 << (i7 & 31)) | iArr[i9];
        }
    }

    public int d() {
        return this.f44611a;
    }

    public void e() {
        int iD = d();
        int iB = b();
        C0650x c0650x = new C0650x(iD);
        C0650x c0650x2 = new C0650x(iD);
        for (int i7 = 0; i7 < (iB + 1) / 2; i7++) {
            c0650x = a(i7, c0650x);
            int i8 = (iB - 1) - i7;
            c0650x2 = a(i8, c0650x2);
            c0650x.g();
            c0650x2.g();
            b(i7, c0650x2);
            b(i8, c0650x);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0654y)) {
            return false;
        }
        C0654y c0654y = (C0654y) obj;
        return this.f44611a == c0654y.f44611a && this.f44612b == c0654y.f44612b && this.f44613c == c0654y.f44613c && Arrays.equals(this.f44614d, c0654y.f44614d);
    }

    public int hashCode() {
        int i7 = this.f44611a;
        return (((((((i7 * 31) + i7) * 31) + this.f44612b) * 31) + this.f44613c) * 31) + Arrays.hashCode(this.f44614d);
    }

    public String toString() {
        return a("X ", "  ");
    }

    public C0654y(int i7, int i8) {
        if (i7 < 1 || i8 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f44611a = i7;
        this.f44612b = i8;
        int i9 = (i7 + 31) / 32;
        this.f44613c = i9;
        this.f44614d = new int[i9 * i8];
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C0654y m1771clone() {
        return new C0654y(this.f44611a, this.f44612b, this.f44613c, (int[]) this.f44614d.clone());
    }

    public void a() {
        int length = this.f44614d.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.f44614d[i7] = 0;
        }
    }

    public void b(int i7, C0650x c0650x) {
        int[] iArrC = c0650x.c();
        int[] iArr = this.f44614d;
        int i8 = this.f44613c;
        System.arraycopy(iArrC, 0, iArr, i7 * i8, i8);
    }

    public C0654y c() {
        int[] iArr = new int[this.f44614d.length];
        int i7 = 0;
        while (true) {
            int[] iArr2 = this.f44614d;
            if (i7 < iArr2.length) {
                iArr[i7] = ~iArr2[i7];
                i7++;
            } else {
                return new C0654y(this.f44611a, this.f44612b, this.f44613c, iArr);
            }
        }
    }

    public int b() {
        return this.f44612b;
    }

    public void a(int i7, int i8, int i9, int i10) {
        if (i8 < 0 || i7 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i10 >= 1 && i9 >= 1) {
            int i11 = i9 + i7;
            int i12 = i10 + i8;
            if (i12 > this.f44612b || i11 > this.f44611a) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i8 < i12) {
                int i13 = this.f44613c * i8;
                for (int i14 = i7; i14 < i11; i14++) {
                    int[] iArr = this.f44614d;
                    int i15 = (i14 / 32) + i13;
                    iArr[i15] = iArr[i15] | (1 << (i14 & 31));
                }
                i8++;
            }
            return;
        }
        throw new IllegalArgumentException("Height and width must be at least 1");
    }

    public C0654y(int i7, int i8, int i9, int[] iArr) {
        this.f44611a = i7;
        this.f44612b = i8;
        this.f44613c = i9;
        this.f44614d = iArr;
    }

    public C0650x a(int i7, C0650x c0650x) {
        if (c0650x != null && c0650x.d() >= this.f44611a) {
            c0650x.a();
        } else {
            c0650x = new C0650x(this.f44611a);
        }
        int i8 = i7 * this.f44613c;
        for (int i9 = 0; i9 < this.f44613c; i9++) {
            c0650x.b(i9 * 32, this.f44614d[i8 + i9]);
        }
        return c0650x;
    }

    public String a(String str, String str2) {
        return a(str, str2, "\n");
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f44612b * (this.f44611a + 1));
        for (int i7 = 0; i7 < this.f44612b; i7++) {
            for (int i8 = 0; i8 < this.f44611a; i8++) {
                sb.append(b(i8, i7) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }
}
