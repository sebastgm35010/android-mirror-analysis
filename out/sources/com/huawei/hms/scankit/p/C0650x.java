package com.huawei.hms.scankit.p;

import java.util.Arrays;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0650x implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f44605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f44606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44607c;

    public C0650x() {
        this.f44607c = 0;
        this.f44605a = new int[1];
    }

    private void f(int i7) {
        if (i7 > this.f44605a.length * 32) {
            int[] iArrH = h(i7);
            int[] iArr = this.f44605a;
            System.arraycopy(iArr, 0, iArrH, 0, iArr.length);
            this.f44605a = iArrH;
        }
    }

    private int g(int i7) {
        int i8 = 0;
        while (i7 > 0) {
            i7 &= i7 - 1;
            i8++;
        }
        return i8;
    }

    public boolean a(int i7) {
        return ((1 << (i7 & 31)) & this.f44605a[i7 / 32]) != 0;
    }

    public void b() {
        this.f44606b = this.f44605a;
    }

    public int c(int i7) {
        int i8 = this.f44607c;
        if (i7 >= i8) {
            return i8;
        }
        int i9 = i7 / 32;
        if (!com.huawei.hms.scankit.util.b.a(this.f44605a, i9)) {
            return -1;
        }
        int i10 = (-(1 << (i7 & 31))) & (~this.f44605a[i9]);
        while (i10 == 0) {
            i9++;
            int[] iArr = this.f44605a;
            if (i9 == iArr.length) {
                return this.f44607c;
            }
            if (com.huawei.hms.scankit.util.b.a(iArr, i9)) {
                i10 = ~this.f44605a[i9];
            }
        }
        int iNumberOfTrailingZeros = (i9 * 32) + Integer.numberOfTrailingZeros(i10);
        int i11 = this.f44607c;
        return iNumberOfTrailingZeros > i11 ? i11 : iNumberOfTrailingZeros;
    }

    public int d() {
        return this.f44607c;
    }

    public int e() {
        return (this.f44607c + 7) / 8;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0650x)) {
            return false;
        }
        C0650x c0650x = (C0650x) obj;
        return this.f44607c == c0650x.f44607c && Arrays.equals(this.f44605a, c0650x.f44605a);
    }

    public void h() {
        for (int i7 = 0; i7 < this.f44607c - 1; i7++) {
            if (!a(i7) && a(i7 + 1)) {
                d(i7);
            }
        }
    }

    public int hashCode() {
        return (this.f44607c * 31) + Arrays.hashCode(this.f44605a);
    }

    public void i() {
        for (int i7 = 0; i7 < this.f44607c - 1; i7++) {
            if (a(i7) && !a(i7 + 1)) {
                e(i7);
            }
        }
    }

    public String toString() {
        int i7 = this.f44607c;
        StringBuilder sb = new StringBuilder(i7 + (i7 / 8) + 1);
        for (int i8 = 0; i8 < this.f44607c; i8++) {
            if ((i8 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(a(i8) ? 'X' : '.');
        }
        return sb.toString();
    }

    public void a() {
        int length = this.f44605a.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.f44605a[i7] = 0;
        }
    }

    public int b(int i7) {
        int i8 = this.f44607c;
        if (i7 >= i8) {
            return i8;
        }
        int i9 = i7 / 32;
        if (!com.huawei.hms.scankit.util.b.a(this.f44605a, i9)) {
            return -1;
        }
        int i10 = (-(1 << (i7 & 31))) & this.f44605a[i9];
        while (i10 == 0) {
            i9++;
            int[] iArr = this.f44605a;
            if (i9 == iArr.length) {
                return this.f44607c;
            }
            if (com.huawei.hms.scankit.util.b.a(iArr, i9)) {
                i10 = this.f44605a[i9];
            }
        }
        int iNumberOfTrailingZeros = (i9 * 32) + Integer.numberOfTrailingZeros(i10);
        int i11 = this.f44607c;
        return iNumberOfTrailingZeros > i11 ? i11 : iNumberOfTrailingZeros;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C0650x m1770clone() {
        return new C0650x((int[]) this.f44605a.clone(), this.f44607c);
    }

    public void d(int i7) {
        int[] iArr = this.f44605a;
        int i8 = i7 / 32;
        iArr[i8] = (1 << (i7 & 31)) | iArr[i8];
    }

    public void e(int i7) {
        int[] iArr = this.f44605a;
        int i8 = i7 / 32;
        iArr[i8] = iArr[i8] - (1 << (i7 & 31));
    }

    public void g() {
        int[] iArr = new int[this.f44605a.length];
        int i7 = (this.f44607c - 1) / 32;
        int i8 = i7 + 1;
        for (int i9 = 0; i9 < i8; i9++) {
            long j7 = this.f44605a[i9];
            long j8 = ((j7 & 1431655765) << 1) | ((j7 >> 1) & 1431655765);
            long j9 = ((j8 & 858993459) << 2) | ((j8 >> 2) & 858993459);
            long j10 = ((j9 & 252645135) << 4) | ((j9 >> 4) & 252645135);
            long j11 = ((j10 & 16711935) << 8) | ((j10 >> 8) & 16711935);
            iArr[i7 - i9] = (int) (((j11 & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((j11 >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        }
        int i10 = this.f44607c;
        int i11 = i8 * 32;
        if (i10 != i11) {
            int i12 = i11 - i10;
            int i13 = iArr[0] >>> i12;
            for (int i14 = 1; i14 < i8; i14++) {
                int i15 = iArr[i14];
                iArr[i14 - 1] = i13 | (i15 << (32 - i12));
                i13 = i15 >>> i12;
            }
            iArr[i7] = i13;
        }
        this.f44605a = iArr;
    }

    public C0650x(int i7) {
        this.f44607c = i7;
        this.f44605a = h(i7);
    }

    private static int[] h(int i7) {
        return new int[(i7 + 31) / 32];
    }

    public boolean a(int i7, int i8, boolean z6, boolean z7) {
        if (i8 < i7 || i7 < 0 || i8 > this.f44607c) {
            throw new IllegalArgumentException();
        }
        if (i8 == i7) {
            return true;
        }
        int i9 = i8 - 1;
        int i10 = i7 / 32;
        int i11 = i9 / 32;
        int i12 = i10;
        int iG = 0;
        while (i12 <= i11) {
            int i13 = (2 << (i12 < i11 ? 31 : i9 & 31)) - (1 << (i12 > i10 ? 0 : i7 & 31));
            if (!z7 && (iG = iG + g(this.f44605a[i12] & i13)) > (i9 - i7) / 10) {
                return false;
            }
            if (z7) {
                int i14 = this.f44605a[i12] & i13;
                if (!z6) {
                    i13 = 0;
                }
                if (i14 != i13) {
                    return false;
                }
            }
            i12++;
        }
        return true;
    }

    public void f() {
        this.f44605a = this.f44606b;
    }

    C0650x(int[] iArr, int i7) {
        this.f44605a = iArr;
        this.f44607c = i7;
    }

    public void a(boolean z6) {
        f(this.f44607c + 1);
        if (z6) {
            int[] iArr = this.f44605a;
            int i7 = this.f44607c;
            int i8 = i7 / 32;
            iArr[i8] = (1 << (i7 & 31)) | iArr[i8];
        }
        this.f44607c++;
    }

    public void c(int i7, int i8) {
        if (i8 < i7 || i7 < 0 || i8 > this.f44607c) {
            throw new IllegalArgumentException();
        }
        if (i8 == i7) {
            return;
        }
        int i9 = i8 - 1;
        int i10 = i7 / 32;
        int i11 = i9 / 32;
        int i12 = i10;
        while (i12 <= i11) {
            int i13 = 31;
            int i14 = i12 > i10 ? 0 : i7 & 31;
            if (i12 >= i11) {
                i13 = 31 & i9;
            }
            int i15 = (2 << i13) - (1 << i14);
            int[] iArr = this.f44605a;
            iArr[i12] = i15 | iArr[i12];
            i12++;
        }
    }

    public void b(int i7, int i8) {
        this.f44605a[i7 / 32] = i8;
    }

    public void b(C0650x c0650x) {
        if (this.f44607c != c0650x.f44607c) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i7 = 0;
        while (true) {
            int[] iArr = this.f44605a;
            if (i7 >= iArr.length) {
                return;
            }
            iArr[i7] = iArr[i7] ^ c0650x.f44605a[i7];
            i7++;
        }
    }

    public void a(int i7, int i8) {
        if (i8 >= 0 && i8 <= 32) {
            f(this.f44607c + i8);
            while (i8 > 0) {
                boolean z6 = true;
                if (((i7 >> (i8 - 1)) & 1) != 1) {
                    z6 = false;
                }
                a(z6);
                i8--;
            }
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public int[] c() {
        return this.f44605a;
    }

    public void a(C0650x c0650x) {
        int i7 = c0650x.f44607c;
        f(this.f44607c + i7);
        for (int i8 = 0; i8 < i7; i8++) {
            a(c0650x.a(i8));
        }
    }

    public void a(int i7, byte[] bArr, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < 8; i12++) {
                if (a(i7)) {
                    i11 |= 1 << (7 - i12);
                }
                i7++;
            }
            bArr[i8 + i10] = (byte) i11;
        }
    }
}
