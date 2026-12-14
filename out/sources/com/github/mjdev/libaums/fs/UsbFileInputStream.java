package com.github.mjdev.libaums.fs;

import android.util.Log;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/github/mjdev/libaums/fs/UsbFileInputStream;", "Ljava/io/InputStream;", "file", "Lcom/github/mjdev/libaums/fs/UsbFile;", "(Lcom/github/mjdev/libaums/fs/UsbFile;)V", "currentByteOffset", "", "available", "", "close", "", "read", "buffer", "", "byteOffset", "byteCount", "skip", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class UsbFileInputStream extends InputStream implements InputStreamRetargetInterface {
    private static final String TAG;
    private long currentByteOffset;
    private final UsbFile file;

    static {
        String simpleName = UsbFileInputStream.class.getSimpleName();
        Intrinsics.f(simpleName, "UsbFileInputStream::class.java.simpleName");
        TAG = simpleName;
    }

    public UsbFileInputStream(@NotNull UsbFile file) {
        Intrinsics.k(file, "file");
        this.file = file;
        if (file.isDirectory()) {
            throw new UnsupportedOperationException("UsbFileInputStream cannot be created on directory!");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        Log.d(TAG, "available");
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.file.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.currentByteOffset >= this.file.getLength()) {
            return -1;
        }
        ByteBuffer buffer = ByteBuffer.allocate(512);
        buffer.limit(1);
        UsbFile usbFile = this.file;
        long j7 = this.currentByteOffset;
        Intrinsics.f(buffer, "buffer");
        usbFile.read(j7, buffer);
        this.currentByteOffset++;
        buffer.flip();
        return buffer.get();
    }

    @Override // java.io.InputStream
    public long skip(long byteCount) throws IOException {
        long jMin = Math.min(byteCount, this.file.getLength() - this.currentByteOffset);
        this.currentByteOffset += jMin;
        return jMin;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public int read(@NotNull byte[] buffer) throws IOException {
        Intrinsics.k(buffer, "buffer");
        if (this.currentByteOffset >= this.file.getLength()) {
            return -1;
        }
        long jMin = Math.min(buffer.length, this.file.getLength() - this.currentByteOffset);
        ByteBuffer byteBuffer = ByteBuffer.wrap(buffer);
        int i7 = (int) jMin;
        byteBuffer.limit(i7);
        UsbFile usbFile = this.file;
        long j7 = this.currentByteOffset;
        Intrinsics.f(byteBuffer, "byteBuffer");
        usbFile.read(j7, byteBuffer);
        this.currentByteOffset += jMin;
        return i7;
    }

    @Override // java.io.InputStream
    public int read(@NotNull byte[] buffer, int byteOffset, int byteCount) throws IOException {
        Intrinsics.k(buffer, "buffer");
        if (this.currentByteOffset >= this.file.getLength()) {
            return -1;
        }
        long jMin = Math.min(byteCount, this.file.getLength() - this.currentByteOffset);
        ByteBuffer byteBuffer = ByteBuffer.wrap(buffer);
        byteBuffer.position(byteOffset);
        int i7 = (int) jMin;
        byteBuffer.limit(byteOffset + i7);
        UsbFile usbFile = this.file;
        long j7 = this.currentByteOffset;
        Intrinsics.f(byteBuffer, "byteBuffer");
        usbFile.read(j7, byteBuffer);
        this.currentByteOffset += jMin;
        return i7;
    }
}
