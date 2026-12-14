package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0629rc extends AbstractC0645vc {
    @Override // com.huawei.hms.scankit.p.AbstractC0637tc, com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_8) {
            return super.a(str, barcodeFormat, i7, i8, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0637tc
    public boolean[] a(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC0572da.b(str);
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
        boolean[] zArr = new boolean[67];
        int iA = AbstractC0637tc.a(zArr, 0, AbstractC0572da.f44344a, true);
        for (int i7 = 0; i7 <= 3; i7++) {
            iA += AbstractC0637tc.a(zArr, iA, AbstractC0572da.f44347d[Character.digit(str.charAt(i7), 10)], false);
        }
        int iA2 = iA + AbstractC0637tc.a(zArr, iA, AbstractC0572da.f44345b, false);
        for (int i8 = 4; i8 <= 7; i8++) {
            iA2 += AbstractC0637tc.a(zArr, iA2, AbstractC0572da.f44347d[Character.digit(str.charAt(i8), 10)], true);
        }
        AbstractC0637tc.a(zArr, iA2, AbstractC0572da.f44344a, true);
        return zArr;
    }
}
