package org.apache.mina.core.session;

import com.google.maps.android.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.file.DefaultFileRegion;
import org.apache.mina.core.file.FilenameFileRegion;
import org.apache.mina.core.future.CloseFuture;
import org.apache.mina.core.future.DefaultCloseFuture;
import org.apache.mina.core.future.DefaultReadFuture;
import org.apache.mina.core.future.DefaultWriteFuture;
import org.apache.mina.core.future.IoFutureListener;
import org.apache.mina.core.future.ReadFuture;
import org.apache.mina.core.future.WriteFuture;
import org.apache.mina.core.service.AbstractIoService;
import org.apache.mina.core.service.IoAcceptor;
import org.apache.mina.core.service.IoHandler;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.IoService;
import org.apache.mina.core.service.TransportMetadata;
import org.apache.mina.core.write.DefaultWriteRequest;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.core.write.WriteRequestQueue;
import org.apache.mina.core.write.WriteTimeoutException;
import org.apache.mina.core.write.WriteToClosedSessionException;
import org.apache.mina.util.ExceptionMonitor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractIoSession implements IoSession {
    private IoSessionAttributeMap attributes;
    private final CloseFuture closeFuture;
    private volatile boolean closing;
    protected IoSessionConfig config;
    private final long creationTime;
    private WriteRequest currentWriteRequest;
    private boolean deferDecreaseReadBuffer;
    private final IoHandler handler;
    private AtomicInteger idleCountForBoth;
    private AtomicInteger idleCountForRead;
    private AtomicInteger idleCountForWrite;
    private long lastIdleTimeForBoth;
    private long lastIdleTimeForRead;
    private long lastIdleTimeForWrite;
    private long lastReadBytes;
    private long lastReadMessages;
    private long lastReadTime;
    private long lastThroughputCalculationTime;
    private long lastWriteTime;
    private long lastWrittenBytes;
    private long lastWrittenMessages;
    private final Object lock = new Object();
    private long readBytes;
    private double readBytesThroughput;
    private long readMessages;
    private double readMessagesThroughput;
    private boolean readSuspended;
    private final AtomicBoolean scheduledForFlush;
    private final AtomicInteger scheduledWriteBytes;
    private final AtomicInteger scheduledWriteMessages;
    private final IoService service;
    private long sessionId;
    private WriteRequestQueue writeRequestQueue;
    private boolean writeSuspended;
    private long writtenBytes;
    private double writtenBytesThroughput;
    private long writtenMessages;
    private double writtenMessagesThroughput;
    private static final AttributeKey READY_READ_FUTURES_KEY = new AttributeKey(AbstractIoSession.class, "readyReadFutures");
    private static final AttributeKey WAITING_READ_FUTURES_KEY = new AttributeKey(AbstractIoSession.class, "waitingReadFutures");
    private static final IoFutureListener<CloseFuture> SCHEDULED_COUNTER_RESETTER = new IoFutureListener<CloseFuture>() { // from class: org.apache.mina.core.session.AbstractIoSession.1
        @Override // org.apache.mina.core.future.IoFutureListener
        public void operationComplete(CloseFuture closeFuture) {
            AbstractIoSession abstractIoSession = (AbstractIoSession) closeFuture.getSession();
            abstractIoSession.scheduledWriteBytes.set(0);
            abstractIoSession.scheduledWriteMessages.set(0);
            abstractIoSession.readBytesThroughput = 0.0d;
            abstractIoSession.readMessagesThroughput = 0.0d;
            abstractIoSession.writtenBytesThroughput = 0.0d;
            abstractIoSession.writtenMessagesThroughput = 0.0d;
        }
    };
    public static final WriteRequest CLOSE_REQUEST = new DefaultWriteRequest(new Object());
    public static final WriteRequest MESSAGE_SENT_REQUEST = new DefaultWriteRequest(DefaultWriteRequest.EMPTY_MESSAGE);
    private static AtomicLong idGenerator = new AtomicLong(0);

    protected AbstractIoSession(IoService ioService) {
        DefaultCloseFuture defaultCloseFuture = new DefaultCloseFuture(this);
        this.closeFuture = defaultCloseFuture;
        this.readSuspended = false;
        this.writeSuspended = false;
        this.scheduledForFlush = new AtomicBoolean();
        this.scheduledWriteBytes = new AtomicInteger();
        this.scheduledWriteMessages = new AtomicInteger();
        this.idleCountForBoth = new AtomicInteger();
        this.idleCountForRead = new AtomicInteger();
        this.idleCountForWrite = new AtomicInteger();
        this.deferDecreaseReadBuffer = true;
        this.service = ioService;
        this.handler = ioService.getHandler();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.creationTime = jCurrentTimeMillis;
        this.lastThroughputCalculationTime = jCurrentTimeMillis;
        this.lastReadTime = jCurrentTimeMillis;
        this.lastWriteTime = jCurrentTimeMillis;
        this.lastIdleTimeForBoth = jCurrentTimeMillis;
        this.lastIdleTimeForRead = jCurrentTimeMillis;
        this.lastIdleTimeForWrite = jCurrentTimeMillis;
        defaultCloseFuture.addListener((IoFutureListener<?>) SCHEDULED_COUNTER_RESETTER);
        this.sessionId = idGenerator.incrementAndGet();
    }

    private void decreaseScheduledWriteMessages() {
        this.scheduledWriteMessages.decrementAndGet();
        if (getService() instanceof AbstractIoService) {
            ((AbstractIoService) getService()).getStatistics().decreaseScheduledWriteMessages();
        }
    }

    private String getIdAsString() {
        String upperCase = Long.toHexString(getId()).toUpperCase();
        if (upperCase.length() <= 8) {
            return "0x00000000".substring(0, 10 - upperCase.length()) + upperCase;
        }
        return "0x" + upperCase;
    }

    private Queue<ReadFuture> getReadyReadFutures() {
        Object obj = READY_READ_FUTURES_KEY;
        Queue<ReadFuture> queue = (Queue) getAttribute(obj);
        if (queue != null) {
            return queue;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        Queue<ReadFuture> queue2 = (Queue) setAttributeIfAbsent(obj, concurrentLinkedQueue);
        return queue2 != null ? queue2 : concurrentLinkedQueue;
    }

    private String getServiceName() {
        TransportMetadata transportMetadata = getTransportMetadata();
        if (transportMetadata == null) {
            return BuildConfig.TRAVIS;
        }
        return transportMetadata.getProviderName() + ' ' + transportMetadata.getName();
    }

    private Queue<ReadFuture> getWaitingReadFutures() {
        Object obj = WAITING_READ_FUTURES_KEY;
        Queue<ReadFuture> queue = (Queue) getAttribute(obj);
        if (queue != null) {
            return queue;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        Queue<ReadFuture> queue2 = (Queue) setAttributeIfAbsent(obj, concurrentLinkedQueue);
        return queue2 != null ? queue2 : concurrentLinkedQueue;
    }

    private ReadFuture newReadFuture() {
        ReadFuture readFuturePoll;
        Queue<ReadFuture> readyReadFutures = getReadyReadFutures();
        Queue<ReadFuture> waitingReadFutures = getWaitingReadFutures();
        synchronized (readyReadFutures) {
            try {
                readFuturePoll = waitingReadFutures.poll();
                if (readFuturePoll == null) {
                    readFuturePoll = new DefaultReadFuture(this);
                    readyReadFutures.offer(readFuturePoll);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return readFuturePoll;
    }

    public static void notifyIdleSession(IoSession ioSession, long j7) {
        IoSessionConfig config = ioSession.getConfig();
        IdleStatus idleStatus = IdleStatus.BOTH_IDLE;
        notifyIdleSession0(ioSession, j7, config.getIdleTimeInMillis(idleStatus), idleStatus, Math.max(ioSession.getLastIoTime(), ioSession.getLastIdleTime(idleStatus)));
        IoSessionConfig config2 = ioSession.getConfig();
        IdleStatus idleStatus2 = IdleStatus.READER_IDLE;
        notifyIdleSession0(ioSession, j7, config2.getIdleTimeInMillis(idleStatus2), idleStatus2, Math.max(ioSession.getLastReadTime(), ioSession.getLastIdleTime(idleStatus2)));
        IoSessionConfig config3 = ioSession.getConfig();
        IdleStatus idleStatus3 = IdleStatus.WRITER_IDLE;
        notifyIdleSession0(ioSession, j7, config3.getIdleTimeInMillis(idleStatus3), idleStatus3, Math.max(ioSession.getLastWriteTime(), ioSession.getLastIdleTime(idleStatus3)));
        notifyWriteTimeout(ioSession, j7);
    }

    private static void notifyIdleSession0(IoSession ioSession, long j7, long j8, IdleStatus idleStatus, long j9) {
        if (j8 <= 0 || j9 == 0 || j7 - j9 < j8) {
            return;
        }
        ioSession.getFilterChain().fireSessionIdle(idleStatus);
    }

    public static void notifyIdleness(Iterator<? extends IoSession> it, long j7) {
        while (it.hasNext()) {
            IoSession next = it.next();
            if (!next.getCloseFuture().isClosed()) {
                notifyIdleSession(next, j7);
            }
        }
    }

    private static void notifyWriteTimeout(IoSession ioSession, long j7) {
        WriteRequest currentWriteRequest;
        long writeTimeoutInMillis = ioSession.getConfig().getWriteTimeoutInMillis();
        if (writeTimeoutInMillis <= 0 || j7 - ioSession.getLastWriteTime() < writeTimeoutInMillis || ioSession.getWriteRequestQueue().isEmpty(ioSession) || (currentWriteRequest = ioSession.getCurrentWriteRequest()) == null) {
            return;
        }
        ioSession.setCurrentWriteRequest(null);
        WriteTimeoutException writeTimeoutException = new WriteTimeoutException(currentWriteRequest);
        currentWriteRequest.getFuture().setException(writeTimeoutException);
        ioSession.getFilterChain().fireExceptionCaught(writeTimeoutException);
        ioSession.closeNow();
    }

    @Override // org.apache.mina.core.session.IoSession
    public final CloseFuture close(boolean z6) {
        return z6 ? closeNow() : closeOnFlush();
    }

    @Override // org.apache.mina.core.session.IoSession
    public final CloseFuture closeNow() {
        synchronized (this.lock) {
            try {
                if (isClosing()) {
                    return this.closeFuture;
                }
                this.closing = true;
                try {
                    destroy();
                } catch (Exception e7) {
                    getFilterChain().fireExceptionCaught(e7);
                }
                getFilterChain().fireFilterClose();
                return this.closeFuture;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.apache.mina.core.session.IoSession
    public final CloseFuture closeOnFlush() {
        if (!isClosing()) {
            getWriteRequestQueue().offer(this, CLOSE_REQUEST);
            getProcessor().flush(this);
        }
        return this.closeFuture;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final boolean containsAttribute(Object obj) {
        return this.attributes.containsAttribute(this, obj);
    }

    public final void decreaseReadBufferSize() {
        if (this.deferDecreaseReadBuffer) {
            this.deferDecreaseReadBuffer = false;
            return;
        }
        if (getConfig().getReadBufferSize() > getConfig().getMinReadBufferSize()) {
            getConfig().setReadBufferSize(getConfig().getReadBufferSize() >>> 1);
        }
        this.deferDecreaseReadBuffer = true;
    }

    public final void decreaseScheduledBytesAndMessages(WriteRequest writeRequest) {
        Object message = writeRequest.getMessage();
        if (!(message instanceof IoBuffer)) {
            decreaseScheduledWriteMessages();
            return;
        }
        IoBuffer ioBuffer = (IoBuffer) message;
        if (ioBuffer.hasRemaining()) {
            increaseScheduledWriteBytes(-ioBuffer.remaining());
        } else {
            decreaseScheduledWriteMessages();
        }
    }

    protected void destroy() {
        WriteFuture future;
        if (this.writeRequestQueue != null) {
            while (!this.writeRequestQueue.isEmpty(this)) {
                WriteRequest writeRequestPoll = this.writeRequestQueue.poll(this);
                if (writeRequestPoll != null && (future = writeRequestPoll.getFuture()) != null) {
                    future.setWritten();
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object getAttachment() {
        return getAttribute("");
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object getAttribute(Object obj) {
        return getAttribute(obj, null);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Set<Object> getAttributeKeys() {
        return this.attributes.getAttributeKeys(this);
    }

    public final IoSessionAttributeMap getAttributeMap() {
        return this.attributes;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final int getBothIdleCount() {
        return getIdleCount(IdleStatus.BOTH_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final CloseFuture getCloseFuture() {
        return this.closeFuture;
    }

    @Override // org.apache.mina.core.session.IoSession
    public IoSessionConfig getConfig() {
        return this.config;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getCreationTime() {
        return this.creationTime;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object getCurrentWriteMessage() {
        WriteRequest currentWriteRequest = getCurrentWriteRequest();
        if (currentWriteRequest == null) {
            return null;
        }
        return currentWriteRequest.getMessage();
    }

    @Override // org.apache.mina.core.session.IoSession
    public final WriteRequest getCurrentWriteRequest() {
        return this.currentWriteRequest;
    }

    @Override // org.apache.mina.core.session.IoSession
    public IoHandler getHandler() {
        return this.handler;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getId() {
        return this.sessionId;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final int getIdleCount(IdleStatus idleStatus) {
        if (getConfig().getIdleTime(idleStatus) == 0) {
            if (idleStatus == IdleStatus.BOTH_IDLE) {
                this.idleCountForBoth.set(0);
            }
            if (idleStatus == IdleStatus.READER_IDLE) {
                this.idleCountForRead.set(0);
            }
            if (idleStatus == IdleStatus.WRITER_IDLE) {
                this.idleCountForWrite.set(0);
            }
        }
        if (idleStatus == IdleStatus.BOTH_IDLE) {
            return this.idleCountForBoth.get();
        }
        if (idleStatus == IdleStatus.READER_IDLE) {
            return this.idleCountForRead.get();
        }
        if (idleStatus == IdleStatus.WRITER_IDLE) {
            return this.idleCountForWrite.get();
        }
        throw new IllegalArgumentException("Unknown idle status: " + idleStatus);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getLastBothIdleTime() {
        return getLastIdleTime(IdleStatus.BOTH_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getLastIdleTime(IdleStatus idleStatus) {
        if (idleStatus == IdleStatus.BOTH_IDLE) {
            return this.lastIdleTimeForBoth;
        }
        if (idleStatus == IdleStatus.READER_IDLE) {
            return this.lastIdleTimeForRead;
        }
        if (idleStatus == IdleStatus.WRITER_IDLE) {
            return this.lastIdleTimeForWrite;
        }
        throw new IllegalArgumentException("Unknown idle status: " + idleStatus);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getLastIoTime() {
        return Math.max(this.lastReadTime, this.lastWriteTime);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getLastReadTime() {
        return this.lastReadTime;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getLastReaderIdleTime() {
        return getLastIdleTime(IdleStatus.READER_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getLastWriteTime() {
        return this.lastWriteTime;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getLastWriterIdleTime() {
        return getLastIdleTime(IdleStatus.WRITER_IDLE);
    }

    public abstract IoProcessor getProcessor();

    @Override // org.apache.mina.core.session.IoSession
    public final long getReadBytes() {
        return this.readBytes;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final double getReadBytesThroughput() {
        return this.readBytesThroughput;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getReadMessages() {
        return this.readMessages;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final double getReadMessagesThroughput() {
        return this.readMessagesThroughput;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final int getReaderIdleCount() {
        return getIdleCount(IdleStatus.READER_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getScheduledWriteBytes() {
        return this.scheduledWriteBytes.get();
    }

    @Override // org.apache.mina.core.session.IoSession
    public final int getScheduledWriteMessages() {
        return this.scheduledWriteMessages.get();
    }

    @Override // org.apache.mina.core.session.IoSession
    public IoService getService() {
        return this.service;
    }

    @Override // org.apache.mina.core.session.IoSession
    public SocketAddress getServiceAddress() {
        IoService service = getService();
        return service instanceof IoAcceptor ? ((IoAcceptor) service).getLocalAddress() : getRemoteAddress();
    }

    @Override // org.apache.mina.core.session.IoSession
    public final WriteRequestQueue getWriteRequestQueue() {
        WriteRequestQueue writeRequestQueue = this.writeRequestQueue;
        if (writeRequestQueue != null) {
            return writeRequestQueue;
        }
        throw new IllegalStateException();
    }

    @Override // org.apache.mina.core.session.IoSession
    public final int getWriterIdleCount() {
        return getIdleCount(IdleStatus.WRITER_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getWrittenBytes() {
        return this.writtenBytes;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final double getWrittenBytesThroughput() {
        return this.writtenBytesThroughput;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final long getWrittenMessages() {
        return this.writtenMessages;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final double getWrittenMessagesThroughput() {
        return this.writtenMessagesThroughput;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final void increaseIdleCount(IdleStatus idleStatus, long j7) {
        if (idleStatus == IdleStatus.BOTH_IDLE) {
            this.idleCountForBoth.incrementAndGet();
            this.lastIdleTimeForBoth = j7;
            return;
        }
        if (idleStatus == IdleStatus.READER_IDLE) {
            this.idleCountForRead.incrementAndGet();
            this.lastIdleTimeForRead = j7;
        } else if (idleStatus == IdleStatus.WRITER_IDLE) {
            this.idleCountForWrite.incrementAndGet();
            this.lastIdleTimeForWrite = j7;
        } else {
            throw new IllegalArgumentException("Unknown idle status: " + idleStatus);
        }
    }

    public final void increaseReadBufferSize() {
        int readBufferSize = getConfig().getReadBufferSize() << 1;
        if (readBufferSize <= getConfig().getMaxReadBufferSize()) {
            getConfig().setReadBufferSize(readBufferSize);
        } else {
            getConfig().setReadBufferSize(getConfig().getMaxReadBufferSize());
        }
        this.deferDecreaseReadBuffer = true;
    }

    public final void increaseReadBytes(long j7, long j8) {
        if (j7 <= 0) {
            return;
        }
        this.readBytes += j7;
        this.lastReadTime = j8;
        this.idleCountForBoth.set(0);
        this.idleCountForRead.set(0);
        if (getService() instanceof AbstractIoService) {
            ((AbstractIoService) getService()).getStatistics().increaseReadBytes(j7, j8);
        }
    }

    public final void increaseReadMessages(long j7) {
        this.readMessages++;
        this.lastReadTime = j7;
        this.idleCountForBoth.set(0);
        this.idleCountForRead.set(0);
        if (getService() instanceof AbstractIoService) {
            ((AbstractIoService) getService()).getStatistics().increaseReadMessages(j7);
        }
    }

    public final void increaseScheduledWriteBytes(int i7) {
        this.scheduledWriteBytes.addAndGet(i7);
        if (getService() instanceof AbstractIoService) {
            ((AbstractIoService) getService()).getStatistics().increaseScheduledWriteBytes(i7);
        }
    }

    public final void increaseScheduledWriteMessages() {
        this.scheduledWriteMessages.incrementAndGet();
        if (getService() instanceof AbstractIoService) {
            ((AbstractIoService) getService()).getStatistics().increaseScheduledWriteMessages();
        }
    }

    public final void increaseWrittenBytes(int i7, long j7) {
        if (i7 <= 0) {
            return;
        }
        this.writtenBytes += (long) i7;
        this.lastWriteTime = j7;
        this.idleCountForBoth.set(0);
        this.idleCountForWrite.set(0);
        if (getService() instanceof AbstractIoService) {
            ((AbstractIoService) getService()).getStatistics().increaseWrittenBytes(i7, j7);
        }
        increaseScheduledWriteBytes(-i7);
    }

    public final void increaseWrittenMessages(WriteRequest writeRequest, long j7) {
        Object message = writeRequest.getMessage();
        if ((message instanceof IoBuffer) && ((IoBuffer) message).hasRemaining()) {
            return;
        }
        this.writtenMessages++;
        this.lastWriteTime = j7;
        if (getService() instanceof AbstractIoService) {
            ((AbstractIoService) getService()).getStatistics().increaseWrittenMessages(j7);
        }
        decreaseScheduledWriteMessages();
    }

    @Override // org.apache.mina.core.session.IoSession
    public boolean isActive() {
        return true;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final boolean isBothIdle() {
        return isIdle(IdleStatus.BOTH_IDLE);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final boolean isClosing() {
        return this.closing || this.closeFuture.isClosed();
    }

    @Override // org.apache.mina.core.session.IoSession
    public final boolean isConnected() {
        return !this.closeFuture.isClosed();
    }

    @Override // org.apache.mina.core.session.IoSession
    public final boolean isIdle(IdleStatus idleStatus) {
        if (idleStatus == IdleStatus.BOTH_IDLE) {
            return this.idleCountForBoth.get() > 0;
        }
        if (idleStatus == IdleStatus.READER_IDLE) {
            return this.idleCountForRead.get() > 0;
        }
        if (idleStatus == IdleStatus.WRITER_IDLE) {
            return this.idleCountForWrite.get() > 0;
        }
        throw new IllegalArgumentException("Unknown idle status: " + idleStatus);
    }

    @Override // org.apache.mina.core.session.IoSession
    public boolean isReadSuspended() {
        return this.readSuspended;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final boolean isReaderIdle() {
        return isIdle(IdleStatus.READER_IDLE);
    }

    public final boolean isScheduledForFlush() {
        return this.scheduledForFlush.get();
    }

    @Override // org.apache.mina.core.session.IoSession
    public boolean isSecured() {
        return false;
    }

    @Override // org.apache.mina.core.session.IoSession
    public boolean isWriteSuspended() {
        return this.writeSuspended;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final boolean isWriterIdle() {
        return isIdle(IdleStatus.WRITER_IDLE);
    }

    public final void offerClosedReadFuture() {
        synchronized (getReadyReadFutures()) {
            newReadFuture().setClosed();
        }
    }

    public final void offerFailedReadFuture(Throwable th) {
        newReadFuture().setException(th);
    }

    public final void offerReadFuture(Object obj) {
        newReadFuture().setRead(obj);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final ReadFuture read() {
        ReadFuture readFuturePoll;
        if (!getConfig().isUseReadOperation()) {
            throw new IllegalStateException("useReadOperation is not enabled.");
        }
        Queue<ReadFuture> readyReadFutures = getReadyReadFutures();
        synchronized (readyReadFutures) {
            try {
                readFuturePoll = readyReadFutures.poll();
                if (readFuturePoll == null) {
                    readFuturePoll = new DefaultReadFuture(this);
                    getWaitingReadFutures().offer(readFuturePoll);
                } else if (readFuturePoll.isClosed()) {
                    readyReadFutures.offer(readFuturePoll);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return readFuturePoll;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object removeAttribute(Object obj) {
        return this.attributes.removeAttribute(this, obj);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final boolean replaceAttribute(Object obj, Object obj2, Object obj3) {
        return this.attributes.replaceAttribute(this, obj, obj2, obj3);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final void resumeRead() {
        this.readSuspended = false;
        if (isClosing() || !isConnected()) {
            return;
        }
        getProcessor().updateTrafficControl(this);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final void resumeWrite() {
        this.writeSuspended = false;
        if (isClosing() || !isConnected()) {
            return;
        }
        getProcessor().updateTrafficControl(this);
    }

    public final void scheduledForFlush() {
        this.scheduledForFlush.set(true);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object setAttachment(Object obj) {
        return setAttribute("", obj);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object setAttribute(Object obj, Object obj2) {
        return this.attributes.setAttribute(this, obj, obj2);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object setAttributeIfAbsent(Object obj, Object obj2) {
        return this.attributes.setAttributeIfAbsent(this, obj, obj2);
    }

    public final void setAttributeMap(IoSessionAttributeMap ioSessionAttributeMap) {
        this.attributes = ioSessionAttributeMap;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final void setCurrentWriteRequest(WriteRequest writeRequest) {
        this.currentWriteRequest = writeRequest;
    }

    public final boolean setScheduledForFlush(boolean z6) {
        if (z6) {
            return this.scheduledForFlush.compareAndSet(false, z6);
        }
        this.scheduledForFlush.set(z6);
        return true;
    }

    protected void setScheduledWriteBytes(int i7) {
        this.scheduledWriteBytes.set(i7);
    }

    protected void setScheduledWriteMessages(int i7) {
        this.scheduledWriteMessages.set(i7);
    }

    public final void setWriteRequestQueue(WriteRequestQueue writeRequestQueue) {
        this.writeRequestQueue = writeRequestQueue;
    }

    @Override // org.apache.mina.core.session.IoSession
    public final void suspendRead() {
        this.readSuspended = true;
        if (isClosing() || !isConnected()) {
            return;
        }
        getProcessor().updateTrafficControl(this);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final void suspendWrite() {
        this.writeSuspended = true;
        if (isClosing() || !isConnected()) {
            return;
        }
        getProcessor().updateTrafficControl(this);
    }

    public String toString() {
        String strValueOf;
        String strValueOf2;
        if (!isConnected() && !isClosing()) {
            return "(" + getIdAsString() + ") Session disconnected ...";
        }
        try {
            strValueOf = String.valueOf(getRemoteAddress());
        } catch (Exception e7) {
            strValueOf = "Cannot get the remote address informations: " + e7.getMessage();
        }
        try {
            strValueOf2 = String.valueOf(getLocalAddress());
        } catch (Exception unused) {
            strValueOf2 = null;
        }
        if (getService() instanceof IoAcceptor) {
            return "(" + getIdAsString() + ": " + getServiceName() + ", server, " + strValueOf + " => " + strValueOf2 + ')';
        }
        return "(" + getIdAsString() + ": " + getServiceName() + ", client, " + strValueOf2 + " => " + strValueOf + ')';
    }

    public final void unscheduledForFlush() {
        this.scheduledForFlush.set(false);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final void updateThroughput(long j7, boolean z6) {
        int i7 = (int) (j7 - this.lastThroughputCalculationTime);
        long throughputCalculationIntervalInMillis = getConfig().getThroughputCalculationIntervalInMillis();
        if ((throughputCalculationIntervalInMillis == 0 || i7 < throughputCalculationIntervalInMillis) && !z6) {
            return;
        }
        long j8 = this.readBytes;
        double d7 = i7;
        this.readBytesThroughput = ((j8 - this.lastReadBytes) * 1000.0d) / d7;
        long j9 = this.writtenBytes;
        this.writtenBytesThroughput = ((j9 - this.lastWrittenBytes) * 1000.0d) / d7;
        long j10 = this.readMessages;
        this.readMessagesThroughput = ((j10 - this.lastReadMessages) * 1000.0d) / d7;
        long j11 = this.writtenMessages;
        this.writtenMessagesThroughput = ((j11 - this.lastWrittenMessages) * 1000.0d) / d7;
        this.lastReadBytes = j8;
        this.lastWrittenBytes = j9;
        this.lastReadMessages = j10;
        this.lastWrittenMessages = j11;
        this.lastThroughputCalculationTime = j7;
    }

    @Override // org.apache.mina.core.session.IoSession
    public WriteFuture write(Object obj) {
        return write(obj, null);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object getAttribute(Object obj, Object obj2) {
        return this.attributes.getAttribute(this, obj, obj2);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final boolean removeAttribute(Object obj, Object obj2) {
        return this.attributes.removeAttribute(this, obj, obj2);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object setAttribute(Object obj) {
        return setAttribute(obj, Boolean.TRUE);
    }

    @Override // org.apache.mina.core.session.IoSession
    public final Object setAttributeIfAbsent(Object obj) {
        return setAttributeIfAbsent(obj, Boolean.TRUE);
    }

    @Override // org.apache.mina.core.session.IoSession
    public WriteFuture write(Object obj, SocketAddress socketAddress) {
        if (obj == null) {
            throw new IllegalArgumentException("Trying to write a null message : not allowed");
        }
        if (!getTransportMetadata().isConnectionless() && socketAddress != null) {
            throw new UnsupportedOperationException();
        }
        if (isClosing() || !isConnected()) {
            DefaultWriteFuture defaultWriteFuture = new DefaultWriteFuture(this);
            defaultWriteFuture.setException(new WriteToClosedSessionException(new DefaultWriteRequest(obj, defaultWriteFuture, socketAddress)));
            return defaultWriteFuture;
        }
        try {
            if ((obj instanceof IoBuffer) && !((IoBuffer) obj).hasRemaining()) {
                throw new IllegalArgumentException("message is empty. Forgot to call flip()?");
            }
            final FileChannel channel = null;
            if (obj instanceof FileChannel) {
                FileChannel fileChannel = (FileChannel) obj;
                obj = new DefaultFileRegion(fileChannel, 0L, fileChannel.size());
            } else if (obj instanceof File) {
                File file = (File) obj;
                channel = new FileInputStream(file).getChannel();
                obj = new FilenameFileRegion(file, channel, 0L, channel.size());
            }
            DefaultWriteFuture defaultWriteFuture2 = new DefaultWriteFuture(this);
            getFilterChain().fireFilterWrite(new DefaultWriteRequest(obj, defaultWriteFuture2, socketAddress));
            if (channel != null) {
                defaultWriteFuture2.addListener((IoFutureListener<?>) new IoFutureListener<WriteFuture>() { // from class: org.apache.mina.core.session.AbstractIoSession.2
                    @Override // org.apache.mina.core.future.IoFutureListener
                    public void operationComplete(WriteFuture writeFuture) {
                        try {
                            channel.close();
                        } catch (IOException e7) {
                            ExceptionMonitor.getInstance().exceptionCaught(e7);
                        }
                    }
                });
            }
            return defaultWriteFuture2;
        } catch (IOException e7) {
            ExceptionMonitor.getInstance().exceptionCaught(e7);
            return DefaultWriteFuture.newNotWrittenFuture(this, e7);
        }
    }

    @Override // org.apache.mina.core.session.IoSession
    public final CloseFuture close() {
        return closeNow();
    }
}
