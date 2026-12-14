package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class W extends Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Y[] f44261a = new Y[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Y[] f44262b;

    public W(Map<EnumC0549d, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC0549d.f43716b);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new X(map));
            }
            if (collection.contains(BarcodeFormat.CODE_39)) {
                arrayList.add(new Q(false));
            }
            if (collection.contains(BarcodeFormat.CODE_93)) {
                arrayList.add(new S());
            }
            if (collection.contains(BarcodeFormat.CODE_128)) {
                arrayList.add(new P());
            }
            if (collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new V());
            }
            if (collection.contains(BarcodeFormat.CODABAR)) {
                arrayList.add(new O());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new X(map));
            arrayList.add(new Q());
            arrayList.add(new O());
            arrayList.add(new S());
            arrayList.add(new P());
            arrayList.add(new V());
        }
        this.f44262b = (Y[]) arrayList.toArray(f44261a);
    }

    @Override // com.huawei.hms.scankit.p.Y
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        for (Y y6 : this.f44262b) {
            try {
                return y6.a(i7, c0650x, map);
            } catch (C0546a unused) {
            }
        }
        throw C0546a.a();
    }
}
