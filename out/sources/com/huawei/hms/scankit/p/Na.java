package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.aiscan.common.C0550e;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Na {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.u f44113a = new com.huawei.hms.scankit.aiscan.common.u(com.huawei.hms.scankit.aiscan.common.h.f43744e);

    public C0550e a(C0654y c0654y, Map<EnumC0549d, ?> map) throws C0546a {
        Aa aa = new Aa(c0654y);
        try {
            return a(aa, map);
        } catch (C0546a e7) {
            try {
                aa.e();
                aa.a(true);
                aa.d();
                aa.c();
                aa.a();
                C0550e c0550eA = a(aa, map);
                c0550eA.a(new Wa(true));
                return c0550eA;
            } catch (C0546a unused) {
                throw e7;
            }
        }
    }

    private C0550e a(Aa aa, Map<EnumC0549d, ?> map) throws C0546a {
        Ya yaD = aa.d();
        Pa paB = aa.c().b();
        Ba[] baArrA = Ba.a(aa.b(), yaD, paB);
        int iB = 0;
        for (Ba ba : baArrA) {
            iB += ba.b();
        }
        byte[] bArr = new byte[iB];
        int i7 = 0;
        for (Ba ba2 : baArrA) {
            byte[] bArrA = ba2.a();
            int iB2 = ba2.b();
            a(bArrA, iB2);
            int i8 = 0;
            while (i8 < iB2) {
                bArr[i7] = bArrA[i8];
                i8++;
                i7++;
            }
        }
        return Ma.a(bArr, yaD, paB, map);
    }

    private void a(byte[] bArr, int i7) throws C0546a {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = bArr[i8] & 255;
        }
        try {
            this.f44113a.a(iArr, bArr.length - i7);
            for (int i9 = 0; i9 < i7; i9++) {
                bArr[i9] = (byte) iArr[i9];
            }
        } catch (C0546a unused) {
            throw C0546a.a();
        }
    }
}
