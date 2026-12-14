package com.google.android.libraries.navigation.internal.ze;

/* JADX INFO: loaded from: classes4.dex */
final class bp extends d.i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f42334a;

    public bp(Runnable runnable) {
        com.google.android.libraries.navigation.internal.ya.ar.q(runnable);
        this.f42334a = runnable;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final String am() {
        return "task=[" + String.valueOf(this.f42334a) + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f42334a.run();
        } catch (Throwable th) {
            an(th);
            throw th;
        }
    }
}
