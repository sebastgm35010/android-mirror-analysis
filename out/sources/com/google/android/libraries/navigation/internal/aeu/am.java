package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
abstract class am implements t {
    @Override // com.google.android.libraries.navigation.internal.aeu.db
    public final Runnable a(da daVar) {
        return d().a(daVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aer.al
    public final com.google.android.libraries.navigation.internal.aer.aj b() {
        return d().b();
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.db
    public void c(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        d().c(clVar);
    }

    protected abstract t d();

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("delegate", d());
        return akVarB.toString();
    }
}
