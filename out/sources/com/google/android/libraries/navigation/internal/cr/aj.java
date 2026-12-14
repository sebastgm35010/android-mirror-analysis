package com.google.android.libraries.navigation.internal.cr;

/* JADX INFO: loaded from: classes4.dex */
public final class aj implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ze.by f21636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ al f21637b;

    public aj(al alVar, com.google.android.libraries.navigation.internal.ze.by byVar) {
        this.f21636a = byVar;
        this.f21637b = alVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F('x')).p("A problem occurred while waiting for the PolylineStyles to become ready:");
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        com.google.android.libraries.navigation.internal.nu.au auVar = (com.google.android.libraries.navigation.internal.nu.au) this.f21637b.f21645c.a();
        al alVar = this.f21637b;
        this.f21636a.d(((am) obj).b(new ak(alVar.f21658p, (com.google.android.libraries.navigation.internal.nw.h) alVar.f21643a.a(), this.f21637b.f21659q, auVar)));
    }
}
