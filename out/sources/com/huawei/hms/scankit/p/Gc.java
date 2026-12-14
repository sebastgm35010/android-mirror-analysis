package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Gc implements Pb {
    @Override // com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + barcodeFormat);
        }
        if (i7 < 0 || i8 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i7 + 'x' + i8);
        }
        Pa paValueOf = Pa.L;
        Boolean bool = Boolean.FALSE;
        int i9 = 4;
        if (map != null) {
            Jc jc = Jc.ERROR_CORRECTION;
            if (map.containsKey(jc)) {
                paValueOf = Pa.valueOf(map.get(jc).toString());
            }
            Jc jc2 = Jc.MARGIN;
            i9 = map.containsKey(jc2) ? Integer.parseInt(map.get(jc2).toString()) : 4;
            Jc jc3 = Jc.LOGO;
            if (map.containsKey(jc3)) {
                bool = (Boolean) map.get(jc3);
            }
        }
        return a(Lc.a(str, paValueOf, map), i7, i8, i9, bool.booleanValue());
    }

    private static C0654y a(Oc oc, int i7, int i8, int i9, boolean z6) {
        int iMax;
        int iMax2;
        int iMin;
        Ic icA = oc.a();
        if (icA != null) {
            int iC = icA.c();
            int iB = icA.b();
            if (z6) {
                iMax = Math.max(i7, iC);
                iMax2 = Math.max(i8, iB);
                int i10 = i9 * 2;
                iMin = Math.min((iMax - i10) / iC, (iMax2 - i10) / iB);
            } else {
                int i11 = i9 * 2;
                int i12 = iC + i11;
                int i13 = i11 + iB;
                iMax = Math.max(i7, i12);
                iMax2 = Math.max(i8, i13);
                iMin = Math.min(iMax / i12, iMax2 / i13);
            }
            int i14 = (iMax - (iC * iMin)) / 2;
            int i15 = (iMax2 - (iB * iMin)) / 2;
            C0654y c0654y = new C0654y(iMax, iMax2);
            int i16 = 0;
            while (i16 < iB) {
                int i17 = 0;
                int i18 = i14;
                while (i17 < iC) {
                    if (icA.a(i17, i16) == 1) {
                        c0654y.a(i18, i15, iMin, iMin);
                    }
                    i17++;
                    i18 += iMin;
                }
                i16++;
                i15 += iMin;
            }
            return c0654y;
        }
        throw new IllegalStateException();
    }
}
