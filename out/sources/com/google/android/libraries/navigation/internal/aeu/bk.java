package com.google.android.libraries.navigation.internal.aeu;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class bk implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aer.cl f18576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bm f18577b;

    public bk(bm bmVar, com.google.android.libraries.navigation.internal.aer.cl clVar) {
        this.f18576a = clVar;
        this.f18577b = bmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18577b.f18581c.f18599q.f18461a == com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN) {
            return;
        }
        bm bmVar = this.f18577b;
        db dbVar = bmVar.f18581c.f18598p;
        t tVar = bmVar.f18579a;
        if (dbVar == tVar) {
            bmVar.f18581c.f18598p = null;
            this.f18577b.f18581c.f18589g.b();
            this.f18577b.f18581c.d(com.google.android.libraries.navigation.internal.aer.r.IDLE);
            return;
        }
        bo boVar = bmVar.f18581c;
        if (boVar.f18597o == tVar) {
            com.google.android.libraries.navigation.internal.ya.ar.o(boVar.f18599q.f18461a == com.google.android.libraries.navigation.internal.aer.r.CONNECTING, "Expected state is CONNECTING, actual state is %s", this.f18577b.f18581c.f18599q.f18461a);
            bi biVar = this.f18577b.f18581c.f18589g;
            com.google.android.libraries.navigation.internal.aer.z zVar = (com.google.android.libraries.navigation.internal.aer.z) biVar.f18572a.get(biVar.f18573b);
            int i7 = biVar.f18574c + 1;
            biVar.f18574c = i7;
            if (i7 >= zVar.f18472b.size()) {
                biVar.f18573b++;
                biVar.f18574c = 0;
            }
            bi biVar2 = this.f18577b.f18581c.f18589g;
            if (biVar2.f18573b < biVar2.f18572a.size()) {
                this.f18577b.f18581c.h();
                return;
            }
            this.f18577b.f18581c.f18597o = null;
            this.f18577b.f18581c.f18589g.b();
            bm bmVar2 = this.f18577b;
            com.google.android.libraries.navigation.internal.aer.cl clVar = this.f18576a;
            bo boVar2 = bmVar2.f18581c;
            boVar2.f18588f.d();
            com.google.android.libraries.navigation.internal.ya.ar.b(!clVar.c(), "The error status must not be OK");
            boVar2.e(new com.google.android.libraries.navigation.internal.aer.s(com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE, clVar));
            if (boVar2.f18601s == null) {
                boVar2.f18601s = new al();
            }
            long jA = boVar2.f18601s.a();
            com.google.android.libraries.navigation.internal.ya.bm bmVar3 = boVar2.f18591i;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jA2 = jA - bmVar3.a(timeUnit);
            boVar2.f18586d.b(2, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", bo.j(clVar), Long.valueOf(jA2));
            com.google.android.libraries.navigation.internal.ya.ar.l(boVar2.f18592j == null, "previous reconnectTask is not done");
            boVar2.f18592j = boVar2.f18588f.a(new az(boVar2), jA2, timeUnit, boVar2.f18584b);
        }
    }
}
