package com.google.android.libraries.navigation.internal.sn;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.sx.d f35923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35925d;

    /* JADX WARN: Illegal instructions before constructor call */
    public x(com.google.android.libraries.navigation.internal.sx.d dVar, boolean z6) {
        boolean z7 = true;
        if (dVar.s() != null && ((!dVar.C() || dVar.t() != null) && dVar.m() != null)) {
            z7 = false;
        }
        super(z7);
        this.f35924c = false;
        this.f35923b = dVar;
        this.f35925d = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.u
    public final t f() {
        return new t(com.google.android.libraries.navigation.internal.je.b.f26846i, com.google.android.libraries.navigation.internal.adz.i.B, com.google.android.libraries.navigation.internal.adz.i.C);
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final r i() {
        return this.f35925d ? r.MODERATABLE_TRAFFIC_INCIDENT : r.TRAFFIC_INCIDENT;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final boolean l() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final boolean m() {
        return true;
    }
}
