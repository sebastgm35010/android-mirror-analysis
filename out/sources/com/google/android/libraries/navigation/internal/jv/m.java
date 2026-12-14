package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.ju.ad;
import com.google.android.libraries.navigation.internal.ju.ae;
import com.google.android.libraries.navigation.internal.ju.x;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ys.cb;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;
import com.google.android.libraries.navigation.internal.yu.ct;
import com.google.android.libraries.navigation.internal.yu.cu;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ad f27038a;

    public m(ad adVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        super(bVar.c());
        this.f27038a = adVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g, com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            ak akVarC = c();
            int i7 = com.google.android.libraries.navigation.internal.ys.p.D.f40853a;
            if (!akVarC.f15117b.G()) {
                akVarC.x();
            }
            al alVar = (al) akVarC.f15117b;
            al alVar2 = al.f13174a;
            alVar.f13176b |= 64;
            alVar.f13179e = i7;
            al alVar3 = (al) akVarC.v();
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar = (lc) lbVar.f15117b;
            lc lcVar2 = lc.f17489a;
            alVar3.getClass();
            lcVar.f17495f = alVar3;
            lcVar.f17491b |= 4;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g
    public final synchronized void y(at atVar) {
        cf cfVarA;
        try {
            super.y(atVar);
            ct ctVar = (ct) cu.f41208a.q();
            synchronized (this.f27038a) {
                try {
                    Integer num = ((x) this.f27038a).f27000b;
                    ar.q(num);
                    int iIntValue = num.intValue();
                    if (!ctVar.f15117b.G()) {
                        ctVar.x();
                    }
                    cu cuVar = (cu) ctVar.f15117b;
                    cuVar.f41210b |= 1;
                    cuVar.f41212d = iIntValue;
                    cfVarA = this.f27038a.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (cfVarA != null) {
                cb cbVarB = ae.b(cfVarA);
                if (!ctVar.f15117b.G()) {
                    ctVar.x();
                }
                cu cuVar2 = (cu) ctVar.f15117b;
                cbVarB.getClass();
                bz bzVar = cuVar2.f41211c;
                if (!bzVar.c()) {
                    cuVar2.f41211c = bi.y(bzVar);
                }
                cuVar2.f41211c.add(cbVarB);
            }
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            cu cuVar3 = (cu) ctVar.v();
            au auVar2 = au.f41011a;
            cuVar3.getClass();
            auVar.f41027p = cuVar3;
            auVar.f41013b |= 131072;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
