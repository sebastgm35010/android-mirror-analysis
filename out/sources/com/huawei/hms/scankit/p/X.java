package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class X extends Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0572da[] f44270a;

    public X(Map<EnumC0549d, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC0549d.f43716b);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new T());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new Z());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new U());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new C0576ea());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new T());
            arrayList.add(new U());
            arrayList.add(new C0576ea());
        }
        this.f44270a = (AbstractC0572da[]) arrayList.toArray(new AbstractC0572da[arrayList.size()]);
    }

    @Override // com.huawei.hms.scankit.p.Y
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        for (int[] iArr : AbstractC0572da.b(c0650x)) {
            for (AbstractC0572da abstractC0572da : this.f44270a) {
                try {
                    com.huawei.hms.scankit.aiscan.common.x xVarA = abstractC0572da.a(i7, c0650x, iArr, map);
                    boolean z6 = xVarA.b() == BarcodeFormat.EAN_13 && xVarA.i().charAt(0) == '0';
                    Collection collection = map == null ? null : (Collection) map.get(EnumC0549d.f43716b);
                    return (z6 && (collection == null || collection.contains(BarcodeFormat.UPC_A))) ? new com.huawei.hms.scankit.aiscan.common.x(xVarA.i().substring(1), xVarA.g(), xVarA.h(), BarcodeFormat.UPC_A) : xVarA;
                } catch (C0546a unused) {
                }
            }
        }
        throw C0546a.a();
    }
}
