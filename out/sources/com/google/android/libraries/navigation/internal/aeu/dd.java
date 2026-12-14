package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class dd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dk f18739a;

    public dd(dk dkVar) {
        this.f18739a = dkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dk dkVar = this.f18739a;
        dkVar.f18760i = null;
        if (dkVar.f18759h.f()) {
            this.f18739a.d();
        }
    }
}
