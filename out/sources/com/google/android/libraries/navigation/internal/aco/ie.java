package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ie extends com.google.android.libraries.navigation.internal.adh.bb implements com.google.android.libraries.navigation.internal.adh.cz {
    public ie() {
        super(ig.f14151a);
    }

    public final gt c(int i7) {
        return (gt) ((ig) this.f15117b).f14154c.get(i7);
    }

    public final void d(gq gqVar) {
        if (!this.f15117b.G()) {
            x();
        }
        ig igVar = (ig) this.f15117b;
        gt gtVar = (gt) gqVar.v();
        ig igVar2 = ig.f14151a;
        gtVar.getClass();
        igVar.c();
        igVar.f14154c.add(gtVar);
    }

    public final void e() {
        if (!this.f15117b.G()) {
            x();
        }
        ig igVar = (ig) this.f15117b;
        ig igVar2 = ig.f14151a;
        igVar.c();
        igVar.f14154c.remove(0);
    }

    public final void f(int i7, gq gqVar) {
        if (!this.f15117b.G()) {
            x();
        }
        ig igVar = (ig) this.f15117b;
        gt gtVar = (gt) gqVar.v();
        ig igVar2 = ig.f14151a;
        gtVar.getClass();
        igVar.c();
        igVar.f14154c.set(i7, gtVar);
    }
}
