package com.google.android.libraries.navigation.internal.yz;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.libraries.navigation.internal.yd.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f42175a = {'+'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f42176b = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f42177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f42178d;

    public p(String str, boolean z6) {
        if (str.matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        }
        String strConcat = str.concat("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
        if (z6 && strConcat.contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        }
        this.f42177c = z6;
        char[] charArray = strConcat.toCharArray();
        int iMax = -1;
        for (char c7 : charArray) {
            iMax = Math.max((int) c7, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (char c8 : charArray) {
            zArr[c8] = true;
        }
        this.f42178d = zArr;
    }

    @Override // com.google.android.libraries.navigation.internal.yd.d, com.google.android.libraries.navigation.internal.yd.a
    public final String a(String str) {
        ar.q(str);
        int length = str.length();
        int iB = 0;
        while (iB < length) {
            char cCharAt = str.charAt(iB);
            boolean[] zArr = this.f42178d;
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                int length2 = str.length();
                char[] cArr = (char[]) com.google.android.libraries.navigation.internal.yd.c.f40242a.get();
                Objects.requireNonNull(cArr);
                char[] cArrD = cArr;
                int i7 = 0;
                int i8 = 0;
                while (iB < length2) {
                    ar.q(str);
                    if (iB >= length2) {
                        throw new IndexOutOfBoundsException("Index exceeds specified range");
                    }
                    int i9 = iB + 1;
                    char cCharAt2 = str.charAt(iB);
                    int codePoint = cCharAt2;
                    if (cCharAt2 >= 55296) {
                        codePoint = cCharAt2;
                        if (cCharAt2 <= 57343) {
                            if (cCharAt2 > 56319) {
                                throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt2 + "' with value " + ((int) cCharAt2) + " at index " + iB + " in '" + str + "'");
                            }
                            if (i9 == length2) {
                                codePoint = -cCharAt2;
                            } else {
                                char cCharAt3 = str.charAt(i9);
                                if (!Character.isLowSurrogate(cCharAt3)) {
                                    throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt3 + "' with value " + ((int) cCharAt3) + " at index " + i9 + " in '" + str + "'");
                                }
                                codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            }
                        }
                    }
                    if (codePoint < 0) {
                        throw new IllegalArgumentException("Trailing high surrogate at end of input");
                    }
                    char[] cArrC = c(codePoint);
                    int i10 = (true == Character.isSupplementaryCodePoint(codePoint) ? 2 : 1) + iB;
                    if (cArrC != null) {
                        int i11 = iB - i7;
                        int i12 = i8 + i11;
                        int length3 = cArrD.length;
                        int length4 = cArrC.length;
                        int i13 = i12 + length4;
                        if (length3 < i13) {
                            cArrD = com.google.android.libraries.navigation.internal.yd.d.d(cArrD, i8, i13 + (length2 - iB) + 32);
                        }
                        if (i11 > 0) {
                            str.getChars(i7, iB, cArrD, i8);
                            i8 = i12;
                        }
                        System.arraycopy(cArrC, 0, cArrD, i8, length4);
                        i8 += length4;
                        i7 = i10;
                    }
                    iB = b(str, i10, length2);
                }
                int i14 = length2 - i7;
                if (i14 > 0) {
                    int i15 = i14 + i8;
                    if (cArrD.length < i15) {
                        cArrD = com.google.android.libraries.navigation.internal.yd.d.d(cArrD, i8, i15);
                    }
                    str.getChars(i7, length2, cArrD, i8);
                    i8 = i15;
                }
                return new String(cArrD, 0, i8);
            }
            iB++;
        }
        return str;
    }

    @Override // com.google.android.libraries.navigation.internal.yd.d
    protected final int b(CharSequence charSequence, int i7, int i8) {
        ar.q(charSequence);
        while (i7 < i8) {
            char cCharAt = charSequence.charAt(i7);
            boolean[] zArr = this.f42178d;
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                break;
            }
            i7++;
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yd.d
    protected final char[] c(int i7) {
        boolean[] zArr = this.f42178d;
        if (i7 < zArr.length && zArr[i7]) {
            return null;
        }
        if (i7 == 32 && this.f42177c) {
            return f42175a;
        }
        if (i7 <= 127) {
            char[] cArr = f42176b;
            return new char[]{'%', cArr[i7 >>> 4], cArr[i7 & 15]};
        }
        if (i7 <= 2047) {
            char[] cArr2 = f42176b;
            char c7 = cArr2[i7 & 15];
            char c8 = cArr2[8 | ((i7 >>> 4) & 3)];
            return new char[]{'%', cArr2[(i7 >>> 10) | 12], cArr2[(i7 >>> 6) & 15], '%', c8, c7};
        }
        if (i7 <= 65535) {
            char[] cArr3 = f42176b;
            char c9 = cArr3[i7 & 15];
            char c10 = cArr3[((i7 >>> 4) & 3) | 8];
            char c11 = cArr3[(i7 >>> 6) & 15];
            return new char[]{'%', 'E', cArr3[i7 >>> 12], '%', cArr3[((i7 >>> 10) & 3) | 8], c11, '%', c10, c9};
        }
        if (i7 > 1114111) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid unicode character value "));
        }
        char[] cArr4 = f42176b;
        char c12 = cArr4[i7 & 15];
        char c13 = cArr4[((i7 >>> 4) & 3) | 8];
        char c14 = cArr4[(i7 >>> 6) & 15];
        char c15 = cArr4[((i7 >>> 10) & 3) | 8];
        char c16 = cArr4[(i7 >>> 12) & 15];
        return new char[]{'%', 'F', cArr4[i7 >>> 18], '%', cArr4[((i7 >>> 16) & 3) | 8], c16, '%', c15, c14, '%', c13, c12};
    }
}
