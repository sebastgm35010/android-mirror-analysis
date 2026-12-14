package com.google.android.libraries.navigation.internal.kw;

/* JADX INFO: loaded from: classes4.dex */
final class ab implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f27940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ae f27941b;

    public ab(ae aeVar, int i7) {
        this.f27940a = i7;
        this.f27941b = aeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27941b.k(this.f27940a);
    }
}
