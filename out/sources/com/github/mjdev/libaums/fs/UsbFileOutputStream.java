package com.github.mjdev.libaums.fs;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J \u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0010H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/github/mjdev/libaums/fs/UsbFileOutputStream;", "Ljava/io/OutputStream;", "file", "Lcom/github/mjdev/libaums/fs/UsbFile;", "append", "", "(Lcom/github/mjdev/libaums/fs/UsbFile;Z)V", "currentByteOffset", "", "close", "", "flush", "write", "buffer", "", "offset", "", "count", "oneByte", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class UsbFileOutputStream extends OutputStream {
    private long currentByteOffset;
    private final UsbFile file;

    @JvmOverloads
    public UsbFileOutputStream(@NotNull UsbFile usbFile) {
        this(usbFile, false, 2, null);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.file.setLength(this.currentByteOffset);
        this.file.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.file.flush();
    }

    @Override // java.io.OutputStream
    public void write(int oneByte) throws IOException {
        ByteBuffer byteBuffer = ByteBuffer.wrap(new byte[]{(byte) oneByte});
        UsbFile usbFile = this.file;
        long j7 = this.currentByteOffset;
        Intrinsics.f(byteBuffer, "byteBuffer");
        usbFile.write(j7, byteBuffer);
        this.currentByteOffset++;
    }

    @JvmOverloads
    public UsbFileOutputStream(@NotNull UsbFile file, boolean z6) {
        Intrinsics.k(file, "file");
        this.file = file;
        if (file.isDirectory()) {
            throw new UnsupportedOperationException("UsbFileOutputStream cannot be created on directory!");
        }
        if (z6) {
            this.currentByteOffset = file.getLength();
        }
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] buffer) throws IOException {
        Intrinsics.k(buffer, "buffer");
        ByteBuffer byteBuffer = ByteBuffer.wrap(buffer);
        UsbFile usbFile = this.file;
        long j7 = this.currentByteOffset;
        Intrinsics.f(byteBuffer, "byteBuffer");
        usbFile.write(j7, byteBuffer);
        this.currentByteOffset += (long) buffer.length;
    }

    public /* synthetic */ UsbFileOutputStream(UsbFile usbFile, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(usbFile, (i7 & 2) != 0 ? false : z6);
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] buffer, int offset, int count) throws IOException {
        Intrinsics.k(buffer, "buffer");
        ByteBuffer byteBuffer = ByteBuffer.wrap(buffer);
        byteBuffer.position(offset);
        byteBuffer.limit(offset + count);
        UsbFile usbFile = this.file;
        long j7 = this.currentByteOffset;
        Intrinsics.f(byteBuffer, "byteBuffer");
        usbFile.write(j7, byteBuffer);
        this.currentByteOffset += (long) count;
    }
}
