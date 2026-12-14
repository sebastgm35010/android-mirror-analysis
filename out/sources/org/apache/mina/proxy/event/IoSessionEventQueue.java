package org.apache.mina.proxy.event;

import i6.a;
import i6.b;
import java.util.LinkedList;
import java.util.Queue;
import org.apache.mina.proxy.handlers.socks.SocksProxyRequest;
import org.apache.mina.proxy.session.ProxyIoSession;

/* JADX INFO: loaded from: classes8.dex */
public class IoSessionEventQueue {
    private static final a logger = b.i(IoSessionEventQueue.class);
    private ProxyIoSession proxyIoSession;
    private Queue<IoSessionEvent> sessionEventsQueue = new LinkedList();

    public IoSessionEventQueue(ProxyIoSession proxyIoSession) {
        this.proxyIoSession = proxyIoSession;
    }

    private void discardSessionQueueEvents() {
        synchronized (this.sessionEventsQueue) {
            this.sessionEventsQueue.clear();
            logger.debug("Event queue CLEARED");
        }
    }

    private void enqueueSessionEvent(IoSessionEvent ioSessionEvent) {
        synchronized (this.sessionEventsQueue) {
            logger.l("Enqueuing event: {}", ioSessionEvent);
            this.sessionEventsQueue.offer(ioSessionEvent);
        }
    }

    public void enqueueEventIfNecessary(IoSessionEvent ioSessionEvent) {
        logger.l("??? >> Enqueue {}", ioSessionEvent);
        if (this.proxyIoSession.getRequest() instanceof SocksProxyRequest) {
            ioSessionEvent.deliverEvent();
            return;
        }
        if (this.proxyIoSession.getHandler().isHandshakeComplete()) {
            ioSessionEvent.deliverEvent();
            return;
        }
        if (ioSessionEvent.getType() != IoSessionEventType.CLOSED) {
            if (ioSessionEvent.getType() != IoSessionEventType.OPENED) {
                enqueueSessionEvent(ioSessionEvent);
                return;
            } else {
                enqueueSessionEvent(ioSessionEvent);
                ioSessionEvent.deliverEvent();
                return;
            }
        }
        if (!this.proxyIoSession.isAuthenticationFailed()) {
            discardSessionQueueEvents();
            return;
        }
        this.proxyIoSession.getConnector().cancelConnectFuture();
        discardSessionQueueEvents();
        ioSessionEvent.deliverEvent();
    }

    public void flushPendingSessionEvents() throws Exception {
        synchronized (this.sessionEventsQueue) {
            while (true) {
                try {
                    IoSessionEvent ioSessionEventPoll = this.sessionEventsQueue.poll();
                    if (ioSessionEventPoll != null) {
                        logger.l(" Flushing buffered event: {}", ioSessionEventPoll);
                        ioSessionEventPoll.deliverEvent();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
