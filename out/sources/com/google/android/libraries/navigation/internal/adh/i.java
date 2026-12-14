package com.google.android.libraries.navigation.internal.adh;

import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15325a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile int f15326b = 100;

    static double a(byte[] bArr, int i7) {
        return Double.longBitsToDouble(t(bArr, i7));
    }

    static float b(byte[] bArr, int i7) {
        return Float.intBitsToFloat(e(bArr, i7));
    }

    static int c(int i7, byte[] bArr, int i8, int i9, bz bzVar, h hVar) {
        m mVar = (m) bzVar;
        int iP = p(bArr, i8, hVar);
        mVar.f(hVar.f15321b != 0);
        while (iP < i9) {
            int iM = m(bArr, iP, hVar);
            if (i7 != hVar.f15320a) {
                break;
            }
            iP = p(bArr, iM, hVar);
            mVar.f(hVar.f15321b != 0);
        }
        return iP;
    }

    static int d(byte[] bArr, int i7, h hVar) throws cc {
        int iM = m(bArr, i7, hVar);
        int i8 = hVar.f15320a;
        if (i8 < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i8 > bArr.length - iM) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i8 == 0) {
            hVar.f15322c = x.f15339b;
            return iM;
        }
        hVar.f15322c = x.u(bArr, iM, i8);
        return iM + i8;
    }

    static int e(byte[] bArr, int i7) {
        int i8 = bArr[i7] & 255;
        int i9 = bArr[i7 + 1] & 255;
        int i10 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i9 << 8) | i8 | (i10 << 16);
    }

    static int f(dr drVar, byte[] bArr, int i7, int i8, int i9, h hVar) throws IOException {
        Object objE = drVar.e();
        int iQ = q(objE, drVar, bArr, i7, i8, i9, hVar);
        drVar.f(objE);
        hVar.f15322c = objE;
        return iQ;
    }

    static int g(dr drVar, byte[] bArr, int i7, int i8, h hVar) throws IOException {
        Object objE = drVar.e();
        int iR = r(objE, drVar, bArr, i7, i8, hVar);
        drVar.f(objE);
        hVar.f15322c = objE;
        return iR;
    }

    static int h(dr drVar, int i7, byte[] bArr, int i8, int i9, bz bzVar, h hVar) throws IOException {
        int iG = g(drVar, bArr, i8, i9, hVar);
        bzVar.add(hVar.f15322c);
        while (iG < i9) {
            int iM = m(bArr, iG, hVar);
            if (i7 != hVar.f15320a) {
                break;
            }
            iG = g(drVar, bArr, iM, i9, hVar);
            bzVar.add(hVar.f15322c);
        }
        return iG;
    }

    static int i(byte[] bArr, int i7, bz bzVar, h hVar) throws IOException {
        bj bjVar = (bj) bzVar;
        int iM = m(bArr, i7, hVar);
        int i8 = hVar.f15320a + iM;
        while (iM < i8) {
            iM = m(bArr, iM, hVar);
            bjVar.h(hVar.f15320a);
        }
        if (iM == i8) {
            return iM;
        }
        throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int j(byte[] bArr, int i7, h hVar) throws cc {
        int iM = m(bArr, i7, hVar);
        int i8 = hVar.f15320a;
        if (i8 < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i8 == 0) {
            hVar.f15322c = "";
            return iM;
        }
        hVar.f15322c = new String(bArr, iM, i8, ca.f15142a);
        return iM + i8;
    }

    static int k(byte[] bArr, int i7, h hVar) throws cc {
        int iM = m(bArr, i7, hVar);
        int i8 = hVar.f15320a;
        if (i8 < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i8 == 0) {
            hVar.f15322c = "";
            return iM;
        }
        hVar.f15322c = er.h(bArr, iM, i8);
        return iM + i8;
    }

    static int l(int i7, byte[] bArr, int i8, int i9, eg egVar, h hVar) throws cc {
        if (eu.a(i7) == 0) {
            throw new cc("Protocol message contained an invalid tag (zero).");
        }
        int iB = eu.b(i7);
        if (iB == 0) {
            int iP = p(bArr, i8, hVar);
            egVar.e(i7, Long.valueOf(hVar.f15321b));
            return iP;
        }
        if (iB == 1) {
            egVar.e(i7, Long.valueOf(t(bArr, i8)));
            return i8 + 8;
        }
        if (iB == 2) {
            int iM = m(bArr, i8, hVar);
            int i10 = hVar.f15320a;
            if (i10 < 0) {
                throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i10 > bArr.length - iM) {
                throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i10 == 0) {
                egVar.e(i7, x.f15339b);
            } else {
                egVar.e(i7, x.u(bArr, iM, i10));
            }
            return iM + i10;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new cc("Protocol message contained an invalid tag (zero).");
            }
            egVar.e(i7, Integer.valueOf(e(bArr, i8)));
            return i8 + 4;
        }
        eg egVar2 = new eg();
        int i11 = (i7 & (-8)) | 4;
        int i12 = hVar.f15324e + 1;
        hVar.f15324e = i12;
        u(i12);
        int i13 = 0;
        while (i8 < i9) {
            int iM2 = m(bArr, i8, hVar);
            int i14 = hVar.f15320a;
            if (i14 == i11) {
                i13 = i14;
                i8 = iM2;
                break;
            }
            i13 = i14;
            i8 = l(i14, bArr, iM2, i9, egVar2, hVar);
        }
        hVar.f15324e--;
        if (i8 > i9 || i13 != i11) {
            throw new cc("Failed to parse the message.");
        }
        egVar.e(i7, egVar2);
        return i8;
    }

    static int m(byte[] bArr, int i7, h hVar) {
        int i8 = i7 + 1;
        byte b7 = bArr[i7];
        if (b7 < 0) {
            return n(b7, bArr, i8, hVar);
        }
        hVar.f15320a = b7;
        return i8;
    }

    static int n(int i7, byte[] bArr, int i8, h hVar) {
        byte b7 = bArr[i8];
        int i9 = i8 + 1;
        int i10 = i7 & 127;
        if (b7 >= 0) {
            hVar.f15320a = i10 | (b7 << 7);
            return i9;
        }
        int i11 = i10 | ((b7 & Ascii.DEL) << 7);
        int i12 = i8 + 2;
        byte b8 = bArr[i9];
        if (b8 >= 0) {
            hVar.f15320a = i11 | (b8 << 14);
            return i12;
        }
        int i13 = i11 | ((b8 & Ascii.DEL) << 14);
        int i14 = i8 + 3;
        byte b9 = bArr[i12];
        if (b9 >= 0) {
            hVar.f15320a = i13 | (b9 << 21);
            return i14;
        }
        int i15 = i13 | ((b9 & Ascii.DEL) << 21);
        int i16 = i8 + 4;
        byte b10 = bArr[i14];
        if (b10 >= 0) {
            hVar.f15320a = i15 | (b10 << 28);
            return i16;
        }
        int i17 = i15 | ((b10 & Ascii.DEL) << 28);
        while (true) {
            int i18 = i16 + 1;
            if (bArr[i16] >= 0) {
                hVar.f15320a = i17;
                return i18;
            }
            i16 = i18;
        }
    }

    static int o(int i7, byte[] bArr, int i8, int i9, bz bzVar, h hVar) {
        bj bjVar = (bj) bzVar;
        int iM = m(bArr, i8, hVar);
        bjVar.h(hVar.f15320a);
        while (iM < i9) {
            int iM2 = m(bArr, iM, hVar);
            if (i7 != hVar.f15320a) {
                break;
            }
            iM = m(bArr, iM2, hVar);
            bjVar.h(hVar.f15320a);
        }
        return iM;
    }

    static int p(byte[] bArr, int i7, h hVar) {
        long j7 = bArr[i7];
        int i8 = i7 + 1;
        if (j7 >= 0) {
            hVar.f15321b = j7;
            return i8;
        }
        int i9 = i7 + 2;
        byte b7 = bArr[i8];
        long j8 = (j7 & 127) | (((long) (b7 & Ascii.DEL)) << 7);
        int i10 = 7;
        while (b7 < 0) {
            int i11 = i9 + 1;
            byte b8 = bArr[i9];
            i10 += 7;
            j8 |= ((long) (b8 & Ascii.DEL)) << i10;
            b7 = b8;
            i9 = i11;
        }
        hVar.f15321b = j8;
        return i9;
    }

    static int q(Object obj, dr drVar, byte[] bArr, int i7, int i8, int i9, h hVar) throws IOException {
        db dbVar = (db) drVar;
        int i10 = hVar.f15324e + 1;
        hVar.f15324e = i10;
        u(i10);
        int iC = dbVar.c(obj, bArr, i7, i8, i9, hVar);
        hVar.f15324e--;
        hVar.f15322c = obj;
        return iC;
    }

    static int r(Object obj, dr drVar, byte[] bArr, int i7, int i8, h hVar) throws IOException {
        int iN = i7 + 1;
        int i9 = bArr[i7];
        if (i9 < 0) {
            iN = n(i9, bArr, iN, hVar);
            i9 = hVar.f15320a;
        }
        int i10 = iN;
        if (i9 < 0 || i9 > i8 - i10) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i11 = hVar.f15324e + 1;
        hVar.f15324e = i11;
        u(i11);
        int i12 = i9 + i10;
        drVar.i(obj, bArr, i10, i12, hVar);
        hVar.f15324e--;
        hVar.f15322c = obj;
        return i12;
    }

    static int s(int i7, byte[] bArr, int i8, int i9, h hVar) throws cc {
        if (eu.a(i7) == 0) {
            throw new cc("Protocol message contained an invalid tag (zero).");
        }
        int iB = eu.b(i7);
        if (iB == 0) {
            return p(bArr, i8, hVar);
        }
        if (iB == 1) {
            return i8 + 8;
        }
        if (iB == 2) {
            return m(bArr, i8, hVar) + hVar.f15320a;
        }
        if (iB != 3) {
            if (iB == 5) {
                return i8 + 4;
            }
            throw new cc("Protocol message contained an invalid tag (zero).");
        }
        int i10 = (i7 & (-8)) | 4;
        int i11 = 0;
        while (i8 < i9) {
            i8 = m(bArr, i8, hVar);
            i11 = hVar.f15320a;
            if (i11 == i10) {
                break;
            }
            i8 = s(i11, bArr, i8, i9, hVar);
        }
        if (i8 > i9 || i11 != i10) {
            throw new cc("Failed to parse the message.");
        }
        return i8;
    }

    static long t(byte[] bArr, int i7) {
        return (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48) | ((((long) bArr[i7 + 7]) & 255) << 56);
    }

    private static void u(int i7) throws cc {
        if (i7 >= f15326b) {
            throw new cc("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
