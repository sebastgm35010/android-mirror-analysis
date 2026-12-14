package io.grpc.okhttp;

import io.grpc.internal.WritableBuffer;
import okio.f;

/* JADX INFO: loaded from: classes7.dex */
class OkHttpWritableBuffer implements WritableBuffer {
    private final f buffer;
    private int readableBytes;
    private int writableBytes;

    OkHttpWritableBuffer(f fVar, int i7) {
        this.buffer = fVar;
        this.writableBytes = i7;
    }

    f buffer() {
        return this.buffer;
    }

    @Override // io.grpc.internal.WritableBuffer
    public int readableBytes() {
        return this.readableBytes;
    }

    @Override // io.grpc.internal.WritableBuffer
    public void release() {
    }

    @Override // io.grpc.internal.WritableBuffer
    public int writableBytes() {
        return this.writableBytes;
    }

    @Override // io.grpc.internal.WritableBuffer
    public void write(byte[] bArr, int i7, int i8) {
        this.buffer.write(bArr, i7, i8);
        this.writableBytes -= i8;
        this.readableBytes += i8;
    }

    @Override // io.grpc.internal.WritableBuffer
    public void write(byte b7) {
        this.buffer.writeByte(b7);
        this.writableBytes--;
        this.readableBytes++;
    }
}
