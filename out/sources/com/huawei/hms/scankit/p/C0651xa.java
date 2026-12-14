package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0651xa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0620pa f44608a = new C0620pa();

    private static boolean a(int i7, int i8, int i9) {
        return i8 + (-2) <= i7 && i7 <= i9 + 2;
    }

    private static C0604la b(C0612na c0612na, C0612na c0612na2) throws C0546a {
        C0580fa c0580faA;
        if ((c0612na == null && c0612na2 == null) || (c0580faA = a(c0612na, c0612na2)) == null) {
            return null;
        }
        return new C0604la(c0580faA, C0588ha.a(a(c0612na), a(c0612na2)));
    }

    private static int c(int i7) {
        return 2 << i7;
    }

    public static C0550e a(C0654y c0654y, com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2, com.huawei.hms.scankit.aiscan.common.z zVar3, com.huawei.hms.scankit.aiscan.common.z zVar4, int i7, int i8, Map<EnumC0549d, ?> map) throws C0546a {
        C0588ha c0588ha = new C0588ha(c0654y, zVar, zVar2, zVar3, zVar4);
        C0612na c0612naA = null;
        C0612na c0612naA2 = null;
        boolean z6 = true;
        while (true) {
            C0588ha c0588ha2 = c0588ha;
            if (zVar != null) {
                c0612naA = a(c0654y, c0588ha2, zVar, true, i7, i8);
            }
            if (zVar3 != null) {
                c0612naA2 = a(c0654y, c0588ha2, zVar3, false, i7, i8);
            }
            C0604la c0604laB = b(c0612naA, c0612naA2);
            if (c0604laB == null) {
                throw C0546a.a();
            }
            c0588ha = c0604laB.d();
            if (!z6 || c0588ha == null || (c0588ha.f() >= c0588ha2.f() && c0588ha.d() <= c0588ha2.d())) {
                c0604laB.a(c0588ha2);
                int iA = c0604laB.a() + 1;
                c0604laB.a(0, c0612naA);
                c0604laB.a(iA, c0612naA2);
                a(c0604laB, c0612naA, c0588ha2, iA, c0654y, i7, i8);
                return a(c0604laB, map);
            }
            z6 = false;
        }
    }

    private static int b(int[] iArr) {
        int iMax = -1;
        for (int i7 : iArr) {
            iMax = Math.max(iMax, i7);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    /* JADX WARN: Code duplicated, block: B:31:0x002b A[EDGE_INSN: B:31:0x002b->B:19:0x002b BREAK  A[LOOP:0: B:7:0x000d->B:36:0x000d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x001c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0027 A[SYNTHETIC] */
    private static int[] b(C0654y c0654y, int i7, int i8, boolean z6, int i9, int i10) {
        int[] iArr = new int[8];
        int i11 = z6 ? 1 : -1;
        boolean z7 = z6;
        int i12 = 0;
        while (true) {
            if (!z6) {
                if (i9 < i7) {
                    break;
                }
                if (i12 < 8) {
                    break;
                    break;
                }
                if (c0654y.b(i9, i10) == z7) {
                    iArr[i12] = iArr[i12] + 1;
                    i9 += i11;
                } else {
                    i12++;
                    if (!z7) {
                    }
                }
            } else {
                if (i9 >= i8) {
                    break;
                }
                if (i12 < 8) {
                    break;
                }
                if (c0654y.b(i9, i10) == z7) {
                    iArr[i12] = iArr[i12] + 1;
                    i9 += i11;
                } else {
                    i12++;
                    z7 = !z7;
                }
            }
        }
        if (i12 != 8) {
            if (z6) {
                i7 = i8;
            }
            if (i9 != i7 || i12 != 7) {
                return null;
            }
        }
        return iArr;
    }

    private static int b(int i7) {
        return a(a(i7));
    }

    private static void a(C0604la c0604la, C0612na c0612na, C0588ha c0588ha, int i7, C0654y c0654y, int i8, int i9) {
        C0608ma c0612na2;
        int i10;
        int i11;
        int i12;
        int i13;
        C0608ma c0608ma;
        boolean z6 = c0612na != null;
        int i14 = i8;
        int i15 = i9;
        for (int i16 = 1; i16 <= i7; i16++) {
            int i17 = z6 ? i16 : i7 - i16;
            if (c0604la.a(i17) == null) {
                if (i17 != 0 && i17 != i7) {
                    c0612na2 = new C0608ma(c0588ha);
                } else {
                    c0612na2 = new C0612na(c0588ha, i17 == 0);
                }
                C0608ma c0608ma2 = c0612na2;
                c0604la.a(i17, c0608ma2);
                int i18 = -1;
                int i19 = i14;
                int iMax = i15;
                int iF = c0588ha.f();
                int i20 = -1;
                while (iF <= c0588ha.d()) {
                    int iA = a(c0604la, i17, iF, z6);
                    if (iA < 0 || iA > c0588ha.c()) {
                        if (i20 == i18) {
                            i11 = iF;
                            i12 = i19;
                            i13 = i18;
                            c0608ma = c0608ma2;
                        } else {
                            i10 = i20;
                        }
                        i19 = i12;
                        i10 = i20;
                        iF = i11 + 1;
                        c0608ma2 = c0608ma;
                        i20 = i10;
                        i18 = i13;
                    } else {
                        i10 = iA;
                    }
                    int i21 = iF;
                    int i22 = iMax;
                    int i23 = i19;
                    i13 = i18;
                    c0608ma = c0608ma2;
                    C0592ia c0592iaA = a(c0654y, c0588ha.e(), c0588ha.c(), z6, i10, i21, i23, i22);
                    i11 = i21;
                    if (c0592iaA != null) {
                        c0608ma.a(i11, c0592iaA);
                        int iMin = Math.min(i23, c0592iaA.f());
                        iMax = Math.max(i22, c0592iaA.f());
                        i19 = iMin;
                    } else {
                        iMax = i22;
                        i12 = i23;
                        i19 = i12;
                        i10 = i20;
                    }
                    iF = i11 + 1;
                    c0608ma2 = c0608ma;
                    i20 = i10;
                    i18 = i13;
                }
                i14 = i19;
                i15 = iMax;
            }
        }
    }

    private static C0588ha a(C0612na c0612na) throws C0546a {
        int[] iArrD;
        if (c0612na == null || (iArrD = c0612na.d()) == null) {
            return null;
        }
        int iB = b(iArrD);
        int i7 = 0;
        int i8 = 0;
        for (int i9 : iArrD) {
            i8 += iB - i9;
            if (i9 > 0) {
                break;
            }
        }
        C0592ia[] c0592iaArrB = c0612na.b();
        for (int i10 = 0; i8 > 0 && c0592iaArrB[i10] == null; i10++) {
            i8--;
        }
        for (int length = iArrD.length - 1; length >= 0; length--) {
            int i11 = iArrD[length];
            i7 += iB - i11;
            if (i11 > 0) {
                break;
            }
        }
        for (int length2 = c0592iaArrB.length - 1; i7 > 0 && c0592iaArrB[length2] == null; length2--) {
            i7--;
        }
        return c0612na.a().a(i8, i7, c0612na.e());
    }

    private static C0580fa a(C0612na c0612na, C0612na c0612na2) throws C0546a {
        C0580fa c0580faC;
        C0580fa c0580faC2;
        if (c0612na == null || (c0580faC = c0612na.c()) == null) {
            if (c0612na2 == null) {
                return null;
            }
            return c0612na2.c();
        }
        if (c0612na2 == null || (c0580faC2 = c0612na2.c()) == null || c0580faC.a() == c0580faC2.a() || c0580faC.b() == c0580faC2.b() || c0580faC.c() == c0580faC2.c()) {
            return c0580faC;
        }
        return null;
    }

    private static C0612na a(C0654y c0654y, C0588ha c0588ha, com.huawei.hms.scankit.aiscan.common.z zVar, boolean z6, int i7, int i8) {
        int iB;
        C0612na c0612na = new C0612na(c0588ha, z6);
        int i9 = 0;
        while (i9 < 2) {
            int i10 = i9 == 0 ? 1 : -1;
            int iB2 = (int) zVar.b();
            for (int iC = (int) zVar.c(); iC <= c0588ha.d() && iC >= c0588ha.f(); iC += i10) {
                C0592ia c0592iaA = a(c0654y, 0, c0654y.d(), z6, iB2, iC, i7, i8);
                if (c0592iaA != null) {
                    c0612na.a(iC, c0592iaA);
                    if (z6) {
                        iB = c0592iaA.d();
                    } else {
                        iB = c0592iaA.b();
                    }
                    iB2 = iB;
                }
            }
            i9++;
        }
        return c0612na;
    }

    private static void a(C0604la c0604la, C0584ga[][] c0584gaArr) throws C0546a {
        C0584ga c0584ga = c0584gaArr[0][1];
        int[] iArrA = c0584ga.a();
        int iA = (c0604la.a() * c0604la.c()) - c(c0604la.b());
        if (iArrA.length != 0) {
            if (iArrA[0] != iA) {
                c0584ga.a(iA);
            }
        } else {
            if (iA >= 1 && iA <= 928) {
                c0584ga.a(iA);
                return;
            }
            throw C0546a.a();
        }
    }

    private static C0550e a(C0604la c0604la, Map<EnumC0549d, ?> map) throws C0546a {
        C0584ga[][] c0584gaArrA = a(c0604la);
        a(c0604la, c0584gaArrA);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[c0604la.c() * c0604la.a()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i7 = 0; i7 < c0604la.c(); i7++) {
            int i8 = 0;
            while (i8 < c0604la.a()) {
                int i9 = i8 + 1;
                int[] iArrA = c0584gaArrA[i7][i9].a();
                int iA = (c0604la.a() * i7) + i8;
                if (iArrA.length == 0) {
                    arrayList.add(Integer.valueOf(iA));
                } else if (iArrA.length == 1) {
                    iArr[iA] = iArrA[0];
                } else {
                    arrayList3.add(Integer.valueOf(iA));
                    arrayList2.add(iArrA);
                }
                i8 = i9;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i10 = 0; i10 < size; i10++) {
            iArr2[i10] = (int[]) arrayList2.get(i10);
        }
        return a(c0604la.b(), iArr, C0635ta.a(arrayList), C0635ta.a(arrayList3), iArr2, map);
    }

    private static C0550e a(int i7, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4, Map<EnumC0549d, ?> map) throws C0546a {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i8 = 100;
        while (true) {
            int i9 = i8 - 1;
            if (i8 > 0) {
                for (int i10 = 0; i10 < length; i10++) {
                    iArr[iArr3[i10]] = iArr4[i10][iArr5[i10]];
                }
                try {
                    return a(iArr, i7, iArr2, map);
                } catch (C0546a unused) {
                    if (length == 0) {
                        throw C0546a.a();
                    }
                    for (int i11 = 0; i11 < length; i11++) {
                        int i12 = iArr5[i11];
                        if (i12 < iArr4[i11].length - 1) {
                            iArr5[i11] = i12 + 1;
                            break;
                        }
                        iArr5[i11] = 0;
                        if (i11 == length - 1) {
                            throw C0546a.a();
                        }
                    }
                    i8 = i9;
                }
            } else {
                throw C0546a.a();
            }
        }
    }

    private static C0584ga[][] a(C0604la c0604la) throws C0546a {
        int iC;
        C0584ga[][] c0584gaArr = (C0584ga[][]) Array.newInstance((Class<?>) C0584ga.class, c0604la.c(), c0604la.a() + 2);
        for (C0584ga[] c0584gaArr2 : c0584gaArr) {
            int i7 = 0;
            while (true) {
                if (i7 < c0584gaArr2.length) {
                    c0584gaArr2[i7] = new C0584ga();
                    i7++;
                }
            }
        }
        int i8 = 0;
        for (C0608ma c0608ma : c0604la.e()) {
            if (c0608ma != null) {
                for (C0592ia c0592ia : c0608ma.b()) {
                    if (c0592ia != null && (iC = c0592ia.c()) >= 0 && iC < c0584gaArr.length) {
                        c0584gaArr[iC][i8].a(c0592ia.e());
                    }
                }
            }
            i8++;
        }
        return c0584gaArr;
    }

    private static boolean a(C0604la c0604la, int i7) {
        return i7 >= 0 && i7 <= c0604la.a() + 1;
    }

    private static int a(C0604la c0604la, int i7, int i8, boolean z6) {
        int i9 = z6 ? 1 : -1;
        int i10 = i7 - i9;
        C0592ia c0592iaA = a(c0604la, i10) ? c0604la.a(i10).a(i8) : null;
        if (c0592iaA != null) {
            return z6 ? c0592iaA.b() : c0592iaA.d();
        }
        C0592ia c0592iaB = c0604la.a(i7).b(i8);
        if (c0592iaB != null) {
            return z6 ? c0592iaB.d() : c0592iaB.b();
        }
        if (a(c0604la, i10)) {
            c0592iaB = c0604la.a(i10).b(i8);
        }
        if (c0592iaB != null) {
            return z6 ? c0592iaB.b() : c0592iaB.d();
        }
        int i11 = 0;
        while (true) {
            i7 -= i9;
            if (!a(c0604la, i7)) {
                return z6 ? c0604la.d().e() : c0604la.d().c();
            }
            for (C0592ia c0592ia : c0604la.a(i7).b()) {
                if (c0592ia != null) {
                    return (z6 ? c0592ia.b() : c0592ia.d()) + (i9 * i11 * (c0592ia.b() - c0592ia.d()));
                }
            }
            i11++;
        }
    }

    private static C0592ia a(C0654y c0654y, int i7, int i8, boolean z6, int i9, int i10, int i11, int i12) {
        int i13;
        int iA;
        int iA2;
        int iA3 = a(c0654y, i7, i8, z6, i9, i10);
        int[] iArrB = b(c0654y, i7, i8, z6, iA3, i10);
        if (iArrB == null) {
            return null;
        }
        int iA4 = com.huawei.hms.scankit.aiscan.common.n.a(iArrB);
        if (z6) {
            i13 = iA3 + iA4;
        } else {
            for (int i14 = 0; i14 < iArrB.length / 2; i14++) {
                int i15 = iArrB[i14];
                iArrB[i14] = iArrB[(iArrB.length - 1) - i14];
                iArrB[(iArrB.length - 1) - i14] = i15;
            }
            iA3 -= iA4;
            i13 = iA3;
        }
        if (a(iA4, i11, i12) && (iA2 = C0635ta.a((iA = C0631sa.a(iArrB)))) != -1) {
            return new C0592ia(iA3, i13, b(iA), iA2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0011  */
    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[LOOP:1: B:8:0x000a->B:17:0x0020, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0022 A[EDGE_INSN: B:24:0x0022->B:18:0x0022 BREAK  A[LOOP:1: B:8:0x000a->B:17:0x0020], SYNTHETIC] */
    private static int a(C0654y c0654y, int i7, int i8, boolean z6, int i9, int i10) {
        int i11 = z6 ? -1 : 1;
        int i12 = i9;
        for (int i13 = 0; i13 < 2; i13++) {
            while (true) {
                if (!z6) {
                    if (i12 >= i8) {
                        break;
                    }
                    if (z6 == c0654y.b(i12, i10)) {
                        break;
                        break;
                    }
                    if (Math.abs(i9 - i12) > 2) {
                        return i9;
                    }
                    i12 += i11;
                } else {
                    if (i12 < i7) {
                        break;
                    }
                    if (z6 == c0654y.b(i12, i10)) {
                        break;
                    }
                    if (Math.abs(i9 - i12) > 2) {
                        return i9;
                    }
                    i12 += i11;
                }
            }
            i11 = -i11;
            z6 = !z6;
        }
        return i12;
    }

    private static C0550e a(int[] iArr, int i7, int[] iArr2, Map<EnumC0549d, ?> map) throws C0546a {
        if (iArr.length != 0) {
            int i8 = 1 << (i7 + 1);
            int iA = a(iArr, iArr2, i8);
            a(iArr, i8);
            C0550e c0550eA = C0600ka.a(iArr, String.valueOf(i7), map);
            c0550eA.b(Integer.valueOf(iA));
            c0550eA.a(Integer.valueOf(iArr2.length));
            return c0550eA;
        }
        throw C0546a.a();
    }

    private static int a(int[] iArr, int[] iArr2, int i7) throws C0546a {
        if ((iArr2 == null || iArr2.length <= (i7 / 2) + 3) && i7 >= 0 && i7 <= 512) {
            return f44608a.a(iArr, i7, iArr2);
        }
        throw C0546a.a();
    }

    private static void a(int[] iArr, int i7) throws C0546a {
        if (iArr.length >= 4) {
            int i8 = iArr[0];
            if (i8 > iArr.length) {
                throw C0546a.a();
            }
            if (i8 == 0) {
                if (i7 < iArr.length) {
                    iArr[0] = iArr.length - i7;
                    return;
                }
                throw C0546a.a();
            }
            return;
        }
        throw C0546a.a();
    }

    private static int[] a(int i7) {
        int[] iArr = new int[8];
        int i8 = 0;
        int i9 = 7;
        while (true) {
            int i10 = i7 & 1;
            if (i10 != i8) {
                i9--;
                if (i9 < 0) {
                    return iArr;
                }
                i8 = i10;
            }
            iArr[i9] = iArr[i9] + 1;
            i7 >>= 1;
        }
    }

    private static int a(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }
}
