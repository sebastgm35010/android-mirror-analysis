package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class Xa implements com.huawei.hms.scankit.aiscan.common.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Na f44271a = new Na();

    public static void a(com.huawei.hms.scankit.aiscan.common.m mVar) {
        int iA = mVar.a();
        if (iA == mVar.c() && iA == 805) {
            _a.f44307r[0] = true;
        }
    }

    public static void a(com.huawei.hms.scankit.aiscan.common.m mVar, com.huawei.hms.scankit.aiscan.common.x xVar) {
        boolean z6;
        int iA = mVar.a();
        int iC = mVar.c();
        while (true) {
            if (_a.f44308s.size() == 0) {
                z6 = false;
                break;
            }
            int iIntValue = _a.f44308s.pop().intValue();
            if (iIntValue != 0 && iA % iIntValue == 0) {
                z6 = true;
                break;
            }
        }
        if (iA != iC || !z6 || xVar == null || xVar.h() == null) {
            return;
        }
        if ((Math.max(Math.max(xVar.h()[0].b(), xVar.h()[1].b()), xVar.h()[2].b()) - Math.min(Math.min(xVar.h()[0].b(), xVar.h()[1].b()), xVar.h()[2].b())) * (Math.max(Math.max(xVar.h()[0].c(), xVar.h()[1].c()), xVar.h()[2].c()) - Math.min(Math.min(xVar.h()[0].c(), xVar.h()[1].c()), xVar.h()[2].c())) > ((double) (iA * iC)) * 0.8d) {
            _a.f44307r[1] = true;
        }
    }

    @Override // com.huawei.hms.scankit.aiscan.common.t
    public final com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, Map<EnumC0549d, ?> map) throws C0546a {
        C0550e c0550eA;
        boolean z6 = true;
        _a.f44295f++;
        try {
            com.huawei.hms.scankit.aiscan.common.g gVarA = new Oa(c0646w.b()).a(map);
            int iA = a(gVarA);
            boolean z7 = iA > 0;
            try {
                c0550eA = this.f44271a.a(gVarA.a(), map);
                z6 = false;
            } catch (Exception unused) {
                c0550eA = null;
            }
            if (_a.f44292c) {
                if (z6 && iA >= 2) {
                    return new com.huawei.hms.scankit.aiscan.common.x(null, null, gVarA.b(), BarcodeFormat.QR_CODE);
                }
            } else if (z6 && z7) {
                return new com.huawei.hms.scankit.aiscan.common.x(null, null, gVarA.b(), BarcodeFormat.QR_CODE);
            }
            if (z6) {
                throw C0546a.a();
            }
            if (c0550eA == null) {
                return null;
            }
            com.huawei.hms.scankit.aiscan.common.z[] zVarArrD = gVarA.d();
            if (c0550eA.b() instanceof Wa) {
                ((Wa) c0550eA.b()).a(zVarArrD);
            }
            com.huawei.hms.scankit.aiscan.common.x xVar = new com.huawei.hms.scankit.aiscan.common.x(c0550eA.d(), c0550eA.c(), zVarArrD, BarcodeFormat.QR_CODE);
            xVar.b(gVarA.b());
            return xVar;
        } catch (C0546a unused2) {
            throw C0546a.a();
        }
    }

    private int a(com.huawei.hms.scankit.aiscan.common.g gVar) {
        _a.f44294e = gVar.c();
        C0654y c0654yA = gVar.a();
        int[] iArr = {3, c0654yA.d() - 4, 3};
        int[] iArr2 = {3, 3, c0654yA.b() - 4};
        int i7 = 0;
        for (int i8 = 0; i8 < 3; i8++) {
            if (a(c0654yA, iArr[i8], iArr2[i8])) {
                i7++;
            }
        }
        return i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private boolean a(C0654y c0654y, int i7, int i8) {
        if (c0654y == null || c0654y.b() < 21 || c0654y.d() < 21) {
            return false;
        }
        ?? B = c0654y.b(i7, i8);
        int i9 = B;
        if (c0654y.b(i7 + 1, i8)) {
            i9 = B + 1;
        }
        int i10 = i9;
        if (!c0654y.b(i7 + 2, i8)) {
            i10 = i9 + 1;
        }
        int i11 = i10;
        if (c0654y.b(i7 + 3, i8)) {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (c0654y.b(i7 - 1, i8)) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (!c0654y.b(i7 - 2, i8)) {
            i13 = i12 + 1;
        }
        int i14 = i13;
        if (c0654y.b(i7 - 3, i8)) {
            i14 = i13 + 1;
        }
        int i15 = i14;
        if (c0654y.b(i7, i8 + 1)) {
            i15 = i14 + 1;
        }
        int i16 = i15;
        if (!c0654y.b(i7, i8 + 2)) {
            i16 = i15 + 1;
        }
        int i17 = i16;
        if (c0654y.b(i7, i8 + 3)) {
            i17 = i16 + 1;
        }
        int i18 = i17;
        if (c0654y.b(i7, i8 - 1)) {
            i18 = i17 + 1;
        }
        int i19 = i18;
        if (!c0654y.b(i7, i8 - 2)) {
            i19 = i18 + 1;
        }
        int i20 = i19;
        if (c0654y.b(i7, i8 - 3)) {
            i20 = i19 + 1;
        }
        return i20 > 10;
    }
}
