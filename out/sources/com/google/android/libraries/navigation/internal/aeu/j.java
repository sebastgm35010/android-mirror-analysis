package com.google.android.libraries.navigation.internal.aeu;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class j implements ea {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f18841c = Logger.getLogger(j.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.co f18842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public al f18843b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f18844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aer.cp f18845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ak f18846f;

    public j(ak akVar, ScheduledExecutorService scheduledExecutorService, com.google.android.libraries.navigation.internal.aer.cp cpVar) {
        this.f18846f = akVar;
        this.f18844d = scheduledExecutorService;
        this.f18845e = cpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.ea
    public final void a() {
        this.f18845e.d();
        this.f18845e.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aeu.i
            @Override // java.lang.Runnable
            public final void run() {
                j jVar = this.f18840a;
                com.google.android.libraries.navigation.internal.aer.co coVar = jVar.f18842a;
                if (coVar != null && coVar.b()) {
                    jVar.f18842a.a();
                }
                jVar.f18843b = null;
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.ea
    public final void b(Runnable runnable) {
        this.f18845e.d();
        if (this.f18843b == null) {
            this.f18843b = new al();
        }
        com.google.android.libraries.navigation.internal.aer.co coVar = this.f18842a;
        if (coVar == null || !coVar.b()) {
            long jA = this.f18843b.a();
            this.f18842a = this.f18845e.a(runnable, jA, TimeUnit.NANOSECONDS, this.f18844d);
            f18841c.logp(Level.FINE, "io.grpc.internal.BackoffPolicyRetryScheduler", "schedule", "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jA));
        }
    }
}
