package com.google.android.libraries.navigation.internal.wn;

/* JADX INFO: loaded from: classes4.dex */
final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s f38760a;

    public q(s sVar) {
        this.f38760a = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f38760a.f38762a.cancel(true);
    }
}
