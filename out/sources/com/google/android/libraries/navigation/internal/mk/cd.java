package com.google.android.libraries.navigation.internal.mk;

import androidx.tracing.Trace;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
final class cd implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Trace.endSection();
    }
}
