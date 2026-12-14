package org.apache.mina.filter.ssl;

import com.mapbox.search.result.SearchAddress;
import i6.a;
import i6.b;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterEvent;
import org.apache.mina.core.future.DefaultWriteFuture;
import org.apache.mina.core.future.WriteFuture;
import org.apache.mina.core.session.IoEventType;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.write.DefaultWriteRequest;
import org.apache.mina.core.write.WriteRequest;

/* JADX INFO: loaded from: classes8.dex */
class SslHandler {
    private static final a LOGGER = b.i(SslHandler.class);
    private IoBuffer appBuffer;
    private boolean firstSSLNegociation;
    private boolean handshakeComplete;
    private SSLEngineResult.HandshakeStatus handshakeStatus;
    private IoBuffer inNetBuffer;
    private IoBuffer outNetBuffer;
    private final IoSession session;
    private SSLEngine sslEngine;
    private final SslFilter sslFilter;
    private boolean writingEncryptedData;
    private final Queue<IoFilterEvent> preHandshakeEventQueue = new ConcurrentLinkedQueue();
    private final Queue<IoFilterEvent> filterWriteEventQueue = new ConcurrentLinkedQueue();
    private final Queue<IoFilterEvent> messageReceivedEventQueue = new ConcurrentLinkedQueue();
    private final IoBuffer emptyBuffer = IoBuffer.allocate(0);
    private ReentrantLock sslLock = new ReentrantLock();
    private final AtomicInteger scheduled_events = new AtomicInteger(0);

