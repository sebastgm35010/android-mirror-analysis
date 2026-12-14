package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Z extends AbstractC0572da {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AbstractC0572da f44289h = new T();

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    public boolean a(int i7, int i8, C0650x c0650x) {
        return c0650x.a(i8, (i8 - i7) + i8, false, false);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, int[] iArr, Map<EnumC0549d, ?> map) throws C0546a {
        return a(this.f44289h.a(i7, c0650x, iArr, map));
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da, com.huawei.hms.scankit.p.Y
    public com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, Map<EnumC0549d, ?> map) throws C0546a {
        return a(this.f44289h.a(i7, c0650x, map));
    }

    @Override // com.huawei.hms.scankit.p.Y, com.huawei.hms.scankit.aiscan.common.t
    public com.huawei.hms.scankit.aiscan.common.x a(C0646w c0646w, Map<EnumC0549d, ?> map) throws C0546a {
        return a(this.f44289h.a(c0646w, map));
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    BarcodeFormat a() {
        return BarcodeFormat.UPC_A;
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    protected int a(C0650x c0650x, int[] iArr, StringBuilder sb) throws C0546a {
        return this.f44289h.a(c0650x, iArr, sb);
    }

    private static com.huawei.hms.scankit.aiscan.common.x a(com.huawei.hms.scankit.aiscan.common.x xVar) throws C0546a {
        String strI = xVar.i();
        if (strI.charAt(0) == '0') {
            return new com.huawei.hms.scankit.aiscan.common.x(strI.substring(1), null, xVar.h(), BarcodeFormat.UPC_A);
        }
        throw C0546a.a();
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    boolean a(int[] iArr, int[] iArr2) throws C0546a {
        int i7 = iArr2[1];
        int i8 = i7 - iArr2[0];
        int i9 = iArr[1];
        int i10 = iArr[0];
        return Math.abs(((int) Math.round(((double) (i7 - i10)) / (((double) (i8 + (i9 - i10))) / 6.0d))) + (-113)) <= 5;
    }
}
