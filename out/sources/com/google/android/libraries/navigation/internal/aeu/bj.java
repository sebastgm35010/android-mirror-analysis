package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class bj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bm f18575a;

    public bj(bm bmVar) {
        this.f18575a = bmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bm bmVar = this.f18575a;
        bo boVar = bmVar.f18581c;
        boVar.f18601s = null;
        if (boVar.f18600r != null) {
            com.google.android.libraries.navigation.internal.ya.ar.l(boVar.f18598p == null, "Unexpected non-null activeTransport");
            bm bmVar2 = this.f18575a;
            bmVar2.f18579a.c(bmVar2.f18581c.f18600r);
            return;
        }
        t tVar = boVar.f18597o;
        t tVar2 = bmVar.f18579a;
        if (tVar == tVar2) {
            boVar.f18598p = tVar2;
            this.f18575a.f18581c.f18597o = null;
            this.f18575a.f18581c.d(com.google.android.libraries.navigation.internal.aer.r.READY);
        }
    }
}
