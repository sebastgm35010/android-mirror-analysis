package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends bb implements cz {
    public i() {
        super(n.f14844a);
    }

    public final void c(Iterable iterable) {
        if (!this.f15117b.G()) {
            x();
        }
        n nVar = (n) this.f15117b;
        n nVar2 = n.f14844a;
        bz bzVar = nVar.f14847c;
        if (!bzVar.c()) {
            nVar.f14847c = bi.y(bzVar);
        }
        com.google.android.libraries.navigation.internal.adh.b.n(iterable, nVar.f14847c);
    }
}
