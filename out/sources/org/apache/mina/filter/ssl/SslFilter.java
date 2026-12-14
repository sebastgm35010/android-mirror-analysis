package org.apache.mina.filter.ssl;

import com.umeng.analytics.pro.f;
import i6.a;
import i6.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterAdapter;
import org.apache.mina.core.filterchain.IoFilterChain;
import org.apache.mina.core.future.DefaultWriteFuture;
import org.apache.mina.core.future.IoFuture;
import org.apache.mina.core.future.IoFutureListener;
import org.apache.mina.core.future.WriteFuture;
import org.apache.mina.core.service.IoAcceptor;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.core.write.WriteRequestWrapper;
import org.apache.mina.core.write.WriteToClosedSessionException;

/* JADX INFO: loaded from: classes8.dex */
public class SslFilter extends IoFilterAdapter {
    public static final SslFilterMessage SESSION_SECURED;
    public static final SslFilterMessage SESSION_UNSECURED;
    private static final boolean START_HANDSHAKE = true;
    private final boolean autoStart;
    private boolean client;
    private String[] enabledCipherSuites;
    private String[] enabledProtocols;
    private boolean needClientAuth;
    final SSLContext sslContext;
    private boolean wantClientAuth;
    private static final a LOGGER = b.i(SslFilter.class);
    public static final AttributeKey SSL_SESSION = new AttributeKey(SslFilter.class, f.aC);
    public static final AttributeKey DISABLE_ENCRYPTION_ONCE = new AttributeKey(SslFilter.class, "disableOnce");
    public static final AttributeKey USE_NOTIFICATION = new AttributeKey(SslFilter.class, "useNotification");
    public static final AttributeKey PEER_ADDRESS = new AttributeKey(SslFilter.class, "peerAddress");
    private static final AttributeKey NEXT_FILTER = new AttributeKey(SslFilter.class, "nextFilter");
    private static final AttributeKey SSL_HANDLER = new AttributeKey(SslFilter.class, "handler");

    private static class EncryptedWriteRequest extends WriteRequestWrapper {
        private final IoBuffer encryptedMessage;

        @Override // org.apache.mina.core.write.WriteRequestWrapper, org.apache.mina.core.write.WriteRequest
        public Object getMessage() {
            return this.encryptedMessage;
        }

        private EncryptedWriteRequest(WriteRequest writeRequest, IoBuffer ioBuffer) {
            super(writeRequest);
            this.encryptedMessage = ioBuffer;
        }
    }

    public static class SslFilterMessage {
        private final String name;

        public String toString() {
            return this.name;
        }

        private SslFilterMessage(String str) {
            this.name = str;
        }
    }

    static {
        SESSION_SECURED = new SslFilterMessage("SESSION_SECURED");
        SESSION_UNSECURED = new SslFilterMessage("SESSION_UNSECURED");
    }

    public SslFilter(SSLContext sSLContext) {
        this(sSLContext, true);
    }

    private SslHandler getSslSessionHandler(IoSession ioSession) {
        SslHandler sslHandler = (SslHandler) ioSession.getAttribute(SSL_HANDLER);
        if (sslHandler == null) {
            throw new IllegalStateException();
        }
        if (sslHandler.getSslFilter() == this) {
            return sslHandler;
        }
        throw new IllegalArgumentException("Not managed by this filter.");
    }

    private void handleAppDataRead(IoFilter.NextFilter nextFilter, SslHandler sslHandler) {
        IoBuffer ioBufferFetchAppBuffer = sslHandler.fetchAppBuffer();
        if (ioBufferFetchAppBuffer.hasRemaining()) {
            sslHandler.scheduleMessageReceived(nextFilter, ioBufferFetchAppBuffer);
        }
    }

    private void handleSslData(IoFilter.NextFilter nextFilter, SslHandler sslHandler) throws SSLException {
        a aVar = LOGGER;
        if (aVar.q()) {
            aVar.l("{}: Processing the SSL Data ", getSessionInfo(sslHandler.getSession()));
        }
        if (sslHandler.isHandshakeComplete()) {
            sslHandler.flushPreHandshakeEvents();
        }
        sslHandler.writeNetBuffer(nextFilter);
        handleAppDataRead(nextFilter, sslHandler);
    }

