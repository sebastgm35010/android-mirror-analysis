package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.xc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0653xc implements Pb {
    @Override // com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (barcodeFormat != BarcodeFormat.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got " + barcodeFormat);
        }
        Cc cc = new Cc();
        int i9 = 30;
        int i10 = 2;
        if (map != null) {
            Jc jc = Jc.PDF417_COMPACT;
            if (map.containsKey(jc)) {
                cc.a(Boolean.valueOf(map.get(jc).toString()).booleanValue());
            }
            Jc jc2 = Jc.PDF417_COMPACTION;
            if (map.containsKey(jc2)) {
                cc.a(Ac.valueOf(map.get(jc2).toString()));
            }
            Jc jc3 = Jc.PDF417_DIMENSIONS;
            if (map.containsKey(jc3)) {
                Bc bc = (Bc) map.get(jc3);
                cc.a(bc.a(), bc.c(), bc.b(), bc.d());
            }
            Jc jc4 = Jc.MARGIN;
            i9 = map.containsKey(jc4) ? Integer.parseInt(map.get(jc4).toString()) : 30;
            Jc jc5 = Jc.ERROR_CORRECTION;
            i10 = map.containsKey(jc5) ? Integer.parseInt(map.get(jc5).toString()) : 2;
            Jc jc6 = Jc.CHARACTER_SET;
            if (map.containsKey(jc6)) {
                cc.a(Charset.forName(map.get(jc6).toString()));
            }
        }
        return a(cc, str, i10, i7, i8, i9);
    }

    private static C0654y a(Cc cc, String str, int i7, int i8, int i9, int i10) throws WriterException {
        cc.a(str, i7);
        byte[][] bArrA = cc.a().a(1, 4);
        int length = i8 / bArrA[0].length;
        int length2 = i9 / bArrA.length;
        if (length >= length2) {
            length = length2;
        }
        if (length > 1) {
            return a(cc.a().a(length, length * 4), i10);
        }
        return a(bArrA, i10);
    }

    private static C0654y a(byte[][] bArr, int i7) {
        int i8 = i7 * 2;
        C0654y c0654y = new C0654y(bArr[0].length + i8, bArr.length + i8);
        c0654y.a();
        int iB = (c0654y.b() - i7) - 1;
        int i9 = 0;
        while (i9 < bArr.length) {
            byte[] bArr2 = bArr[i9];
            for (int i10 = 0; i10 < bArr[0].length; i10++) {
                if (bArr2[i10] == 1) {
                    c0654y.c(i10 + i7, iB);
                }
            }
            i9++;
            iB--;
        }
        return c0654y;
    }
}
