package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.ea;
import com.google.android.libraries.navigation.internal.aef.eb;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final er f27037a;

    /* JADX WARN: Illegal instructions before constructor call */
    public l(com.google.android.libraries.navigation.internal.mb.b bVar) {
        long jC = bVar.c();
        super(jC, jC);
        int i7 = er.f39868d;
        this.f27037a = lr.f40142a;
    }

    public abstract eb a();

    @Override // com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            eb ebVar = eb.f16745a;
            ea eaVar = (ea) ebVar.q();
            if (!eaVar.f15117b.G()) {
                eaVar.x();
            }
            eb ebVar2 = (eb) eaVar.f15117b;
            bz bzVar = ebVar2.f16751f;
            if (!bzVar.c()) {
                ebVar2.f16751f = bi.y(bzVar);
            }
            com.google.android.libraries.navigation.internal.adh.b.n(this.f27037a, ebVar2.f16751f);
            eb ebVar3 = (eb) eaVar.v();
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar = (lc) lbVar.f15117b;
            lc lcVar2 = lc.f17489a;
            ebVar3.getClass();
            lcVar.f17502m = ebVar3;
            lcVar.f17491b |= 8192;
            eb ebVarA = a();
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar3 = (lc) lbVar.f15117b;
            ebVarA.getClass();
            eb ebVar4 = lcVar3.f17502m;
            if (ebVar4 == null || ebVar4 == ebVar) {
                lcVar3.f17502m = ebVarA;
            } else {
                ea eaVar2 = (ea) ebVar.r(ebVar4);
                eaVar2.z(ebVarA);
                lcVar3.f17502m = (eb) eaVar2.w();
            }
            lcVar3.f17491b |= 8192;
        } catch (Throwable th) {
            throw th;
        }
    }
}
