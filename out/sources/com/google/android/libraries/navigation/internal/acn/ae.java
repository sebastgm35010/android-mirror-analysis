package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;

/* JADX INFO: loaded from: classes4.dex */
public final class ae extends com.google.android.libraries.navigation.internal.adh.bb implements cz {
    public ae() {
        super(ah.f13160a);
    }

    public final void c(c cVar) {
        if (!this.f15117b.G()) {
            x();
        }
        ah ahVar = (ah) this.f15117b;
        d dVar = (d) cVar.v();
        ah ahVar2 = ah.f13160a;
        dVar.getClass();
        ahVar.c();
        ahVar.f13166f.add(dVar);
    }

    public final void d(d dVar) {
        if (!this.f15117b.G()) {
            x();
        }
        ah ahVar = (ah) this.f15117b;
        ah ahVar2 = ah.f13160a;
        dVar.getClass();
        ahVar.c();
        ahVar.f13166f.add(dVar);
    }

    public final void e(int i7) {
        if (!this.f15117b.G()) {
            x();
        }
        ah ahVar = (ah) this.f15117b;
        ah ahVar2 = ah.f13160a;
        if (i7 == 0) {
            throw null;
        }
        bq bqVar = ahVar.f13163c;
        if (!bqVar.c()) {
            ahVar.f13163c = bi.w(bqVar);
        }
        bq bqVar2 = ahVar.f13163c;
        if (i7 == 0) {
            throw null;
        }
        bqVar2.h(i7);
    }
}
