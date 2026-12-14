package com.google.android.libraries.navigation.internal.aad;

/* JADX INFO: loaded from: classes4.dex */
public final class s {
    public static void a(boolean z6, Object obj) {
        if (!z6) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void b(boolean z6, String str, Object... objArr) {
        if (!z6) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void c(boolean z6) {
        if (!z6) {
            throw new IllegalStateException();
        }
    }

    public static void d(boolean z6, Object obj) {
        if (!z6) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void e(boolean z6, String str, Object... objArr) {
        if (!z6) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }

    public static void f(float f7, Object obj) {
        if (f7 < -90.0f || f7 > 90.0f) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void g(int i7, int i8, int i9, Object obj) {
        if (i8 > i9) {
            throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.k(i9, i8, "Invalid interval [", ",", "]"));
        }
        if (i7 < i8 || i9 < i7) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void h(double d7, Object obj) {
        if (Double.isNaN(d7)) {
            throw new IllegalArgumentException((String) obj);
        }
    }

    public static void i(float f7, Object obj) {
        if (Float.isNaN(f7)) {
            throw new IllegalArgumentException((String) obj);
        }
    }

    public static void j(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null reference");
        }
    }

    public static void k(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    public static void l(double d7, Object obj) {
        if (d7 == 0.0d) {
            throw new IllegalArgumentException((String) obj);
        }
    }
}
