package com.google.android.libraries.navigation.internal.cr;

import androidx.annotation.ColorInt;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public final class cl implements at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.r f21797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ck f21799c;

    public cl(com.google.android.libraries.geo.mapcore.api.model.r rVar, @ColorInt int i7, ck ckVar) {
        this.f21797a = rVar;
        this.f21798b = i7;
        this.f21799c = ckVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.cr.at
    public final Object a(bx bxVar, int i7) {
        int i8 = i7;
        ck ckVar = this.f21799c;
        int i9 = this.f21798b;
        c cVar = new c(i9, i8, ckVar);
        w wVar = bxVar.f21734d;
        if (!wVar.f21868c.containsKey(cVar)) {
            com.google.android.libraries.navigation.internal.nu.au auVar = (com.google.android.libraries.navigation.internal.nu.au) wVar.f21866a.a();
            er erVar = ckVar == ck.INTERMEDIATE ? cm.f21800a : cm.f21801b;
            fv fvVar = (fv) fy.f12099a.q();
            int i10 = 0;
            while (i10 < ((lr) erVar).f40144c) {
                com.google.android.libraries.navigation.internal.ya.ao aoVar = (com.google.android.libraries.navigation.internal.ya.ao) erVar.get(i10);
                da daVar = (da) db.f11764a.q();
                int iIntValue = ((Integer) aoVar.f39444a).intValue();
                if (!daVar.f15117b.G()) {
                    daVar.x();
                }
                db dbVar = (db) daVar.f15117b;
                dbVar.f11766b |= 1;
                dbVar.f11767c = iIntValue;
                float fFloatValue = ((Float) aoVar.f39445b).floatValue();
                com.google.android.libraries.navigation.internal.ace.ar arVar = (com.google.android.libraries.navigation.internal.ace.ar) com.google.android.libraries.navigation.internal.ace.ay.f11519a.q();
                if (!arVar.f15117b.G()) {
                    arVar.x();
                }
                com.google.android.libraries.navigation.internal.ace.ay ayVar = (com.google.android.libraries.navigation.internal.ace.ay) arVar.f15117b;
                ayVar.f11521b |= 4;
                ayVar.f11526g = i8;
                hz hzVar = hz.f12260a;
                hy hyVar = (hy) hzVar.q();
                if (!hyVar.f15117b.G()) {
                    hyVar.x();
                }
                hz hzVar2 = (hz) hyVar.f15117b;
                hzVar2.f12262b |= 1;
                hzVar2.f12263c = i9;
                int iA = cm.a(fFloatValue);
                if (!hyVar.f15117b.G()) {
                    hyVar.x();
                }
                hz hzVar3 = (hz) hyVar.f15117b;
                hzVar3.f12262b |= 8;
                hzVar3.f12265e = iA;
                arVar.c(hyVar);
                hy hyVar2 = (hy) hzVar.q();
                if (!hyVar2.f15117b.G()) {
                    hyVar2.x();
                }
                hz hzVar4 = (hz) hyVar2.f15117b;
                hzVar4.f12262b |= 1;
                hzVar4.f12263c = -1;
                int iA2 = cm.a(fFloatValue - 3.0f);
                if (!hyVar2.f15117b.G()) {
                    hyVar2.x();
                }
                hz hzVar5 = (hz) hyVar2.f15117b;
                hzVar5.f12262b |= 8;
                hzVar5.f12265e = iA2;
                arVar.c(hyVar2);
                com.google.android.libraries.navigation.internal.ace.ay ayVar2 = (com.google.android.libraries.navigation.internal.ace.ay) arVar.v();
                if (!daVar.f15117b.G()) {
                    daVar.x();
                }
                db dbVar2 = (db) daVar.f15117b;
                ayVar2.getClass();
                dbVar2.f11768d = ayVar2;
                dbVar2.f11766b |= 2;
                fvVar.c(daVar);
                i10++;
                i8 = i7;
            }
            wVar.f21868c.put(cVar, auVar.a((fy) fvVar.v()));
        }
        com.google.android.libraries.geo.mapcore.api.model.r rVar = this.f21797a;
        return ((com.google.android.libraries.navigation.internal.nw.h) wVar.f21867b.a()).c(rVar.f3765a, rVar.f3766b, 16, 1.0f, false, (com.google.android.libraries.navigation.internal.nu.an) wVar.f21868c.get(cVar), true, true, 2);
    }
}
