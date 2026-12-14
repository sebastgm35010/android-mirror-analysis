package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0649wc extends AbstractC0645vc {
    @Override // com.huawei.hms.scankit.p.AbstractC0637tc, com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.UPC_E) {
            return super.a(str, barcodeFormat, i7, i8, map);
        }
        throw new IllegalArgumentException("Can only encode UPC_E, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc
    public boolean[] a(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC0572da.b(C0576ea.b(str));
            } catch (C0546a e7) {
                throw new IllegalArgumentException(e7);
            }
        } else if (length == 8) {
            try {
                if (!AbstractC0572da.a((CharSequence) str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (C0546a unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got " + length);
        }
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            throw new IllegalArgumentException("Number system must be 0 or 1");
        }
        int i7 = C0576ea.f44357i[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iA = AbstractC0637tc.a(zArr, 0, AbstractC0572da.f44344a, true);
        for (int i8 = 1; i8 <= 6; i8++) {
            int iDigit2 = Character.digit(str.charAt(i8), 10);
            if (((i7 >> (6 - i8)) & 1) == 1) {
                iDigit2 += 10;
            }
            iA += AbstractC0637tc.a(zArr, iA, AbstractC0572da.f44348e[iDigit2], false);
        }
        AbstractC0637tc.a(zArr, iA, AbstractC0572da.f44346c, false);
        return zArr;
    }
}
