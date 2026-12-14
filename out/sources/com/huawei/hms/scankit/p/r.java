package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements com.huawei.hms.scankit.aiscan.common.t {
    @Override // com.huawei.hms.scankit.aiscan.common.t
    public com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, Map<EnumC0549d, ?> map) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.z[] zVarArrD;
        com.huawei.hms.scankit.aiscan.common.A a7;
        C0638u c0638u = new C0638u(c0646w.b());
        C0550e c0550eA = null;
        try {
            C0623q c0623qA = c0638u.a(false);
            zVarArrD = c0623qA.d();
            try {
                C0550e c0550eA2 = new C0634t().a(c0623qA, map);
                e = null;
                c0550eA = c0550eA2;
            } catch (C0546a e7) {
                e = e7;
            }
        } catch (C0546a e8) {
            e = e8;
            zVarArrD = null;
        }
        if (c0550eA == null) {
            try {
                C0623q c0623qA2 = c0638u.a(true);
                zVarArrD = c0623qA2.d();
                c0550eA = new C0634t().a(c0623qA2, map);
            } catch (C0546a e9) {
                if (zVarArrD != null && !_a.f44292c) {
                    return new com.huawei.hms.scankit.aiscan.common.x(null, null, 0, (com.huawei.hms.scankit.aiscan.common.z[]) zVarArrD.clone(), BarcodeFormat.AZTEC, System.currentTimeMillis());
                }
                if (e != null) {
                    throw e;
                }
                throw e9;
            }
        }
        com.huawei.hms.scankit.aiscan.common.z[] zVarArr = zVarArrD;
        if (map != null && (a7 = (com.huawei.hms.scankit.aiscan.common.A) map.get(EnumC0549d.f43722h)) != null && zVarArr != null) {
            for (com.huawei.hms.scankit.aiscan.common.z zVar : zVarArr) {
                a7.a(zVar);
            }
        }
        return new com.huawei.hms.scankit.aiscan.common.x(c0550eA.d(), c0550eA.c(), c0550eA.a(), zVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
    }
}
