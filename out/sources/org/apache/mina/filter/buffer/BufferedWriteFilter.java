package org.apache.mina.filter.buffer;

import i6.a;
import i6.b;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterAdapter;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.write.DefaultWriteRequest;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.util.LazyInitializedCacheMap;

/* JADX INFO: loaded from: classes8.dex */
public final class BufferedWriteFilter extends IoFilterAdapter {
    public static final int DEFAULT_BUFFER_SIZE = 8192;
    private int bufferSize;
    private final LazyInitializedCacheMap<IoSession, IoBuffer> buffersMap;
    private final a logger;

    public BufferedWriteFilter() {
        this(8192, null);
    }

    private void free(IoSession ioSession) {
        IoBuffer ioBufferRemove = this.buffersMap.remove(ioSession);
        if (ioBufferRemove != null) {
            ioBufferRemove.free();
        }
    }

    private void internalFlush(IoFilter.NextFilter nextFilter, IoSession ioSession, IoBuffer ioBuffer) throws Exception {
        IoBuffer ioBufferDuplicate;
        synchronized (ioBuffer) {
            ioBuffer.flip();
            ioBufferDuplicate = ioBuffer.duplicate();
            ioBuffer.clear();
        }
        this.logger.l("Flushing buffer: {}", ioBufferDuplicate);
        nextFilter.filterWrite(ioSession, new DefaultWriteRequest(ioBufferDuplicate));
    }

    private void write(IoSession ioSession, IoBuffer ioBuffer) {
        write(ioSession, ioBuffer, this.buffersMap.putIfAbsent(ioSession, new IoBufferLazyInitializer(this.bufferSize)));
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void exceptionCaught(IoFilter.NextFilter nextFilter, IoSession ioSession, Throwable th) throws Exception {
        free(ioSession);
        nextFilter.exceptionCaught(ioSession, th);
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void filterWrite(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) throws Exception {
        Object message = writeRequest.getMessage();
        if (!(message instanceof IoBuffer)) {
            throw new IllegalArgumentException("This filter should only buffer IoBuffer objects");
        }
        write(ioSession, (IoBuffer) message);
    }

    public void flush(IoSession ioSession) {
        try {
            internalFlush(ioSession.getFilterChain().getNextFilter(this), ioSession, this.buffersMap.get(ioSession));
        } catch (Exception e7) {
            ioSession.getFilterChain().fireExceptionCaught(e7);
        }
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void sessionClosed(IoFilter.NextFilter nextFilter, IoSession ioSession) throws Exception {
        free(ioSession);
        nextFilter.sessionClosed(ioSession);
    }

    public void setBufferSize(int i7) {
        this.bufferSize = i7;
    }

    public BufferedWriteFilter(int i7) {
        this(i7, null);
    }

    public BufferedWriteFilter(int i7, LazyInitializedCacheMap<IoSession, IoBuffer> lazyInitializedCacheMap) {
        this.logger = b.i(BufferedWriteFilter.class);
        this.bufferSize = i7;
        if (lazyInitializedCacheMap == null) {
            this.buffersMap = new LazyInitializedCacheMap<>();
        } else {
            this.buffersMap = lazyInitializedCacheMap;
        }
    }

    private void write(IoSession ioSession, IoBuffer ioBuffer, IoBuffer ioBuffer2) {
        try {
            int iRemaining = ioBuffer.remaining();
            if (iRemaining >= ioBuffer2.capacity()) {
                IoFilter.NextFilter nextFilter = ioSession.getFilterChain().getNextFilter(this);
                internalFlush(nextFilter, ioSession, ioBuffer2);
                nextFilter.filterWrite(ioSession, new DefaultWriteRequest(ioBuffer));
            } else {
                if (iRemaining > ioBuffer2.limit() - ioBuffer2.position()) {
                    internalFlush(ioSession.getFilterChain().getNextFilter(this), ioSession, ioBuffer2);
                }
                synchronized (ioBuffer2) {
                    ioBuffer2.put(ioBuffer);
                }
            }
        } catch (Exception e7) {
            ioSession.getFilterChain().fireExceptionCaught(e7);
        }
    }
}
