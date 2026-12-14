package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Yb implements Pb {
    @Override // com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) {
        Mb mb;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + barcodeFormat);
        }
        if (i7 < 0 || i8 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i7 + 'x' + i8);
        }
        EnumC0598jc enumC0598jc = EnumC0598jc.FORCE_SQUARE;
        Mb mb2 = null;
        int i9 = 4;
        if (map != null) {
            EnumC0598jc enumC0598jc2 = (EnumC0598jc) map.get(Jc.DATA_MATRIX_SHAPE);
            if (enumC0598jc2 != null) {
                enumC0598jc = enumC0598jc2;
            }
            Mb mb3 = (Mb) map.get(Jc.MIN_SIZE);
            if (mb3 == null) {
                mb3 = null;
            }
            Mb mb4 = (Mb) map.get(Jc.MAX_SIZE);
            mb2 = mb4 != null ? mb4 : null;
            Jc jc = Jc.MARGIN;
            i9 = map.containsKey(jc) ? Integer.parseInt(map.get(jc).toString()) : 4;
            mb = mb2;
            mb2 = mb3;
        } else {
            mb = null;
        }
        String strA = C0590hc.a(str, enumC0598jc, mb2, mb);
        C0594ic c0594icA = C0594ic.a(strA.length(), enumC0598jc, mb2, mb, true);
        C0570cc c0570cc = new C0570cc(C0586gc.a(strA, c0594icA), c0594icA.e(), c0594icA.d());
        c0570cc.a();
        return a(c0570cc, c0594icA, i7, i8, i9);
    }

    private static C0654y a(C0570cc c0570cc, C0594ic c0594ic, int i7, int i8, int i9) {
        int iE = c0594ic.e();
        int iD = c0594ic.d();
        Ic ic = new Ic(c0594ic.g(), c0594ic.f());
        int i10 = 0;
        for (int i11 = 0; i11 < iD; i11++) {
            if (i11 % c0594ic.f44458g == 0) {
                int i12 = 0;
                for (int i13 = 0; i13 < c0594ic.g(); i13++) {
                    ic.a(i12, i10, i13 % 2 == 0);
                    i12++;
                }
                i10++;
            }
            int i14 = 0;
            for (int i15 = 0; i15 < iE; i15++) {
                if (i15 % c0594ic.f44457f == 0) {
                    ic.a(i14, i10, true);
                    i14++;
                }
                ic.a(i14, i10, c0570cc.a(i15, i11));
                int i16 = i14 + 1;
                int i17 = c0594ic.f44457f;
                if (i15 % i17 == i17 - 1) {
                    ic.a(i16, i10, i11 % 2 == 0);
                    i14 += 2;
                } else {
                    i14 = i16;
                }
            }
            int i18 = i10 + 1;
            int i19 = c0594ic.f44458g;
            if (i11 % i19 == i19 - 1) {
                int i20 = 0;
                for (int i21 = 0; i21 < c0594ic.g(); i21++) {
                    ic.a(i20, i18, true);
                    i20++;
                }
                i10 += 2;
            } else {
                i10 = i18;
            }
        }
        return a(ic, i7, i8, i9);
    }

    private static C0654y a(Ic ic, int i7, int i8, int i9) {
        C0654y c0654y;
        int iC = ic.c();
        int iB = ic.b();
        int i10 = i9 * 2;
        int i11 = iC + i10;
        int i12 = i10 + iB;
        int iMax = Math.max(i7, i11);
        int iMax2 = Math.max(i8, i12);
        int iMin = Math.min(iMax / i11, iMax2 / i12);
        int i13 = (iMax - (iC * iMin)) / 2;
        int i14 = (iMax2 - (iB * iMin)) / 2;
        if (i8 >= iB && i7 >= iC) {
            c0654y = new C0654y(i7, i8);
        } else {
            c0654y = new C0654y(iC, iB);
            i13 = 0;
            i14 = 0;
        }
        c0654y.a();
        int i15 = 0;
        while (i15 < iB) {
            int i16 = 0;
            int i17 = i13;
            while (i16 < iC) {
                if (ic.a(i16, i15) == 1) {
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
}
