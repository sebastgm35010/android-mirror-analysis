package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class ba implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bo f18561a;

    public ba(bo boVar) {
        this.f18561a = boVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18561a.f18599q.f18461a == com.google.android.libraries.navigation.internal.aer.r.IDLE) {
            this.f18561a.f18586d.a(2, "CONNECTING as requested");
            this.f18561a.d(com.google.android.libraries.navigation.internal.aer.r.CONNECTING);
            this.f18561a.h();
        }
    }
}
