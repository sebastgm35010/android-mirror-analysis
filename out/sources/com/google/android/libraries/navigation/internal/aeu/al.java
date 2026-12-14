package com.google.android.libraries.navigation.internal.aeu;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Random f18540a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f18543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f18544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f18545f;

    public al() {
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        this.f18541b = nanos;
        this.f18542c = TimeUnit.MINUTES.toNanos(2L);
        this.f18543d = 1.6d;
        this.f18544e = 0.2d;
        this.f18545f = nanos;
    }

    public final long a() {
        long j7 = this.f18545f;
        double d7 = j7;
        this.f18545f = Math.min((long) (1.6d * d7), this.f18542c);
        double d8 = 0.2d * d7;
        double d9 = d7 * (-0.2d);
        com.google.android.libraries.navigation.internal.ya.ar.a(d8 >= d9);
        return j7 + ((long) ((this.f18540a.nextDouble() * (d8 - d9)) + d9));
    }
}
