package com.google.android.libraries.navigation.internal.aag;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends p {
    public n(i iVar) {
        super(iVar);
        this.f7095e = 0.05f;
        this.f7096f = (float) Math.tan(0.3490658503988659d);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final void c(j jVar) {
        ((d) this.f7036a).f7038a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final boolean d(j jVar) {
        return ((d) this.f7036a).f7038a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final boolean h(j jVar) {
        return ((d) this.f7036a).f7038a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aag.p
    protected final float j(float f7) {
        return Math.min(Math.abs(f7), (float) Math.abs(((double) Math.abs(f7)) - 3.141592653589793d));
    }

    @Override // com.google.android.libraries.navigation.internal.aag.p
    protected final float k(g gVar, int i7) {
        return gVar.c(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.p
    protected final float l(g gVar, int i7) {
        return gVar.a(i7);
    }
}
