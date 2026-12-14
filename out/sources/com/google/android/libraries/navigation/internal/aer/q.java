package com.google.android.libraries.navigation.internal.aer;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static q f18453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f18454b = Collections.emptyList();

    public static synchronized q a() {
        try {
            if (f18453a == null) {
                f18453a = new q();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18453a;
    }

    public final synchronized List b() {
        return this.f18454b;
    }

    public final synchronized void c() {
    }
}
