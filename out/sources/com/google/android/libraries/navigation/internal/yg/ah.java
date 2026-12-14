package com.google.android.libraries.navigation.internal.yg;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f40320a = "com.google.android.libraries.navigation.internal.yh.d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f40321b = "com.google.common.flogger.backend.google.GooglePlatform";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f40322c = "com.google.android.libraries.navigation.internal.yi.f";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f40323d = {"com.google.android.libraries.navigation.internal.yh.d", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.android.libraries.navigation.internal.yi.f"};

    public static int a() {
        return ((com.google.android.libraries.navigation.internal.ym.d) com.google.android.libraries.navigation.internal.ym.d.f40491a.get()).f40492b;
    }

    public static long b() {
        return af.f40319a.c();
    }

    public static j d(String str) {
        return af.f40319a.e(str);
    }

    public static n f() {
        return i().a();
    }

    public static ag g() {
        return af.f40319a.h();
    }

    public static com.google.android.libraries.navigation.internal.yj.a i() {
        return af.f40319a.j();
    }

    public static com.google.android.libraries.navigation.internal.yj.l k() {
        return i().b();
    }

    public static String l() {
        return af.f40319a.m();
    }

    public static boolean n(String str, Level level, boolean z6) {
        i().c(str, level, z6);
        return false;
    }

    protected long c() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    protected abstract j e(String str);

    protected abstract ag h();

    protected com.google.android.libraries.navigation.internal.yj.a j() {
        return com.google.android.libraries.navigation.internal.yj.c.f40433a;
    }

    protected abstract String m();
}
