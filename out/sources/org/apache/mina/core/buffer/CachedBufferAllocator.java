package org.apache.mina.core.buffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes8.dex */
public class CachedBufferAllocator implements IoBufferAllocator {
    private static final int DEFAULT_MAX_CACHED_BUFFER_SIZE = 262144;
    private static final int DEFAULT_MAX_POOL_SIZE = 8;
    private final ThreadLocal<Map<Integer, Queue<CachedBuffer>>> directBuffers;
    private final ThreadLocal<Map<Integer, Queue<CachedBuffer>>> heapBuffers;
    private final int maxCachedBufferSize;
    private final int maxPoolSize;

    public CachedBufferAllocator() {
        this(8, 262144);
    }

    @Override // org.apache.mina.core.buffer.IoBufferAllocator
    public IoBuffer allocate(int i7, boolean z6) {
        IoBuffer ioBufferWrap;
        int iNormalizeCapacity = IoBuffer.normalizeCapacity(i7);
        int i8 = this.maxCachedBufferSize;
        if (i8 == 0 || iNormalizeCapacity <= i8) {
            CachedBuffer cachedBufferPoll = (z6 ? this.directBuffers.get().get(Integer.valueOf(iNormalizeCapacity)) : this.heapBuffers.get().get(Integer.valueOf(iNormalizeCapacity))).poll();
            if (cachedBufferPoll != null) {
                cachedBufferPoll.clear();
                cachedBufferPoll.setAutoExpand(false);
                cachedBufferPoll.order(ByteOrder.BIG_ENDIAN);
                ioBufferWrap = cachedBufferPoll;
            } else {
                ioBufferWrap = z6 ? wrap(ByteBuffer.allocateDirect(iNormalizeCapacity)) : wrap(ByteBuffer.allocate(iNormalizeCapacity));
            }
        } else {
            ioBufferWrap = z6 ? wrap(ByteBuffer.allocateDirect(iNormalizeCapacity)) : wrap(ByteBuffer.allocate(iNormalizeCapacity));
        }
        ioBufferWrap.limit(i7);
        return ioBufferWrap;
    }

    @Override // org.apache.mina.core.buffer.IoBufferAllocator
    public ByteBuffer allocateNioBuffer(int i7, boolean z6) {
        return allocate(i7, z6).buf();
    }

    @Override // org.apache.mina.core.buffer.IoBufferAllocator
    public void dispose() {
    }

    public int getMaxCachedBufferSize() {
        return this.maxCachedBufferSize;
    }

    public int getMaxPoolSize() {
        return this.maxPoolSize;
    }

    Map<Integer, Queue<CachedBuffer>> newPoolMap() {
        HashMap map = new HashMap();
        for (int i7 = 0; i7 < 31; i7++) {
            map.put(Integer.valueOf(1 << i7), new ConcurrentLinkedQueue());
        }
        map.put(0, new ConcurrentLinkedQueue());
        map.put(Integer.MAX_VALUE, new ConcurrentLinkedQueue());
        return map;
    }

    @Override // org.apache.mina.core.buffer.IoBufferAllocator
    public IoBuffer wrap(ByteBuffer byteBuffer) {
        return new CachedBuffer(byteBuffer);
    }

    private class CachedBuffer extends AbstractIoBuffer {
        private ByteBuffer buf;
        private final Thread ownerThread;

        protected CachedBuffer(ByteBuffer byteBuffer) {
            super(CachedBufferAllocator.this, byteBuffer.capacity());
            this.ownerThread = Thread.currentThread();
            this.buf = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public byte[] array() {
            return buf().array();
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public int arrayOffset() {
            return buf().arrayOffset();
        }

        @Override // org.apache.mina.core.buffer.AbstractIoBuffer
        protected IoBuffer asReadOnlyBuffer0() {
            return CachedBufferAllocator.this.new CachedBuffer(this, buf().asReadOnlyBuffer());
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public ByteBuffer buf() {
            ByteBuffer byteBuffer = this.buf;
            if (byteBuffer != null) {
                return byteBuffer;
            }
            throw new IllegalStateException("Buffer has been freed already.");
        }

        @Override // org.apache.mina.core.buffer.AbstractIoBuffer
        protected IoBuffer duplicate0() {
            return CachedBufferAllocator.this.new CachedBuffer(this, buf().duplicate());
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public void free() {
            free(this.buf);
            this.buf = null;
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public boolean hasArray() {
            return buf().hasArray();
        }

        @Override // org.apache.mina.core.buffer.AbstractIoBuffer
        protected IoBuffer slice0() {
            return CachedBufferAllocator.this.new CachedBuffer(this, buf().slice());
        }

        private void free(ByteBuffer byteBuffer) {
            if (byteBuffer != null) {
                if ((CachedBufferAllocator.this.maxCachedBufferSize == 0 || byteBuffer.capacity() <= CachedBufferAllocator.this.maxCachedBufferSize) && !byteBuffer.isReadOnly() && !isDerived() && Thread.currentThread() == this.ownerThread) {
                    Queue queue = byteBuffer.isDirect() ? (Queue) ((Map) CachedBufferAllocator.this.directBuffers.get()).get(Integer.valueOf(byteBuffer.capacity())) : (Queue) ((Map) CachedBufferAllocator.this.heapBuffers.get()).get(Integer.valueOf(byteBuffer.capacity()));
                    if (queue == null) {
                        return;
                    }
                    if (CachedBufferAllocator.this.maxPoolSize == 0 || queue.size() < CachedBufferAllocator.this.maxPoolSize) {
                        queue.offer(CachedBufferAllocator.this.new CachedBuffer(byteBuffer));
                    }
                }
            }
        }

        @Override // org.apache.mina.core.buffer.AbstractIoBuffer
        protected void buf(ByteBuffer byteBuffer) {
            ByteBuffer byteBuffer2 = this.buf;
            this.buf = byteBuffer;
            free(byteBuffer2);
        }

        protected CachedBuffer(CachedBuffer cachedBuffer, ByteBuffer byteBuffer) {
            super(cachedBuffer);
            this.ownerThread = Thread.currentThread();
            this.buf = byteBuffer;
        }
    }

    public CachedBufferAllocator(int i7, int i8) {
        if (i7 < 0) {
            throw new IllegalArgumentException("maxPoolSize: " + i7);
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("maxCachedBufferSize: " + i8);
        }
        this.maxPoolSize = i7;
        this.maxCachedBufferSize = i8;
        this.heapBuffers = new ThreadLocal<Map<Integer, Queue<CachedBuffer>>>() { // from class: org.apache.mina.core.buffer.CachedBufferAllocator.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public Map<Integer, Queue<CachedBuffer>> initialValue() {
                return CachedBufferAllocator.this.newPoolMap();
            }
        };
        this.directBuffers = new ThreadLocal<Map<Integer, Queue<CachedBuffer>>>() { // from class: org.apache.mina.core.buffer.CachedBufferAllocator.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public Map<Integer, Queue<CachedBuffer>> initialValue() {
                return CachedBufferAllocator.this.newPoolMap();
            }
        };
    }
}
