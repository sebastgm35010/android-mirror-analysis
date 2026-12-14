package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class fh implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f30729a;

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        Runnable runnable;
        boolean z6;
        synchronized (this) {
            try {
                runnable = this.f30729a;
                Boolean bool = (Boolean) mVar.c();
                z6 = false;
                if (bool != null && bool.booleanValue()) {
                    this.f30729a = null;
                    z6 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z6 || runnable == null) {
            return;
        }
        runnable.run();
    }

    final synchronized void b(Runnable runnable) {
        this.f30729a = runnable;
    }
}
