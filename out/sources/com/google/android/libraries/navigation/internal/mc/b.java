package com.google.android.libraries.navigation.internal.mc;

import android.os.SystemClock;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.mb.b {
    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final long a() {
        return SystemClock.currentThreadTimeMillis();
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final /* synthetic */ long b() {
        return com.google.android.libraries.navigation.internal.mb.a.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final long c() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final long d() {
        return a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final long e() {
        return System.nanoTime();
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final Duration f() {
        return Duration.ofMillis(SystemClock.uptimeMillis());
    }

    @Override // com.google.android.libraries.navigation.internal.mb.b
    public final Instant g() {
        return Instant.now().truncatedTo(ChronoUnit.MILLIS);
    }
}
