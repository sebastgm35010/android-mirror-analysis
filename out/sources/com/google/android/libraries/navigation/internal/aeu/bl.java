package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class bl implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bm f18578a;

    public bl(bm bmVar) {
        this.f18578a = bmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bm bmVar = this.f18578a;
        bmVar.f18581c.f18595m.remove(bmVar.f18579a);
        if (this.f18578a.f18581c.f18599q.f18461a == com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN && this.f18578a.f18581c.f18595m.isEmpty()) {
            this.f18578a.f18581c.f();
        }
    }
}
