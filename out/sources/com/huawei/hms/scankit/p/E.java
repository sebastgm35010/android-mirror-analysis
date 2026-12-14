package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class E implements com.huawei.hms.scankit.aiscan.common.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.huawei.hms.scankit.aiscan.common.z[] f43998a = new com.huawei.hms.scankit.aiscan.common.z[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f43999b = new H();

    @Override // com.huawei.hms.scankit.aiscan.common.t
    public com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, Map<EnumC0549d, ?> map) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.g gVarA = new I(c0646w.b()).a();
        try {
            C0550e c0550eA = this.f43999b.a(gVarA.a(), map);
            return new com.huawei.hms.scankit.aiscan.common.x(c0550eA.d(), c0550eA.c(), gVarA.d(), BarcodeFormat.DATA_MATRIX);
        } catch (C0546a e7) {
            if (gVarA.d() == null || _a.f44292c) {
                throw e7;
            }
            double dSqrt = Math.sqrt(Math.pow(gVarA.d()[0].b() - gVarA.d()[1].b(), 2.0d) + Math.pow(gVarA.d()[0].c() - gVarA.d()[1].c(), 2.0d));
            double dSqrt2 = Math.sqrt(Math.pow(gVarA.d()[0].b() - gVarA.d()[3].b(), 2.0d) + Math.pow(gVarA.d()[0].c() - gVarA.d()[3].c(), 2.0d));
            if (this.f43999b.a() == null || Math.abs(dSqrt - dSqrt2) / dSqrt >= 0.1d) {
                throw e7;
            }
            return new com.huawei.hms.scankit.aiscan.common.x(null, null, gVarA.d(), BarcodeFormat.DATA_MATRIX);
        }
    }
}
