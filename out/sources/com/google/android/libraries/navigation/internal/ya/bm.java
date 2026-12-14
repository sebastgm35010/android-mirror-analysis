package com.google.android.libraries.navigation.internal.ya;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bz f39501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f39503c;

    public bm() {
        this.f39501a = bz.f39521a;
    }

    public static bm b(bz bzVar) {
        bm bmVar = new bm(bzVar);
        bmVar.d();
        return bmVar;
    }

    private final long e() {
        if (this.f39502b) {
            return this.f39501a.a() - this.f39503c;
        }
        return 0L;
    }

    public final long a(TimeUnit timeUnit) {
        return timeUnit.convert(e(), TimeUnit.NANOSECONDS);
    }

    public final void c() {
        this.f39502b = false;
    }

    public final void d() {
        ar.l(!this.f39502b, "This stopwatch is already running.");
        this.f39502b = true;
        this.f39503c = this.f39501a.a();
    }

    public final String toString() {
        String str;
        long jE = e();
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jE, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jE, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jE, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jE, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jE, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jE, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jE / timeUnit2.convert(1L, timeUnit)));
        switch (bl.f39500a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = com.umeng.analytics.pro.bc.aH;
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = com.umeng.analytics.pro.bc.aM;
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str;
    }

    public bm(bz bzVar) {
        ar.r(bzVar, "ticker");
        this.f39501a = bzVar;
    }
}
