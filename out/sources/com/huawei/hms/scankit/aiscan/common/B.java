package com.huawei.hms.scankit.aiscan.common;

import com.google.common.primitives.UnsignedBytes;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f43656b;

    static {
        String strName = Charset.defaultCharset().name();
        f43655a = strName;
        f43656b = "SJIS".equalsIgnoreCase(strName) || "EUC_JP".equalsIgnoreCase(strName);
    }

    public static String a(byte[] bArr, Map<EnumC0549d, ?> map) {
        int i7;
        if (map != null) {
            EnumC0549d enumC0549d = EnumC0549d.f43720f;
            if (map.containsKey(enumC0549d)) {
                return map.get(enumC0549d).toString();
            }
        }
        int[] iArr = new int[15];
        iArr[0] = bArr.length;
        iArr[1] = 1;
        iArr[2] = 1;
        iArr[3] = 1;
        boolean z6 = bArr.length > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65;
        int i8 = 0;
        while (true) {
            i7 = iArr[0];
            if (i8 >= i7 || !(iArr[1] == 1 || iArr[2] == 1 || iArr[3] == 1)) {
                break;
            }
            int i9 = bArr[i8] & 255;
            c(i9, iArr);
            b(i9, iArr);
            a(i9, iArr);
            i8++;
        }
        return a(bArr, iArr[3] == 1, iArr[2] == 1, iArr[1] == 1, iArr[4], iArr[8], z6, iArr[5], iArr[6], iArr[7], iArr[12], iArr[13], iArr[9], iArr[14], i7);
    }

    private static void b(int i7, int[] iArr) {
        if (iArr[2] == 1) {
            int i8 = iArr[8];
            if (i8 > 0) {
                if (i7 < 64 || i7 == 127 || i7 > 252) {
                    iArr[2] = 0;
                    return;
                } else {
                    iArr[8] = i8 - 1;
                    return;
                }
            }
            if (i7 == 128 || i7 == 160 || i7 > 239) {
                iArr[2] = 0;
                return;
            }
            if (i7 > 160 && i7 < 224) {
                iArr[9] = iArr[9] + 1;
                iArr[11] = 0;
                int i9 = iArr[10] + 1;
                iArr[10] = i9;
                if (i9 > iArr[12]) {
                    iArr[12] = i9;
                    return;
                }
                return;
            }
            if (i7 <= 127) {
                iArr[10] = 0;
                iArr[11] = 0;
                return;
            }
            iArr[8] = i8 + 1;
            iArr[10] = 0;
            int i10 = iArr[11] + 1;
            iArr[11] = i10;
            if (i10 > iArr[13]) {
                iArr[13] = i10;
            }
        }
    }

    private static void c(int i7, int[] iArr) {
        if (iArr[3] == 1) {
            int i8 = iArr[4];
            if (i8 > 0) {
                if ((i7 & 128) == 0) {
                    iArr[3] = 0;
                    return;
                } else {
                    iArr[4] = i8 - 1;
                    return;
                }
            }
            if ((i7 & 128) != 0) {
                if ((i7 & 64) == 0) {
                    iArr[3] = 0;
                    return;
                }
                iArr[4] = i8 + 1;
                if ((i7 & 32) == 0) {
                    iArr[5] = iArr[5] + 1;
                    return;
                }
                iArr[4] = i8 + 2;
                if ((i7 & 16) == 0) {
                    iArr[6] = iArr[6] + 1;
                    return;
                }
                iArr[4] = i8 + 3;
                if ((i7 & 8) == 0) {
                    iArr[7] = iArr[7] + 1;
                } else {
                    iArr[3] = 0;
                }
            }
        }
    }

    private static void a(int i7, int[] iArr) {
        if (iArr[1] == 1) {
            if (i7 > 127 && i7 < 160) {
                iArr[1] = 0;
                return;
            }
            if (i7 > 159) {
                if (i7 < 192 || i7 == 215 || i7 == 247) {
                    iArr[14] = iArr[14] + 1;
                }
            }
        }
    }

    public static String a(byte[] bArr, boolean z6, boolean z7, boolean z8, int i7, int i8, boolean z9, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (z6 && i7 > 0) {
            z6 = false;
        }
        if (z7 && i8 > 0) {
            z7 = false;
        }
        if (z6 && (z9 || i9 + i10 + i11 > 0)) {
            return "UTF8";
        }
        if (a(bArr).booleanValue()) {
            return "GBK";
        }
        if (z7 && (f43656b || i12 >= 3 || i13 >= 3)) {
            return "SJIS";
        }
        if (z8 && z7) {
            return (!(i12 == 2 && i14 == 2) && i15 * 10 < i16) ? "ISO8859_1" : "SJIS";
        }
        if (z8 && i15 * 10 < i16) {
            return "ISO8859_1";
        }
        if (z7) {
            return "SJIS";
        }
        if (z6) {
            return "UTF8";
        }
        return (z6 || !"UTF-8".equals(f43655a)) ? f43655a : "GB2312";
    }

    public static Boolean a(byte[] bArr) {
        int length = bArr.length;
        boolean z6 = false;
        int i7 = 0;
        while (i7 < length) {
            byte b7 = bArr[i7];
            if ((b7 & UnsignedBytes.MAX_POWER_OF_TWO) != 0) {
                int i8 = b7 & 255;
                if ((i8 < 170 && i8 > 160) || (i8 < 248 && i8 > 175)) {
                    i7++;
                    if (i7 < length) {
                        byte b8 = bArr[i7];
                        if ((b8 & 255) >= 255 || (b8 & 255) <= 160 || (b8 & 255) == 127) {
                        }
                    }
                    return Boolean.valueOf(z6);
                }
                if (i8 >= 161 || i8 <= 128) {
                    if (((i8 < 255 && i8 > 169) || (i8 < 170 && i8 > 167)) && (i7 = i7 + 1) < length) {
                        byte b9 = bArr[i7];
                        if ((b9 & 255) >= 161 || (b9 & 255) <= 63 || (b9 & 255) == 127) {
                        }
                    }
                    return Boolean.valueOf(z6);
                }
                i7++;
                if (i7 < length) {
                    byte b10 = bArr[i7];
                    if ((b10 & 255) >= 255 || (b10 & 255) <= 63 || (b10 & 255) == 127) {
                    }
                }
                return Boolean.valueOf(z6);
            }
            i7++;
        }
        z6 = true;
        return Boolean.valueOf(z6);
    }
}
