package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0643va implements com.huawei.hms.scankit.aiscan.common.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.huawei.hms.scankit.aiscan.common.x[] f44589a = new com.huawei.hms.scankit.aiscan.common.x[0];

    private static int b(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2) {
        if (zVar == null || zVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(zVar.b() - zVar2.b());
    }

    @Override // com.huawei.hms.scankit.aiscan.common.t
    public com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, Map<EnumC0549d, ?> map) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.x xVar;
        com.huawei.hms.scankit.aiscan.common.x[] xVarArrA = a(c0646w, map, false);
        if (xVarArrA.length == 0 || (xVar = xVarArrA[0]) == null) {
            throw C0546a.a();
        }
        return xVar;
    }

    private static int b(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        return Math.min(Math.min(b(zVarArr[0], zVarArr[4]), (b(zVarArr[6], zVarArr[2]) * 17) / 18), Math.min(b(zVarArr[1], zVarArr[5]), (b(zVarArr[7], zVarArr[3]) * 17) / 18));
    }

    private static com.huawei.hms.scankit.aiscan.common.x[] a(C0646w c0646w, Map<EnumC0549d, ?> map, boolean z6) throws C0546a {
        ArrayList arrayList = new ArrayList();
        C0639ua c0639uaA = C0616oa.a(c0646w, map, z6);
        for (com.huawei.hms.scankit.aiscan.common.z[] zVarArr : c0639uaA.b()) {
            C0550e c0550eA = C0651xa.a(c0639uaA.a(), zVarArr[4], zVarArr[5], zVarArr[6], zVarArr[7], b(zVarArr), a(zVarArr), map);
            if (C0616oa.a()) {
                for (int i7 = 0; i7 < zVarArr.length; i7++) {
                    if (zVarArr[i7] != null) {
                        zVarArr[i7] = new com.huawei.hms.scankit.aiscan.common.z((c0646w.e() - 1) - zVarArr[i7].b(), (c0646w.c() - 1) - zVarArr[i7].c());
                    }
                }
            }
            if (zVarArr.length == 8) {
                com.huawei.hms.scankit.aiscan.common.z zVar = zVarArr[0];
                if (zVar == null && zVarArr[1] == null && zVarArr[4] == null && zVarArr[5] == null) {
                    zVarArr[0] = zVarArr[6];
                    zVarArr[1] = zVarArr[7];
                    zVarArr[4] = zVarArr[2];
                    zVarArr[5] = zVarArr[3];
                } else if (zVarArr[2] == null && zVarArr[3] == null && zVarArr[6] == null && zVarArr[7] == null) {
                    zVarArr[2] = zVarArr[4];
                    zVarArr[3] = zVarArr[5];
                    zVarArr[6] = zVar;
                    zVarArr[7] = zVarArr[1];
                }
                arrayList.add(new com.huawei.hms.scankit.aiscan.common.x(c0550eA.d(), c0550eA.c(), zVarArr, BarcodeFormat.PDF_417));
            } else {
                throw C0546a.a("pdf417 points size incorrect!");
            }
        }
        return (com.huawei.hms.scankit.aiscan.common.x[]) arrayList.toArray(f44589a);
    }

    private static int a(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2) {
        if (zVar == null || zVar2 == null) {
            return 0;
        }
        return (int) Math.abs(zVar.b() - zVar2.b());
    }

    private static int a(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        return Math.max(Math.max(a(zVarArr[0], zVarArr[4]), (a(zVarArr[6], zVarArr[2]) * 17) / 18), Math.max(a(zVarArr[1], zVarArr[5]), (a(zVarArr[7], zVarArr[3]) * 17) / 18));
    }
}
