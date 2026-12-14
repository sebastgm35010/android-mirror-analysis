package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.aef.ea;
import com.google.android.libraries.navigation.internal.aef.eb;
import com.google.android.libraries.navigation.internal.aef.ec;
import com.google.android.libraries.navigation.internal.aef.ed;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.ju.t;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ys.by;
import com.google.android.libraries.navigation.internal.ys.cb;
import com.google.android.libraries.navigation.internal.ys.ce;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f27036a;

    /* JADX WARN: Illegal instructions before constructor call */
    public k(com.google.android.libraries.navigation.internal.mb.b bVar, t tVar) {
        long jC = bVar.c();
        super(jC, jC);
        this.f27036a = tVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final synchronized er a() {
        em emVar;
        try {
            emVar = new em();
            int i7 = 0;
            while (true) {
                er erVar = ((com.google.android.libraries.navigation.internal.ju.f) this.f27036a).f26969a;
                if (i7 < ((lr) erVar).f40144c) {
                    com.google.android.libraries.navigation.internal.ju.n nVar = (com.google.android.libraries.navigation.internal.ju.n) erVar.get(i7);
                    by byVar = (by) cb.f40803a.q();
                    int i8 = nVar.a().f40846a;
                    if (!byVar.f15117b.G()) {
                        byVar.x();
                    }
                    cb cbVar = (cb) byVar.f15117b;
                    cbVar.f40805b |= 1;
                    cbVar.f40806c = i8;
                    nVar.d();
                    if (nVar.b() != null) {
                        byVar.E(com.google.android.libraries.navigation.internal.ys.t.f40879b, nVar.b());
                    }
                    nVar.c();
                    emVar.h((cb) byVar.v());
                    i7++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return emVar.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            ec ecVar = (ec) ed.f16753a.q();
            er erVarA = a();
            int i7 = ((lr) erVarA).f40144c;
            for (int i8 = 0; i8 < i7; i8++) {
                by byVar = (by) cb.f40803a.r((cb) erVarA.get(i8));
                if (!byVar.f15117b.G()) {
                    byVar.x();
                }
                ((cb) byVar.f15117b).f40808e = bj.f15127a;
                ecVar.c(byVar);
            }
            by byVar2 = (by) cb.f40803a.q();
            int i9 = com.google.android.libraries.navigation.internal.ys.l.f40849d.f40846a;
            if (!byVar2.f15117b.G()) {
                byVar2.x();
            }
            cb cbVar = (cb) byVar2.f15117b;
            cbVar.f40805b |= 1;
            cbVar.f40806c = i9;
            for (int i10 = 0; i10 < ((lr) erVarA).f40144c; i10++) {
                byVar2.a(i10);
            }
            ecVar.c(byVar2);
            ak akVarC = c();
            t tVar = this.f27036a;
            if (!akVarC.f15117b.G()) {
                akVarC.x();
            }
            ce ceVar = ((com.google.android.libraries.navigation.internal.ju.f) tVar).f26970b;
            al alVar = (al) akVarC.f15117b;
            al alVar2 = al.f13174a;
            alVar.f13176b |= 64;
            alVar.f13179e = ((com.google.android.libraries.navigation.internal.ys.p) ceVar).f40853a;
            ea eaVar = (ea) eb.f16745a.q();
            if (!eaVar.f15117b.G()) {
                eaVar.x();
            }
            eb ebVar = (eb) eaVar.f15117b;
            ed edVar = (ed) ecVar.v();
            edVar.getClass();
            ebVar.f16749d = edVar;
            ebVar.f16748c = 4;
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar = (lc) lbVar.f15117b;
            eb ebVar2 = (eb) eaVar.v();
            lc lcVar2 = lc.f17489a;
            ebVar2.getClass();
            lcVar.f17502m = ebVar2;
            lcVar.f17491b |= 8192;
            al alVar3 = (al) akVarC.v();
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar3 = (lc) lbVar.f15117b;
            alVar3.getClass();
            lcVar3.f17495f = alVar3;
            lcVar3.f17491b = 4 | lcVar3.f17491b;
        } catch (Throwable th) {
            throw th;
        }
    }
}
