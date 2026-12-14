package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yu.aq;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;
import com.google.android.libraries.navigation.internal.yu.cs;
import com.google.android.libraries.navigation.internal.yu.x;
import com.google.android.libraries.navigation.internal.yu.y;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aef.f f27020a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yu.o f27021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final cs f27022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final aq f27023f;

    public d(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.aef.f fVar, com.google.android.libraries.navigation.internal.yu.o oVar, cs csVar, aq aqVar) {
        super(bVar.c());
        this.f27020a = fVar;
        this.f27021d = oVar;
        this.f27022e = csVar;
        this.f27023f = aqVar;
    }

    private final synchronized void w(x xVar) {
        try {
            com.google.android.libraries.navigation.internal.aef.f fVar = this.f27020a;
            if (fVar != null) {
                ar.q(fVar);
                if (!xVar.f15117b.G()) {
                    xVar.x();
                }
                y yVar = (y) xVar.f15117b;
                y yVar2 = y.f41434a;
                yVar.f41437c = fVar.M;
                yVar.f41436b |= 1;
            }
            com.google.android.libraries.navigation.internal.yu.o oVar = this.f27021d;
            if (oVar != null) {
                ar.q(oVar);
                if (!xVar.f15117b.G()) {
                    xVar.x();
                }
                y yVar3 = (y) xVar.f15117b;
                y yVar4 = y.f41434a;
                yVar3.f41438d = oVar;
                yVar3.f41436b |= 2;
            }
            cs csVar = this.f27022e;
            if (csVar != null) {
                ar.q(csVar);
                if (!xVar.f15117b.G()) {
                    xVar.x();
                }
                y yVar5 = (y) xVar.f15117b;
                y yVar6 = y.f41434a;
                yVar5.f41439e = csVar;
                yVar5.f41436b |= 4;
            }
            aq aqVar = this.f27023f;
            if (aqVar != null) {
                ar.q(aqVar);
                if (!xVar.f15117b.G()) {
                    xVar.x();
                }
                y yVar7 = (y) xVar.f15117b;
                y yVar8 = y.f41434a;
                yVar7.f41440f = aqVar;
                yVar7.f41436b |= 64;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g, com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            ak akVarC = c();
            int i7 = com.google.android.libraries.navigation.internal.ys.p.BX.f40853a;
            if (!akVarC.f15117b.G()) {
                akVarC.x();
            }
            al alVar = (al) akVarC.f15117b;
            al alVar2 = al.f13174a;
            alVar.f13176b |= 64;
            alVar.f13179e = i7;
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar = (lc) lbVar.f15117b;
            al alVar3 = (al) akVarC.v();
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
            y yVar = ((au) atVar.f15117b).f41017f;
            if (yVar == null) {
                yVar = y.f41434a;
            }
            bb bbVar = (bb) yVar.H(5);
            bbVar.z(yVar);
            x xVar = (x) bbVar;
            w(xVar);
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            y yVar2 = (y) xVar.v();
            yVar2.getClass();
            auVar.f41017f = yVar2;
            auVar.f41013b |= 64;
        } catch (Throwable th) {
            throw th;
        }
    }
}
