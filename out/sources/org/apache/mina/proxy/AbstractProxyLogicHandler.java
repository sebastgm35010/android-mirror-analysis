package org.apache.mina.proxy;

import i6.a;
import i6.b;
import java.util.LinkedList;
import java.util.Queue;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.future.DefaultWriteFuture;
import org.apache.mina.core.future.WriteFuture;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.write.DefaultWriteRequest;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.proxy.filter.ProxyFilter;
import org.apache.mina.proxy.filter.ProxyHandshakeIoBuffer;
import org.apache.mina.proxy.session.ProxyIoSession;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractProxyLogicHandler implements ProxyLogicHandler {
    private static final a LOGGER = b.i(AbstractProxyLogicHandler.class);
    private ProxyIoSession proxyIoSession;
    private Queue<Event> writeRequestQueue = null;
    private boolean handshakeComplete = false;

    private static final class Event {
        private final Object data;
        private final IoFilter.NextFilter nextFilter;

        Event(IoFilter.NextFilter nextFilter, Object obj) {
            this.nextFilter = nextFilter;
            this.data = obj;
        }
    }

    public AbstractProxyLogicHandler(ProxyIoSession proxyIoSession) {
        this.proxyIoSession = proxyIoSession;
    }

    protected void closeSession(String str, Throwable th) {
        if (th != null) {
            LOGGER.error(str, th);
            this.proxyIoSession.setAuthenticationFailed(true);
        } else {
            LOGGER.b(str);
        }
        getSession().closeNow();
    }

    @Override // org.apache.mina.proxy.ProxyLogicHandler
    public synchronized void enqueueWriteRequest(IoFilter.NextFilter nextFilter, WriteRequest writeRequest) {
        try {
            if (this.writeRequestQueue == null) {
                this.writeRequestQueue = new LinkedList();
            }
            this.writeRequestQueue.offer(new Event(nextFilter, writeRequest));
        } catch (Throwable th) {
            throw th;
        }
    }

    protected synchronized void flushPendingWriteRequests() throws Exception {
        try {
            LOGGER.debug(" flushPendingWriteRequests()");
            if (this.writeRequestQueue == null) {
                return;
            }
            while (true) {
                Event eventPoll = this.writeRequestQueue.poll();
                if (eventPoll == null) {
                    this.writeRequestQueue = null;
                    return;
                } else {
                    LOGGER.l(" Flushing buffered write request: {}", eventPoll.data);
                    getProxyFilter().filterWrite(eventPoll.nextFilter, getSession(), (WriteRequest) eventPoll.data);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected ProxyFilter getProxyFilter() {
        return this.proxyIoSession.getProxyFilter();
    }

    @Override // org.apache.mina.proxy.ProxyLogicHandler
    public ProxyIoSession getProxyIoSession() {
        return this.proxyIoSession;
    }

    protected IoSession getSession() {
        return this.proxyIoSession.getSession();
    }

    @Override // org.apache.mina.proxy.ProxyLogicHandler
    public boolean isHandshakeComplete() {
        boolean z6;
        synchronized (this) {
            z6 = this.handshakeComplete;
        }
        return z6;
    }

    protected final void setHandshakeComplete() {
        synchronized (this) {
            this.handshakeComplete = true;
        }
        ProxyIoSession proxyIoSession = getProxyIoSession();
        proxyIoSession.getConnector().fireConnected(proxyIoSession.getSession()).awaitUninterruptibly();
        LOGGER.debug("  handshake completed");
        try {
            proxyIoSession.getEventQueue().flushPendingSessionEvents();
            flushPendingWriteRequests();
        } catch (Exception e7) {
            LOGGER.error("Unable to flush pending write requests", e7);
        }
    }

    protected WriteFuture writeData(IoFilter.NextFilter nextFilter, IoBuffer ioBuffer) {
        ProxyHandshakeIoBuffer proxyHandshakeIoBuffer = new ProxyHandshakeIoBuffer(ioBuffer);
        LOGGER.l("   session write: {}", proxyHandshakeIoBuffer);
        DefaultWriteFuture defaultWriteFuture = new DefaultWriteFuture(getSession());
        getProxyFilter().writeData(nextFilter, getSession(), new DefaultWriteRequest(proxyHandshakeIoBuffer, defaultWriteFuture), true);
        return defaultWriteFuture;
    }

    protected void closeSession(String str) {
        closeSession(str, null);
    }
}
