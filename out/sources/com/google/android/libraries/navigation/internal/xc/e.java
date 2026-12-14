package com.google.android.libraries.navigation.internal.xc;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Closeable f39167a;

    public e(Closeable closeable) {
        this.f39167a = closeable;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Closeable closeable = this.f39167a;
        if (closeable != null) {
            closeable.close();
        }
    }
}