    private WriteFuture initiateClosure(IoFilter.NextFilter nextFilter, IoSession ioSession) throws SSLException {
        SslHandler sslSessionHandler = getSslSessionHandler(ioSession);
        try {
            if (!sslSessionHandler.closeOutbound()) {
                return DefaultWriteFuture.newNotWrittenFuture(ioSession, new IllegalStateException("SSL session is shut down already."));
            }
            WriteFuture writeFutureWriteNetBuffer = sslSessionHandler.writeNetBuffer(nextFilter);
            if (writeFutureWriteNetBuffer == null) {
                writeFutureWriteNetBuffer = DefaultWriteFuture.newWrittenFuture(ioSession);
            }
            if (sslSessionHandler.isInboundDone()) {
                sslSessionHandler.destroy();
            }
            if (ioSession.containsAttribute(USE_NOTIFICATION)) {
                sslSessionHandler.scheduleMessageReceived(nextFilter, SESSION_UNSECURED);
            }
            return writeFutureWriteNetBuffer;
        } catch (SSLException e7) {
            sslSessionHandler.release();
            throw e7;
        }
    }

    private boolean isCloseNotify(Object obj) {
        if (!(obj instanceof IoBuffer)) {
            return false;
        }
        IoBuffer ioBuffer = (IoBuffer) obj;
        int iPosition = ioBuffer.position();
        if (ioBuffer.get(iPosition) != 21 || ioBuffer.get(iPosition + 1) != 3) {
            return false;
        }
        int i7 = iPosition + 2;
        return (ioBuffer.get(i7) == 0 || ioBuffer.get(i7) == 1 || ioBuffer.get(i7) == 2 || ioBuffer.get(i7) == 3) && ioBuffer.get(iPosition + 3) == 0;
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void exceptionCaught(IoFilter.NextFilter nextFilter, IoSession ioSession, Throwable th) throws Exception {
        if (th instanceof WriteToClosedSessionException) {
            List<WriteRequest> requests = ((WriteToClosedSessionException) th).getRequests();
            Iterator<WriteRequest> it = requests.iterator();
            while (it.hasNext()) {
                if (isCloseNotify(it.next().getMessage())) {
                    if (requests.size() != 1) {
                        ArrayList arrayList = new ArrayList(requests.size() - 1);
                        for (WriteRequest writeRequest : requests) {
                            if (!isCloseNotify(writeRequest.getMessage())) {
                                arrayList.add(writeRequest);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            th = new WriteToClosedSessionException(arrayList, th.getMessage(), th.getCause());
                            break;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        nextFilter.exceptionCaught(ioSession, th);
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void filterClose(final IoFilter.NextFilter nextFilter, final IoSession ioSession) throws SSLException {
        SslHandler sslHandler = (SslHandler) ioSession.getAttribute(SSL_HANDLER);
        if (sslHandler == null) {
            nextFilter.filterClose(ioSession);
            return;
        }
        WriteFuture writeFutureInitiateClosure = null;
        try {
            try {
                synchronized (sslHandler) {
                    try {
                        if (isSslStarted(ioSession)) {
                            writeFutureInitiateClosure = initiateClosure(nextFilter, ioSession);
                            writeFutureInitiateClosure.addListener((IoFutureListener<?>) new IoFutureListener<IoFuture>() { // from class: org.apache.mina.filter.ssl.SslFilter.1
                                @Override // org.apache.mina.core.future.IoFutureListener
                                public void operationComplete(IoFuture ioFuture) {
                                    nextFilter.filterClose(ioSession);
                                }
                            });
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                sslHandler.flushScheduledEvents();
                if (writeFutureInitiateClosure == null) {
                    nextFilter.filterClose(ioSession);
                }
            } catch (SSLException e7) {
                sslHandler.release();
                throw e7;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                nextFilter.filterClose(ioSession);
            }
            throw th2;
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void filterWrite(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) throws SSLException {
        boolean z6;
        a aVar = LOGGER;
        if (aVar.q()) {
            aVar.a("{}: Writing Message : {}", getSessionInfo(ioSession), writeRequest);
        }
        SslHandler sslSessionHandler = getSslSessionHandler(ioSession);
        try {
            synchronized (sslSessionHandler) {
                try {
                    if (isSslStarted(ioSession)) {
                        AttributeKey attributeKey = DISABLE_ENCRYPTION_ONCE;
                        if (ioSession.containsAttribute(attributeKey)) {
                            ioSession.removeAttribute(attributeKey);
                            sslSessionHandler.scheduleFilterWrite(nextFilter, writeRequest);
                        } else {
                            IoBuffer ioBuffer = (IoBuffer) writeRequest.getMessage();
                            if (sslSessionHandler.isWritingEncryptedData()) {
                                sslSessionHandler.scheduleFilterWrite(nextFilter, writeRequest);
                            } else if (sslSessionHandler.isHandshakeComplete()) {
                                ioBuffer.mark();
                                sslSessionHandler.encrypt(ioBuffer.buf());
                                sslSessionHandler.scheduleFilterWrite(nextFilter, new EncryptedWriteRequest(writeRequest, sslSessionHandler.fetchOutNetBuffer()));
                            } else {
                                if (ioSession.isConnected()) {
                                    sslSessionHandler.schedulePreHandshakeWriteRequest(nextFilter, writeRequest);
                                }
                                z6 = false;
                            }
                        }
                    } else {
                        sslSessionHandler.scheduleFilterWrite(nextFilter, writeRequest);
                    }
                    z6 = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z6) {
                sslSessionHandler.flushScheduledEvents();
            }
        } catch (SSLException e7) {
            sslSessionHandler.release();
            throw e7;
        }
    }

    public String[] getEnabledCipherSuites() {
        return this.enabledCipherSuites;
    }

    public String[] getEnabledProtocols() {
        return this.enabledProtocols;
    }

    String getSessionInfo(IoSession ioSession) {
        StringBuilder sb = new StringBuilder();
        if (ioSession.getService() instanceof IoAcceptor) {
            sb.append("Session Server");
        } else {
            sb.append("Session Client");
        }
        sb.append('[');
        sb.append(ioSession.getId());
        sb.append(']');
        SslHandler sslHandler = (SslHandler) ioSession.getAttribute(SSL_HANDLER);
        if (sslHandler == null) {
            sb.append("(no sslEngine)");
        } else if (isSslStarted(ioSession)) {
            if (sslHandler.isHandshakeComplete()) {
                sb.append("(SSL)");
            } else {
                sb.append("(ssl...)");
            }
        }
        return sb.toString();
    }

    public SSLSession getSslSession(IoSession ioSession) {
        return (SSLSession) ioSession.getAttribute(SSL_SESSION);
    }

    public void initiateHandshake(IoSession ioSession) throws SSLException {
        IoFilterChain filterChain = ioSession.getFilterChain();
        if (filterChain == null) {
            throw new SSLException("No filter chain");
        }
        IoFilter.NextFilter nextFilter = filterChain.getNextFilter(SslFilter.class);
        if (nextFilter == null) {
            throw new SSLException("No SSL next filter in the chain");
        }
        initiateHandshake(nextFilter, ioSession);
    }

    public boolean isNeedClientAuth() {
        return this.needClientAuth;
    }

    public boolean isSslStarted(IoSession ioSession) {
        boolean z6;
        SslHandler sslHandler = (SslHandler) ioSession.getAttribute(SSL_HANDLER);
        if (sslHandler == null) {
            return false;
        }
        synchronized (sslHandler) {
            z6 = !sslHandler.isOutboundDone();
        }
        return z6;
    }

    public boolean isUseClientMode() {
        return this.client;
    }

    public boolean isWantClientAuth() {
        return this.wantClientAuth;
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void messageReceived(IoFilter.NextFilter nextFilter, IoSession ioSession, Object obj) throws SSLException {
        a aVar = LOGGER;
        if (aVar.q()) {
            aVar.a("{}: Message received : {}", getSessionInfo(ioSession), obj);
        }
        SslHandler sslSessionHandler = getSslSessionHandler(ioSession);
        synchronized (sslSessionHandler) {
            try {
                if (isSslStarted(ioSession) || !sslSessionHandler.isInboundDone()) {
                    IoBuffer ioBuffer = (IoBuffer) obj;
                    try {
                        sslSessionHandler.messageReceived(nextFilter, ioBuffer.buf());
                        handleSslData(nextFilter, sslSessionHandler);
                        if (sslSessionHandler.isInboundDone()) {
                            if (sslSessionHandler.isOutboundDone()) {
                                sslSessionHandler.destroy();
                            } else {
                                initiateClosure(nextFilter, ioSession);
                            }
                            if (ioBuffer.hasRemaining()) {
                                sslSessionHandler.scheduleMessageReceived(nextFilter, ioBuffer);
                            }
                        }
                    } catch (SSLException e7) {
                        if (sslSessionHandler.isHandshakeComplete()) {
                            sslSessionHandler.release();
                            throw e7;
                        }
                        SSLHandshakeException sSLHandshakeException = new SSLHandshakeException("SSL handshake failed.");
                        sSLHandshakeException.initCause(e7);
                        ioSession.closeNow();
                        throw sSLHandshakeException;
                    }
                } else {
                    sslSessionHandler.scheduleMessageReceived(nextFilter, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sslSessionHandler.flushScheduledEvents();
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void messageSent(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) {
        if (writeRequest instanceof EncryptedWriteRequest) {
            nextFilter.messageSent(ioSession, ((EncryptedWriteRequest) writeRequest).getParentRequest());
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void onPostAdd(IoFilterChain ioFilterChain, String str, IoFilter.NextFilter nextFilter) throws SSLException {
        if (this.autoStart) {
            initiateHandshake(nextFilter, ioFilterChain.getSession());
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void onPreAdd(IoFilterChain ioFilterChain, String str, IoFilter.NextFilter nextFilter) throws SSLException {
        if (ioFilterChain.contains(SslFilter.class)) {
            LOGGER.b("Only one SSL filter is permitted in a chain.");
            throw new IllegalStateException("Only one SSL filter is permitted in a chain.");
        }
        LOGGER.l("Adding the SSL Filter {} to the chain", str);
        IoSession session = ioFilterChain.getSession();
        session.setAttribute(NEXT_FILTER, nextFilter);
        SslHandler sslHandler = new SslHandler(this, session);
        String[] strArr = this.enabledCipherSuites;
        if (strArr == null || strArr.length == 0) {
            this.enabledCipherSuites = this.sslContext.getServerSocketFactory().getSupportedCipherSuites();
        }
        sslHandler.init();
        session.setAttribute(SSL_HANDLER, sslHandler);
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void onPreRemove(IoFilterChain ioFilterChain, String str, IoFilter.NextFilter nextFilter) throws SSLException {
        IoSession session = ioFilterChain.getSession();
        stopSsl(session);
        session.removeAttribute(NEXT_FILTER);
        session.removeAttribute(SSL_HANDLER);
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void sessionClosed(IoFilter.NextFilter nextFilter, IoSession ioSession) throws SSLException {
        SslHandler sslSessionHandler = getSslSessionHandler(ioSession);
        try {
            synchronized (sslSessionHandler) {
                sslSessionHandler.destroy();
            }
            nextFilter.sessionClosed(ioSession);
        } catch (Throwable th) {
            nextFilter.sessionClosed(ioSession);
            throw th;
        }
    }

    public void setEnabledCipherSuites(String[] strArr) {
        this.enabledCipherSuites = strArr;
    }

    public void setEnabledProtocols(String[] strArr) {
        this.enabledProtocols = strArr;
    }

    public void setNeedClientAuth(boolean z6) {
        this.needClientAuth = z6;
    }

    public void setUseClientMode(boolean z6) {
        this.client = z6;
    }

    public void setWantClientAuth(boolean z6) {
        this.wantClientAuth = z6;
    }

    public boolean startSsl(IoSession ioSession) throws SSLException {
        boolean z6;
        SslHandler sslSessionHandler = getSslSessionHandler(ioSession);
        try {
            synchronized (sslSessionHandler) {
                try {
                    if (sslSessionHandler.isOutboundDone()) {
                        IoFilter.NextFilter nextFilter = (IoFilter.NextFilter) ioSession.getAttribute(NEXT_FILTER);
                        sslSessionHandler.destroy();
                        sslSessionHandler.init();
                        sslSessionHandler.handshake(nextFilter);
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            sslSessionHandler.flushScheduledEvents();
            return z6;
        } catch (SSLException e7) {
            sslSessionHandler.release();
            throw e7;
        }
    }

    public WriteFuture stopSsl(IoSession ioSession) throws SSLException {
        WriteFuture writeFutureInitiateClosure;
        SslHandler sslSessionHandler = getSslSessionHandler(ioSession);
        IoFilter.NextFilter nextFilter = (IoFilter.NextFilter) ioSession.getAttribute(NEXT_FILTER);
        try {
            synchronized (sslSessionHandler) {
                writeFutureInitiateClosure = initiateClosure(nextFilter, ioSession);
            }
            sslSessionHandler.flushScheduledEvents();
            return writeFutureInitiateClosure;
        } catch (SSLException e7) {
            sslSessionHandler.release();
            throw e7;
        }
    }

    public SslFilter(SSLContext sSLContext, boolean z6) {
        if (sSLContext == null) {
            throw new IllegalArgumentException("sslContext");
        }
        this.sslContext = sSLContext;
        this.autoStart = z6;
    }

    private void initiateHandshake(IoFilter.NextFilter nextFilter, IoSession ioSession) throws SSLException {
        LOGGER.l("{} : Starting the first handshake", getSessionInfo(ioSession));
        SslHandler sslSessionHandler = getSslSessionHandler(ioSession);
        try {
            synchronized (sslSessionHandler) {
                sslSessionHandler.handshake(nextFilter);
            }
            sslSessionHandler.flushScheduledEvents();
        } catch (SSLException e7) {
            sslSessionHandler.release();
            throw e7;
        }
    }
}
