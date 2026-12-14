package com.google.android.libraries.navigation.internal.we;

/* JADX INFO: loaded from: classes4.dex */
final class ab implements com.google.android.libraries.navigation.internal.wi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.adr.g f38202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ac f38203b;

    public ab(ac acVar, com.google.android.libraries.navigation.internal.adr.g gVar) {
        this.f38202a = gVar;
        this.f38203b = acVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void a(com.google.android.libraries.navigation.internal.wi.b bVar) {
        long j7 = ((com.google.android.libraries.navigation.internal.wi.a) bVar).f38683c;
        this.f38203b.c(this.f38202a, j7 != 0 ? Long.valueOf(j7) : null);
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void b() {
        this.f38203b.c(this.f38202a, null);
    }
}
