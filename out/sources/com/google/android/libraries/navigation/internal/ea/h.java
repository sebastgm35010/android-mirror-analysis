package com.google.android.libraries.navigation.internal.ea;

/* JADX INFO: loaded from: classes4.dex */
final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ny.e f23545a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nu.l f23549e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23547c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23548d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.z f23546b = new com.google.android.libraries.geo.mapcore.api.model.z();

    public h(com.google.android.libraries.navigation.internal.ny.e eVar) {
        this.f23545a = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.d
    public final void a() {
        com.google.android.libraries.navigation.internal.ny.e eVar = this.f23545a;
        if (eVar != null) {
            eVar.b();
            this.f23545a.c();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ea.d
    public final void b(boolean z6) {
        if (z6 != this.f23547c) {
            this.f23547c = z6;
            com.google.android.libraries.navigation.internal.ny.e eVar = this.f23545a;
            if (eVar != null) {
                if (z6) {
                    eVar.e(this.f23546b.t(), com.google.android.libraries.navigation.internal.ace.b.BOTTOM);
                } else {
                    eVar.b();
                }
            }
            this.f23548d = false;
        }
    }

    public final void c(com.google.android.libraries.navigation.internal.ny.e eVar) {
        com.google.android.libraries.navigation.internal.ny.e eVar2 = this.f23545a;
        if (eVar2 != null) {
            eVar2.b();
            eVar2.c();
        }
        com.google.android.libraries.navigation.internal.nu.l lVar = this.f23549e;
        if (lVar != null) {
            ((com.google.android.libraries.navigation.internal.nt.d) eVar).d(lVar);
        }
        if (this.f23547c) {
            eVar.e(this.f23546b.t(), com.google.android.libraries.navigation.internal.ace.b.BOTTOM);
        }
        this.f23545a = eVar;
        this.f23548d = false;
    }

    public final void d(com.google.android.libraries.navigation.internal.nu.l lVar) {
        com.google.android.libraries.navigation.internal.ny.e eVar = this.f23545a;
        if (eVar instanceof com.google.android.libraries.navigation.internal.nt.d) {
            ((com.google.android.libraries.navigation.internal.nt.d) eVar).d(lVar);
            this.f23549e = lVar;
        }
    }
}
