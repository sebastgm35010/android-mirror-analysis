package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Y implements com.huawei.hms.scankit.aiscan.common.t {
    private com.huawei.hms.scankit.aiscan.common.x b(C0646w c0646w, Map<EnumC0549d, ?> map) throws C0546a {
        int iE = c0646w.e();
        int iC = c0646w.c();
        C0650x c0650x = new C0650x(iE);
        int iMax = Math.max(1, iC >> 5);
        int iIntValue = iC / 2;
        if (map != null) {
            EnumC0549d enumC0549d = EnumC0549d.f43718d;
            if (map.containsKey(enumC0549d)) {
                iIntValue += (((Integer) map.get(enumC0549d)).intValue() * iMax) / 3;
            }
        }
        int i7 = iIntValue;
        int i8 = 0;
        while (i8 < 15) {
            int i9 = i8 + 1;
            int i10 = i9 / 2;
            if ((i8 & 1) != 0) {
                i10 = -i10;
            }
            int i11 = i7 + (i10 * iMax);
            if (i11 < 0 || i11 >= iC) {
                break;
            }
            com.huawei.hms.scankit.aiscan.common.x xVarA = a(c0646w, c0650x, map, i11, iE);
            if (xVarA != null && xVarA.i() != null) {
                return xVarA;
            }
            i8 = i9;
        }
        throw C0546a.a();
    }

    public abstract com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a;

    @Override // com.huawei.hms.scankit.aiscan.common.t
    public com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, Map<EnumC0549d, ?> map) throws C0546a {
        return b(c0646w, map);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0033  */
    /* JADX WARN: Code duplicated, block: B:23:0x0035  */
    /* JADX WARN: Code duplicated, block: B:40:0x0048 A[SYNTHETIC] */
    private com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, C0650x c0650x, Map<EnumC0549d, ?> map, int i7, int i8) throws C0546a {
        int i9;
        com.huawei.hms.scankit.aiscan.common.x xVarA;
        int i10 = 0;
        while (true) {
            int i11 = 3;
            if (i10 >= 3) {
                return null;
            }
            if (i10 == 0) {
                try {
                    c0650x = c0646w.a(i7, c0650x);
                    if (a(c0650x.c())) {
                        if (_a.f44292c) {
                            i9 = i11;
                        } else {
                            i9 = 1;
                        }
                        xVarA = a(c0650x, i9, map, i7, i8);
                        if (xVarA != null && xVarA.i() != null) {
                            return xVarA;
                        }
                    } else {
                        continue;
                    }
                } catch (C0546a unused) {
                    continue;
                }
            } else {
                if (i10 == 1) {
                    c0650x = c0646w.b().a(i7, c0650x);
                    i11 = 1;
                } else if (i10 == 2) {
                    if (_a.f44305p) {
                        c0650x = c0646w.a(i7, 1);
                    } else {
                        continue;
                    }
                }
                if (a(c0650x.c())) {
                    if (_a.f44292c) {
                        i9 = 1;
                    } else {
                        i9 = i11;
                    }
                    xVarA = a(c0650x, i9, map, i7, i8);
                    if (xVarA != null) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            i10++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    private com.huawei.hms.scankit.aiscan.common.x a(C0650x c0650x, int i7, Map<EnumC0549d, ?> map, int i8, int i9) {
        com.huawei.hms.scankit.aiscan.common.z[] zVarArrH;
        Map<EnumC0549d, ?> map2 = map;
        for (int i10 = 0; i10 < i7; i10++) {
            if (i10 == 0) {
                c0650x.b();
            }
            if (i10 == 1) {
                c0650x.h();
            }
            if (i10 == 2) {
                c0650x.f();
                c0650x.i();
            }
            int i11 = 0;
            for (int i12 = 2; i11 < i12; i12 = 2) {
                if (i11 == 1) {
                    c0650x.g();
                    if (map2 != null) {
                        EnumC0549d enumC0549d = EnumC0549d.f43722h;
                        if (map2.containsKey(enumC0549d)) {
                            EnumMap enumMap = new EnumMap(EnumC0549d.class);
                            enumMap.putAll(map2);
                            enumMap.remove(enumC0549d);
                            map2 = enumMap;
                        }
                    }
                }
                try {
                    com.huawei.hms.scankit.aiscan.common.x xVarA = a(i8, c0650x, map2);
                    if (i11 == 1 && (zVarArrH = xVarA.h()) != null) {
                        float f7 = i9;
                        zVarArrH[0] = new com.huawei.hms.scankit.aiscan.common.z((f7 - zVarArrH[0].b()) - 1.0f, zVarArrH[0].c());
                        zVarArrH[1] = new com.huawei.hms.scankit.aiscan.common.z((f7 - zVarArrH[1].b()) - 1.0f, zVarArrH[1].c());
                    }
                    if (a(xVarA, i9)) {
                        return xVarA;
                    }
                    i11++;
                } catch (C0546a unused) {
                    if (i11 == 1) {
                        c0650x.g();
                    }
                }
            }
        }
        return null;
    }

    private static boolean a(int[] iArr) {
        int iBitCount = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < iArr.length && iBitCount < 20; i8++) {
            int i9 = iArr[i8];
            iBitCount += Integer.bitCount((i7 | (i9 << 1)) ^ i9);
            i7 = (iArr[i8] >> 31) & 1;
        }
        return iBitCount >= 20;
    }

    private static boolean a(com.huawei.hms.scankit.aiscan.common.x xVar, int i7) {
        com.huawei.hms.scankit.aiscan.common.z[] zVarArrH = xVar.h();
        return Math.abs(((double) zVarArrH[1].b()) - ((double) zVarArrH[0].b())) / ((double) i7) > 0.4d;
    }

    protected static void a(C0650x c0650x, int i7, int[] iArr) throws C0546a {
        int length = iArr.length;
        Arrays.fill(iArr, 0, length, 0);
        int iD = c0650x.d();
        if (i7 < iD) {
            boolean z6 = !c0650x.a(i7);
            int i8 = 0;
            while (i7 < iD) {
                if (c0650x.a(i7) == z6) {
                    i8++;
                    if (i8 == length) {
                        break;
                    }
                    if (i8 >= 0 && i8 < iArr.length) {
                        iArr[i8] = 1;
                        z6 = !z6;
                    } else {
                        throw C0546a.a();
                    }
                } else if (i8 >= 0 && i8 < iArr.length) {
                    iArr[i8] = iArr[i8] + 1;
                } else {
                    throw C0546a.a();
                }
                i7++;
            }
            if (i8 != length) {
                if (i8 != length - 1 || i7 != iD) {
                    throw C0546a.a();
                }
                return;
            }
            return;
        }
        throw C0546a.a();
    }

    protected static float a(int[] iArr, int[] iArr2, float f7) {
        int length = iArr.length;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            i7 += iArr[i9];
            i8 += iArr2[i9];
        }
        if (i7 < i8) {
            return Float.POSITIVE_INFINITY;
        }
        float f8 = i7;
        float f9 = f8 / i8;
        float f10 = f7 * f9;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            float f12 = iArr2[i10] * f9;
            float f13 = i11;
            float f14 = f13 > f12 ? f13 - f12 : f12 - f13;
            if (f14 > f10) {
                return Float.POSITIVE_INFINITY;
            }
            f11 += f14;
        }
        return f11 / f8;
    }
}
