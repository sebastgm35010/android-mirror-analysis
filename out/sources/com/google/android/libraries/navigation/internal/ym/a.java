package com.google.android.libraries.navigation.internal.ym;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f40489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f40490b = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};

    static {
        e gVar;
        for (int i7 = 0; i7 < 2; i7++) {
            try {
                gVar = (e) Class.forName(f40490b[i7]).asSubclass(e.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused) {
                gVar = null;
            }
            if (gVar != null) {
                f40489a = gVar;
            }
        }
        gVar = new g();
        f40489a = gVar;
    }

    public static StackTraceElement a(Class cls, int i7) {
        b.c(cls, "target");
        if (i7 < 0) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i7, "skip count cannot be negative: "));
        }
        return f40489a.a(cls, i7 + 1);
    }
}
