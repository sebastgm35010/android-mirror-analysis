package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends bb implements cz {
    public q() {
        super(v.f14867a);
    }

    public final void c(s sVar) {
        if (!this.f15117b.G()) {
            x();
        }
        v vVar = (v) this.f15117b;
        v vVar2 = v.f14867a;
        sVar.getClass();
        bq bqVar = vVar.f14870c;
        if (!bqVar.c()) {
            vVar.f14870c = bi.w(bqVar);
        }
        vVar.f14870c.h(sVar.f14856d);
    }

    public final void d(int i7) {
        if (!this.f15117b.G()) {
            x();
        }
        v vVar = (v) this.f15117b;
        v vVar2 = v.f14867a;
        if (i7 == 0) {
            throw null;
        }
        bq bqVar = vVar.f14869b;
        if (!bqVar.c()) {
            vVar.f14869b = bi.w(bqVar);
        }
        bq bqVar2 = vVar.f14869b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        bqVar2.h(i8);
    }
}
