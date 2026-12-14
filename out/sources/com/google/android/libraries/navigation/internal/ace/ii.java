package com.google.android.libraries.navigation.internal.ace;

import com.google.android.libraries.navigation.internal.yc.nk;

/* JADX INFO: loaded from: classes4.dex */
public final class ii extends com.google.android.libraries.navigation.internal.adh.bb implements com.google.android.libraries.navigation.internal.adh.cz {
    public ii() {
        super(il.f12319b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Iterable iterable) {
        if (!this.f15117b.G()) {
            x();
        }
        il ilVar = (il) this.f15117b;
        com.google.android.libraries.navigation.internal.adh.br brVar = il.f12318a;
        ilVar.c();
        nk it = ((com.google.android.libraries.navigation.internal.yc.er) iterable).iterator();
        while (it.hasNext()) {
            ilVar.f12328j.h(((b) it.next()).f11546j);
        }
    }

    public final void d(b bVar) {
        if (!this.f15117b.G()) {
            x();
        }
        il ilVar = (il) this.f15117b;
        com.google.android.libraries.navigation.internal.adh.br brVar = il.f12318a;
        bVar.getClass();
        ilVar.c();
        ilVar.f12328j.h(bVar.f11546j);
    }
}
