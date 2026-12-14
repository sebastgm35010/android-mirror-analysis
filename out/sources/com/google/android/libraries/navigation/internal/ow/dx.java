package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class dx implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.pl.d f30640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.pl.d f30641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ dy f30642c;

    public dx(dy dyVar, com.google.android.libraries.navigation.internal.pl.d dVar, com.google.android.libraries.navigation.internal.pl.d dVar2) {
        this.f30642c = dyVar;
        this.f30640a = dVar;
        this.f30641b = dVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f30642c.A(this.f30640a, this.f30641b, true);
    }
}
