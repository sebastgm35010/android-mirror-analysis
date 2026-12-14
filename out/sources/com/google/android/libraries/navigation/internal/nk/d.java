package com.google.android.libraries.navigation.internal.nk;

import androidx.tracing.Trace;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Trace.endSection();
    }
}
