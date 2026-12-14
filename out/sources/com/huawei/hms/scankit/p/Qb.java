package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Qb implements Pb {
    @Override // com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i9 = 33;
        int i10 = 0;
        int i11 = 4;
        if (map != null) {
            Jc jc = Jc.CHARACTER_SET;
            if (map.containsKey(jc)) {
                charsetForName = Charset.forName(map.get(jc).toString());
            }
            Jc jc2 = Jc.ERROR_CORRECTION;
            i9 = map.containsKey(jc2) ? Integer.parseInt(map.get(jc2).toString()) : 33;
            Jc jc3 = Jc.AZTEC_LAYERS;
            i10 = map.containsKey(jc3) ? Integer.parseInt(map.get(jc3).toString()) : 0;
            Jc jc4 = Jc.MARGIN;
            if (map.containsKey(jc4)) {
                i11 = Integer.parseInt(map.get(jc4).toString());
            }
        }
        return a(str, barcodeFormat, i7, i8, charsetForName, i9, i10, i11);
    }

    private static C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Charset charset, int i9, int i10, int i11) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return a(Tb.a(str.getBytes(charset), i9, i10), i7, i8, i11);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + barcodeFormat);
    }

    private static C0654y a(Rb rb, int i7, int i8, int i9) {
        C0654y c0654yA = rb.a();
        if (c0654yA != null) {
            int iD = c0654yA.d();
            int iB = c0654yA.b();
            int i10 = i9 * 2;
            int i11 = iD + i10;
            int i12 = i10 + iB;
            int iMax = Math.max(i7, i11);
            int iMax2 = Math.max(i8, i12);
            int iMin = Math.min(iMax / i11, iMax2 / i12);
            int i13 = (iMax - (iD * iMin)) / 2;
            int i14 = (iMax2 - (iB * iMin)) / 2;
            C0654y c0654y = new C0654y(iMax, iMax2);
            int i15 = 0;
            while (i15 < iB) {
                int i16 = 0;
                int i17 = i13;
                while (i16 < iD) {
                    if (c0654yA.b(i16, i15)) {
                        c0654y.a(i17, i14, iMin, iMin);
                    }
                    i16++;
                    i17 += iMin;
                }
                i15++;
                i14 += iMin;
            }
            return c0654y;
        }
        throw new IllegalStateException();
    }
}
