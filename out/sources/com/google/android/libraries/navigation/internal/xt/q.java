package com.google.android.libraries.navigation.internal.xt;

/* JADX INFO: loaded from: classes4.dex */
final class q extends a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b f39388a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f39389b;

    public q() {
        super("<missing root>", n.f39385a.b());
        this.f39389b = ag.a() ? new b() : f39388a;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.d
    public final af d(String str, z zVar, boolean z6) {
        if (z6) {
            j.i();
        }
        return new r(str, this, zVar, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.xt.d
    public final /* synthetic */ Exception e() {
        return this.f39389b;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final z f() {
        return y.f39401a;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final z g() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final af h(String str, z zVar) {
        j.i();
        return d(str, zVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final void j() {
    }
}
