package com.google.android.libraries.navigation.internal.kw;

/* JADX INFO: loaded from: classes4.dex */
final class ag implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ku.a f27959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ah f27960b;

    public ag(ah ahVar, com.google.android.libraries.navigation.internal.ku.a aVar) {
        this.f27959a = aVar;
        this.f27960b = ahVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ah ahVar = this.f27960b;
        ae aeVar = (ae) ahVar.f27966f.f27980m.get(ahVar.f27962b);
        if (aeVar == null) {
            return;
        }
        if (!this.f27959a.c()) {
            aeVar.i(this.f27959a);
            return;
        }
        ah ahVar2 = this.f27960b;
        ahVar2.f27965e = true;
        if (ahVar2.f27961a.n()) {
            this.f27960b.c();
            return;
        }
        try {
            com.google.android.libraries.navigation.internal.kv.i iVar = this.f27960b.f27961a;
            iVar.k(null, iVar.g());
        } catch (SecurityException unused) {
            this.f27960b.f27961a.j("Failed to get service from broker.");
            aeVar.i(new com.google.android.libraries.navigation.internal.ku.a(10));
        }
    }
}
