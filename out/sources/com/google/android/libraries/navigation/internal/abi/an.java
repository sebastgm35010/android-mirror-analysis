package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends bb implements cz {
    public an() {
        super(as.f10568a);
    }

    public final void c(Iterable iterable) {
        if (!this.f15117b.G()) {
            x();
        }
        as asVar = (as) this.f15117b;
        as asVar2 = as.f10568a;
        bz bzVar = asVar.f10575g;
        if (!bzVar.c()) {
            asVar.f10575g = bi.y(bzVar);
        }
        com.google.android.libraries.navigation.internal.adh.b.n(iterable, asVar.f10575g);
    }
}
