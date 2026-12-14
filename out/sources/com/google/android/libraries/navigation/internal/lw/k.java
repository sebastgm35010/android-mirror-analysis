package com.google.android.libraries.navigation.internal.lw;

/* JADX INFO: loaded from: classes4.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f28584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l f28585b;

    public k(l lVar, o oVar) {
        this.f28584a = oVar;
        this.f28585b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f28585b.f28586a) {
            this.f28585b.f28587b.a(this.f28584a.c());
        }
    }
}
