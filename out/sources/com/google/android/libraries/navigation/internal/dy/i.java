package com.google.android.libraries.navigation.internal.dy;

/* JADX INFO: loaded from: classes4.dex */
final class i implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f23349a;

    public i(k kVar) {
        this.f23349a = kVar;
    }

    private final void h(com.google.android.libraries.navigation.internal.pu.a aVar) {
        this.f23349a.f23353c.execute(new h(this, aVar));
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final float a() {
        return this.f23349a.f23357g.a();
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final void c(boolean z6) {
        if (z6) {
            synchronized (this.f23349a.f23352b) {
                try {
                    k kVar = this.f23349a;
                    ai aiVar = kVar.f23362l;
                    if (aiVar != null) {
                        com.google.android.libraries.navigation.internal.pu.a aVar = kVar.f23361k;
                        if (aiVar.f23342g && aVar != com.google.android.libraries.navigation.internal.pu.a.OFF) {
                            aiVar.f23340e = aVar;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        h(com.google.android.libraries.navigation.internal.pu.a.OFF);
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final void d() {
        h(com.google.android.libraries.navigation.internal.pu.a.OFF);
        synchronized (this.f23349a.f23352b) {
            k kVar = this.f23349a;
            kVar.f23364n = false;
            kVar.f23365o = false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final void e() {
        h(com.google.android.libraries.navigation.internal.pu.a.TRACKING);
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final boolean f(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        return this.f23349a.f23357g.t(zVar);
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final int g() {
        return this.f23349a.f23357g.u();
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final com.google.android.libraries.navigation.internal.pu.a j() {
        return this.f23349a.a();
    }
}
