package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0618oc extends AbstractC0637tc {
    @Override // com.huawei.hms.scankit.p.AbstractC0637tc, com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_39) {
            return super.a(str, barcodeFormat, i7, i8, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc
    public boolean[] a(String str) {
        int length = str.length();
        if (length <= 80) {
            int[] iArr = new int[9];
            int i7 = length + 25;
            for (int i8 = 0; i8 < length; i8++) {
                int iIndexOf = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i8));
                if (iIndexOf >= 0) {
                    a(Q.f44159a[iIndexOf], iArr);
                    for (int i9 = 0; i9 < 9; i9++) {
                        i7 += iArr[i9];
                    }
                } else {
                    throw new IllegalArgumentException("Bad contents: error contents");
                }
            }
            boolean[] zArr = new boolean[i7];
            a(148, iArr);
            int iA = AbstractC0637tc.a(zArr, 0, iArr, true);
            int[] iArr2 = {1};
            int iA2 = iA + AbstractC0637tc.a(zArr, iA, iArr2, false);
            for (int i10 = 0; i10 < length; i10++) {
                a(Q.f44159a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i10))], iArr);
                int iA3 = iA2 + AbstractC0637tc.a(zArr, iA2, iArr, true);
                iA2 = iA3 + AbstractC0637tc.a(zArr, iA3, iArr2, false);
            }
            a(148, iArr);
            AbstractC0637tc.a(zArr, iA2, iArr, true);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
    }

    private static void a(int i7, int[] iArr) {
        for (int i8 = 0; i8 < 9; i8++) {
            int i9 = 1;
            if (((1 << (8 - i8)) & i7) != 0) {
                i9 = 2;
            }
            iArr[i8] = i9;
        }
    }
}
