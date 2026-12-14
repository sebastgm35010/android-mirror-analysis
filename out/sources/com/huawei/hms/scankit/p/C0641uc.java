package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0641uc implements Pb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0626qc f44587a = new C0626qc();

    @Override // com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        if (barcodeFormat != BarcodeFormat.UPC_A) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got " + barcodeFormat);
        }
        return this.f44587a.a('0' + str, BarcodeFormat.EAN_13, i7, i8, map);
    }
}
