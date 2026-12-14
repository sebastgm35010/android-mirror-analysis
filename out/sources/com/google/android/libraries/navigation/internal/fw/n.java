package com.google.android.libraries.navigation.internal.fw;

/* JADX INFO: loaded from: classes4.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f24587a;

    public n(o oVar) {
        this.f24587a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f24587a) {
            try {
                o oVar = this.f24587a;
                if (oVar.f24591c) {
                    oVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
