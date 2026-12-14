package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0616oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44514a = {0, 4, 1, 5};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f44515b = {6, 2, 7, 3};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f44516c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f44517d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f44518e = false;

    public static C0639ua a(C0646w c0646w, Map<EnumC0549d, ?> map, boolean z6) throws C0546a {
        C0654y c0654yB = c0646w.b();
        a(false);
        List<com.huawei.hms.scankit.aiscan.common.z[]> listA = a(z6, c0654yB);
        if (listA.isEmpty()) {
            c0654yB = c0654yB.m1771clone();
            c0654yB.e();
            listA = a(z6, c0654yB);
            a(true);
        }
        return new C0639ua(c0654yB, listA);
    }

    private static List<com.huawei.hms.scankit.aiscan.common.z[]> a(boolean z6, C0654y c0654y) {
        int iB;
        float fC;
        ArrayList<com.huawei.hms.scankit.aiscan.common.z[]> arrayList = new ArrayList();
        int iMax = 0;
        int i7 = 0;
        loop0: while (true) {
            int i8 = i7;
            while (iMax < c0654y.b()) {
                com.huawei.hms.scankit.aiscan.common.z[] zVarArrA = a(c0654y, iMax, i7);
                if (zVarArrA[0] == null && zVarArrA[3] == null) {
                    if (i8 == 0) {
                        break;
                    }
                    for (com.huawei.hms.scankit.aiscan.common.z[] zVarArr : arrayList) {
                        com.huawei.hms.scankit.aiscan.common.z zVar = zVarArr[1];
                        if (zVar != null) {
                            iMax = (int) Math.max(iMax, zVar.c());
                        }
                        com.huawei.hms.scankit.aiscan.common.z zVar2 = zVarArr[3];
                        if (zVar2 != null) {
                            iMax = Math.max(iMax, (int) zVar2.c());
                        }
                    }
                    iMax += 5;
                    i7 = 0;
                } else {
                    arrayList.add(zVarArrA);
                    if (!z6) {
                        break loop0;
                    }
                    com.huawei.hms.scankit.aiscan.common.z zVar3 = zVarArrA[2];
                    if (zVar3 != null) {
                        iB = (int) zVar3.b();
                        fC = zVarArrA[2].c();
                    } else {
                        iB = (int) zVarArrA[4].b();
                        fC = zVarArrA[4].c();
                    }
                    iMax = (int) fC;
                    i7 = iB;
                    i8 = 1;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    private static com.huawei.hms.scankit.aiscan.common.z[] a(C0654y c0654y, int i7, int i8) {
        int iB = c0654y.b();
        int iD = c0654y.d();
        com.huawei.hms.scankit.aiscan.common.z[] zVarArr = new com.huawei.hms.scankit.aiscan.common.z[8];
        a(zVarArr, a(c0654y, iB, iD, i7, i8, f44516c), f44514a);
        com.huawei.hms.scankit.aiscan.common.z zVar = zVarArr[4];
        if (zVar != null) {
            i8 = (int) zVar.b();
            i7 = (int) zVarArr[4].c();
        }
        a(zVarArr, a(c0654y, iB, iD, i7, i8, f44517d), f44515b);
        return zVarArr;
    }

    private static void a(com.huawei.hms.scankit.aiscan.common.z[] zVarArr, com.huawei.hms.scankit.aiscan.common.z[] zVarArr2, int[] iArr) {
        for (int i7 = 0; i7 < iArr.length; i7++) {
            zVarArr[iArr[i7]] = zVarArr2[i7];
        }
    }

    private static com.huawei.hms.scankit.aiscan.common.z[] a(C0654y c0654y, int i7, int i8, int i9, int i10, int[] iArr) {
        boolean z6;
        int i11;
        com.huawei.hms.scankit.aiscan.common.z[] zVarArr = new com.huawei.hms.scankit.aiscan.common.z[4];
        int[] iArr2 = new int[iArr.length];
        int i12 = i9;
        while (true) {
            if (i12 >= i7) {
                z6 = false;
                break;
            }
            int[] iArrA = a(c0654y, i10, i12, i8, false, iArr, iArr2);
            if (iArrA != null) {
                int i13 = i12;
                int[] iArr3 = iArrA;
                while (i13 > 0) {
                    int i14 = i13 - 1;
                    int[] iArrA2 = a(c0654y, i10, i14, i8, false, iArr, iArr2);
                    if (iArrA2 == null) {
                        break;
                    }
                    iArr3 = iArrA2;
                    i13 = i14;
                }
                float f7 = i13;
                zVarArr[0] = new com.huawei.hms.scankit.aiscan.common.z(iArr3[0], f7);
                zVarArr[1] = new com.huawei.hms.scankit.aiscan.common.z(iArr3[1], f7);
                z6 = true;
                i12 = i13;
                break;
            }
            i12 += 5;
        }
        int i15 = i12 + 1;
        if (z6) {
            int[] iArr4 = {(int) zVarArr[0].b(), (int) zVarArr[1].b()};
            int i16 = i15;
            int i17 = 0;
            while (true) {
                if (i16 >= i7) {
                    i11 = i17;
                    break;
                }
                int i18 = i17;
                int[] iArrA3 = a(c0654y, iArr4[0], i16, i8, false, iArr, iArr2);
                if (iArrA3 == null || Math.abs(iArr4[0] - iArrA3[0]) >= 5 || Math.abs(iArr4[1] - iArrA3[1]) >= 5) {
                    i11 = i18;
                    if (i11 > 25) {
                        break;
                    }
                    i17 = i11 + 1;
                } else {
                    iArr4 = iArrA3;
                    i17 = 0;
                }
                i16++;
            }
            i15 = i16 - (i11 + 1);
            float f8 = i15;
            zVarArr[2] = new com.huawei.hms.scankit.aiscan.common.z(iArr4[0], f8);
            zVarArr[3] = new com.huawei.hms.scankit.aiscan.common.z(iArr4[1], f8);
        }
        if (i15 - i12 < 10) {
            Arrays.fill(zVarArr, (Object) null);
        }
        return zVarArr;
    }

    private static int[] a(C0654y c0654y, int i7, int i8, int i9, boolean z6, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i10 = 0;
        while (c0654y.b(i7, i8) && i7 > 0) {
            int i11 = i10 + 1;
            if (i10 >= 3) {
                break;
            }
            i7--;
            i10 = i11;
        }
        int length = iArr.length;
        boolean z7 = z6;
        int i12 = 0;
        int i13 = i7;
        while (i7 < i9) {
            if (c0654y.b(i7, i8) != z7) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else {
                    if (a(iArr2, iArr, 0.8f) < 0.42f) {
                        return new int[]{i13, i7};
                    }
                    i13 += iArr2[0] + iArr2[1];
                    int i14 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i14);
                    iArr2[i14] = 0;
                    iArr2[i12] = 0;
                    i12--;
                }
                iArr2[i12] = 1;
                z7 = !z7;
            }
            i7++;
        }
        if (i12 != length - 1 || a(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i13, i7 - 1};
    }

    private static float a(int[] iArr, int[] iArr2, float f7) {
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

    public static void a(boolean z6) {
        f44518e = z6;
    }

    public static boolean a() {
        return f44518e;
    }
}
