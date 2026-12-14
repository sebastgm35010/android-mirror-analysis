package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0622pc extends AbstractC0637tc {
    @Override // com.huawei.hms.scankit.p.AbstractC0637tc, com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.CODE_93) {
            return super.a(str, barcodeFormat, i7, i8, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc
    public boolean[] a(String str) {
        int length = str.length();
        if (length <= 80) {
            int[] iArr = new int[9];
            int length2 = ((str.length() + 4) * 9) + 1;
            a(S.f44199b[47], iArr);
            boolean[] zArr = new boolean[length2];
            int iA = a(zArr, 0, iArr);
            for (int i7 = 0; i7 < length; i7++) {
                int iIndexOf = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i7));
                if (iIndexOf >= 0) {
                    a(S.f44199b[iIndexOf], iArr);
                    iA += a(zArr, iA, iArr);
                } else {
                    throw new IllegalArgumentException("Bad contents: please check contents");
                }
            }
            int iA2 = a(str, 20);
            int[] iArr2 = S.f44199b;
            a(iArr2[iA2], iArr);
            int iA3 = iA + a(zArr, iA, iArr);
            a(iArr2[a(str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iA2), 15)], iArr);
            int iA4 = iA3 + a(zArr, iA3, iArr);
            a(iArr2[47], iArr);
            zArr[iA4 + a(zArr, iA4, iArr)] = true;
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
    }

    private static void a(int i7, int[] iArr) {
        for (int i8 = 0; i8 < 9; i8++) {
            int i9 = 1;
            if (((1 << (8 - i8)) & i7) == 0) {
                i9 = 0;
            }
            iArr[i8] = i9;
        }
    }

    private static int a(boolean[] zArr, int i7, int[] iArr) {
        int length = iArr.length;
        int i8 = 0;
        while (i8 < length) {
            int i9 = i7 + 1;
            zArr[i7] = iArr[i8] != 0;
            i8++;
            i7 = i9;
        }
        return 9;
    }

    private static int a(String str, int i7) {
        int iIndexOf = 0;
        int i8 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i8;
            i8++;
            if (i8 > i7) {
                i8 = 1;
            }
        }
        return iIndexOf % 47;
    }
}
