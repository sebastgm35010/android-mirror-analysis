package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class ae implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f18508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ af f18509b;

    public ae(af afVar, boolean z6) {
        this.f18508a = z6;
        this.f18509b = afVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18508a) {
            ai aiVar = this.f18509b.f18510a;
            aiVar.f18530o = true;
            if (aiVar.f18527l > 0) {
                com.google.android.libraries.navigation.internal.ya.bm bmVar = aiVar.f18529n;
                bmVar.c();
                bmVar.d();
            }
        }
        this.f18509b.f18510a.f18532q = false;
    }
}
