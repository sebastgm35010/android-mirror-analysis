package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0576ea extends AbstractC0572da {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f44356h = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[][] f44357i = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f44358j = new int[4];

    private int b(C0650x c0650x, int[] iArr, int i7, int[][] iArr2) throws C0546a {
        Y.a(c0650x, i7, iArr);
        int length = iArr2.length;
        float f7 = 0.45f;
        int i8 = -1;
        for (int i9 = 0; i9 < length; i9++) {
            float fA = Y.a(iArr, iArr2[i9], 0.7f);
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

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    public boolean a(int i7, int i8, C0650x c0650x) {
        return c0650x.a(i8, (i8 - i7) + i8, false, true);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    protected int a(C0650x c0650x, int[] iArr, StringBuilder sb) throws C0546a {
        int[] iArr2 = this.f44358j;
        int i7 = 0;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iD = c0650x.d();
        int i8 = iArr[1];
        float f7 = 10000.0f;
        int i9 = 0;
        int i10 = 0;
        float f8 = 0.0f;
        while (i9 < 6 && i8 < iD) {
            int iB = b(c0650x, iArr2, i8, AbstractC0572da.f44348e);
            sb.append((char) ((iB % 10) + 48));
            int i11 = i7;
            float f9 = 0.0f;
            while (true) {
                int[] iArr3 = AbstractC0572da.f44348e[iB];
                if (i11 >= iArr3.length) {
                    break;
                }
                f9 += iArr3[i11];
                i11++;
            }
            float f10 = (((iArr2[i7] + iArr2[1]) + iArr2[2]) + iArr2[3]) / f9;
            if (f10 > f8) {
                f8 = f10;
            }
            if (f10 < f7) {
                f7 = f10;
            }
            int length = iArr2.length;
            while (i7 < length) {
                i8 += iArr2[i7];
                i7++;
            }
            if (iB >= 10) {
                i10 |= 1 << (5 - i9);
            }
            i9++;
            i7 = 0;
        }
        if (f8 / f7 > 2.89d) {
            throw C0546a.a();
        }
        a(sb, i10);
        return i8;
    }

    public static String b(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb = new StringBuilder(12);
        sb.append(str.charAt(0));
        char c7 = cArr[5];
        switch (c7) {
            case '0':
            case '1':
            case '2':
                sb.append(cArr, 0, 2);
                sb.append(c7);
                sb.append("0000");
                sb.append(cArr, 2, 3);
                break;
            case '3':
                sb.append(cArr, 0, 3);
                sb.append("00000");
                sb.append(cArr, 3, 2);
                break;
            case '4':
                sb.append(cArr, 0, 4);
                sb.append("00000");
                sb.append(cArr[4]);
                break;
            default:
                sb.append(cArr, 0, 5);
                sb.append("0000");
                sb.append(c7);
                break;
        }
        if (str.length() >= 8) {
            sb.append(str.charAt(7));
        }
        return sb.toString();
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    protected int[] a(C0650x c0650x, int i7) throws C0546a {
        return AbstractC0572da.a(c0650x, i7, true, f44356h);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    protected boolean a(String str) throws C0546a {
        return super.a(b(str));
    }

    private static void a(StringBuilder sb, int i7) throws C0546a {
        for (int i8 = 0; i8 <= 1; i8++) {
            for (int i9 = 0; i9 < 10; i9++) {
                if (i7 == f44357i[i8][i9]) {
                    sb.insert(0, (char) (i8 + 48));
                    sb.append((char) (i9 + 48));
                    return;
                }
            }
        }
        throw C0546a.a();
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    BarcodeFormat a() {
        return BarcodeFormat.UPC_E;
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    boolean a(int[] iArr, int[] iArr2) throws C0546a {
        int i7 = iArr[1];
        int i8 = iArr[0];
        double d7 = ((double) (i7 - i8)) / 3.0d;
        int i9 = iArr2[1];
        int i10 = iArr2[0];
        return ((double) Math.abs(((int) Math.round(((double) (i9 - i8)) / (((double) ((i9 - i10) + (i7 - i8))) / 9.0d))) + (-51))) <= 10.200000000000001d && Math.abs(1.0d - (d7 / (((double) (i9 - i10)) / 6.0d))) < 0.2d;
    }
}
