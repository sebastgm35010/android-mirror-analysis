package com.google.android.libraries.geo.mapcore.api.model;

import com.google.android.libraries.navigation.internal.ace.jd;
import com.google.common.base.Ascii;
import com.google.maps.android.BuildConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static int a(com.google.android.libraries.navigation.internal.adh.x xVar) {
        com.google.android.libraries.navigation.internal.adh.s it = xVar.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            if (it.a() >= 0) {
                i7++;
            }
        }
        return i7;
    }

    public static int b(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, int i8, int[] iArr, int i9) throws IOException {
        int i10;
        if (i7 == 0) {
            throw null;
        }
        int i11 = i7 - 1;
        int i12 = 0;
        if (i11 == 1) {
            com.google.android.libraries.navigation.internal.adh.ac acVarK = xVar.k();
            while (!acVarK.C()) {
                iArr[i9 + i12] = acVarK.l();
                i12++;
            }
            return i12;
        }
        if (i11 == 2) {
            com.google.android.libraries.navigation.internal.yq.s sVar = new com.google.android.libraries.navigation.internal.yq.s(xVar.l());
            while (sVar.available() > 0 && (i10 = i9 + i12) < iArr.length) {
                iArr[i10] = sVar.readShort();
                i12++;
            }
            return i12;
        }
        if (i11 != 3) {
            throw new IOException("Unknown vertex encoding :".concat(String.valueOf(i7 != 0 ? jd.toString$ar$edu$6cec161_0(i7) : BuildConfig.TRAVIS)));
        }
        if (i8 != 3) {
            return d(xVar, iArr, i9);
        }
        com.google.android.libraries.navigation.internal.adh.ac acVarK2 = xVar.k();
        int iL = 0;
        int iL2 = 0;
        int iL3 = 0;
        while (!acVarK2.C()) {
            iL += acVarK2.l();
            iL2 += acVarK2.l();
            iL3 += acVarK2.l();
            int i13 = i9 + i12;
            iArr[i13] = iL;
            iArr[i13 + 1] = iL2;
            iArr[i13 + 2] = iL3;
            i12 += 3;
        }
        return i12;
    }

    public static int[] c(com.google.android.libraries.navigation.internal.adh.x xVar, int i7, int i8, int i9) throws IOException {
        if (i9 <= 0) {
            int i10 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            if (i10 == 1) {
                i9 = a(xVar);
            } else if (i10 != 2) {
                if (i10 != 3) {
                    throw new IOException("Unknown vertex encoding :".concat(String.valueOf(i7 != 0 ? jd.toString$ar$edu$6cec161_0(i7) : BuildConfig.TRAVIS)));
                }
                i9 = a(xVar);
            } else {
                i9 = xVar.d() / 2;
            }
        }
        int[] iArr = new int[i9];
        b(xVar, i7, i8, iArr, 0);
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019 A[PHI: r7 r8
  0x0019: PHI (r7v11 int) = (r7v1 int), (r7v3 int) binds: [B:9:0x0017, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x0019: PHI (r8v10 int) = (r8v0 int), (r8v4 int) binds: [B:9:0x0017, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[PHI: r8 r9
  0x005d: PHI (r8v3 int) = (r8v2 int), (r8v5 int) binds: [B:12:0x0028, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x005d: PHI (r9v1 int) = (r9v0 int), (r9v3 int) binds: [B:12:0x0028, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    private static int d(com.google.android.libraries.navigation.internal.adh.x xVar, int[] iArr, int i7) throws IOException {
        int i8;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = true;
        while (i9 < xVar.d() && (i8 = i7 + i10) < iArr.length) {
            int i13 = i9 + 1;
            try {
                int iA = xVar.a(i9);
                if (iA >= 0) {
                    i9 = i13;
                } else {
                    int i14 = i9 + 2;
                    byte bA = xVar.a(i13);
                    iA = (iA & 127) | ((bA & Ascii.DEL) << 7);
                    if (bA < 0) {
                        i13 = i9 + 3;
                        byte bA2 = xVar.a(i14);
                        iA |= (bA2 & Ascii.DEL) << 14;
                        if (bA2 < 0) {
                            i14 = i9 + 4;
                            byte bA3 = xVar.a(i13);
                            iA |= (bA3 & Ascii.DEL) << 21;
                            if (bA3 < 0) {
                                i9 += 5;
                                byte bA4 = xVar.a(i14);
                                iA |= (bA4 & Ascii.DEL) << 28;
                                while (bA4 < 0) {
                                    int i15 = i9 + 1;
                                    bA4 = xVar.a(i9);
                                    i9 = i15;
                                }
                            } else {
                                i9 = i14;
                            }
                        } else {
                            i9 = i13;
                        }
                    } else {
                        i9 = i14;
                    }
                }
                int i16 = (iA >>> 1) ^ (-(iA & 1));
                if (z6) {
                    i11 += i16;
                    iArr[i8] = i11;
                } else {
                    i12 += i16;
                    iArr[i8] = i12;
                }
                z6 = !z6;
                i10++;
            } catch (ArrayIndexOutOfBoundsException e7) {
                throw new IOException("Invalid vertex data", e7);
            }
        }
        if (z6) {
            return i10;
        }
        throw new IOException("Odd number of vertices");
    }
}
