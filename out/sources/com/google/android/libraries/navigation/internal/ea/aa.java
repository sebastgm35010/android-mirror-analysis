package com.google.android.libraries.navigation.internal.ea;

import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public final class aa implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.a f23477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final br f23478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23479c = false;

    public aa(com.google.android.libraries.navigation.internal.nu.a aVar, br brVar) {
        this.f23477a = aVar;
        this.f23478b = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.d
    public final void a() {
        this.f23477a.d((com.google.android.libraries.navigation.internal.nu.g) this.f23478b.a());
        this.f23477a.c((com.google.android.libraries.navigation.internal.nu.g) this.f23478b.a());
    }

    @Override // com.google.android.libraries.navigation.internal.ea.d
    public final void b(boolean z6) {
        if (z6 == this.f23479c) {
            return;
        }
        this.f23479c = z6;
        if (z6) {
            this.f23477a.e((com.google.android.libraries.navigation.internal.nu.g) this.f23478b.a());
        } else {
            this.f23477a.d((com.google.android.libraries.navigation.internal.nu.g) this.f23478b.a());
        }
    }

    public final void c(com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7) {
        com.google.android.libraries.navigation.internal.nu.i iVarC = ((com.google.android.libraries.navigation.internal.nu.j) this.f23478b.a()).c();
        iVarC.b(zVar);
        iVarC.d(f7, com.google.android.libraries.navigation.internal.nu.h.WORLD);
        ((com.google.android.libraries.navigation.internal.nu.j) this.f23478b.a()).d(iVarC);
    }
}
