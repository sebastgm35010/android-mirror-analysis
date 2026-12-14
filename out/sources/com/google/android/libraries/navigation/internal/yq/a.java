package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f40584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f40585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f40586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f40587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f40588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f40589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f40590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f40591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f40592i;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i7 = 0; i7 < cArr.length; i7++) {
            char c7 = cArr[i7];
            boolean z6 = true;
            ar.c(c7 < 128, "Non-ASCII character: %s", c7);
            if (bArr[c7] != -1) {
                z6 = false;
            }
            ar.c(z6, "Duplicate character: %s", c7);
            bArr[c7] = (byte) i7;
        }
        this(str, cArr, bArr);
    }

    final char a(int i7) {
        return this.f40584a[i7];
    }

    final int b(char c7) throws d {
        if (c7 > 127) {
            throw new d("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c7))));
        }
        byte b7 = this.f40589f[c7];
        if (b7 != -1) {
            return b7;
        }
        if (c7 <= ' ' || c7 == 127) {
            throw new d("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c7))));
        }
        throw new d("Unrecognized character: " + c7);
    }

    final boolean c(int i7) {
        return this.f40591h[i7 % this.f40587d];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            boolean z6 = aVar.f40592i;
            if (Arrays.equals(this.f40584a, aVar.f40584a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f40584a) + 1237;
    }

    public final String toString() {
        return this.f40590g;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c A[LOOP:0: B:21:0x0068->B:23:0x006c, LOOP_END] */
    private a(String str, char[] cArr, byte[] bArr) {
        int iNumberOfLeadingZeros;
        boolean[] zArr;
        int i7;
        this.f40590g = str;
        ar.q(cArr);
        this.f40584a = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length > 0) {
                switch (com.google.android.libraries.navigation.internal.yy.d.f42151a[roundingMode.ordinal()]) {
                    case 1:
                        com.google.android.libraries.navigation.internal.yy.h.c(((length + (-1)) & length) == 0);
                    case 2:
                    case 3:
                        iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                        this.f40586c = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i8 = 1 << (3 - iNumberOfTrailingZeros);
                        this.f40587d = i8;
                        this.f40588e = iNumberOfLeadingZeros >> iNumberOfTrailingZeros;
                        this.f40585b = length - 1;
                        this.f40589f = bArr;
                        zArr = new boolean[i8];
                        for (i7 = 0; i7 < this.f40588e; i7++) {
                            zArr[com.google.android.libraries.navigation.internal.yy.e.a(i7 * 8, this.f40586c, RoundingMode.CEILING)] = true;
                        }
                        this.f40591h = zArr;
                        this.f40592i = false;
                        return;
                    case 4:
                    case 5:
                        iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                        this.f40586c = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros2 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i9 = 1 << (3 - iNumberOfTrailingZeros2);
                        this.f40587d = i9;
                        this.f40588e = iNumberOfLeadingZeros >> iNumberOfTrailingZeros2;
                        this.f40585b = length - 1;
                        this.f40589f = bArr;
                        zArr = new boolean[i9];
                        while (i7 < this.f40588e) {
                            zArr[com.google.android.libraries.navigation.internal.yy.e.a(i7 * 8, this.f40586c, RoundingMode.CEILING)] = true;
                        }
                        this.f40591h = zArr;
                        this.f40592i = false;
                        return;
                    case 6:
                    case 7:
                    case 8:
                        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                        iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((((-1257966797) >>> iNumberOfLeadingZeros2) - length) >>> 31);
                        this.f40586c = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros3 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i10 = 1 << (3 - iNumberOfTrailingZeros3);
                        this.f40587d = i10;
                        this.f40588e = iNumberOfLeadingZeros >> iNumberOfTrailingZeros3;
                        this.f40585b = length - 1;
                        this.f40589f = bArr;
                        zArr = new boolean[i10];
                        while (i7 < this.f40588e) {
                            zArr[com.google.android.libraries.navigation.internal.yy.e.a(i7 * 8, this.f40586c, RoundingMode.CEILING)] = true;
                        }
                        this.f40591h = zArr;
                        this.f40592i = false;
                        return;
                    default:
                        throw new AssertionError();
                }
            } else {
                throw new IllegalArgumentException("x (0) must be > 0");
            }
        } catch (ArithmeticException e7) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e7);
        }
    }
}
