package com.google.android.libraries.navigation.internal.mc;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f28665a;

    static {
        boolean z6;
        try {
            SystemClock.elapsedRealtimeNanos();
            z6 = true;
        } catch (Throwable unused) {
            z6 = false;
        }
        f28665a = z6;
    }

    @TargetApi(17)
    static long a() {
        return f28665a ? SystemClock.elapsedRealtimeNanos() : SystemClock.elapsedRealtime() * 1000000;
    }
}
