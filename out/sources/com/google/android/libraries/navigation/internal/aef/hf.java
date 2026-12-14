package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class hf extends com.google.android.libraries.navigation.internal.adh.bb implements com.google.android.libraries.navigation.internal.adh.cz {
    public hf() {
        super(hl.f17090a);
    }

    public final com.google.android.libraries.navigation.internal.aco.kg c(int i7) {
        return (com.google.android.libraries.navigation.internal.aco.kg) ((hl) this.f15117b).f17094d.get(i7);
    }

    public final he d(int i7) {
        return (he) ((hl) this.f15117b).f17099i.get(i7);
    }

    public final void e(he heVar) {
        if (!this.f15117b.G()) {
            x();
        }
        hl hlVar = (hl) this.f15117b;
        hl hlVar2 = hl.f17090a;
        heVar.getClass();
        com.google.android.libraries.navigation.internal.adh.bz bzVar = hlVar.f17099i;
        if (!bzVar.c()) {
            hlVar.f17099i = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
        }
        hlVar.f17099i.add(heVar);
    }

    public final void f(com.google.android.libraries.navigation.internal.aco.jz jzVar) {
        if (!this.f15117b.G()) {
            x();
        }
        hl hlVar = (hl) this.f15117b;
        com.google.android.libraries.navigation.internal.aco.kg kgVar = (com.google.android.libraries.navigation.internal.aco.kg) jzVar.v();
        hl hlVar2 = hl.f17090a;
        kgVar.getClass();
        hlVar.e();
        hlVar.f17094d.add(kgVar);
    }

    public final void g(com.google.android.libraries.navigation.internal.aco.kg kgVar) {
        if (!this.f15117b.G()) {
            x();
        }
        hl hlVar = (hl) this.f15117b;
        hl hlVar2 = hl.f17090a;
        kgVar.getClass();
        hlVar.e();
        hlVar.f17094d.add(kgVar);
    }

    public final void h(int i7, com.google.android.libraries.navigation.internal.aco.kg kgVar) {
        if (!this.f15117b.G()) {
            x();
        }
        hl hlVar = (hl) this.f15117b;
        hl hlVar2 = hl.f17090a;
        kgVar.getClass();
        hlVar.e();
        hlVar.f17094d.set(i7, kgVar);
    }
}
