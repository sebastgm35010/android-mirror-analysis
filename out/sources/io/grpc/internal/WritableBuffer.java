package io.grpc.internal;

/* JADX INFO: loaded from: classes7.dex */
public interface WritableBuffer {
    int readableBytes();

    void release();

    int writableBytes();

    void write(byte b7);

    void write(byte[] bArr, int i7, int i8);
}
