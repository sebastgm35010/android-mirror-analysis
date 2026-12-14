package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class dp implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dv f34494a;

    public dp(dv dvVar) {
        this.f34494a = dvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        c cVar = (c) obj;
        if (cVar == null) {
            this.f34494a.d();
            return;
        }
        if (!this.f34494a.f34519t.get()) {
            this.f34494a.f34519t.set(true);
            if (!cVar.d()) {
                cVar.e();
                this.f34494a.d();
                return;
            }
        }
        dv dvVar = this.f34494a;
        com.google.android.libraries.navigation.internal.ze.ax.m(com.google.android.libraries.navigation.internal.ze.j.i(dvVar.b(), new dn(dvVar, dvVar.f34510k), dvVar.f34501b), new Cdo(this, cVar), this.f34494a.f34500a);
    }
}