    /* JADX INFO: renamed from: org.apache.mina.filter.ssl.SslHandler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;

        static {
            int[] iArr = new int[SSLEngineResult.HandshakeStatus.values().length];
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus = iArr;
            try {
                iArr[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    SslHandler(SslFilter sslFilter, IoSession ioSession) throws SSLException {
        this.sslFilter = sslFilter;
        this.session = ioSession;
    }

    private void checkStatus(SSLEngineResult sSLEngineResult) throws SSLException {
        SSLEngineResult.Status status = sSLEngineResult.getStatus();
        if (status != SSLEngineResult.Status.BUFFER_OVERFLOW) {
            return;
        }
        throw new SSLException("SSLEngine error during decrypt: " + status + " inNetBuffer: " + this.inNetBuffer + "appBuffer: " + this.appBuffer);
    }

    static IoBuffer copy(ByteBuffer byteBuffer) {
        IoBuffer ioBufferAllocate = IoBuffer.allocate(byteBuffer.remaining());
        ioBufferAllocate.put(byteBuffer);
        ioBufferAllocate.flip();
        return ioBufferAllocate;
    }

    private void createOutNetBuffer(int i7) {
        int iMax = Math.max(i7, this.sslEngine.getSession().getPacketBufferSize());
        IoBuffer ioBuffer = this.outNetBuffer;
        if (ioBuffer != null) {
            ioBuffer.capacity(iMax);
        } else {
            this.outNetBuffer = IoBuffer.allocate(iMax).minimumCapacity(0);
        }
    }

    private SSLEngineResult.HandshakeStatus doTasks() {
        while (true) {
            Runnable delegatedTask = this.sslEngine.getDelegatedTask();
            if (delegatedTask == null) {
                return this.sslEngine.getHandshakeStatus();
            }
            delegatedTask.run();
        }
    }

    private void renegotiateIfNeeded(IoFilter.NextFilter nextFilter, SSLEngineResult sSLEngineResult) throws SSLException {
        if (sSLEngineResult.getStatus() == SSLEngineResult.Status.CLOSED || sSLEngineResult.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW || sSLEngineResult.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
            return;
        }
        this.handshakeComplete = false;
        this.handshakeStatus = sSLEngineResult.getHandshakeStatus();
        handshake(nextFilter);
    }

    private SSLEngineResult unwrap() throws SSLException {
        IoBuffer ioBuffer = this.appBuffer;
        if (ioBuffer == null) {
            this.appBuffer = IoBuffer.allocate(this.inNetBuffer.remaining());
        } else {
            ioBuffer.expand(this.inNetBuffer.remaining());
        }
        while (true) {
            SSLEngineResult sSLEngineResultUnwrap = this.sslEngine.unwrap(this.inNetBuffer.buf(), this.appBuffer.buf());
            SSLEngineResult.Status status = sSLEngineResultUnwrap.getStatus();
            SSLEngineResult.HandshakeStatus handshakeStatus = sSLEngineResultUnwrap.getHandshakeStatus();
            SSLEngineResult.Status status2 = SSLEngineResult.Status.BUFFER_OVERFLOW;
            if (status == status2) {
                int applicationBufferSize = this.sslEngine.getSession().getApplicationBufferSize();
                if (this.appBuffer.remaining() >= applicationBufferSize) {
                    throw new SSLException("SSL buffer overflow");
                }
                this.appBuffer.expand(applicationBufferSize);
            }
            if ((status != SSLEngineResult.Status.OK && status != status2) || (handshakeStatus != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING && handshakeStatus != SSLEngineResult.HandshakeStatus.NEED_UNWRAP)) {
                return sSLEngineResultUnwrap;
            }
        }
    }

    private SSLEngineResult.Status unwrapHandshake(IoFilter.NextFilter nextFilter) throws SSLException {
        IoBuffer ioBuffer = this.inNetBuffer;
        if (ioBuffer != null) {
            ioBuffer.flip();
        }
        IoBuffer ioBuffer2 = this.inNetBuffer;
        if (ioBuffer2 == null || !ioBuffer2.hasRemaining()) {
            return SSLEngineResult.Status.BUFFER_UNDERFLOW;
        }
        SSLEngineResult sSLEngineResultUnwrap = unwrap();
        this.handshakeStatus = sSLEngineResultUnwrap.getHandshakeStatus();
        checkStatus(sSLEngineResultUnwrap);
        if (this.handshakeStatus == SSLEngineResult.HandshakeStatus.FINISHED && sSLEngineResultUnwrap.getStatus() == SSLEngineResult.Status.OK && this.inNetBuffer.hasRemaining()) {
            sSLEngineResultUnwrap = unwrap();
            if (this.inNetBuffer.hasRemaining()) {
                this.inNetBuffer.compact();
            } else {
                this.inNetBuffer.free();
                this.inNetBuffer = null;
            }
            renegotiateIfNeeded(nextFilter, sSLEngineResultUnwrap);
        } else if (this.inNetBuffer.hasRemaining()) {
            this.inNetBuffer.compact();
        } else {
            this.inNetBuffer.free();
            this.inNetBuffer = null;
        }
        return sSLEngineResultUnwrap.getStatus();
    }

    boolean closeOutbound() throws SSLException {
        SSLEngineResult sSLEngineResultWrap;
        SSLEngine sSLEngine = this.sslEngine;
        if (sSLEngine == null || sSLEngine.isOutboundDone()) {
            return false;
        }
        this.sslEngine.closeOutbound();
        createOutNetBuffer(0);
        while (true) {
            sSLEngineResultWrap = this.sslEngine.wrap(this.emptyBuffer.buf(), this.outNetBuffer.buf());
            if (sSLEngineResultWrap.getStatus() != SSLEngineResult.Status.BUFFER_OVERFLOW) {
                break;
            }
            IoBuffer ioBuffer = this.outNetBuffer;
            ioBuffer.capacity(ioBuffer.capacity() << 1);
            IoBuffer ioBuffer2 = this.outNetBuffer;
            ioBuffer2.limit(ioBuffer2.capacity());
        }
        if (sSLEngineResultWrap.getStatus() == SSLEngineResult.Status.CLOSED) {
            this.outNetBuffer.flip();
            return true;
        }
        throw new SSLException("Improper close state: " + sSLEngineResultWrap);
    }

    void destroy() {
        SSLEngine sSLEngine = this.sslEngine;
        if (sSLEngine == null) {
            return;
        }
        try {
            sSLEngine.closeInbound();
        } catch (SSLException e7) {
            LOGGER.debug("Unexpected exception from SSLEngine.closeInbound().", e7);
        }
        IoBuffer ioBuffer = this.outNetBuffer;
        if (ioBuffer != null) {
            ioBuffer.capacity(this.sslEngine.getSession().getPacketBufferSize());
        } else {
            createOutNetBuffer(0);
        }
        do {
            try {
                this.outNetBuffer.clear();
            } catch (SSLException unused) {
            } catch (Throwable th) {
                this.outNetBuffer.free();
                this.outNetBuffer = null;
                throw th;
            }
        } while (this.sslEngine.wrap(this.emptyBuffer.buf(), this.outNetBuffer.buf()).bytesProduced() > 0);
        this.outNetBuffer.free();
        this.outNetBuffer = null;
        this.sslEngine.closeOutbound();
        this.sslEngine = null;
        this.preHandshakeEventQueue.clear();
    }

    void encrypt(ByteBuffer byteBuffer) throws SSLException {
        if (!this.handshakeComplete) {
            throw new IllegalStateException();
        }
        if (!byteBuffer.hasRemaining()) {
            if (this.outNetBuffer == null) {
                this.outNetBuffer = this.emptyBuffer;
                return;
            }
            return;
        }
        createOutNetBuffer(byteBuffer.remaining());
        while (byteBuffer.hasRemaining()) {
            SSLEngineResult sSLEngineResultWrap = this.sslEngine.wrap(byteBuffer, this.outNetBuffer.buf());
            if (sSLEngineResultWrap.getStatus() == SSLEngineResult.Status.OK) {
                if (sSLEngineResultWrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_TASK) {
                    doTasks();
                }
            } else {
                if (sSLEngineResultWrap.getStatus() != SSLEngineResult.Status.BUFFER_OVERFLOW) {
                    throw new SSLException("SSLEngine error during encrypt: " + sSLEngineResultWrap.getStatus() + " src: " + byteBuffer + "outNetBuffer: " + this.outNetBuffer);
                }
                IoBuffer ioBuffer = this.outNetBuffer;
                ioBuffer.capacity(ioBuffer.capacity() << 1);
                IoBuffer ioBuffer2 = this.outNetBuffer;
                ioBuffer2.limit(ioBuffer2.capacity());
            }
        }
        this.outNetBuffer.flip();
    }

    IoBuffer fetchAppBuffer() {
        IoBuffer ioBuffer = this.appBuffer;
        if (ioBuffer == null) {
            return IoBuffer.allocate(0);
        }
        IoBuffer ioBufferFlip = ioBuffer.flip();
        this.appBuffer = null;
        return ioBufferFlip.shrink();
    }

    IoBuffer fetchOutNetBuffer() {
        IoBuffer ioBuffer = this.outNetBuffer;
        if (ioBuffer == null) {
            return this.emptyBuffer;
        }
        this.outNetBuffer = null;
        return ioBuffer.shrink();
    }

    void flushPreHandshakeEvents() throws SSLException {
        while (true) {
            IoFilterEvent ioFilterEventPoll = this.preHandshakeEventQueue.poll();
            if (ioFilterEventPoll == null) {
                return;
            } else {
                this.sslFilter.filterWrite(ioFilterEventPoll.getNextFilter(), this.session, (WriteRequest) ioFilterEventPoll.getParameter());
            }
        }
    }

    void flushScheduledEvents() {
        this.scheduled_events.incrementAndGet();
        if (!this.sslLock.tryLock()) {
            return;
        }
        while (true) {
            try {
                IoFilterEvent ioFilterEventPoll = this.filterWriteEventQueue.poll();
                if (ioFilterEventPoll != null) {
                    ioFilterEventPoll.getNextFilter().filterWrite(this.session, (WriteRequest) ioFilterEventPoll.getParameter());
                } else {
                    while (true) {
                        IoFilterEvent ioFilterEventPoll2 = this.messageReceivedEventQueue.poll();
                        if (ioFilterEventPoll2 == null) {
                            break;
                        } else {
                            ioFilterEventPoll2.getNextFilter().messageReceived(this.session, ioFilterEventPoll2.getParameter());
                        }
                    }
                    if (this.scheduled_events.decrementAndGet() <= 0) {
                        this.sslLock.unlock();
                        return;
                    }
                }
            } catch (Throwable th) {
                this.sslLock.unlock();
                throw th;
            }
        }
    }

    IoSession getSession() {
        return this.session;
    }

    SslFilter getSslFilter() {
        return this.sslFilter;
    }

    void handshake(IoFilter.NextFilter nextFilter) throws SSLException {
        SSLEngineResult sSLEngineResultWrap;
        while (true) {
            int i7 = AnonymousClass1.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[this.handshakeStatus.ordinal()];
            if (i7 == 1 || i7 == 2) {
                break;
            }
            if (i7 == 3) {
                a aVar = LOGGER;
                if (aVar.q()) {
                    aVar.l("{} processing the NEED_TASK state", this.sslFilter.getSessionInfo(this.session));
                }
                this.handshakeStatus = doTasks();
            } else if (i7 == 4) {
                a aVar2 = LOGGER;
                if (aVar2.q()) {
                    aVar2.l("{} processing the NEED_UNWRAP state", this.sslFilter.getSessionInfo(this.session));
                }
                if ((unwrapHandshake(nextFilter) == SSLEngineResult.Status.BUFFER_UNDERFLOW && this.handshakeStatus != SSLEngineResult.HandshakeStatus.FINISHED) || isInboundDone()) {
                    return;
                }
            } else {
                if (i7 != 5) {
                    String str = "Invalid Handshaking State" + this.handshakeStatus + " while processing the Handshake for session " + this.session.getId();
                    LOGGER.b(str);
                    throw new IllegalStateException(str);
                }
                a aVar3 = LOGGER;
                if (aVar3.q()) {
                    aVar3.l("{} processing the NEED_WRAP state", this.sslFilter.getSessionInfo(this.session));
                }
                IoBuffer ioBuffer = this.outNetBuffer;
                if (ioBuffer != null && ioBuffer.hasRemaining()) {
                    return;
                }
                createOutNetBuffer(0);
                while (true) {
                    sSLEngineResultWrap = this.sslEngine.wrap(this.emptyBuffer.buf(), this.outNetBuffer.buf());
                    if (sSLEngineResultWrap.getStatus() != SSLEngineResult.Status.BUFFER_OVERFLOW) {
                        break;
                    }
                    IoBuffer ioBuffer2 = this.outNetBuffer;
                    ioBuffer2.capacity(ioBuffer2.capacity() << 1);
                    IoBuffer ioBuffer3 = this.outNetBuffer;
                    ioBuffer3.limit(ioBuffer3.capacity());
                }
                this.outNetBuffer.flip();
                this.handshakeStatus = sSLEngineResultWrap.getHandshakeStatus();
                writeNetBuffer(nextFilter);
            }
        }
        a aVar4 = LOGGER;
        if (aVar4.q()) {
            aVar4.l("{} processing the FINISHED state", this.sslFilter.getSessionInfo(this.session));
        }
        this.session.setAttribute(SslFilter.SSL_SESSION, this.sslEngine.getSession());
        this.handshakeComplete = true;
        if (this.firstSSLNegociation && this.session.containsAttribute(SslFilter.USE_NOTIFICATION)) {
            this.firstSSLNegociation = false;
            scheduleMessageReceived(nextFilter, SslFilter.SESSION_SECURED);
        }
        if (aVar4.q()) {
            if (isOutboundDone()) {
                aVar4.l("{} is not secured yet", this.sslFilter.getSessionInfo(this.session));
            } else {
                aVar4.l("{} is now secured", this.sslFilter.getSessionInfo(this.session));
            }
        }
    }

    void init() throws SSLException {
        if (this.sslEngine != null) {
            return;
        }
        a aVar = LOGGER;
        aVar.l("{} Initializing the SSL Handler", this.sslFilter.getSessionInfo(this.session));
        InetSocketAddress inetSocketAddress = (InetSocketAddress) this.session.getAttribute(SslFilter.PEER_ADDRESS);
        if (inetSocketAddress == null) {
            this.sslEngine = this.sslFilter.sslContext.createSSLEngine();
        } else {
            this.sslEngine = this.sslFilter.sslContext.createSSLEngine(inetSocketAddress.getHostName(), inetSocketAddress.getPort());
        }
        this.sslEngine.setUseClientMode(this.sslFilter.isUseClientMode());
        if (!this.sslEngine.getUseClientMode()) {
            if (this.sslFilter.isWantClientAuth()) {
                this.sslEngine.setWantClientAuth(true);
            }
            if (this.sslFilter.isNeedClientAuth()) {
                this.sslEngine.setNeedClientAuth(true);
            }
        }
        if (this.sslFilter.getEnabledCipherSuites() != null) {
            this.sslEngine.setEnabledCipherSuites(this.sslFilter.getEnabledCipherSuites());
        }
        if (this.sslFilter.getEnabledProtocols() != null) {
            this.sslEngine.setEnabledProtocols(this.sslFilter.getEnabledProtocols());
        }
        this.sslEngine.beginHandshake();
        this.handshakeStatus = this.sslEngine.getHandshakeStatus();
        this.writingEncryptedData = false;
        this.firstSSLNegociation = true;
        this.handshakeComplete = false;
        if (aVar.q()) {
            aVar.l("{} SSL Handler Initialization done.", this.sslFilter.getSessionInfo(this.session));
        }
    }

    boolean isHandshakeComplete() {
        return this.handshakeComplete;
    }

    boolean isInboundDone() {
        SSLEngine sSLEngine = this.sslEngine;
        return sSLEngine == null || sSLEngine.isInboundDone();
    }

    boolean isOutboundDone() {
        SSLEngine sSLEngine = this.sslEngine;
        return sSLEngine == null || sSLEngine.isOutboundDone();
    }

    boolean isWritingEncryptedData() {
        return this.writingEncryptedData;
    }

    void messageReceived(IoFilter.NextFilter nextFilter, ByteBuffer byteBuffer) throws SSLException {
        a aVar = LOGGER;
        if (aVar.q()) {
            if (isOutboundDone()) {
                aVar.l("{} Processing the received message", this.sslFilter.getSessionInfo(this.session));
            } else {
                aVar.l("{} Processing the received message", this.sslFilter.getSessionInfo(this.session));
            }
        }
        if (this.inNetBuffer == null) {
            this.inNetBuffer = IoBuffer.allocate(byteBuffer.remaining()).setAutoExpand(true);
        }
        this.inNetBuffer.put(byteBuffer);
        if (this.handshakeComplete) {
            this.inNetBuffer.flip();
            if (!this.inNetBuffer.hasRemaining()) {
                return;
            }
            SSLEngineResult sSLEngineResultUnwrap = unwrap();
            if (this.inNetBuffer.hasRemaining()) {
                this.inNetBuffer.compact();
            } else {
                this.inNetBuffer.free();
                this.inNetBuffer = null;
            }
            checkStatus(sSLEngineResultUnwrap);
            renegotiateIfNeeded(nextFilter, sSLEngineResultUnwrap);
        } else {
            handshake(nextFilter);
        }
        if (isInboundDone()) {
            IoBuffer ioBuffer = this.inNetBuffer;
            byteBuffer.position(byteBuffer.position() - (ioBuffer == null ? 0 : ioBuffer.position()));
            IoBuffer ioBuffer2 = this.inNetBuffer;
            if (ioBuffer2 != null) {
                ioBuffer2.free();
                this.inNetBuffer = null;
            }
        }
    }

    boolean needToCompleteHandshake() {
        return this.handshakeStatus == SSLEngineResult.HandshakeStatus.NEED_WRAP && !isInboundDone();
    }

    void release() {
        IoBuffer ioBuffer = this.inNetBuffer;
        if (ioBuffer != null) {
            ioBuffer.free();
            this.inNetBuffer = null;
        }
        IoBuffer ioBuffer2 = this.outNetBuffer;
        if (ioBuffer2 != null) {
            ioBuffer2.free();
            this.outNetBuffer = null;
        }
    }

    void scheduleFilterWrite(IoFilter.NextFilter nextFilter, WriteRequest writeRequest) {
        this.filterWriteEventQueue.add(new IoFilterEvent(nextFilter, IoEventType.WRITE, this.session, writeRequest));
    }

    void scheduleMessageReceived(IoFilter.NextFilter nextFilter, Object obj) {
        this.messageReceivedEventQueue.add(new IoFilterEvent(nextFilter, IoEventType.MESSAGE_RECEIVED, this.session, obj));
    }

    void schedulePreHandshakeWriteRequest(IoFilter.NextFilter nextFilter, WriteRequest writeRequest) {
        this.preHandshakeEventQueue.add(new IoFilterEvent(nextFilter, IoEventType.WRITE, this.session, writeRequest));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SSLStatus <");
        if (this.handshakeComplete) {
            sb.append("SSL established");
        } else {
            sb.append("Processing Handshake");
            sb.append("; ");
            sb.append("Status : ");
            sb.append(this.handshakeStatus);
            sb.append("; ");
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("HandshakeComplete :");
        sb.append(this.handshakeComplete);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(">");
        return sb.toString();
    }

    WriteFuture writeNetBuffer(IoFilter.NextFilter nextFilter) throws SSLException {
        IoBuffer ioBuffer = this.outNetBuffer;
        if (ioBuffer == null || !ioBuffer.hasRemaining()) {
            return null;
        }
        this.writingEncryptedData = true;
        try {
            IoBuffer ioBufferFetchOutNetBuffer = fetchOutNetBuffer();
            DefaultWriteFuture defaultWriteFuture = new DefaultWriteFuture(this.session);
            this.sslFilter.filterWrite(nextFilter, this.session, new DefaultWriteRequest(ioBufferFetchOutNetBuffer, defaultWriteFuture));
            while (needToCompleteHandshake()) {
                try {
                    handshake(nextFilter);
                    IoBuffer ioBufferFetchOutNetBuffer2 = fetchOutNetBuffer();
                    if (ioBufferFetchOutNetBuffer2 != null && ioBufferFetchOutNetBuffer2.hasRemaining()) {
                        defaultWriteFuture = new DefaultWriteFuture(this.session);
                        this.sslFilter.filterWrite(nextFilter, this.session, new DefaultWriteRequest(ioBufferFetchOutNetBuffer2, defaultWriteFuture));
                    }
                } catch (SSLException e7) {
                    SSLHandshakeException sSLHandshakeException = new SSLHandshakeException("SSL handshake failed.");
                    sSLHandshakeException.initCause(e7);
                    throw sSLHandshakeException;
                }
            }
            this.writingEncryptedData = false;
            return defaultWriteFuture;
        } catch (Throwable th) {
            this.writingEncryptedData = false;
            throw th;
        }
    }
}
