package com.google.android.libraries.navigation.internal.kd;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kb.k f27585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f27586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f27588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f27589e = -1;

    public u(com.google.android.libraries.navigation.internal.kb.k kVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f27585a = kVar;
        this.f27586b = bVar;
    }

    public final synchronized void a() {
        try {
            if (this.f27589e >= 0) {
                this.f27589e = -1L;
            }
            this.f27587c = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        this.f27588d = SystemClock.elapsedRealtime();
        this.f27587c = true;
    }

    public final synchronized void c() {
        try {
            if (this.f27587c) {
                long j7 = this.f27589e;
                if (j7 < 0) {
                    this.f27589e = 0L;
                    j7 = 0;
                }
                this.f27589e = j7 + (SystemClock.elapsedRealtime() - this.f27588d);
                this.f27587c = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
