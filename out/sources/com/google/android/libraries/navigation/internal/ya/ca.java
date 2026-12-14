package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
public final class ca {
    public static void a(boolean z6) {
        if (!z6) {
            throw new cb();
        }
    }

    public static void b(boolean z6, String str, Object obj) {
        if (!z6) {
            throw new cb(bq.a(str, obj));
        }
    }

    public static void c(boolean z6, Object... objArr) {
        if (!z6) {
            throw new cb(bq.a("Impossible -- JNI will throw a detailed java.lang.Error", objArr));
        }
    }
}
