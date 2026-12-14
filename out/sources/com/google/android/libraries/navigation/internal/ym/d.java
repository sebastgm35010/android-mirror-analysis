package com.google.android.libraries.navigation.internal.ym;

import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f40491a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40492b = 0;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i7 = this.f40492b;
        if (i7 <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.f40492b = i7 - 1;
    }
}
