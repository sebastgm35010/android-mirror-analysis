package com.google.android.libraries.navigation.internal.aag;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends p {
    public o(i iVar) {
        super(iVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final void c(j jVar) {
        d dVar = (d) this.f7036a;
        dVar.f7039b = false;
        dVar.f7038a.e();
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final boolean d(j jVar) {
        d dVar = (d) this.f7036a;
        boolean zE = dVar.f7038a.e();
        if (zE) {
            dVar.f7039b = true;
        }
        return zE;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final boolean h(j jVar) {
        return ((d) this.f7036a).f7038a.e();
    }

    @Override // com.google.android.libraries.navigation.internal.aag.p
    protected final float j(float f7) {
        return (float) Math.abs(((double) Math.abs(f7)) - 1.5707963267948966d);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.p
    protected final float k(g gVar, int i7) {
        return gVar.a(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.p
    protected final float l(g gVar, int i7) {
        return gVar.c(i7);
    }
}
