package com.google.android.libraries.navigation.internal.ze;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.cc f42326a = new com.google.android.libraries.navigation.internal.ya.cc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Logger f42328c;

    public bg(Class cls) {
        this.f42327b = cls.getName();
    }

    final Logger a() {
        Logger logger = this.f42328c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f42326a) {
            try {
                Logger logger2 = this.f42328c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f42327b);
                this.f42328c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
