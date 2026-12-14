package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: loaded from: classes5.dex */
public final class T extends AbstractC0572da {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f44217h = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f44219j = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f44218i = new int[4];

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    boolean a(int i7, int i8, C0650x c0650x) {
        return c0650x.a(i8, (i8 - i7) + i8, false, false);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    protected int a(C0650x c0650x, int[] iArr, StringBuilder sb) throws C0546a {
        int[] iArr2 = this.f44218i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iD = c0650x.d();
        int i7 = iArr[1];
        int i8 = 0;
        for (int i9 = 0; i9 < 6 && i7 < iD; i9++) {
            int iA = AbstractC0572da.a(c0650x, iArr2, i7, AbstractC0572da.f44348e);
            sb.append((char) ((iA % 10) + 48));
            for (int i10 : iArr2) {
                i7 += i10;
            }
            if (iA >= 10) {
                i8 |= 1 << (5 - i9);
            }
        }
        a(sb, i8);
        this.f44219j = sb.substring(0, 1);
        int i11 = AbstractC0572da.a(c0650x, i7, true, AbstractC0572da.f44345b)[1];
        for (int i12 = 0; i12 < 6 && i11 < iD; i12++) {
            sb.append((char) (AbstractC0572da.a(c0650x, iArr2, i11, AbstractC0572da.f44347d) + 48));
            for (int i13 : iArr2) {
                i11 += i13;
            }
        }
        if (a(sb)) {
            return i11;
        }
        throw C0546a.a();
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    BarcodeFormat a() {
        return BarcodeFormat.EAN_13;
    }

    private static void a(StringBuilder sb, int i7) throws C0546a {
        for (int i8 = 0; i8 < 10; i8++) {
            if (i7 == f44217h[i8]) {
                sb.insert(0, (char) (i8 + 48));
                return;
            }
        }
        throw C0546a.a();
    }

    private static boolean a(StringBuilder sb) {
        int iCharAt;
        int iCharAt2 = sb.charAt(sb.length() - 1) - '0';
        int i7 = 0;
        for (int i8 = 0; i8 < sb.length() - 1; i8++) {
            if (i8 % 2 == 0) {
                iCharAt = sb.charAt(i8) - '0';
            } else {
                iCharAt = (sb.charAt(i8) - '0') * 3;
            }
            i7 += iCharAt;
        }
        return (i7 + iCharAt2) % 10 == 0;
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    boolean a(int[] iArr, int[] iArr2) throws C0546a {
        int i7 = iArr2[1];
        int i8 = i7 - iArr2[0];
        int i9 = iArr[1];
        int i10 = iArr[0];
        int iRound = (int) Math.round(((double) (i7 - i10)) / (((double) (i8 + (i9 - i10))) / 6.0d));
        if (this.f44219j.equals("0")) {
            return ((double) Math.abs(iRound + (-95))) <= 18.05d || ((double) Math.abs(iRound + (-113))) <= 21.47d;
        }
        return ((double) Math.abs(iRound + (-95))) <= 18.05d;
    }
}
