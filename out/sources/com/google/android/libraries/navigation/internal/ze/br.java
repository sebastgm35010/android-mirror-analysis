package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class br {
    public static bl a(ScheduledExecutorService scheduledExecutorService) {
        return scheduledExecutorService instanceof bl ? (bl) scheduledExecutorService : new bq(scheduledExecutorService);
    }

    static Executor b(Executor executor, d dVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(executor);
        return executor == ac.INSTANCE ? executor : new bm(executor, dVar);
    }
}
