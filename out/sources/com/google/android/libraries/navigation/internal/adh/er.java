package com.google.android.libraries.navigation.internal.adh;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final eo f15282a;

    static {
        if (em.f15273b && em.f15272a) {
            int i7 = g.f15319a;
        }
        f15282a = new ep();
    }

    static int a(String str, byte[] bArr, int i7, int i8) {
        return f15282a.a(str, bArr, i7, i8);
    }

    static int b(String str) {
        int length = str.length();
        int i7 = 0;
        int i8 = 0;
        while (i8 < length && str.charAt(i8) < 128) {
            i8++;
        }
        int i9 = length;
        while (i8 < length) {
            char cCharAt = str.charAt(i8);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i8 < length2) {
                    char cCharAt2 = str.charAt(i8);
                    if (cCharAt2 < 2048) {
                        i7 += (127 - cCharAt2) >>> 31;
                    } else {
                        i7 += 2;
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i8) < 65536) {
                                throw new eq(i8, length2);
                            }
                            i8++;
                        }
                    }
                    i8++;
                }
                i9 += i7;
                break;
            }
            i9 += (127 - cCharAt) >>> 31;
            i8++;
        }
        if (i9 >= length) {
            return i9;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i9) + 4294967296L));
    }

    public static int c(int i7) {
        if (i7 > -12) {
            return -1;
        }
        return i7;
    }

    public static int d(int i7, int i8) {
        if (i7 > -12 || i8 > -65) {
            return -1;
        }
        return i7 ^ (i8 << 8);
    }

    public static int e(int i7, int i8, int i9) {
        if (i7 > -12 || i8 > -65 || i9 > -65) {
            return -1;
        }
        return (i7 ^ (i8 << 8)) ^ (i9 << 16);
    }

    public static int f(byte[] bArr, int i7, int i8) {
        int i9 = i8 - i7;
        byte b7 = bArr[i7 - 1];
        if (i9 == 0) {
            return c(b7);
        }
        if (i9 == 1) {
            return d(b7, bArr[i7]);
        }
        if (i9 == 2) {
            return e(b7, bArr[i7], bArr[i7 + 1]);
        }
        throw new AssertionError();
    }

    static String g(ByteBuffer byteBuffer, int i7, int i8) throws cc {
        eo eoVar = f15282a;
        if (byteBuffer.hasArray()) {
            return eoVar.b(byteBuffer.array(), byteBuffer.arrayOffset() + i7, i8);
        }
        return byteBuffer.isDirect() ? eoVar.c(byteBuffer, i7, i8) : eo.d(byteBuffer, i7, i8);
    }

    static String h(byte[] bArr, int i7, int i8) throws cc {
        return f15282a.b(bArr, i7, i8);
    }

    static boolean i(byte[] bArr, int i7, int i8) {
        return f15282a.e(bArr, i7, i8) == 0;
    }
}
