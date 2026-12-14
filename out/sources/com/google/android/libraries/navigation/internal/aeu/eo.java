package com.google.android.libraries.navigation.internal.aeu;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class eo {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final eo f18830c = new eo(new ek());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IdentityHashMap f18831a = new IdentityHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScheduledExecutorService f18832b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ek f18833d;

    public eo(ek ekVar) {
        this.f18833d = ekVar;
    }

    public static Object a(en enVar) {
        return f18830c.b(enVar);
    }

    public static void d(en enVar, Object obj) {
        f18830c.e(enVar, obj);
    }

    final synchronized Object b(en enVar) {
        em emVar;
        try {
            emVar = (em) this.f18831a.get(enVar);
            if (emVar == null) {
                emVar = new em(enVar.a());
                this.f18831a.put(enVar, emVar);
            }
            ScheduledFuture scheduledFuture = emVar.f18829c;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                emVar.f18829c = null;
            }
            emVar.f18828b++;
        } catch (Throwable th) {
            throw th;
        }
        return emVar.f18827a;
    }

    final synchronized void e(en enVar, Object obj) {
        try {
            em emVar = (em) this.f18831a.get(enVar);
            if (emVar == null) {
                throw new IllegalArgumentException("No cached instance found for ".concat(String.valueOf(enVar)));
            }
            com.google.android.libraries.navigation.internal.ya.ar.b(obj == emVar.f18827a, "Releasing the wrong instance");
            com.google.android.libraries.navigation.internal.ya.ar.l(emVar.f18828b > 0, "Refcount has already reached zero");
            int i7 = emVar.f18828b - 1;
            emVar.f18828b = i7;
            if (i7 == 0) {
                com.google.android.libraries.navigation.internal.ya.ar.l(emVar.f18829c == null, "Destroy task already scheduled");
                if (this.f18832b == null) {
                    this.f18832b = Executors.newSingleThreadScheduledExecutor(av.c("grpc-shared-destroyer-%d"));
                }
                emVar.f18829c = this.f18832b.schedule(new bs(new el(this, emVar, enVar, obj)), 1L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
