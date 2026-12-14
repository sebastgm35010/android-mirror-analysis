package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class jz extends com.google.android.libraries.navigation.internal.adh.bb implements com.google.android.libraries.navigation.internal.adh.cz {
    public jz() {
        super(kg.f14340a);
    }

    public final gh c(int i7) {
        return (gh) ((kg) this.f15117b).f14347h.get(i7);
    }

    public final void d() {
        if (!this.f15117b.G()) {
            x();
        }
        kg kgVar = (kg) this.f15117b;
        kg kgVar2 = kg.f14340a;
        kgVar.c();
        kgVar.f14347h.remove(0);
    }

    public final void e(int i7, gg ggVar) {
        if (!this.f15117b.G()) {
            x();
        }
        kg kgVar = (kg) this.f15117b;
        gh ghVar = (gh) ggVar.v();
        kg kgVar2 = kg.f14340a;
        ghVar.getClass();
        kgVar.c();
        kgVar.f14347h.set(i7, ghVar);
    }

    public final void f(int i7, gh ghVar) {
        if (!this.f15117b.G()) {
            x();
        }
        kg kgVar = (kg) this.f15117b;
        kg kgVar2 = kg.f14340a;
        ghVar.getClass();
        kgVar.c();
        kgVar.f14347h.set(i7, ghVar);
    }
}
