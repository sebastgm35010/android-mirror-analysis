package com.google.android.libraries.navigation.internal.zc;

import j$.time.Duration;
import j$.time.temporal.ChronoUnit;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Duration f42272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Duration f42273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final double f42274c;

    static {
        Duration durationOfSeconds = Duration.ofSeconds(Long.MIN_VALUE);
        f42272a = durationOfSeconds;
        f42274c = durationOfSeconds.getSeconds();
        f42273b = Duration.ofSeconds(Long.MAX_VALUE, 999999999L);
        Duration.ofMillis(Long.MAX_VALUE);
        Duration.ofMillis(Long.MIN_VALUE);
        b(Long.MAX_VALUE);
        b(Long.MIN_VALUE);
        Duration.ofNanos(Long.MAX_VALUE);
        Duration.ofNanos(Long.MIN_VALUE);
    }

    public static Duration a(double d7) {
        if (d7 >= 9.223372036854776E18d) {
            return f42273b;
        }
        if (d7 <= f42274c) {
            return f42272a;
        }
        RoundingMode roundingMode = RoundingMode.FLOOR;
        long jC = com.google.android.libraries.navigation.internal.yy.b.c(d7, roundingMode);
        return Duration.ofSeconds(jC, com.google.android.libraries.navigation.internal.yy.b.c((d7 - jC) * 1.0E9d, roundingMode));
    }

    public static void b(long j7) {
        Duration.of(j7, ChronoUnit.MICROS);
    }
}
