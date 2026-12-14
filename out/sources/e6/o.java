package e6;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public abstract class o implements Closeable {
    public abstract long getLength();

    public abstract void read(p pVar, ByteBuffer byteBuffer);

    public abstract void rewind(p pVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
