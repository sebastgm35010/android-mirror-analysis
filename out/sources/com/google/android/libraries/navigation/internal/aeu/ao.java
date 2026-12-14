package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
class ao extends com.google.android.libraries.navigation.internal.aer.by {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.by f18547a;

    public ao(com.google.android.libraries.navigation.internal.aer.by byVar) {
        this.f18547a = byVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final String a() {
        return this.f18547a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final void b() {
        this.f18547a.b();
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public void c() {
        throw null;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("delegate", this.f18547a);
        return akVarB.toString();
    }
}
