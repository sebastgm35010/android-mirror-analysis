package com.google.android.libraries.navigation.internal.mk;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final cd f28810a = new cd();

    static final cd a(String str, Class cls) {
        if (!c()) {
            return null;
        }
        String name = cls.getName();
        if (name.startsWith("com.google.android.apps")) {
            name = name.substring(23);
        }
        return b(str.concat(String.valueOf(name)));
    }

    public static cd b(String str) {
        Trace.beginSection(com.google.android.libraries.navigation.internal.ya.bp.b(str, 127));
        return f28810a;
    }

    static boolean c() {
        return cf.f28812b && Trace.isEnabled();
    }

    static cd d() {
        if (c()) {
            return b("ViewHierarchyFactory.create");
        }
        return null;
    }
}
