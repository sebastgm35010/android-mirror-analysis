package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ez f27011a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yu.i f27012d;

    static {
        ev evVar = new ev();
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.APP_STARTED_COLD, com.google.android.libraries.navigation.internal.ys.p.f40873v);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.APP_STARTED_HOT, com.google.android.libraries.navigation.internal.ys.p.f40871t);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.APP_BACKGROUNDED, com.google.android.libraries.navigation.internal.ys.p.f40866o);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.APP_CRASHED, com.google.android.libraries.navigation.internal.ys.p.f40867p);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.APP_LOADED_WITH_NO_LABELS_ON_MAP, com.google.android.libraries.navigation.internal.ys.p.f40870s);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.EXTERNAL_INVOCATION_STARTED, com.google.android.libraries.navigation.internal.ys.p.f40869r);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.EXTERNAL_INVOCATION_COMPLETED, com.google.android.libraries.navigation.internal.ys.p.f40868q);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.PROJECTED_APP_STARTED_COLD, com.google.android.libraries.navigation.internal.ys.p.BV);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.PROJECTED_APP_STARTED_HOT, com.google.android.libraries.navigation.internal.ys.p.BW);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.PROJECTED_APP_BACKGROUNDED, com.google.android.libraries.navigation.internal.ys.p.BU);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.WIDGET_STARTED, com.google.android.libraries.navigation.internal.ys.p.Cc);
        evVar.e(com.google.android.libraries.navigation.internal.aef.f.RUNNING, com.google.android.libraries.navigation.internal.ys.p.f40872u);
        f27011a = evVar.d();
    }

    public a(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.yu.i iVar) {
        super(bVar.c());
        this.f27012d = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g, com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            com.google.android.libraries.navigation.internal.yu.i iVar = this.f27012d;
            if ((iVar.f41390b & 1) != 0) {
                ez ezVar = f27011a;
                com.google.android.libraries.navigation.internal.aef.f fVarB = com.google.android.libraries.navigation.internal.aef.f.b(iVar.f41391c);
                if (fVarB == null) {
                    fVarB = com.google.android.libraries.navigation.internal.aef.f.APP_STARTED_COLD;
                }
                com.google.android.libraries.navigation.internal.ys.p pVar = (com.google.android.libraries.navigation.internal.ys.p) ezVar.get(fVarB);
                if (pVar != null) {
                    ak akVarC = c();
                    if (!akVarC.f15117b.G()) {
                        akVarC.x();
                    }
                    al alVar = (al) akVarC.f15117b;
                    al alVar2 = al.f13174a;
                    alVar.f13176b |= 64;
                    alVar.f13179e = pVar.f40853a;
                    if (!lbVar.f15117b.G()) {
                        lbVar.x();
                    }
                    lc lcVar = (lc) lbVar.f15117b;
                    al alVar3 = (al) akVarC.v();
                    lc lcVar2 = lc.f17489a;
                    alVar3.getClass();
                    lcVar.f17495f = alVar3;
                    lcVar.f17491b |= 4;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g
    public final synchronized void y(at atVar) {
        try {
            super.y(atVar);
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.i iVar = this.f27012d;
            au auVar = (au) atVar.f15117b;
            au auVar2 = au.f41011a;
            iVar.getClass();
            auVar.f41026o = iVar;
            auVar.f41013b |= 65536;
        } catch (Throwable th) {
            throw th;
        }
    }
}
