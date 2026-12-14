package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class ef extends ao {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.aer.b f18812b = new com.google.android.libraries.navigation.internal.aer.b("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ea f18813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.cp f18814d;

    public ef(com.google.android.libraries.navigation.internal.aer.by byVar, ea eaVar, com.google.android.libraries.navigation.internal.aer.cp cpVar) {
        super(byVar);
        this.f18813c = eaVar;
        this.f18814d = cpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.ao, com.google.android.libraries.navigation.internal.aer.by
    public final void c() {
        this.f18547a.c();
        this.f18813c.a();
    }

    @Override // com.google.android.libraries.navigation.internal.aer.by
    public final void d(com.google.android.libraries.navigation.internal.aer.bu buVar) {
        this.f18547a.d(new ee(this, buVar));
    }
}
