package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;
import com.google.android.libraries.navigation.internal.yu.az;
import com.google.android.libraries.navigation.internal.yu.ba;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f27034a = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final fu f27035d;

    public i(fu fuVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        super(bVar.c());
        this.f27035d = fuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g, com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            ak akVarC = c();
            int i7 = com.google.android.libraries.navigation.internal.ys.p.C.f40853a;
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
        try {
            super.y(atVar);
            ba baVar = ((au) atVar.f15117b).f41030s;
            if (baVar == null) {
                baVar = ba.f41050a;
            }
            bb bbVar = (bb) baVar.H(5);
            bbVar.z(baVar);
            az azVar = (az) bbVar;
            nj njVarListIterator = this.f27035d.listIterator();
            while (njVarListIterator.hasNext()) {
                com.google.android.libraries.navigation.internal.acx.b bVarB = b.b((com.google.android.libraries.navigation.internal.db.a) njVarListIterator.next());
                if (!azVar.f15117b.G()) {
                    azVar.x();
                }
                ba baVar2 = (ba) azVar.f15117b;
                bVarB.getClass();
                bq bqVar = baVar2.f41052b;
                if (!bqVar.c()) {
                    baVar2.f41052b = bi.w(bqVar);
                }
                baVar2.f41052b.h(bVarB.f14904l);
            }
            ba baVar3 = (ba) azVar.v();
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            baVar3.getClass();
            auVar.f41030s = baVar3;
            auVar.f41014c |= 1;
        } catch (Throwable th) {
            throw th;
        }
    }
}
