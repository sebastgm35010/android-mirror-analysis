package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2681e;

    public o(int i7, Class cls, n nVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, nVar, apVar);
        this.f2681e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        if (this.f2681e == 0) {
            n nVar = (n) this.f26733b;
            nVar.f2672a.c();
            nVar.f2673b = true;
            throw null;
        }
        n nVar2 = (n) this.f26733b;
        com.google.android.libraries.navigation.internal.p002do.ai aiVar = (com.google.android.libraries.navigation.internal.p002do.ai) aVar;
        long jC = nVar2.f2672a.c();
        nVar2.f2673b = true;
        if (aiVar.d() && aiVar.f22995c > 0.0f) {
            nVar2.f2674c = true;
        }
        nVar2.f2676e = jC;
        if (n.f(jC, -5000L)) {
            if (aiVar.d()) {
                nVar2.b(jC, aiVar.f22993a, aiVar.f22995c);
            } else {
                nVar2.c(jC, aiVar.f22993a);
            }
        }
    }
}
