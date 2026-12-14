package com.google.android.libraries.navigation.internal.aeu;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class bm implements da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t f18579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f18580b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bo f18581c;

    public bm(bo boVar, t tVar) {
        this.f18581c = boVar;
        this.f18579a = tVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final com.google.android.libraries.navigation.internal.aer.c a(com.google.android.libraries.navigation.internal.aer.c cVar) {
        Iterator it = this.f18581c.f18587e.iterator();
        if (!it.hasNext()) {
            return cVar;
        }
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final void b(boolean z6) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final void c() {
        this.f18581c.f18586d.a(2, "READY");
        this.f18581c.f18588f.execute(new bj(this));
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final void d(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        this.f18581c.f18586d.b(2, "{0} SHUTDOWN with {1}", this.f18579a.b(), bo.j(clVar));
        this.f18580b = true;
        this.f18581c.f18588f.execute(new bk(this, clVar));
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final void e() {
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f18580b, "transportShutdown() must be called before transportTerminated().");
        this.f18581c.f18586d.b(2, "{0} Terminated", this.f18579a.b());
        com.google.android.libraries.navigation.internal.aer.ag.b(this.f18581c.f18585c.f18330d, this.f18579a);
        bo boVar = this.f18581c;
        boVar.f18588f.execute(new bf(boVar, this.f18579a, false));
        Iterator it = this.f18581c.f18587e.iterator();
        if (it.hasNext()) {
            throw null;
        }
        bo boVar2 = this.f18581c;
        boVar2.f18588f.execute(new bl(this));
    }
}
