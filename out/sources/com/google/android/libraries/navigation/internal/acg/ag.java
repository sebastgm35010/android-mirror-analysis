package com.google.android.libraries.navigation.internal.acg;

/* JADX INFO: loaded from: classes4.dex */
public final class ag extends com.google.android.libraries.navigation.internal.adh.bd implements com.google.android.libraries.navigation.internal.adh.bf {
    public ag() {
        super(aj.f12580a);
    }

    public final x c(int i7) {
        return (x) ((aj) this.f15117b).f12584d.get(i7);
    }

    public final void d(x xVar) {
        if (!this.f15117b.G()) {
            x();
        }
        aj ajVar = (aj) this.f15117b;
        aj ajVar2 = aj.f12580a;
        xVar.getClass();
        ajVar.c();
        ajVar.f12584d.add(xVar);
    }

    public final void e(bd bdVar) {
        if (!this.f15117b.G()) {
            x();
        }
        aj ajVar = (aj) this.f15117b;
        aj ajVar2 = aj.f12580a;
        bdVar.getClass();
        com.google.android.libraries.navigation.internal.adh.bz bzVar = ajVar.f12583c;
        if (!bzVar.c()) {
            ajVar.f12583c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
        }
        ajVar.f12583c.add(bdVar);
    }

    public final void f(com.google.android.libraries.navigation.internal.acd.b bVar) {
        com.google.android.libraries.navigation.internal.acd.b bVar2;
        if (!this.f15117b.G()) {
            x();
        }
        aj ajVar = (aj) this.f15117b;
        aj ajVar2 = aj.f12580a;
        bVar.getClass();
        com.google.android.libraries.navigation.internal.adh.bi biVar = ajVar.f12591k;
        if (biVar != null && biVar != (bVar2 = com.google.android.libraries.navigation.internal.acd.b.f11410a)) {
            com.google.android.libraries.navigation.internal.acd.a aVar = (com.google.android.libraries.navigation.internal.acd.a) bVar2.r(biVar);
            aVar.z(bVar);
            bVar = (com.google.android.libraries.navigation.internal.acd.b) aVar.w();
        }
        ajVar.f12591k = bVar;
        ajVar.f12582b |= 4194304;
    }

    public final void g(int i7, x xVar) {
        if (!this.f15117b.G()) {
            x();
        }
        aj ajVar = (aj) this.f15117b;
        aj ajVar2 = aj.f12580a;
        xVar.getClass();
        ajVar.c();
        ajVar.f12584d.set(i7, xVar);
    }
}
