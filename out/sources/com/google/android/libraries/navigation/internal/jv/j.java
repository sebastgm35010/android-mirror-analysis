package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;
import com.google.android.libraries.navigation.internal.yu.cq;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends g {
    public j(com.google.android.libraries.navigation.internal.mb.b bVar) {
        super(bVar.c());
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g, com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            com.google.android.libraries.navigation.internal.ado.h hVarX = x();
            if (hVarX != null) {
                if (!lbVar.f15117b.G()) {
                    lbVar.x();
                }
                lc lcVar = (lc) lbVar.f15117b;
                lc lcVar2 = lc.f17489a;
                bz bzVar = lcVar.f17492c;
                if (!bzVar.c()) {
                    lcVar.f17492c = bi.y(bzVar);
                }
                lcVar.f17492c.add(hVarX);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected abstract cq w();

    protected abstract com.google.android.libraries.navigation.internal.ado.h x();

    @Override // com.google.android.libraries.navigation.internal.jv.g
    public final synchronized void y(at atVar) {
        try {
            super.y(atVar);
            cq cqVarW = w();
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            au auVar2 = au.f41011a;
            cqVarW.getClass();
            auVar.f41025n = cqVarW;
            auVar.f41013b |= 32768;
        } catch (Throwable th) {
            throw th;
        }
    }
}
