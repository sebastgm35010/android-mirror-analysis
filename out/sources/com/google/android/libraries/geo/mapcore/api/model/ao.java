package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class ao {
    public static double a(int i7, int i8, int i9, int i10, int i11, int i12, double d7, z zVar) {
        int i13 = i7;
        int i14 = i8;
        int i15 = i9;
        int i16 = i10;
        double d8 = d7;
        double d9 = 0.0d;
        while (true) {
            int i17 = (((i15 + i15) + i13) + i11) / 4;
            int i18 = (((i16 + i16) + i14) + i12) / 4;
            int i19 = ((i14 + i12) / 2) - i18;
            int i20 = ((i13 + i11) / 2) - i17;
            if ((i20 * i20) + (i19 * i19) <= 0) {
                double d10 = i11 - i13;
                double d11 = i12 - i14;
                double dHypot = Math.hypot(d10, d11);
                if (dHypot < d8) {
                    return d9 + dHypot;
                }
                double d12 = dHypot != 0.0d ? d8 / dHypot : 0.0d;
                zVar.J((int) (((double) i13) + (d12 * d10)), (int) (((double) i14) + (d11 * d12)));
                return -1.0d;
            }
            double dA = a(i13, i14, (i13 + i15) / 2, (i14 + i16) / 2, i17, i18, d8, zVar);
            if (dA < 0.0d) {
                return -1.0d;
            }
            d9 += dA;
            d8 -= dA;
            i15 = (i15 + i11) / 2;
            i16 = (i16 + i12) / 2;
            i13 = i17;
            i14 = i18;
        }
    }
}
