package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC0572da extends Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f44344a = {1, 1, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f44345b = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f44346c = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[][] f44347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[][] f44348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final StringBuilder f44349f = new StringBuilder(20);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0568ca f44350g = new C0568ca();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f44347d = iArr;
        int[][] iArr2 = new int[20][];
        f44348e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i7 = 10; i7 < 20; i7++) {
            int[] iArr3 = f44347d[i7 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i8 = 0; i8 < iArr3.length; i8++) {
                iArr4[i8] = iArr3[(iArr3.length - i8) - 1];
            }
            f44348e[i7] = iArr4;
        }
    }

    protected AbstractC0572da() {
    }

    static int[] a(C0650x c0650x) throws C0546a {
        return b(c0650x, 0);
    }

    static ArrayList<int[]> b(C0650x c0650x) throws C0546a {
        int iD = c0650x.d() / 2;
        ArrayList<int[]> arrayList = new ArrayList<>();
        int i7 = 0;
        while (i7 < iD) {
            try {
                int[] iArrB = b(c0650x, i7);
                arrayList.add(iArrB);
                i7 = iArrB[0] + 1;
            } catch (C0546a unused) {
            }
        }
        if (arrayList.size() != 0) {
            return arrayList;
        }
        throw C0546a.a();
    }

    protected abstract int a(C0650x c0650x, int[] iArr, StringBuilder sb) throws C0546a;

    abstract BarcodeFormat a();

    abstract boolean a(int i7, int i8, C0650x c0650x);

    abstract boolean a(int[] iArr, int[] iArr2) throws C0546a;

    @Override // com.huawei.hms.scankit.p.Y
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        return a(i7, c0650x, a(c0650x), map);
    }

    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, int[] iArr, Map<EnumC0549d, ?> map) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.A a7 = map == null ? null : (com.huawei.hms.scankit.aiscan.common.A) map.get(EnumC0549d.f43722h);
        if (a7 != null) {
            a7.a(new com.huawei.hms.scankit.aiscan.common.z((iArr[0] + iArr[1]) / 2.0f, i7));
        }
        StringBuilder sb = this.f44349f;
        sb.setLength(0);
        int iA = a(c0650x, iArr, sb);
        if (a7 != null) {
            a7.a(new com.huawei.hms.scankit.aiscan.common.z(iA, i7));
        }
        int[] iArrA = a(c0650x, iA);
        if (iArrA[0] - iA <= 1) {
            if (a7 != null) {
                a7.a(new com.huawei.hms.scankit.aiscan.common.z((iArrA[0] + iArrA[1]) / 2.0f, i7));
            }
            if (a(iArr, iArrA)) {
                int i8 = iArrA[1];
                if ((i8 - iArrA[0]) + i8 < c0650x.d() && a(iArrA[0], i8, c0650x)) {
                    String string = sb.toString();
                    if (string.length() >= 8) {
                        if (a(string)) {
                            float f7 = i7;
                            com.huawei.hms.scankit.aiscan.common.x xVar = new com.huawei.hms.scankit.aiscan.common.x(string, null, new com.huawei.hms.scankit.aiscan.common.z[]{new com.huawei.hms.scankit.aiscan.common.z(iArr[0], f7), new com.huawei.hms.scankit.aiscan.common.z(iArrA[1], f7)}, a());
                            a(xVar, iArrA, i7, c0650x, map);
                            return xVar;
                        }
                        throw C0546a.a();
                    }
                    throw C0546a.a();
                }
                throw C0546a.a();
            }
            throw C0546a.a();
        }
        throw C0546a.a();
    }

    static int[] b(C0650x c0650x, int i7) throws C0546a {
        int[] iArr = new int[f44344a.length];
        int[] iArrA = null;
        boolean zA = false;
        while (!zA) {
            int[] iArr2 = f44344a;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrA = a(c0650x, i7, false, iArr2, iArr);
            int i8 = iArrA[0];
            int i9 = iArrA[1];
            int i10 = i8 - (i9 - i8);
            int i11 = i10 + 3;
            while (i10 <= i11 && (i10 < 0 || !(zA = c0650x.a(i10, i8, false, true)))) {
                i10++;
            }
            i7 = i9;
        }
        return iArrA;
    }

    public static int b(CharSequence charSequence) throws C0546a {
        int length = charSequence.length();
        int i7 = 0;
        for (int i8 = length - 1; i8 >= 0; i8 -= 2) {
            int iCharAt = charSequence.charAt(i8) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw C0546a.a();
            }
            i7 += iCharAt;
        }
        int i9 = i7 * 3;
        for (int i10 = length - 2; i10 >= 0; i10 -= 2) {
            int iCharAt2 = charSequence.charAt(i10) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw C0546a.a();
            }
            i9 += iCharAt2;
        }
        return (1000 - i9) % 10;
    }

    private void a(com.huawei.hms.scankit.aiscan.common.x xVar, int[] iArr, int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        int length;
        try {
            com.huawei.hms.scankit.aiscan.common.x xVarA = this.f44350g.a(i7, c0650x, iArr[1]);
            xVar.a(xVarA.h());
            length = xVarA.i().length();
        } catch (C0546a unused) {
            length = 0;
        }
        int[] iArr2 = map == null ? null : (int[]) map.get(EnumC0549d.f43723i);
        if (iArr2 != null) {
            for (int i8 : iArr2) {
                if (length == i8) {
                    return;
                }
            }
            throw C0546a.a();
        }
    }

    boolean a(String str) throws C0546a {
        return a((CharSequence) str);
    }

    public static boolean a(CharSequence charSequence) throws C0546a {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i7 = length - 1;
        return b(charSequence.subSequence(0, i7)) == Character.digit(charSequence.charAt(i7), 10);
    }

    int[] a(C0650x c0650x, int i7) throws C0546a {
        return a(c0650x, i7, false, f44344a);
    }

    static int[] a(C0650x c0650x, int i7, boolean z6, int[] iArr) throws C0546a {
        return a(c0650x, i7, z6, iArr, new int[iArr.length]);
    }

    private static int[] a(C0650x c0650x, int i7, boolean z6, int[] iArr, int[] iArr2) throws C0546a {
        int iD = c0650x.d();
        int iC = z6 ? c0650x.c(i7) : c0650x.b(i7);
        int length = iArr.length;
        boolean z7 = z6;
        int i8 = 0;
        int i9 = iC;
        while (iC < iD) {
            if (c0650x.a(iC) != z7) {
                if (i8 >= 0 && i8 < iArr2.length) {
                    iArr2[i8] = iArr2[i8] + 1;
                } else {
                    throw C0546a.a();
                }
            } else {
                if (i8 != length - 1) {
                    i8++;
                } else {
                    if (Y.a(iArr2, iArr, 0.8f) < 0.46f) {
                        return new int[]{i9, iC};
                    }
                    i9 += iArr2[0] + iArr2[1];
                    int i10 = i8 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i10);
                    iArr2[i10] = 0;
                    iArr2[i8] = 0;
                    i8--;
                }
                iArr2[i8] = 1;
                z7 = !z7;
            }
            iC++;
        }
        throw C0546a.a();
    }

    static int a(C0650x c0650x, int[] iArr, int i7, int[][] iArr2) throws C0546a {
        Y.a(c0650x, i7, iArr);
        int length = iArr2.length;
        float f7 = 0.46f;
        int i8 = -1;
        for (int i9 = 0; i9 < length; i9++) {
            float fA = Y.a(iArr, iArr2[i9], 0.8f);
            if (fA < f7) {
                i8 = i9;
                f7 = fA;
            }
        }
        if (i8 >= 0) {
            return i8;
        }
        throw C0546a.a();
    }
}
