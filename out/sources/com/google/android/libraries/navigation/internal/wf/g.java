package com.google.android.libraries.navigation.internal.wf;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f38546h = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.wf.g");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.b f38547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f38548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f38549c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f38553g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f38554i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f38550d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f38551e = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile ScheduledFuture f38555j = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BroadcastReceiver f38552f = new f(this);

    public g(Context context, com.google.android.libraries.navigation.internal.ir.b bVar, h hVar, ScheduledExecutorService scheduledExecutorService) {
        this.f38547a = bVar;
        this.f38553g = hVar;
        this.f38549c = scheduledExecutorService;
        Application applicationA = com.google.android.libraries.navigation.internal.aad.b.a(context);
        this.f38548b = applicationA;
        this.f38554i = applicationA.getPackageName();
    }

    @Override // com.google.android.libraries.navigation.internal.wf.c
    public final void a() {
        if (this.f38550d.compareAndSet(true, false)) {
            try {
                this.f38548b.unregisterReceiver(this.f38552f);
            } catch (RuntimeException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1931)).p("Failed to unregister receiver");
            } finally {
                this.f38551e = false;
                this.f38555j = null;
            }
        }
    }

    public final Intent b(String str) {
        return new Intent(str).setPackage(this.f38554i);
    }

    public final synchronized void c() {
        try {
            if (!this.f38551e && this.f38550d.get()) {
                try {
                    if (this.f38555j != null && !this.f38555j.isDone()) {
                        this.f38555j.cancel(false);
                    }
                    this.f38555j = this.f38549c.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f38343a.d();
                        }
                    }, 30L, TimeUnit.SECONDS);
                } catch (RejectedExecutionException unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1929)).p("Failed to schedule broadcast self unregister task");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d() {
        try {
            if (!this.f38551e) {
                a();
            }
            this.f38555j = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
