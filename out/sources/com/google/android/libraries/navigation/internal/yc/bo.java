package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
public final class bo {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(com.google.android.libraries.navigation.internal.b.b.n(obj, "null value in entry: ", "=null"));
        }
    }

    static void b(int i7, String str) {
        if (i7 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " must be positive but was: " + i7);
    }

    static void c(boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.l(z6, "no calls to next() since the last call to remove()");
    }

    public static void d(int i7, String str) {
        if (i7 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i7);
    }
}
