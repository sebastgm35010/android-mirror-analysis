package com.google.android.libraries.navigation.internal.wy;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f39124a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Thread f39125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile Handler f39126c;

    public static Handler a() {
        if (f39126c == null) {
            synchronized (f39124a) {
                try {
                    if (f39126c == null) {
                        f39126c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f39126c;
    }

    public static void b(Runnable runnable) {
        a().post(runnable);
    }

    public static boolean c() {
        return d(Thread.currentThread());
    }

    public static boolean d(Thread thread) {
        if (f39125b == null) {
            f39125b = Looper.getMainLooper().getThread();
        }
        return thread == f39125b;
    }
}
