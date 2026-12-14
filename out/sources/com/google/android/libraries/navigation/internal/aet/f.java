package com.google.android.libraries.navigation.internal.aet;

/* JADX INFO: loaded from: classes4.dex */
final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f18485a;

    public f(g gVar) {
        this.f18485a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f18485a;
        gVar.f18487b = gVar.f18486a.a(gVar.f18487b);
        this.f18485a.f18486a.c();
    }
}
