package com.google.android.libraries.navigation.internal.yq;

import java.io.Closeable;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m {
    public static final void a(Closeable closeable, Throwable th, Throwable th2) {
        if (th == th2) {
            return;
        }
        try {
            th.addSuppressed(th2);
        } catch (Throwable unused) {
            l.f40604a.logp(Level.WARNING, "com.google.common.io.Closer", "<init>", "Suppressing exception thrown when closing ".concat(String.valueOf(closeable)), th2);
        }
    }
}
