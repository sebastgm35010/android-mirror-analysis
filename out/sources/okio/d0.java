package okio;

import java.io.Closeable;

/* JADX INFO: loaded from: classes8.dex */
public interface d0 extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    long read(f fVar, long j7);

    e0 timeout();
}
