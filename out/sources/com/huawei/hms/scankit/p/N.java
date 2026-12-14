package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<L> f44111a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f44112b = 0;

    public void a(boolean z6, byte[] bArr, int i7, int i8, int i9, boolean z7) {
        float[] fArrMultiBarcodeDetect = LoadOpencvJNIUtil.multiBarcodeDetect(bArr, i7, i8, i9, z7);
        if (fArrMultiBarcodeDetect != null) {
            this.f44112b = fArrMultiBarcodeDetect.length / 10;
        } else {
            this.f44112b = 0;
        }
        for (int i10 = 0; i10 < this.f44112b; i10++) {
            int i11 = i10 * 10;
            if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i11)) {
                int i12 = i11 + 1;
                if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i12)) {
                    int i13 = i11 + 2;
                    if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i13)) {
                        int i14 = i11 + 3;
                        if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i14)) {
                            int i15 = i11 + 4;
                            if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i15)) {
                                int i16 = i11 + 5;
                                if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i16)) {
                                    int i17 = i11 + 6;
                                    if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i17)) {
                                        int i18 = i11 + 7;
                                        if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i18)) {
                                            int i19 = i11 + 8;
                                            if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i19)) {
                                                int i20 = i11 + 9;
                                                if (com.huawei.hms.scankit.util.b.a(fArrMultiBarcodeDetect, i20)) {
                                                    this.f44111a.add(new L(z6, fArrMultiBarcodeDetect[i11], fArrMultiBarcodeDetect[i12], fArrMultiBarcodeDetect[i13], fArrMultiBarcodeDetect[i14], fArrMultiBarcodeDetect[i15], fArrMultiBarcodeDetect[i16], fArrMultiBarcodeDetect[i17], fArrMultiBarcodeDetect[i18], fArrMultiBarcodeDetect[i19], fArrMultiBarcodeDetect[i20]));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
