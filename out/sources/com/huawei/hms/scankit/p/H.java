package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private K f44029b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.u f44028a = new com.huawei.hms.scankit.aiscan.common.u(com.huawei.hms.scankit.aiscan.common.h.f43745f);

    public C0550e a(C0654y c0654y, Map<EnumC0549d, ?> map) throws C0546a {
        C c7 = new C(c0654y);
        K kA = c7.a();
        this.f44029b = kA;
        D[] dArrA = D.a(c7.b(), kA);
        int iB = 0;
        for (D d7 : dArrA) {
            iB += d7.b();
        }
        byte[] bArr = new byte[iB];
        int length = dArrA.length;
        for (int i7 = 0; i7 < length; i7++) {
            D d8 = dArrA[i7];
            byte[] bArrA = d8.a();
            int iB2 = d8.b();
            a(bArrA, iB2);
            for (int i8 = 0; i8 < iB2; i8++) {
                bArr[(i8 * length) + i7] = bArrA[i8];
            }
        }
        return G.a(bArr, map);
    }

    private void a(byte[] bArr, int i7) throws C0546a {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = bArr[i8] & 255;
        }
        try {
            this.f44028a.a(iArr, bArr.length - i7);
            for (int i9 = 0; i9 < i7; i9++) {
                bArr[i9] = (byte) iArr[i9];
            }
        } catch (C0546a unused) {
            throw C0546a.a();
        }
    }

    public K a() {
        return this.f44029b;
    }
}
