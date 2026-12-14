package org.apache.mina.core.buffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public interface IoBufferAllocator {
    IoBuffer allocate(int i7, boolean z6);

    ByteBuffer allocateNioBuffer(int i7, boolean z6);

    void dispose();

    IoBuffer wrap(ByteBuffer byteBuffer);
}
