package com.google.android.libraries.navigation.internal.ye;

/* JADX INFO: loaded from: classes4.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f40300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f40301b;

    public v(w wVar, u uVar) {
        this.f40300a = uVar;
        this.f40301b = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f40301b.f40302a.remove(this.f40300a);
    }
}
