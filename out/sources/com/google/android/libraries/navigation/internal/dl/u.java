package com.google.android.libraries.navigation.internal.dl;

import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class u extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ v f22834a;

    public u(v vVar) {
        this.f22834a = vVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        long j7 = this.f22834a.O.get();
        if (j7 > 0) {
            v vVar = this.f22834a;
            vVar.R = vVar.g();
            long j8 = 500 + j7;
            if (this.f22834a.O.compareAndSet(j7, j8)) {
                this.f22834a.M.schedule(this, Math.max(0L, j8 - this.f22834a.P.b()), TimeUnit.MILLISECONDS);
            }
        }
    }
}
