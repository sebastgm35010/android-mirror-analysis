package io.grpc.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface ReadableBuffer extends Closeable {
    byte[] array();

    int arrayOffset();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    boolean hasArray();

    ReadableBuffer readBytes(int i7);

    void readBytes(OutputStream outputStream, int i7) throws IOException;

    void readBytes(ByteBuffer byteBuffer);

    void readBytes(byte[] bArr, int i7, int i8);

    int readInt();

    int readUnsignedByte();

    int readableBytes();

    void skipBytes(int i7);
}
