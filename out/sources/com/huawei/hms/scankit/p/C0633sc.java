package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0633sc extends AbstractC0637tc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44556a = {1, 1, 1, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f44557b = {3, 1, 1};

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc, com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.ITF) {
            return super.a(str, barcodeFormat, i7, i8, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc
    public boolean[] a(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length <= 80) {
            boolean[] zArr = new boolean[(length * 9) + 9];
            int iA = AbstractC0637tc.a(zArr, 0, f44556a, true);
            for (int i7 = 0; i7 < length; i7 += 2) {
                int iDigit = Character.digit(str.charAt(i7), 10);
                int iDigit2 = Character.digit(str.charAt(i7 + 1), 10);
                int[] iArr = new int[10];
                for (int i8 = 0; i8 < 5; i8++) {
                    int i9 = i8 * 2;
                    int[][] iArr2 = V.f44243d;
                    iArr[i9] = iArr2[iDigit][i8];
                    iArr[i9 + 1] = iArr2[iDigit2][i8];
                }
                iA += AbstractC0637tc.a(zArr, iA, iArr, true);
            }
            AbstractC0637tc.a(zArr, iA, f44557b, true);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
    }
}
