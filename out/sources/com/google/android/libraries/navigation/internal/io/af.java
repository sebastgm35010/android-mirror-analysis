package com.google.android.libraries.navigation.internal.io;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class af implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ag f26570a;

    public /* synthetic */ af(ag agVar) {
        this.f26570a = agVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ag agVar = this.f26570a;
        synchronized (agVar.f26572b) {
            try {
                Runnable runnable = (Runnable) agVar.f26572b.poll();
                if (runnable == null) {
                    agVar.f26573c = false;
                } else {
                    runnable.run();
                    agVar.f26571a.execute(new af(agVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
