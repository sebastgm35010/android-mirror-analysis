package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class V extends Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44240a = {6, 8, 10, 12, 14};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f44241b = {1, 1, 1, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[][] f44242c = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[][] f44243d = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44244e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f44245f = -1;

    private int[] b(C0650x c0650x) throws C0546a {
        int iC = c(c0650x);
        while (true) {
            int[] iArrC = c(c0650x, iC, f44241b);
            int i7 = iArrC[1];
            int i8 = iArrC[0];
            this.f44244e = (i7 - i8) / 4;
            if (a(c0650x, i8)) {
                return iArrC;
            }
            iC = iArrC[2];
        }
    }

    private static int c(C0650x c0650x) throws C0546a {
        int iD = c0650x.d();
        int iB = c0650x.b(0);
        if (iB != iD) {
            return iB;
        }
        throw C0546a.a();
    }

    @Override // com.huawei.hms.scankit.p.Y
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        boolean z6;
        int[] iArrB = b(c0650x);
        int[] iArrA = a(c0650x);
        StringBuilder sb = new StringBuilder(20);
        a(c0650x, iArrB[1], iArrA[0], sb);
        String string = sb.toString();
        int[] iArr = f44240a;
        int length = string.length();
        int length2 = iArr.length;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i8 >= length2) {
                z6 = false;
                break;
            }
            int i10 = iArr[i8];
            if (length == i10) {
                z6 = true;
                break;
            }
            if (i10 > i9) {
                i9 = i10;
            }
            i8++;
        }
        if ((z6 || length <= i9) && !z6) {
            throw C0546a.a();
        }
        float f7 = i7;
        return new com.huawei.hms.scankit.aiscan.common.x(string, null, new com.huawei.hms.scankit.aiscan.common.z[]{new com.huawei.hms.scankit.aiscan.common.z(iArrB[0], f7), new com.huawei.hms.scankit.aiscan.common.z(iArrA[1], f7)}, BarcodeFormat.ITF);
    }

    private int[] c(C0650x c0650x, int i7, int[] iArr) throws C0546a {
        char c7;
        int i8;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iD = c0650x.d();
        char c8 = 0;
        int i9 = i7;
        int i10 = i9;
        boolean z6 = false;
        int i11 = 0;
        while (i9 < iD) {
            if (c0650x.a(i9) == z6) {
                if (i11 == length - 1) {
                    int[] iArr3 = (int[]) iArr2.clone();
                    Arrays.sort(iArr3);
                    int i12 = iArr3[c8];
                    double d7 = ((double) (iArr3[1] + i12)) * 0.5d;
                    int i13 = iArr3[2];
                    int i14 = iArr3[3];
                    int i15 = i9;
                    if ((((double) (i13 + i14)) * 0.5d) / d7 < 4.0d && (((double) i14) * 1.0d) / ((double) i12) <= 3.0d) {
                        int[] iArr4 = new int[10];
                        Y.a(c0650x, i15, iArr4);
                        this.f44245f = -1;
                        for (int i16 = 0; i16 < 10; i16++) {
                            int i17 = iArr4[i16];
                            if (i17 > this.f44245f) {
                                this.f44245f = i17;
                            }
                        }
                        return new int[]{i10, i15, iArr2[0] + i10 + iArr2[1]};
                    }
                    i8 = i15;
                    c7 = 0;
                    i10 += iArr2[0] + iArr2[1];
                    int i18 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i18);
                    iArr2[i18] = 0;
                    iArr2[i11] = 0;
                    i11--;
                } else {
                    int i19 = i9;
                    c7 = c8;
                    i8 = i19;
                    i11++;
                }
                iArr2[i11] = 1;
                z6 = !z6;
            } else if (i11 >= 0 && i11 < length) {
                iArr2[i11] = iArr2[i11] + 1;
                int i20 = i9;
                c7 = c8;
                i8 = i20;
            } else {
                throw C0546a.a();
            }
            char c9 = c7;
            i9 = i8 + 1;
            c8 = c9;
        }
        throw C0546a.a();
    }

    private int[] b(C0650x c0650x, int i7, int[] iArr) throws C0546a {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iD = c0650x.d();
        int i8 = i7;
        int i9 = i8;
        boolean z6 = false;
        int i10 = 0;
        while (i8 < iD) {
            if (c0650x.a(i8) == z6) {
                if (i10 != length - 1) {
                    i10++;
                } else if (Math.min(iArr2[0], iArr2[1]) != 0 && Math.max(iArr2[0], iArr2[1]) != 0) {
                    float fMax = Math.max(iArr2[0], iArr2[1]) / Math.min(iArr2[0], iArr2[1]);
                    float f7 = iArr2[2] * 2.0f;
                    int i11 = iArr2[0];
                    int i12 = iArr2[1];
                    float f8 = f7 / (i11 + i12);
                    if (fMax <= 3.0f && f8 > 1.5d && f8 < 4.0f) {
                        return new int[]{i9, i8, i11 + i9 + i12};
                    }
                    i9 += i11 + i12;
                    int i13 = i10 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i10] = 0;
                    i10--;
                } else {
                    throw C0546a.a();
                }
                iArr2[i10] = 1;
                z6 = !z6;
            } else if (i10 >= 0 && i10 < length) {
                iArr2[i10] = iArr2[i10] + 1;
            } else {
                throw C0546a.a();
            }
            i8++;
        }
        throw C0546a.a();
    }

    private static void a(C0650x c0650x, int i7, int i8, StringBuilder sb) throws C0546a {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i7 < i8) {
            Y.a(c0650x, i7, iArr);
            int i9 = -1;
            int i10 = 10000;
            for (int i11 = 0; i11 < 10; i11++) {
                int i12 = iArr[i11];
                if (i9 <= i12) {
                    i9 = i12;
                }
                if (i10 >= i12) {
                    i10 = i12;
                }
            }
            if (i9 / i10 <= 8) {
                for (int i13 = 0; i13 < 5; i13++) {
                    int i14 = i13 * 2;
                    iArr2[i13] = iArr[i14];
                    iArr3[i13] = iArr[i14 + 1];
                }
                sb.append((char) (b(iArr2) + 48));
                sb.append((char) (b(iArr3) + 48));
                for (int i15 = 0; i15 < 10; i15++) {
                    i7 += iArr[i15];
                }
            } else {
                throw C0546a.a();
            }
        }
        if (i7 != i8) {
            throw C0546a.a();
        }
    }

    private static int b(int[] iArr) throws C0546a {
        int length = f44243d.length;
        float f7 = 0.3f;
        int i7 = -1;
        for (int i8 = 0; i8 < length; i8++) {
            float fA = Y.a(iArr, f44243d[i8], 0.75f);
            if (fA < f7) {
                i7 = i8;
                f7 = fA;
            } else if (Math.abs(fA - f7) < 1.0E-7d) {
                i7 = -1;
            }
        }
        if (i7 >= 0) {
            return i7 % 10;
        }
        throw C0546a.a();
    }

    private boolean a(C0650x c0650x, int i7) {
        int i8 = this.f44244e * 10;
        int i9 = (int) (((double) this.f44245f) * 1.5d);
        if (i8 < i9) {
            i8 = i9;
        }
        for (int i10 = i7 - 1; i8 > 0 && i10 >= 0 && !c0650x.a(i10); i10--) {
            i8--;
        }
        return i8 == 0;
    }

    private int[] a(C0650x c0650x) throws C0546a {
        try {
            c0650x.g();
            int iC = c(c0650x);
            while (true) {
                int[] iArrB = b(c0650x, iC, f44242c[0]);
                if (a(c0650x, iArrB[0])) {
                    int i7 = iArrB[0];
                    iArrB[0] = c0650x.d() - iArrB[1];
                    iArrB[1] = c0650x.d() - i7;
                    return iArrB;
                }
                iC = iArrB[2];
            }
        } finally {
            c0650x.g();
        }
    }
}
