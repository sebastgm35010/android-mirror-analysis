package com.google.android.libraries.navigation.internal.aeu;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
final class cf extends com.google.android.libraries.navigation.internal.aer.ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f18630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ co f18631b;

    public cf(co coVar) {
        this.f18631b = coVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final com.google.android.libraries.navigation.internal.aer.g a() {
        return this.f18631b.f18680y;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.aer.aw b(com.google.android.libraries.navigation.internal.aer.ao aoVar) {
        this.f18631b.f18665j.d();
        com.google.android.libraries.navigation.internal.ya.ar.l(!this.f18631b.f18677v, "Channel is being terminated");
        return new cn(this.f18631b, aoVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final com.google.android.libraries.navigation.internal.aer.cp c() {
        return this.f18631b.f18665j;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final ScheduledExecutorService d() {
        return this.f18631b.f18663h;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final void e() {
        this.f18631b.f18665j.d();
        this.f18631b.f18665j.execute(new cd(this));
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ar
    public final void f(com.google.android.libraries.navigation.internal.aer.r rVar, com.google.android.libraries.navigation.internal.aer.ax axVar) {
        this.f18631b.f18665j.d();
        com.google.android.libraries.navigation.internal.ya.ar.r(rVar, "newState");
        this.f18631b.f18665j.execute(new ce(this, axVar, rVar));
    }
}
