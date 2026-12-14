package com.huawei.hms.scankit.p;

import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import com.mapbox.search.result.SearchAddress;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Map;
import net.easyconn.carman.utils.FileUtils;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0634t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f44558a = {"CTRL_PS", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f44559b = {"CTRL_PS", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, com.umeng.analytics.pro.bc.aB, "b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "m", "n", "o", "p", "q", "r", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, "w", "x", "y", com.umeng.analytics.pro.bc.aJ, "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f44560c = {"CTRL_PS", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f44561d = {"", "\r", HttpProxyConstants.CRLF, ". ", SearchAddress.SEPARATOR, ": ", "!", "\"", "#", "$", "%", ContainerUtils.FIELD_DELIMITER, "'", "(", ")", "*", "+", ",", "-", FileUtils.FILE_EXTENSION_SEPARATOR, "/", ":", ";", "<", ContainerUtils.KEY_VALUE_DELIMITER, ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f44562e = {"CTRL_PS", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "0", "1", "2", ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", ",", FileUtils.FILE_EXTENSION_SEPARATOR, "CTRL_UL", "CTRL_US"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0623q f44563f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.t$a */
    enum a {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    private static int a(int i7, boolean z6) {
        return ((z6 ? 88 : 112) + (i7 * 16)) * i7;
    }

    private boolean[] b(boolean[] zArr) throws C0546a {
        int i7;
        com.huawei.hms.scankit.aiscan.common.h hVar;
        C0623q c0623q = this.f44563f;
        if (c0623q == null) {
            throw C0546a.a();
        }
        if (c0623q.f() <= 2) {
            hVar = com.huawei.hms.scankit.aiscan.common.h.f43742c;
            i7 = 6;
        } else {
            i7 = 8;
            if (this.f44563f.f() <= 8) {
                hVar = com.huawei.hms.scankit.aiscan.common.h.f43746g;
            } else if (this.f44563f.f() <= 22) {
                hVar = com.huawei.hms.scankit.aiscan.common.h.f43741b;
                i7 = 10;
            } else {
                hVar = com.huawei.hms.scankit.aiscan.common.h.f43740a;
                i7 = 12;
            }
        }
        int iE = this.f44563f.e();
        int length = zArr.length / i7;
        if (length < iE) {
            throw C0546a.a();
        }
        int length2 = zArr.length % i7;
        int[] iArr = new int[length];
        int i8 = 0;
        while (i8 < length) {
            iArr[i8] = a(zArr, length2, i7);
            i8++;
            length2 += i7;
        }
        try {
            new com.huawei.hms.scankit.aiscan.common.u(hVar).a(iArr, length - iE);
            return a(iE, i7, iArr);
        } catch (C0546a e7) {
            throw C0546a.a(e7.getMessage());
        }
    }

    public C0550e a(C0623q c0623q, Map<EnumC0549d, ?> map) throws C0546a {
        this.f44563f = c0623q;
        boolean[] zArrB = b(a(c0623q.a()));
        C0550e c0550e = new C0550e(a(zArrB), a(zArrB, map), null, null);
        c0550e.a(zArrB.length);
        return c0550e;
    }

    private static String a(boolean[] zArr, Map<EnumC0549d, ?> map) throws C0546a {
        a aVar = a.UPPER;
        StringBuilder sbA = a(zArr, aVar, aVar);
        int length = sbA.length();
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            bArr[i7] = (byte) sbA.charAt(i7);
        }
        try {
            return new String(bArr, com.huawei.hms.scankit.aiscan.common.B.a(bArr, map));
        } catch (UnsupportedEncodingException unused) {
            throw C0546a.a();
        }
    }

    private static StringBuilder a(boolean[] zArr, a aVar, a aVar2) {
        int length = zArr.length;
        StringBuilder sb = new StringBuilder(20);
        int i7 = 0;
        loop0: while (true) {
            a aVar3 = aVar2;
            aVar2 = aVar;
            aVar = aVar3;
            while (i7 < length) {
                if (aVar != a.BINARY) {
                    int i8 = aVar == a.DIGIT ? 4 : 5;
                    if (length - i7 < i8) {
                        break loop0;
                    }
                    int iA = a(zArr, i7, i8);
                    i7 += i8;
                    String strA = a(aVar, iA);
                    if (strA.startsWith("CTRL_")) {
                        aVar2 = a(strA.charAt(5));
                        if (strA.charAt(6) == 'L') {
                        }
                    } else {
                        sb.append(strA);
                    }
                    aVar = aVar2;
                } else {
                    if (length - i7 < 5) {
                        break loop0;
                    }
                    int iA2 = a(zArr, i7, 5);
                    int i9 = i7 + 5;
                    if (iA2 == 0) {
                        if (length - i9 < 11) {
                            break loop0;
                        }
                        iA2 = a(zArr, i9, 11) + 31;
                        i9 = i7 + 16;
                    }
                    int i10 = 0;
                    while (true) {
                        if (i10 >= iA2) {
                            i7 = i9;
                            break;
                        }
                        if (length - i9 < 8) {
                            i7 = length;
                            break;
                        }
                        sb.append((char) a(zArr, i9, 8));
                        i9 += 8;
                        i10++;
                    }
                    aVar = aVar2;
                }
            }
            break loop0;
        }
        return sb;
    }

    private static a a(char c7) {
        if (c7 == 'B') {
            return a.BINARY;
        }
        if (c7 == 'D') {
            return a.DIGIT;
        }
        if (c7 == 'P') {
            return a.PUNCT;
        }
        if (c7 == 'L') {
            return a.LOWER;
        }
        if (c7 != 'M') {
            return a.UPPER;
        }
        return a.MIXED;
    }

    private static String a(a aVar, int i7) {
        int i8 = C0630s.f44554a[aVar.ordinal()];
        if (i8 == 1) {
            return f44558a[i7];
        }
        if (i8 == 2) {
            return f44559b[i7];
        }
        if (i8 == 3) {
            return f44560c[i7];
        }
        if (i8 == 4) {
            return f44561d[i7];
        }
        if (i8 == 5) {
            return f44562e[i7];
        }
        throw new IllegalStateException("Bad table");
    }

    private boolean[] a(int i7, int i8, int[] iArr) throws C0546a {
        int i9 = 1 << i8;
        int i10 = i9 - 1;
        int i11 = 0;
        for (int i12 = 0; i12 < i7; i12++) {
            int i13 = iArr[i12];
            if (i13 == 0 || i13 == i10) {
                throw C0546a.a();
            }
            if (i13 == 1 || i13 == i9 - 2) {
                i11++;
            }
        }
        boolean[] zArr = new boolean[(i7 * i8) - i11];
        int i14 = 0;
        for (int i15 = 0; i15 < i7; i15++) {
            int i16 = iArr[i15];
            if (i16 == 1 || i16 == i9 - 2) {
                Arrays.fill(zArr, i14, (i14 + i8) - 1, i16 > 1);
                i14 += i8 - 1;
            } else {
                int i17 = i8 - 1;
                while (i17 >= 0) {
                    int i18 = i14 + 1;
                    zArr[i14] = ((1 << i17) & i16) != 0;
                    i17--;
                    i14 = i18;
                }
            }
        }
        return zArr;
    }

    private boolean[] a(C0654y c0654y) {
        C0623q c0623q = this.f44563f;
        boolean z6 = c0623q != null && c0623q.g();
        C0623q c0623q2 = this.f44563f;
        int iF = c0623q2 != null ? c0623q2.f() : 0;
        int i7 = (z6 ? 11 : 14) + (iF * 4);
        int[] iArr = new int[i7];
        boolean[] zArr = new boolean[a(iF, z6)];
        int i8 = 2;
        if (z6) {
            for (int i9 = 0; i9 < i7; i9++) {
                iArr[i9] = i9;
            }
        } else {
            int i10 = i7 / 2;
            int i11 = ((i7 + 1) + (((i10 - 1) / 15) * 2)) / 2;
            for (int i12 = 0; i12 < i10; i12++) {
                int i13 = (i12 / 15) + i12;
                iArr[(i10 - i12) - 1] = (i11 - i13) - 1;
                iArr[i10 + i12] = i13 + i11 + 1;
            }
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < iF) {
            int i16 = ((iF - i14) * 4) + (z6 ? 9 : 12);
            int i17 = i14 * 2;
            int i18 = (i7 - 1) - i17;
            int i19 = 0;
            while (i19 < i16) {
                int i20 = i19 * 2;
                int i21 = 0;
                while (i21 < i8) {
                    int i22 = i17 + i21;
                    int i23 = i17 + i19;
                    zArr[i15 + i20 + i21] = c0654y.b(iArr[i22], iArr[i23]);
                    int i24 = i18 - i21;
                    zArr[(i16 * 2) + i15 + i20 + i21] = c0654y.b(iArr[i23], iArr[i24]);
                    int i25 = i18 - i19;
                    zArr[(i16 * 4) + i15 + i20 + i21] = c0654y.b(iArr[i24], iArr[i25]);
                    zArr[(i16 * 6) + i15 + i20 + i21] = c0654y.b(iArr[i25], iArr[i22]);
                    i21++;
                    z6 = z6;
                    i8 = 2;
                }
                i19++;
                i8 = 2;
            }
            i15 += i16 * 8;
            i14++;
            i8 = 2;
        }
        return zArr;
    }

    private static int a(boolean[] zArr, int i7, int i8) {
        int i9 = 0;
        for (int i10 = i7; i10 < i7 + i8; i10++) {
            i9 <<= 1;
            if (zArr[i10]) {
                i9 |= 1;
            }
        }
        return i9;
    }

    private static byte a(boolean[] zArr, int i7) {
        int iA;
        int length = zArr.length - i7;
        if (length >= 8) {
            iA = a(zArr, i7, 8);
        } else {
            iA = a(zArr, i7, length) << (8 - length);
        }
        return (byte) iA;
    }

    static byte[] a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            bArr[i7] = a(zArr, i7 * 8);
        }
        return bArr;
    }
}
