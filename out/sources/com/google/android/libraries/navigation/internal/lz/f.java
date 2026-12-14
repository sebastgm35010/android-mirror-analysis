package com.google.android.libraries.navigation.internal.lz;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    @GuardedBy("GservicesDelegateSupplier.class")
    private static e f28651a;

    public static synchronized e a() {
        try {
            if (f28651a == null) {
                b(new m());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f28651a;
    }

    public static synchronized void b(e eVar) {
        if (f28651a != null) {
            throw new IllegalStateException("init() already called");
        }
        f28651a = eVar;
    }
}
