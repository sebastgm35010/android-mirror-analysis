package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC0637tc implements Pb {
    public int a() {
        return 10;
    }

    public abstract boolean[] a(String str);

    @Override // com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i7 < 0 || i8 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i7 + 'x' + i8);
        }
        int iA = a();
        if (map != null) {
            Jc jc = Jc.MARGIN;
            if (map.containsKey(jc)) {
                try {
                    iA = Integer.parseInt(map.get(jc).toString());
                } catch (NumberFormatException unused) {
                    throw new IllegalArgumentException("EncodeHintType MARGIN can not format integer");
                }
            }
        }
        return a(a(str), i7, i8, iA);
    }

    private static C0654y a(boolean[] zArr, int i7, int i8, int i9) {
        int length = zArr.length;
        int i10 = i9 + length;
        int iMax = Math.max(i7, i10);
        int iMax2 = Math.max(1, i8);
        int i11 = iMax / i10;
        int i12 = (iMax - (length * i11)) / 2;
        C0654y c0654y = new C0654y(iMax, iMax2);
        int i13 = 0;
        while (i13 < length) {
            if (zArr[i13]) {
                c0654y.a(i12, 0, i11, iMax2);
            }
            i13++;
            i12 += i11;
        }
        return c0654y;
    }

    protected static int a(boolean[] zArr, int i7, int[] iArr, boolean z6) {
        int i8 = 0;
        for (int i9 : iArr) {
            int i10 = 0;
            while (i10 < i9) {
                zArr[i7] = z6;
                i10++;
                i7++;
            }
            i8 += i9;
            z6 = !z6;
        }
        return i8;
    }
}
