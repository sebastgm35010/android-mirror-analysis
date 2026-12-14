package com.google.android.libraries.navigation.internal.b;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f20371a = "Volley";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f20372b = Log.isLoggable(f20371a, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20373c = ag.class.getName();

    public static void a(String str, Object... objArr) {
        if (f20372b) {
            b(str, objArr);
        }
    }

    public static void b(String str, Object... objArr) {
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i7 = 2; i7 < stackTrace.length; i7++) {
            if (!stackTrace[i7].getClassName().equals(f20373c)) {
                String className = stackTrace[i7].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                strSubstring.substring(strSubstring.lastIndexOf(36) + 1);
                stackTrace[i7].getMethodName();
                break;
            }
        }
        Thread.currentThread().getId();
    }
}
