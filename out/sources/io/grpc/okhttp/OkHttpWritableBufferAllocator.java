package io.grpc.okhttp;

import io.grpc.internal.WritableBuffer;
import io.grpc.internal.WritableBufferAllocator;
import okio.f;

/* JADX INFO: loaded from: classes7.dex */
class OkHttpWritableBufferAllocator implements WritableBufferAllocator {
    private static final int MAX_BUFFER = 1048576;
    private static final int MIN_BUFFER = 4096;

    OkHttpWritableBufferAllocator() {
    }

    @Override // io.grpc.internal.WritableBufferAllocator
    public WritableBuffer allocate(int i7) {
        return new OkHttpWritableBuffer(new f(), Math.min(1048576, Math.max(4096, i7)));
    }
}
