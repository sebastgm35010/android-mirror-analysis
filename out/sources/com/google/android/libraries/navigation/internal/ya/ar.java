package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
public final class ar {
    public static void a(boolean z6) {
        if (!z6) {
            throw new IllegalArgumentException();
        }
    }

    public static void b(boolean z6, Object obj) {
        if (!z6) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void c(boolean z6, String str, char c7) {
        if (!z6) {
            throw new IllegalArgumentException(bq.a(str, Character.valueOf(c7)));
        }
    }

    public static void d(boolean z6, String str, int i7) {
        if (!z6) {
            throw new IllegalArgumentException(bq.a(str, Integer.valueOf(i7)));
        }
    }

    public static void e(boolean z6, String str, long j7) {
        if (!z6) {
            throw new IllegalArgumentException(bq.a(str, Long.valueOf(j7)));
        }
    }

    public static void f(boolean z6, String str, Object obj) {
        if (!z6) {
            throw new IllegalArgumentException(bq.a(str, obj));
        }
    }

    public static void g(boolean z6, String str, int i7, int i8) {
        if (!z6) {
            throw new IllegalArgumentException(bq.a(str, Integer.valueOf(i7), Integer.valueOf(i8)));
        }
    }

    public static void h(boolean z6, String str, Object obj, int i7) {
        if (!z6) {
            throw new IllegalArgumentException(bq.a(str, obj, Integer.valueOf(i7)));
        }
    }

    public static void i(boolean z6, String str, Object obj, Object obj2) {
        if (!z6) {
            throw new IllegalArgumentException(bq.a(str, obj, obj2));
        }
    }

    public static void j(int i7, int i8, int i9) {
        String strV;
        if (i7 < 0 || i8 < i7 || i8 > i9) {
            if (i7 < 0 || i7 > i9) {
                strV = v(i7, i9, "start index");
            } else {
                strV = (i8 < 0 || i8 > i9) ? v(i8, i9, "end index") : bq.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i8), Integer.valueOf(i7));
            }
            throw new IndexOutOfBoundsException(strV);
        }
    }

    public static void k(boolean z6) {
        if (!z6) {
            throw new IllegalStateException();
        }
    }

    public static void l(boolean z6, Object obj) {
        if (!z6) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void m(boolean z6, String str, int i7) {
        if (!z6) {
            throw new IllegalStateException(bq.a(str, Integer.valueOf(i7)));
        }
    }

    public static void n(boolean z6, String str, long j7) {
        if (!z6) {
            throw new IllegalStateException(bq.a(str, Long.valueOf(j7)));
        }
    }

    public static void o(boolean z6, String str, Object obj) {
        if (!z6) {
            throw new IllegalStateException(bq.a(str, obj));
        }
    }

    public static void p(int i7, int i8) {
        String strA;
        if (i7 < 0 || i7 >= i8) {
            if (i7 < 0) {
                strA = bq.a("%s (%s) must not be negative", "index", Integer.valueOf(i7));
            } else {
                if (i8 < 0) {
                    throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i8, "negative size: "));
                }
                strA = bq.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i7), Integer.valueOf(i8));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void q(Object obj) {
        obj.getClass();
    }

    public static void r(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    public static void s(Object obj, String str, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(bq.a(str, obj2));
        }
    }

    public static void t(Object obj, String str, Object obj2, Object obj3) {
        if (obj == null) {
            throw new NullPointerException(bq.a(str, obj2, obj3));
        }
    }

    public static void u(int i7, int i8) {
        if (i7 < 0 || i7 > i8) {
            throw new IndexOutOfBoundsException(v(i7, i8, "index"));
        }
    }

    private static String v(int i7, int i8, String str) {
        if (i7 < 0) {
            return bq.a("%s (%s) must not be negative", str, Integer.valueOf(i7));
        }
        if (i8 >= 0) {
            return bq.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i7), Integer.valueOf(i8));
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i8, "negative size: "));
    }
}
