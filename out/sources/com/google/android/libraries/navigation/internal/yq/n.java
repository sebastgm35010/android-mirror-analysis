package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.ya.bx;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f40605a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m f40606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Deque f40607c = new ArrayDeque(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Throwable f40608d;

    public n(m mVar) {
        this.f40606b = mVar;
    }

    public final RuntimeException a(Throwable th) throws Throwable {
        this.f40608d = th;
        bx.b(th, IOException.class);
        bx.c(th);
        throw new RuntimeException(th);
    }

    public final void b(Closeable closeable) {
        this.f40607c.addFirst(closeable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Throwable th = this.f40608d;
        while (!this.f40607c.isEmpty()) {
            Closeable closeable = (Closeable) this.f40607c.removeFirst();
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    m.a(closeable, th, th2);
                }
            }
        }
        if (this.f40608d != null || th == null) {
            return;
        }
        bx.b(th, IOException.class);
        bx.c(th);
        throw new AssertionError(th);
    }
}
