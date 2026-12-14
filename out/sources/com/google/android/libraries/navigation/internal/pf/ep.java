package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
class ep implements com.google.android.libraries.navigation.internal.gb.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f31783a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pf.ep");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.afa.ep f31784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gb.f f31785c;

    public ep(com.google.android.libraries.navigation.internal.gb.f fVar) {
        com.google.android.libraries.navigation.internal.afa.ep epVar = new com.google.android.libraries.navigation.internal.afa.ep(3000);
        this.f31785c = fVar;
        this.f31784b = epVar;
        com.google.android.libraries.navigation.internal.wo.b bVarD = com.google.android.libraries.navigation.internal.wo.b.d("Label Styled-off Cache");
        if (fVar != null) {
            fVar.c(this, bVarD);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final synchronized String a() {
        return "size: " + this.f31784b.f19237j;
    }

    public final synchronized void b() {
        h(0.0f);
    }

    public final synchronized void c(int i7) {
        this.f31784b.E(i7);
        com.google.android.libraries.navigation.internal.afa.ep epVar = this.f31784b;
        if (epVar.f19237j > 3000) {
            epVar.F();
        }
    }

    public final synchronized boolean d(int i7) {
        boolean zF;
        zF = this.f31784b.f(i7);
        if (zF) {
            this.f31784b.E(i7);
        }
        return zF;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final synchronized void h(float f7) {
        if (f7 < 0.0f || f7 > 1.0f) {
            try {
                ((com.google.android.libraries.navigation.internal.ye.h) f31783a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(966)).s("fraction %f outside of bounds [0, 1]", Float.valueOf(f7));
                f7 = 0.5f;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.libraries.navigation.internal.afa.ep epVar = this.f31784b;
        float f8 = epVar.f19237j;
        float f9 = 1.0f - f7;
        if (f7 != 0.0f) {
            for (int i7 = 0; i7 < ((int) (f8 * f9)); i7++) {
                com.google.android.libraries.navigation.internal.afa.ep epVar2 = this.f31784b;
                if (epVar2.isEmpty()) {
                    break;
                }
                epVar2.F();
            }
        } else {
            epVar.clear();
        }
        com.google.android.libraries.navigation.internal.afa.ep epVar3 = this.f31784b;
        epVar3.G(epVar3.f19237j);
    }
}
