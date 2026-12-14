package org.chromium.net.impl;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
final class f implements ReadableByteChannel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InputStream f59341b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final AtomicBoolean f59342f0 = new AtomicBoolean(true);

    private f(InputStream inputStream) {
        this.f59341b = inputStream;
    }

    static ReadableByteChannel a(InputStream inputStream) {
        return inputStream instanceof FileInputStream ? ((FileInputStream) inputStream).getChannel() : new f(inputStream);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f59342f0.compareAndSet(true, false)) {
            this.f59341b.close();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f59342f0.get();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.hasArray()) {
            int i7 = this.f59341b.read(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            if (i7 <= 0) {
                return i7;
            }
            return i7;
        }
        byte[] bArr = new byte[Math.min(16384, Math.min(Math.max(this.f59341b.available(), 4096), byteBuffer.remaining()))];
        int i8 = this.f59341b.read(bArr);
        if (i8 > 0) {
            byteBuffer.put(bArr, 0, i8);
        }
        return i8;
    }
}
