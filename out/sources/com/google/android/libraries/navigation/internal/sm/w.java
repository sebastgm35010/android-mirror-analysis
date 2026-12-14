package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bt;
import com.google.android.libraries.navigation.internal.di.an;
import com.google.android.libraries.navigation.internal.di.ao;
import com.google.android.libraries.navigation.internal.yv.Cdo;
import com.google.android.libraries.navigation.internal.yv.di;
import com.google.android.libraries.navigation.internal.yv.dj;
import com.google.android.libraries.navigation.internal.yv.dk;
import com.google.android.libraries.navigation.internal.yv.dl;
import com.google.android.libraries.navigation.internal.yv.dm;
import com.google.android.libraries.navigation.internal.yv.dn;
import com.google.android.libraries.navigation.internal.yv.dp;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f35813a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ao f35814b = ao.f22630a;

    public static dp a(ao aoVar, ao aoVar2, long j7, long j8, v vVar) {
        int i7;
        int i8;
        int i9;
        boolean z6;
        char c7;
        int iB = b(aoVar, vVar);
        int iB2 = b(aoVar2, vVar);
        int iC = iB;
        int iC2 = iB2;
        while (true) {
            i7 = 0;
            i8 = 1;
            i9 = -1;
            if (iC == -1) {
                z6 = false;
                break;
            }
            if (iC2 == -1) {
                z6 = false;
                iC2 = -1;
                break;
            }
            if (((an) aoVar.f22632b.get(iC)).f22625b != ((an) aoVar2.f22632b.get(iC2)).f22625b) {
                z6 = true;
                break;
            }
            iC = c(aoVar, iC, vVar);
            iC2 = c(aoVar2, iC2, vVar);
        }
        if (iC == -1 && iC2 == -1 && !z6) {
            return null;
        }
        HashMap map = new HashMap(aoVar.f22632b.size());
        while (iB != -1) {
            Long lValueOf = Long.valueOf(((an) aoVar.f22632b.get(iB)).f22625b);
            if (!map.containsKey(lValueOf)) {
                map.put(lValueOf, new t(iB, i7));
            }
            iB = c(aoVar, iB, vVar);
            i7++;
        }
        di diVar = (di) dp.f41712a.q();
        int i10 = (int) j7;
        if (!diVar.f15117b.G()) {
            diVar.x();
        }
        bi biVar = diVar.f15117b;
        dp dpVar = (dp) biVar;
        dpVar.f41714b |= 1;
        dpVar.f41715c = i10;
        int i11 = (int) j8;
        if (!biVar.G()) {
            diVar.x();
        }
        dp dpVar2 = (dp) diVar.f15117b;
        char c8 = 2;
        dpVar2.f41714b |= 2;
        dpVar2.f41717e = i11;
        long j9 = 0;
        dk dkVar = null;
        while (iB2 != i9) {
            long j10 = ((an) aoVar2.f22632b.get(iB2)).f22625b;
            t tVar = (t) map.get(Long.valueOf(j10));
            if (tVar != null) {
                if (dkVar != null) {
                    dj djVar = (dj) Cdo.f41708a.q();
                    dl dlVar = (dl) dkVar.v();
                    if (!djVar.f15117b.G()) {
                        djVar.x();
                    }
                    Cdo cdo = (Cdo) djVar.f15117b;
                    dlVar.getClass();
                    cdo.f41711c = dlVar;
                    cdo.f41710b = i8;
                    diVar.a((Cdo) djVar.v());
                }
                int i12 = tVar.f35809a;
                int i13 = tVar.f35810b;
                dj djVar2 = (dj) Cdo.f41708a.q();
                dm dmVar = (dm) dn.f41703a.q();
                if (!dmVar.f15117b.G()) {
                    dmVar.x();
                }
                dn dnVar = (dn) dmVar.f15117b;
                dnVar.f41705b |= i8;
                dnVar.f41706c = i13;
                int i14 = i13;
                int i15 = i12;
                while (i12 != i9 && iB2 != i9 && ((an) aoVar.f22632b.get(i12)).f22625b == ((an) aoVar2.f22632b.get(iB2)).f22625b) {
                    int iC3 = c(aoVar, i12, vVar);
                    iB2 = c(aoVar2, iB2, vVar);
                    i14++;
                    i9 = -1;
                    i15 = i12;
                    i12 = iC3;
                }
                j9 = ((an) aoVar.f22632b.get(i15)).f22625b;
                if (!dmVar.f15117b.G()) {
                    dmVar.x();
                }
                dn dnVar2 = (dn) dmVar.f15117b;
                dnVar2.f41705b |= 2;
                dnVar2.f41707d = i14;
                if (!djVar2.f15117b.G()) {
                    djVar2.x();
                }
                Cdo cdo2 = (Cdo) djVar2.f15117b;
                dn dnVar3 = (dn) dmVar.v();
                dnVar3.getClass();
                cdo2.f41711c = dnVar3;
                c7 = 2;
                cdo2.f41710b = 2;
                diVar.a((Cdo) djVar2.v());
                dkVar = null;
            } else {
                c7 = c8;
                if (dkVar == null) {
                    dkVar = (dk) dl.f41699a.q();
                }
                long jD = d(j10);
                long jD2 = d(j9);
                if (!dkVar.f15117b.G()) {
                    dkVar.x();
                }
                dl dlVar2 = (dl) dkVar.f15117b;
                dl dlVar3 = dl.f41699a;
                bt btVar = dlVar2.f41701b;
                if (!btVar.c()) {
                    dlVar2.f41701b = bi.x(btVar);
                }
                dlVar2.f41701b.f(jD - jD2);
                int size = ((an) aoVar2.f22632b.get(iB2)).f22628e.size();
                if (!dkVar.f15117b.G()) {
                    dkVar.x();
                }
                dl dlVar4 = (dl) dkVar.f15117b;
                bq bqVar = dlVar4.f41702c;
                if (!bqVar.c()) {
                    dlVar4.f41702c = bi.w(bqVar);
                }
                dlVar4.f41702c.h(size);
                iB2 = c(aoVar2, iB2, vVar);
                j9 = j10;
            }
            c8 = c7;
            i8 = 1;
            i9 = -1;
        }
        if (dkVar != null) {
            dj djVar3 = (dj) Cdo.f41708a.q();
            dl dlVar5 = (dl) dkVar.v();
            if (!djVar3.f15117b.G()) {
                djVar3.x();
            }
            Cdo cdo3 = (Cdo) djVar3.f15117b;
            dlVar5.getClass();
            cdo3.f41711c = dlVar5;
            cdo3.f41710b = 1;
            diVar.a((Cdo) djVar3.v());
        }
        return (dp) diVar.v();
    }

    private static int b(ao aoVar, v vVar) {
        if (aoVar.f22632b.size() == 0) {
            return -1;
        }
        int i7 = 0;
        while (i7 < aoVar.f22632b.size() && !vVar.a((an) aoVar.f22632b.get(i7))) {
            i7++;
        }
        return i7;
    }

    private static int c(ao aoVar, int i7, v vVar) {
        for (Integer num : ((an) aoVar.f22632b.get(i7)).f22628e) {
            if (vVar.a((an) aoVar.f22632b.get(num.intValue()))) {
                return num.intValue();
            }
        }
        return -1;
    }

    private static long d(long j7) {
        return j7 & 4503599627370495L;
    }
}
