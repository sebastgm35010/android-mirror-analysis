package com.google.android.libraries.navigation.internal.yr;

import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ by f40630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f40631b;

    public n(q qVar, by byVar) {
        this.f40630a = byVar;
        this.f40631b = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!this.f40630a.isCancelled() && ax.l(this.f40630a) == q.f40639b) {
                return;
            }
        } catch (ExecutionException unused) {
        }
        this.f40631b.aC(this.f40630a);
    }
}
