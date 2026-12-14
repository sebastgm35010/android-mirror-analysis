package com.google.android.libraries.navigation.internal.qd;

/* JADX INFO: loaded from: classes4.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ps.bx f33546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.qe.i f33547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ k f33548c;

    public i(k kVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, com.google.android.libraries.navigation.internal.qe.i iVar) {
        this.f33546a = bxVar;
        this.f33547b = iVar;
        this.f33548c = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33548c.f(this.f33546a, this.f33547b, com.google.android.libraries.navigation.internal.qe.h.NETWORK_ERROR, null);
    }
}
