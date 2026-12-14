package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class cb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    cd f42355a;

    public cb(cd cdVar) {
        this.f42355a = cdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bh bhVar;
        cd cdVar = this.f42355a;
        if (cdVar == null || (bhVar = cdVar.f42356a) == null) {
            return;
        }
        this.f42355a = null;
        if (bhVar.isDone()) {
            cdVar.aC(bhVar);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = cdVar.f42357b;
            cdVar.f42357b = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th) {
                    cdVar.an(new cc("Timed out"));
                    throw th;
                }
            }
            cdVar.an(new cc(str + ": " + bhVar.toString()));
            bhVar.cancel(true);
        } catch (Throwable th2) {
            bhVar.cancel(true);
            throw th2;
        }
    }
}
