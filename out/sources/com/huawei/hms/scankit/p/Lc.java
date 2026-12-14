package com.huawei.hms.scankit.p;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.EnumC0548c;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Lc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44105a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    private static int a(Ic ic) {
        return Mc.a(ic) + Mc.b(ic) + Mc.c(ic) + Mc.d(ic);
    }

    static void b(CharSequence charSequence, C0650x c0650x) {
        int length = charSequence.length();
        int i7 = 0;
        while (i7 < length) {
            int iCharAt = charSequence.charAt(i7) - '0';
            int i8 = i7 + 2;
            if (i8 < length) {
                c0650x.a((iCharAt * 100) + ((charSequence.charAt(i7 + 1) - '0') * 10) + (charSequence.charAt(i8) - '0'), 10);
                i7 += 3;
            } else {
                i7++;
                if (i7 < length) {
                    c0650x.a((iCharAt * 10) + (charSequence.charAt(i7) - '0'), 7);
                    i7 = i8;
                } else {
                    c0650x.a(iCharAt, 4);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    public static Oc a(String str, Pa pa, Map<Jc, ?> map) throws WriterException {
        String string;
        Ya yaA;
        EnumC0548c enumC0548cA;
        boolean z6 = map != null && map.containsKey(Jc.CHARACTER_SET);
        if (z6) {
            string = map.get(Jc.CHARACTER_SET).toString();
        } else {
            string = com.google.android.exoplayer2.C.ISO88591_NAME;
        }
        Va vaA = a(str, string);
        C0650x c0650x = new C0650x();
        Va va = Va.BYTE;
        if (vaA == va && z6 && (enumC0548cA = EnumC0548c.a(string)) != null) {
            a(enumC0548cA, c0650x);
        }
        if (map != null) {
            Jc jc = Jc.GS1_FORMAT;
            if (map.containsKey(jc) && Boolean.valueOf(map.get(jc).toString()).booleanValue()) {
                a(Va.FNC1_FIRST_POSITION, c0650x);
            }
        }
        a(vaA, c0650x);
        C0650x c0650x2 = new C0650x();
        a(str, vaA, c0650x2, string);
        if (map != null) {
            Jc jc2 = Jc.QR_VERSION;
            if (map.containsKey(jc2)) {
                yaA = Ya.c(Integer.parseInt(map.get(jc2).toString()));
                if (!a(a(vaA, c0650x, c0650x2, yaA), yaA, pa)) {
                    throw new WriterException("Data too big for requested version");
                }
            } else {
                yaA = a(pa, vaA, c0650x, c0650x2);
            }
        } else {
            yaA = a(pa, vaA, c0650x, c0650x2);
        }
        C0650x c0650x3 = new C0650x();
        c0650x3.a(c0650x);
        a(vaA == va ? c0650x2.e() : str.length(), yaA, vaA, c0650x3);
        c0650x3.a(c0650x2);
        Ya.b bVarA = yaA.a(pa);
        int iD = yaA.d() - bVarA.d();
        a(iD, c0650x3);
        C0650x c0650xA = a(c0650x3, yaA.d(), iD, bVarA.c());
        Oc oc = new Oc();
        oc.a(pa);
        oc.a(vaA);
        oc.a(yaA);
        int iC = yaA.c();
        Ic ic = new Ic(iC, iC);
        int iA = a(c0650xA, pa, yaA, ic);
        oc.b(iA);
        Nc.a(c0650xA, pa, yaA, iA, ic);
        oc.a(ic);
        return oc;
    }

    private static Ya a(Pa pa, Va va, C0650x c0650x, C0650x c0650x2) throws WriterException {
        return a(a(va, c0650x, c0650x2, a(a(va, c0650x, c0650x2, Ya.c(1)), pa)), pa);
    }

    private static int a(Va va, C0650x c0650x, C0650x c0650x2, Ya ya) {
        return c0650x.d() + va.a(ya) + c0650x2.d();
    }

    static int a(int i7) {
        int[] iArr = f44105a;
        if (i7 < iArr.length) {
            return iArr[i7];
        }
        return -1;
    }

    private static Va a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && a(str)) {
            return Va.KANJI;
        }
        boolean z6 = false;
        boolean z7 = false;
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z7 = true;
            } else {
                if (a(cCharAt) == -1) {
                    return Va.BYTE;
                }
                z6 = true;
            }
        }
        if (z6) {
            return Va.ALPHANUMERIC;
        }
        if (z7) {
            return Va.NUMERIC;
        }
        return Va.BYTE;
    }

    private static boolean a(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i7 = 0; i7 < length; i7 += 2) {
                int i8 = bytes[i7] & 255;
                if ((i8 < 129 || i8 > 159) && (i8 < 224 || i8 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static int a(C0650x c0650x, Pa pa, Ya ya, Ic ic) throws WriterException {
        int i7 = Integer.MAX_VALUE;
        int i8 = -1;
        for (int i9 = 0; i9 < 8; i9++) {
            Nc.a(c0650x, pa, ya, i9, ic);
            int iA = a(ic);
            if (iA < i7) {
                i8 = i9;
                i7 = iA;
            }
        }
        return i8;
    }

    private static Ya a(int i7, Pa pa) throws WriterException {
        for (int i8 = 1; i8 <= 40; i8++) {
            Ya yaC = Ya.c(i8);
            if (a(i7, yaC, pa)) {
                return yaC;
            }
        }
        throw new WriterException("Data too big");
    }

    private static boolean a(int i7, Ya ya, Pa pa) {
        return ya.d() - ya.a(pa).d() >= (i7 + 7) / 8;
    }

    static void a(int i7, C0650x c0650x) throws WriterException {
        int i8 = i7 * 8;
        if (c0650x.d() <= i8) {
            for (int i9 = 0; i9 < 4 && c0650x.d() < i8; i9++) {
                c0650x.a(false);
            }
            int iD = c0650x.d() & 7;
            if (iD > 0) {
                while (iD < 8) {
                    c0650x.a(false);
                    iD++;
                }
            }
            int iE = i7 - c0650x.e();
            for (int i10 = 0; i10 < iE; i10++) {
                c0650x.a((i10 & 1) == 0 ? 236 : 17, 8);
            }
            if (c0650x.d() != i8) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + c0650x.d() + " > " + i8);
    }

    static void a(int i7, int i8, int i9, int i10, int[] iArr, int[] iArr2) throws WriterException {
        if (i10 < i9) {
            int i11 = i7 % i9;
            int i12 = i9 - i11;
            int i13 = i7 / i9;
            int i14 = i13 + 1;
            int i15 = i8 / i9;
            int i16 = i15 + 1;
            int i17 = i13 - i15;
            int i18 = i14 - i16;
            if (i17 != i18) {
                throw new WriterException("EC bytes mismatch");
            }
            if (i9 != i12 + i11) {
                throw new WriterException("RS blocks mismatch");
            }
            if (i7 != ((i15 + i17) * i12) + ((i16 + i18) * i11)) {
                throw new WriterException("Total bytes mismatch");
            }
            if (i10 < i12) {
                iArr[0] = i15;
                iArr2[0] = i17;
                return;
            } else {
                iArr[0] = i16;
                iArr2[0] = i18;
                return;
            }
        }
        throw new WriterException("Block ID too large");
    }

    static C0650x a(C0650x c0650x, int i7, int i8, int i9) throws WriterException {
        if (c0650x.e() == i8) {
            ArrayList arrayList = new ArrayList(i9);
            int i10 = 0;
            int iMax = 0;
            int iMax2 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                a(i7, i8, i9, i11, iArr, iArr2);
                int i12 = iArr[0];
                byte[] bArr = new byte[i12];
                c0650x.a(i10 * 8, bArr, 0, i12);
                byte[] bArrA = a(bArr, iArr2[0]);
                arrayList.add(new Hc(bArr, bArrA));
                iMax2 = Math.max(iMax2, i12);
                iMax = Math.max(iMax, bArrA.length);
                i10 += iArr[0];
            }
            if (i8 == i10) {
                C0650x c0650x2 = new C0650x();
                for (int i13 = 0; i13 < iMax2; i13++) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        byte[] bArrA2 = ((Hc) it.next()).a();
                        if (i13 < bArrA2.length) {
                            c0650x2.a(bArrA2[i13], 8);
                        }
                    }
                }
                for (int i14 = 0; i14 < iMax; i14++) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        byte[] bArrB = ((Hc) it2.next()).b();
                        if (i14 < bArrB.length) {
                            c0650x2.a(bArrB[i14], 8);
                        }
                    }
                }
                if (i7 == c0650x2.e()) {
                    return c0650x2;
                }
                throw new WriterException("Interleaving error: " + i7 + " and " + c0650x2.e() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    static byte[] a(byte[] bArr, int i7) {
        int length = bArr.length;
        int[] iArr = new int[length + i7];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = bArr[i8] & 255;
        }
        new com.huawei.hms.scankit.aiscan.common.v(com.huawei.hms.scankit.aiscan.common.h.f43744e).a(iArr, i7);
        byte[] bArr2 = new byte[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            bArr2[i9] = (byte) iArr[length + i9];
        }
        return bArr2;
    }

    static void a(Va va, C0650x c0650x) {
        c0650x.a(va.a(), 4);
    }

    static void a(int i7, Ya ya, Va va, C0650x c0650x) throws WriterException {
        int iA = va.a(ya);
        int i8 = 1 << iA;
        if (i7 < i8) {
            c0650x.a(i7, iA);
            return;
        }
        throw new WriterException(i7 + " is bigger than " + (i8 - 1));
    }

    static void a(String str, Va va, C0650x c0650x, String str2) throws WriterException {
        int i7 = Kc.f44080a[va.ordinal()];
        if (i7 == 1) {
            b(str, c0650x);
            return;
        }
        if (i7 == 2) {
            a((CharSequence) str, c0650x);
            return;
        }
        if (i7 == 3) {
            a(str, c0650x, str2);
        } else {
            if (i7 == 4) {
                a(str, c0650x);
                return;
            }
            throw new WriterException("Invalid mode: " + va);
        }
    }

    static void a(CharSequence charSequence, C0650x c0650x) throws WriterException {
        int length = charSequence.length();
        int i7 = 0;
        while (i7 < length) {
            int iA = a(charSequence.charAt(i7));
            if (iA == -1) {
                throw new WriterException();
            }
            int i8 = i7 + 1;
            if (i8 < length) {
                int iA2 = a(charSequence.charAt(i8));
                if (iA2 != -1) {
                    c0650x.a((iA * 45) + iA2, 11);
                    i7 += 2;
                } else {
                    throw new WriterException();
                }
            } else {
                c0650x.a(iA, 6);
                i7 = i8;
            }
        }
    }

    static void a(String str, C0650x c0650x, String str2) throws WriterException {
        try {
            for (byte b7 : str.getBytes(str2)) {
                c0650x.a(b7, 8);
            }
        } catch (UnsupportedEncodingException e7) {
            throw new WriterException(e7);
        }
    }

    static void a(String str, C0650x c0650x) throws WriterException {
        int i7;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i8 = 0; i8 < length; i8 += 2) {
                int i9 = ((bytes[i8] & 255) << 8) | (bytes[i8 + 1] & 255);
                int i10 = 33088;
                if (i9 >= 33088 && i9 <= 40956) {
                    i7 = i9 - i10;
                } else if (i9 < 57408 || i9 > 60351) {
                    i7 = -1;
                } else {
                    i10 = 49472;
                    i7 = i9 - i10;
                }
                if (i7 != -1) {
                    c0650x.a(((i7 >> 8) * PsExtractor.AUDIO_STREAM) + (i7 & 255), 13);
                } else {
                    throw new WriterException("Invalid byte sequence");
                }
            }
        } catch (UnsupportedEncodingException e7) {
            throw new WriterException(e7);
        }
    }

    private static void a(EnumC0548c enumC0548c, C0650x c0650x) {
        c0650x.a(Va.ECI.a(), 4);
        c0650x.a(enumC0548c.a(), 8);
    }
}
