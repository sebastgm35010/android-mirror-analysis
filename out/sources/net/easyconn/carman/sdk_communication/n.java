package net.easyconn.carman.sdk_communication;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static n f57003c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f57004a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a2.g f57005b = new a2.g();

    public static class a {
    }

    private n() {
    }

    public static n a() {
        if (f57003c == null) {
            synchronized (n.class) {
                try {
                    if (f57003c == null) {
                        f57003c = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f57003c;
    }

    public static a2.g b() {
        return a().f57005b;
    }
}
