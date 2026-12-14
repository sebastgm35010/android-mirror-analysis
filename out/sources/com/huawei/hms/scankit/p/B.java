package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public final class B extends A {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f43969f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f43970g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f43971h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f43972i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f43973j = 24;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C0654y f43974k;

    static {
        int i7 = 1 << f43969f;
        f43970g = i7;
        f43971h = i7 - 1;
        f43972i = i7 * 5;
    }

    public B(com.huawei.hms.scankit.aiscan.common.m mVar) {
        super(mVar);
        a(_a.f44299j);
    }

    private static int a(int i7, int i8, int i9) {
        if (i7 < i8) {
            return i8;
        }
        return i7 > i9 ? i9 : i7;
    }

    private void a(boolean z6) {
        if (z6) {
            f43969f = 2;
            int i7 = 1 << 2;
            f43970g = i7;
            f43971h = i7 - 1;
            f43972i = i7 * 5;
            return;
        }
        f43969f = 3;
        int i8 = 1 << 3;
        f43970g = i8;
        f43971h = i8 - 1;
        f43972i = i8 * 5;
    }

    @Override // com.huawei.hms.scankit.p.A, com.huawei.hms.scankit.p.AbstractC0642v
    public C0654y a() throws C0546a {
        C0654y c0654y = this.f43974k;
        if (c0654y != null) {
            return c0654y;
        }
        com.huawei.hms.scankit.aiscan.common.m mVarC = c();
        int iC = mVarC.c();
        int iA = mVarC.a();
        int i7 = f43972i;
        if (iC >= i7 && iA >= i7) {
            byte[] bArrB = mVarC.b();
            int i8 = f43969f;
            int i9 = iC >> i8;
            int i10 = f43971h;
            if ((iC & i10) != 0) {
                i9++;
            }
            int i11 = iA >> i8;
            if ((i10 & iA) != 0) {
                i11++;
            }
            int i12 = i11;
            this.f43974k = a(bArrB, i9, i12, iC, iA, a(bArrB, i9, i12, iC, iA));
        } else {
            this.f43974k = super.a();
        }
        return this.f43974k;
    }

    @Override // com.huawei.hms.scankit.p.A, com.huawei.hms.scankit.p.AbstractC0642v
    public AbstractC0642v a(com.huawei.hms.scankit.aiscan.common.m mVar) {
        return new B(mVar);
    }

    private static C0654y a(byte[] bArr, int i7, int i8, int i9, int i10, int[][] iArr) {
        int i11;
        int i12;
        int i13;
        int[] iArr2 = new int[i7 * i8];
        for (int i14 = 0; i14 < i8; i14++) {
            int iA = a(i14, 2, i8 - 3);
            for (int i15 = 0; i15 < i7; i15++) {
                int iA2 = a(i15, 2, i7 - 3);
                int[] iArr3 = iArr[iA + 2];
                int i16 = iA2 + 2;
                int i17 = iArr3[i16];
                if (iA == 2 && iA2 == 2) {
                    i13 = 0;
                    i12 = 0;
                } else {
                    if (iA == 2) {
                        i11 = 0;
                        i12 = iArr3[iA2 - 3];
                        i13 = 0;
                    } else if (iA2 == 2) {
                        i13 = iArr[iA - 3][i16];
                        i12 = 0;
                    } else {
                        int[] iArr4 = iArr[iA - 3];
                        int i18 = iA2 - 3;
                        i11 = iArr4[i18];
                        int i19 = iArr4[i16];
                        i12 = iArr3[i18];
                        i13 = i19;
                    }
                    iArr2[(i14 * i7) + i15] = (((i17 + i11) - i13) - i12) / 25;
                }
                i11 = i12;
                iArr2[(i14 * i7) + i15] = (((i17 + i11) - i13) - i12) / 25;
            }
        }
        return new C0654y(i9, i10, (i9 + 31) / 32, a(bArr, iArr2, i7, i8, i9, i10));
    }

    private static int[] a(byte[] bArr, int[] iArr, int i7, int i8, int i9, int i10) {
        int i11;
        int i12 = (i9 + 31) / 32;
        int i13 = i12 * i10;
        int[] iArr2 = new int[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            iArr2[i14] = 0;
        }
        int i15 = f43970g;
        for (int i16 = 0; i16 < i10; i16++) {
            int i17 = i16 / i15;
            for (int i18 = 0; i18 < i9; i18++) {
                if ((bArr[(i16 * i9) + i18] & 255) <= iArr[(i17 * i7) + (i18 / i15)] && (i11 = (i16 * i12) + (i18 / 32)) < i13) {
                    iArr2[i11] = iArr2[i11] | (1 << (i18 & 31));
                }
            }
        }
        return iArr2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0070 A[PHI: r14
  0x0070: PHI (r14v2 int) = (r14v1 int), (r14v3 int), (r14v3 int), (r14v3 int) binds: [B:13:0x0050, B:15:0x0054, B:16:0x0056, B:18:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    private static int[][] a(byte[] bArr, int i7, int i8, int i9, int i10) {
        int i11;
        int i12 = f43970g;
        int i13 = i10 - i12;
        int i14 = i9 - i12;
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, i8, i7);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, i8, i7);
        int i15 = 0;
        int i16 = 0;
        while (i16 < i8) {
            int i17 = i16 << f43969f;
            if (i17 > i13) {
                i17 = i13;
            }
            int i18 = i15;
            int i19 = i18;
            while (i18 < i7) {
                int i20 = i18 << f43969f;
                if (i20 > i14) {
                    i20 = i14;
                }
                int[] iArrA = a(i20, i17, i9, bArr);
                int i21 = iArrA[i15];
                int i22 = iArrA[1];
                int i23 = iArrA[2];
                int i24 = i21 >> (f43969f * 2);
                if (i23 - i22 <= f43973j) {
                    i24 = i22 / 2;
                    if (i16 <= 0 || i18 <= 0) {
                        i11 = i24;
                    } else {
                        int[] iArr3 = iArr2[i16 - 1];
                        int i25 = i18 - 1;
                        i11 = ((iArr3[i18] + (iArr2[i16][i25] * 2)) + iArr3[i25]) / 4;
                        if (i22 >= i11) {
                            i11 = i24;
                        }
                    }
                } else {
                    i11 = i24;
                }
                i19 += i11;
                iArr2[i16][i18] = i11;
                if (i16 == 0 && i18 == 0) {
                    iArr[i16][i18] = i11;
                } else if (i16 == 0) {
                    iArr[i16][i18] = i19;
                } else {
                    iArr[i16][i18] = iArr[i16 - 1][i18] + i19;
                }
                i18++;
                i15 = 0;
            }
            i16++;
            i15 = 0;
        }
        return iArr;
    }

    private static int[] a(int i7, int i8, int i9, byte[] bArr) {
        int i10 = (i8 * i9) + i7;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 255;
        while (i11 < f43970g) {
            for (int i15 = 0; i15 < f43970g; i15++) {
                int i16 = bArr[i10 + i15] & 255;
                i12 += i16;
                if (i16 < i14) {
                    i14 = i16;
                }
                if (i16 > i13) {
                    i13 = i16;
                }
            }
            if (i13 - i14 > f43973j) {
                while (true) {
                    i11++;
                    i10 += i9;
                    if (i11 < f43970g) {
                        for (int i17 = 0; i17 < f43970g; i17++) {
                            i12 += bArr[i10 + i17] & 255;
                        }
                    }
                }
            }
            i11++;
            i10 += i9;
        }
        return new int[]{i12, i14, i13};
    }
}
