package com.google.android.libraries.navigation.internal.dh;

/* JADX INFO: loaded from: classes4.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f22563a;

    public c(d dVar) {
        this.f22563a = dVar;
    }

    public final void a() {
        synchronized (this.f22563a.f22567c) {
            try {
                d dVar = this.f22563a;
                if (dVar.f22569e) {
                    return;
                }
                dVar.f22569e = true;
                if (dVar.f22568d) {
                    dVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
