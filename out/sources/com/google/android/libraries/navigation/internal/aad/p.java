package com.google.android.libraries.navigation.internal.aad;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public final class p {
    public static void a(int i7, String str, Object... objArr) {
        Log.println(i7, "Google Android Maps SDK", String.format(str, objArr));
    }

    public static void b(String str) {
        g(str, " are not supported in Lite Mode");
    }

    public static void c(String str) {
        a(6, str, new Object[0]);
    }

    public static void d(String str, Throwable th) {
        a(6, str + "\n" + Log.getStackTraceString(th), new Object[0]);
    }

    public static void e(String str) {
        g(str, " is not supported in Lite Mode");
    }

    public static final boolean f(String str, int i7) {
        switch (o.f6116a) {
            case 0:
                return false;
            case 1:
                return true;
            case 2:
                return true;
            case 3:
                return i7 >= 3;
            case 4:
                return i7 >= 4;
            case 5:
                return i7 >= 5;
            case 6:
                return i7 >= 6;
            default:
                return Log.isLoggable(str, i7);
        }
    }

    private static void g(String str, String str2) {
        a(5, str.concat(str2), new Object[0]);
    }
}
