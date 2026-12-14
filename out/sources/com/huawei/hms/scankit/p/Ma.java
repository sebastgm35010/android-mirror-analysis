package com.huawei.hms.scankit.p;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0548c;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class Ma {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f44108a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    static C0550e a(byte[] bArr, Ya ya, Pa pa, Map<EnumC0549d, ?> map) throws C0546a {
        int i7;
        int i8;
        C0658z c0658z = new C0658z(bArr);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        int i9 = -1;
        int i10 = -1;
        int i11 = 0;
        while (true) {
            try {
                Va vaA = c0658z.a() < 4 ? Va.TERMINATOR : Va.a(c0658z.a(4));
                int[] iArr = {i11, i9, i10};
                a(vaA, c0658z, sb, ya, iArr, null, arrayList, map);
                i11 = iArr[0] == 1 ? 1 : 0;
                i7 = iArr[1];
                i8 = iArr[2];
                if (vaA == Va.TERMINATOR) {
                    break;
                }
                i9 = i7;
                i10 = i8;
            } catch (IllegalArgumentException unused) {
                throw C0546a.a();
            }
        }
        return new C0550e(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, pa == null ? null : pa.toString(), i7, i8);
    }

    private static void b(C0658z c0658z, StringBuilder sb, int i7) throws C0546a {
        if (i7 * 13 > c0658z.a()) {
            throw C0546a.a();
        }
        byte[] bArr = new byte[i7 * 2];
        int i8 = 0;
        while (i7 > 0) {
            int iA = c0658z.a(13);
            int i9 = (iA % PsExtractor.AUDIO_STREAM) | ((iA / PsExtractor.AUDIO_STREAM) << 8);
            int i10 = i9 + (i9 < 7936 ? 33088 : 49472);
            if (com.huawei.hms.scankit.util.b.a(bArr, i8)) {
                int i11 = i8 + 1;
                if (com.huawei.hms.scankit.util.b.a(bArr, i11)) {
                    bArr[i8] = (byte) (i10 >> 8);
                    bArr[i11] = (byte) i10;
                    i8 += 2;
                    i7--;
                }
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        try {
            sb.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw C0546a.a();
        }
    }

    private static void c(C0658z c0658z, StringBuilder sb, int i7) throws C0546a {
        while (i7 >= 3) {
            if (c0658z.a() < 10) {
                throw C0546a.a();
            }
            int iA = c0658z.a(10);
            if (iA >= 1000) {
                throw C0546a.a();
            }
            sb.append(a(iA / 100));
            sb.append(a((iA / 10) % 10));
            sb.append(a(iA % 10));
            i7 -= 3;
        }
        if (i7 == 2) {
            if (c0658z.a() < 7) {
                throw C0546a.a();
            }
            int iA2 = c0658z.a(7);
            if (iA2 >= 100) {
                throw C0546a.a();
            }
            sb.append(a(iA2 / 10));
            sb.append(a(iA2 % 10));
            return;
        }
        if (i7 == 1) {
            if (c0658z.a() < 4) {
                throw C0546a.a();
            }
            int iA3 = c0658z.a(4);
            if (iA3 >= 10) {
                throw C0546a.a();
            }
            sb.append(a(iA3));
        }
    }

    private static void a(Va va, C0658z c0658z, StringBuilder sb, Ya ya, int[] iArr, EnumC0548c enumC0548c, List<byte[]> list, Map<EnumC0549d, ?> map) throws C0546a {
        int[] iArr2 = La.f44103a;
        switch (iArr2[va.ordinal()]) {
            case 5:
                return;
            case 6:
            case 7:
                iArr[0] = 1;
                return;
            case 8:
                if (c0658z.a() >= 16) {
                    iArr[1] = c0658z.a(8);
                    iArr[2] = c0658z.a(8);
                    return;
                }
                throw C0546a.a();
            case 9:
                if (EnumC0548c.a(a(c0658z)) == null) {
                    throw C0546a.a();
                }
                return;
            case 10:
                int iA = c0658z.a(4);
                int iA2 = c0658z.a(va.a(ya));
                if (iA == 1) {
                    a(c0658z, sb, iA2);
                    return;
                }
                return;
            default:
                int iA3 = c0658z.a(va.a(ya));
                int i7 = iArr2[va.ordinal()];
                if (i7 == 1) {
                    c(c0658z, sb, iA3);
                    return;
                }
                if (i7 == 2) {
                    a(c0658z, sb, iA3, iArr[0] == 1);
                    return;
                } else if (i7 == 3) {
                    a(c0658z, sb, iA3, enumC0548c, list, map);
                    return;
                } else {
                    if (i7 == 4) {
                        b(c0658z, sb, iA3);
                        return;
                    }
                    throw C0546a.a();
                }
        }
    }

    private static void a(C0658z c0658z, StringBuilder sb, int i7) throws C0546a {
        if (i7 * 13 <= c0658z.a()) {
            byte[] bArr = new byte[i7 * 2];
            int i8 = 0;
            while (i7 > 0) {
                int iA = c0658z.a(13);
                int i9 = (iA % 96) | ((iA / 96) << 8);
                int i10 = i9 + (i9 < 959 ? 41377 : 42657);
                if (com.huawei.hms.scankit.util.b.a(bArr, i8)) {
                    int i11 = i8 + 1;
                    if (com.huawei.hms.scankit.util.b.a(bArr, i11)) {
                        bArr[i8] = (byte) ((i10 >> 8) & 255);
                        bArr[i11] = (byte) (i10 & 255);
                        i8 += 2;
                        i7--;
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            try {
                sb.append(new String(bArr, "GB2312"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C0546a.a();
            }
        }
        throw C0546a.a();
    }

    private static void a(C0658z c0658z, StringBuilder sb, int i7, EnumC0548c enumC0548c, Collection<byte[]> collection, Map<EnumC0549d, ?> map) throws C0546a {
        String strName;
        if (i7 * 8 <= c0658z.a()) {
            byte[] bArr = new byte[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                bArr[i8] = (byte) c0658z.a(8);
            }
            if (enumC0548c == null) {
                strName = com.huawei.hms.scankit.aiscan.common.B.a(bArr, map);
            } else {
                strName = enumC0548c.name();
            }
            try {
                sb.append(new String(bArr, strName));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C0546a.a();
            }
        }
        throw C0546a.a();
    }

    private static char a(int i7) throws C0546a {
        char[] cArr = f44108a;
        if (i7 < cArr.length) {
            return cArr[i7];
        }
        throw C0546a.a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    private static void a(C0658z c0658z, StringBuilder sb, int i7, boolean z6) throws C0546a {
        while (i7 > 1) {
            if (c0658z.a() >= 11) {
                int iA = c0658z.a(11);
                sb.append(a(iA / 45));
                sb.append(a(iA % 45));
                i7 -= 2;
            } else {
                throw C0546a.a();
            }
        }
        if (i7 == 1) {
            if (c0658z.a() >= 6) {
                sb.append(a(c0658z.a(6)));
            } else {
                throw C0546a.a();
            }
        }
        if (z6) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i8 = length + 1;
                        if (sb.charAt(i8) == '%') {
                            sb.deleteCharAt(i8);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    private static int a(C0658z c0658z) throws C0546a {
        int iA = c0658z.a(8);
        if ((iA & 128) == 0) {
            return iA & 127;
        }
        if ((iA & PsExtractor.AUDIO_STREAM) == 128) {
            return c0658z.a(8) | ((iA & 63) << 8);
        }
        if ((iA & 224) == 192) {
            return c0658z.a(16) | ((iA & 31) << 16);
        }
        throw C0546a.a();
    }
}
