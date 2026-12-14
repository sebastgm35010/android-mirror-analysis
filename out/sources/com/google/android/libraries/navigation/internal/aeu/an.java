package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
class an extends com.google.android.libraries.navigation.internal.aer.bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aer.bd f18546a;

    public an(com.google.android.libraries.navigation.internal.aer.bd bdVar) {
        this.f18546a = bdVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.e
    public final String a() {
        return this.f18546a.a();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("delegate", this.f18546a);
        return akVarB.toString();
    }
}
