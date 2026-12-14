package com.google.android.libraries.navigation.internal.nk;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f29328b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f29327a = {"com.google", ".android", ".apps", ".gmm"};

    public static final d a(c cVar) {
        if (Trace.isEnabled()) {
            return d(cVar.a().f38794a);
        }
        return null;
    }

    public static final d b(String str) {
        if (Trace.isEnabled()) {
            return d(str);
        }
        return null;
    }

    public static final d c(String str, Enum r6) {
        if (Trace.isEnabled()) {
            return d(str.concat(String.valueOf(r6.name())));
        }
        return null;
    }

    public static final d d(String str) {
        Trace.beginSection(str);
        return f29328b;
    }

    public static void e(com.google.android.libraries.navigation.internal.wo.b bVar, int i7) {
        Trace.endAsyncSection(bVar.f38794a, i7);
    }

    public static void f(com.google.android.libraries.navigation.internal.wo.b bVar, int i7) {
        Trace.setCounter(bVar.f38794a, i7);
    }

    public static void g(String str) {
        Trace.beginAsyncSection(str, 1);
    }

    public static void h(String str) {
        Trace.endAsyncSection(str, 1);
    }
}
