package com.huawei.hms.scankit.p;

import java.util.Arrays;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0590hc {
    private static char a(char c7, int i7) {
        int i8 = c7 + ((i7 * 149) % 253) + 1;
        if (i8 > 254) {
            i8 -= 254;
        }
        return (char) i8;
    }

    static boolean b(char c7) {
        return c7 >= '0' && c7 <= '9';
    }

    static boolean c(char c7) {
        return c7 >= 128 && c7 <= 255;
    }

    private static boolean d(char c7) {
        return c7 == ' ' || (c7 >= '0' && c7 <= '9') || (c7 >= 'A' && c7 <= 'Z');
    }

    private static boolean e(char c7) {
        return c7 >= ' ' && c7 <= '^';
    }

    private static boolean f(char c7) {
        return c7 == ' ' || (c7 >= '0' && c7 <= '9') || (c7 >= 'a' && c7 <= 'z');
    }

    private static boolean g(char c7) {
        return i(c7) || c7 == ' ' || (c7 >= '0' && c7 <= '9') || (c7 >= 'A' && c7 <= 'Z');
    }

    private static boolean h(char c7) {
        return false;
    }

    private static boolean i(char c7) {
        return c7 == '\r' || c7 == '*' || c7 == '>';
    }

    public static String a(String str, EnumC0598jc enumC0598jc, Mb mb, Mb mb2) {
        int iE = 0;
        InterfaceC0578ec[] interfaceC0578ecArr = {new Zb(), new C0562ac(), new C0602kc(), new C0606lc(), new C0574dc(), new _b()};
        C0582fc c0582fc = new C0582fc(str);
        c0582fc.a(enumC0598jc);
        c0582fc.a(mb, mb2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            c0582fc.a((char) 236);
            c0582fc.a(2);
            c0582fc.f44374f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            c0582fc.a((char) 237);
            c0582fc.a(2);
            c0582fc.f44374f += 7;
        }
        while (c0582fc.h()) {
            if (iE >= 0 && iE < 6) {
                interfaceC0578ecArr[iE].a(c0582fc);
            }
            if (c0582fc.e() >= 0) {
                iE = c0582fc.e();
                c0582fc.i();
            }
        }
        int iA = c0582fc.a();
        c0582fc.k();
        int iA2 = c0582fc.g().a();
        if (iA < iA2 && iE != 0 && iE != 5 && iE != 4) {
            c0582fc.a((char) 254);
        }
        StringBuilder sbB = c0582fc.b();
        if (sbB.length() < iA2) {
            sbB.append((char) 129);
        }
        while (sbB.length() < iA2) {
            sbB.append(a((char) 129, sbB.length() + 1));
        }
        return c0582fc.b().toString();
    }

    static int a(CharSequence charSequence, int i7, int i8) {
        float[] fArr;
        char cCharAt;
        int i9 = 6;
        float f7 = 2.0f;
        if (i7 >= charSequence.length()) {
            return i8;
        }
        if (i8 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            float[] fArr2 = {1.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.25f};
            fArr2[i8] = 0.0f;
            fArr = fArr2;
        }
        int i10 = 0;
        while (true) {
            int i11 = i7 + i10;
            if (i11 == charSequence.length()) {
                byte[] bArr = new byte[i9];
                int[] iArr = new int[i9];
                int iA = a(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iA2 = a(bArr);
                if (com.huawei.hms.scankit.util.b.a(iArr, 0) && iArr[0] == iA) {
                    return 0;
                }
                if (iA2 == 1 && com.huawei.hms.scankit.util.b.a(bArr, 5) && bArr[5] > 0) {
                    return 5;
                }
                if (iA2 == 1 && com.huawei.hms.scankit.util.b.a(bArr, 4) && bArr[4] > 0) {
                    return 4;
                }
                if (iA2 == 1 && com.huawei.hms.scankit.util.b.a(bArr, 2) && bArr[2] > 0) {
                    return 2;
                }
                return (iA2 == 1 && com.huawei.hms.scankit.util.b.a(bArr, 3) && bArr[3] > 0) ? 3 : 1;
            }
            char cCharAt2 = charSequence.charAt(i11);
            i10++;
            if (b(cCharAt2)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (c(cCharAt2)) {
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f7;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + 1.0f;
            }
            if (1 < fArr.length) {
                if (d(cCharAt2)) {
                    fArr[1] = fArr[1] + 0.6666667f;
                } else if (c(cCharAt2)) {
                    fArr[1] = fArr[1] + 2.6666667f;
                } else {
                    fArr[1] = fArr[1] + 1.3333334f;
                }
            }
            if (2 < fArr.length) {
                if (f(cCharAt2)) {
                    fArr[2] = fArr[2] + 0.6666667f;
                } else if (c(cCharAt2)) {
                    fArr[2] = fArr[2] + 2.6666667f;
                } else {
                    fArr[2] = fArr[2] + 1.3333334f;
                }
            }
            if (3 < fArr.length) {
                if (g(cCharAt2)) {
                    fArr[3] = fArr[3] + 0.6666667f;
                } else if (c(cCharAt2)) {
                    fArr[3] = fArr[3] + 4.3333335f;
                } else {
                    fArr[3] = fArr[3] + 3.3333333f;
                }
            }
            if (4 < fArr.length) {
                if (e(cCharAt2)) {
                    fArr[4] = fArr[4] + 0.75f;
                } else if (c(cCharAt2)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
            }
            if (5 < fArr.length) {
                if (h(cCharAt2)) {
                    fArr[5] = fArr[5] + 4.0f;
                } else {
                    fArr[5] = fArr[5] + 1.0f;
                }
            }
            if (i10 >= 4) {
                int[] iArr2 = new int[i9];
                byte[] bArr2 = new byte[i9];
                a(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int iA3 = a(bArr2);
                int i12 = iArr2[0];
                int i13 = iArr2[5];
                if (i12 < i13 && i12 < iArr2[1] && i12 < iArr2[2] && i12 < iArr2[3] && i12 < iArr2[4]) {
                    return 0;
                }
                if (i13 < i12) {
                    return 5;
                }
                byte b7 = bArr2[1];
                byte b8 = bArr2[2];
                byte b9 = bArr2[3];
                byte b10 = bArr2[4];
                if (b7 + b8 + b9 + b10 == 0) {
                    return 5;
                }
                if (iA3 == 1 && b10 > 0) {
                    return 4;
                }
                if (iA3 == 1 && b8 > 0) {
                    return 2;
                }
                if (iA3 == 1 && b9 > 0) {
                    return 3;
                }
                int i14 = iArr2[1];
                if (i14 + 1 < i12 && i14 + 1 < i13 && i14 + 1 < iArr2[4] && i14 + 1 < iArr2[2]) {
                    int i15 = iArr2[3];
                    if (i14 < i15) {
                        return 1;
                    }
                    if (i14 == i15) {
                        int i16 = i7 + i10;
                        do {
                            i16++;
                            if (i16 >= charSequence.length()) {
                                break;
                            }
                            cCharAt = charSequence.charAt(i16);
                            if (i(cCharAt)) {
                                return 3;
                            }
                        } while (g(cCharAt));
                        return 1;
                    }
                }
            }
            i9 = 6;
            f7 = 2.0f;
        }
    }

    private static int a(float[] fArr, int[] iArr, int i7, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i8 = 0; i8 < 6; i8++) {
            int iCeil = (int) Math.ceil(fArr[i8]);
            iArr[i8] = iCeil;
            if (i7 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i7 = iCeil;
            }
            if (i7 == iCeil) {
                bArr[i8] = (byte) (bArr[i8] + 1);
            }
        }
        return i7;
    }

    private static int a(byte[] bArr) {
        int i7 = 0;
        for (int i8 = 0; i8 < 6; i8++) {
            i7 += bArr[i8];
        }
        return i7;
    }

    public static int a(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        int i8 = 0;
        if (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            while (b(cCharAt) && i7 < length) {
                i8++;
                i7++;
                if (i7 < length) {
                    cCharAt = charSequence.charAt(i7);
                }
            }
        }
        return i8;
    }

    static void a(char c7) {
        String hexString = Integer.toHexString(c7);
        throw new IllegalArgumentException("Illegal character: " + c7 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }
}
