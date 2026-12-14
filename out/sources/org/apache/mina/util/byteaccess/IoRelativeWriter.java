package org.apache.mina.util.byteaccess;

import java.nio.ByteOrder;
import org.apache.mina.core.buffer.IoBuffer;

/* JADX INFO: loaded from: classes8.dex */
public interface IoRelativeWriter {
    int getRemaining();

    boolean hasRemaining();

    ByteOrder order();

    void put(byte b7);

    void put(IoBuffer ioBuffer);

    void putChar(char c7);

    void putDouble(double d7);

    void putFloat(float f7);

    void putInt(int i7);

    void putLong(long j7);

    void putShort(short s6);

    void skip(int i7);
}
