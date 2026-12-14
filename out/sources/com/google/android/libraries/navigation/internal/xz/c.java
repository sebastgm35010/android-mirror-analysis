package com.google.android.libraries.navigation.internal.xz;

import android.os.SystemClock;
import com.google.android.libraries.navigation.internal.ya.bz;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bz f39424a;

    static {
        bz bVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            bVar = new a();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            bVar = new b();
        }
        f39424a = bVar;
    }
}
