package com.google.android.libraries.navigation.internal.hw;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f26109e = (int) TimeUnit.MINUTES.toSeconds(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f26110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f26111g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f26115d;

    static {
        TimeUnit timeUnit = TimeUnit.HOURS;
        f26110f = (int) timeUnit.toSeconds(1L);
        TimeUnit timeUnit2 = TimeUnit.DAYS;
        f26111g = (int) timeUnit2.toSeconds(1L);
        timeUnit.toMinutes(1L);
        timeUnit2.toMinutes(1L);
    }

    public q(int i7, int i8) {
        int iRound = Math.round(i7 / 60.0f) * 60;
        int i9 = f26111g;
        int i10 = iRound / i9;
        this.f26112a = i10;
        int i11 = iRound % i9;
        int i12 = f26110f;
        this.f26113b = i11 / i12;
        this.f26114c = (i11 % i12) / f26109e;
        this.f26115d = 0;
        if (i10 > 0) {
            a(true);
        }
    }

    private final void a(boolean z6) {
        if (this.f26114c > (true != z6 ? 29 : 30)) {
            int i7 = this.f26113b + 1;
            this.f26113b = i7;
            if (i7 == 24) {
                this.f26113b = 0;
                this.f26112a++;
            }
        }
        this.f26114c = 0;
    }
}
