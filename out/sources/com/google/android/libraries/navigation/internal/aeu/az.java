package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class az implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bo f18560a;

    public az(bo boVar) {
        this.f18560a = boVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bo boVar = this.f18560a;
        boVar.f18592j = null;
        boVar.f18586d.a(2, "CONNECTING after backoff");
        this.f18560a.d(com.google.android.libraries.navigation.internal.aer.r.CONNECTING);
        this.f18560a.h();
    }
}
