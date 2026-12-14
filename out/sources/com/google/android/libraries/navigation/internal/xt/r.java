package com.google.android.libraries.navigation.internal.xt;

/* JADX INFO: loaded from: classes4.dex */
final class r extends g implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Exception f39390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f39391b;

    public r(String str, d dVar, z zVar, boolean z6) {
        super("<missing root>:".concat(String.valueOf(str)), dVar, z.a(zVar, y.f39402b));
        this.f39390a = dVar.e();
        this.f39391b = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.d
    public final af d(String str, z zVar, boolean z6) {
        if (z6 && !this.f39391b) {
            j.i();
        }
        boolean z7 = true;
        if ((!z6 || this.f39391b) && !this.f39391b) {
            z7 = false;
        }
        return new r(str, this, zVar, z7);
    }

    @Override // com.google.android.libraries.navigation.internal.xt.d
    public final Exception e() {
        return this.f39390a;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final z g() {
        return y.f39401a;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final af h(String str, z zVar) {
        return d(str, zVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final void j() {
    }

    public r(String str, z zVar, boolean z6) {
        super("<missing root>:".concat(String.valueOf(str)), n.f39385a.b(), z.a(zVar, y.f39402b));
        if (ag.a()) {
            this.f39390a = new b();
        } else {
            this.f39390a = q.f39388a;
        }
        this.f39391b = z6;
    }
}
