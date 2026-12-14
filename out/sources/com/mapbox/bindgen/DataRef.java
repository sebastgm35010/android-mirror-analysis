package com.mapbox.bindgen;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class DataRef {

    @NonNull
    private ByteBuffer buffer;
    private long peer;

    private static class DataRefPeerCleaner implements Runnable {
        private long peer;

        public DataRefPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            DataRef.cleanNativePeer(this.peer);
        }
    }

    public DataRef(@NonNull ByteBuffer byteBuffer) {
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Buffer must be an instance of class java.nio.DirectByteBuffer(created by ByteBuffer#allocateDirect() or JNI#NewDirectByteBuffer()).");
        }
        this.buffer = byteBuffer;
    }

    public static DataRef allocateNative(int i7) {
        if (i7 >= 0) {
            return allocateNativeMemory(i7);
        }
        throw new IllegalArgumentException("Buffer size must be a non-negative integer");
    }

    static native DataRef allocateNativeMemory(int i7);

    static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        CleanerService.register(this.buffer, new DataRefPeerCleaner(j7));
    }

    @NonNull
    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    private DataRef(long j7, @NonNull ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        setPeer(j7);
    }
}
