package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.qc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0626qc extends AbstractC0645vc {
    @Override // com.huawei.hms.scankit.p.AbstractC0637tc, com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.a(str, barcodeFormat, i7, i8, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc
    public boolean[] a(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + AbstractC0572da.b(str);
            } catch (C0546a e7) {
                throw new IllegalArgumentException(e7);
            }
        } else if (length == 13) {
            try {
                if (!AbstractC0572da.a((CharSequence) str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (C0546a unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got " + length);
        }
        int i7 = T.f44217h[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iA = AbstractC0637tc.a(zArr, 0, AbstractC0572da.f44344a, true);
        for (int i8 = 1; i8 <= 6; i8++) {
            int iDigit = Character.digit(str.charAt(i8), 10);
            if (((i7 >> (6 - i8)) & 1) == 1) {
                iDigit += 10;
            }
            iA += AbstractC0637tc.a(zArr, iA, AbstractC0572da.f44348e[iDigit], false);
        }
        int iA2 = iA + AbstractC0637tc.a(zArr, iA, AbstractC0572da.f44345b, false);
        for (int i9 = 7; i9 <= 12; i9++) {
            iA2 += AbstractC0637tc.a(zArr, iA2, AbstractC0572da.f44347d[Character.digit(str.charAt(i9), 10)], true);
        }
        AbstractC0637tc.a(zArr, iA2, AbstractC0572da.f44344a, true);
        return zArr;
    }
}
