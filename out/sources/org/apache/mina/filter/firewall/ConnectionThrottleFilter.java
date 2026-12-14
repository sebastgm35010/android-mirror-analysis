package org.apache.mina.filter.firewall;

import i6.a;
import i6.b;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterAdapter;
import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public class ConnectionThrottleFilter extends IoFilterAdapter {
    private static final long DEFAULT_TIME = 1000;
    private static final a LOGGER = b.i(ConnectionThrottleFilter.class);
    private long allowedInterval;
    private final Map<String, Long> clients;
    private Lock lock;

    private class ExpiredSessionThread extends Thread {
        private ExpiredSessionThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(ConnectionThrottleFilter.this.allowedInterval);
                long jCurrentTimeMillis = System.currentTimeMillis();
                ConnectionThrottleFilter.this.lock.lock();
                try {
                    for (String str : ConnectionThrottleFilter.this.clients.keySet()) {
                        if (((Long) ConnectionThrottleFilter.this.clients.get(str)).longValue() + ConnectionThrottleFilter.this.allowedInterval < jCurrentTimeMillis) {
                            ConnectionThrottleFilter.this.clients.remove(str);
                        }
                    }
                    ConnectionThrottleFilter.this.lock.unlock();
                } catch (Throwable th) {
                    ConnectionThrottleFilter.this.lock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    public ConnectionThrottleFilter() {
        this(1000L);
    }

    protected boolean isConnectionOk(IoSession ioSession) {
        SocketAddress remoteAddress = ioSession.getRemoteAddress();
        if (!(remoteAddress instanceof InetSocketAddress)) {
            return false;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) remoteAddress;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.lock.lock();
        try {
            if (!this.clients.containsKey(inetSocketAddress.getAddress().getHostAddress())) {
                this.clients.put(inetSocketAddress.getAddress().getHostAddress(), Long.valueOf(jCurrentTimeMillis));
                return true;
            }
            a aVar = LOGGER;
            aVar.debug("This is not a new client");
            Long l6 = this.clients.get(inetSocketAddress.getAddress().getHostAddress());
            this.clients.put(inetSocketAddress.getAddress().getHostAddress(), Long.valueOf(jCurrentTimeMillis));
            if (jCurrentTimeMillis - l6.longValue() >= this.allowedInterval) {
                return true;
            }
            aVar.w("Session connection interval too short");
            return false;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void sessionCreated(IoFilter.NextFilter nextFilter, IoSession ioSession) throws Exception {
        if (!isConnectionOk(ioSession)) {
            LOGGER.w("Connections coming in too fast; closing.");
            ioSession.closeNow();
        }
        nextFilter.sessionCreated(ioSession);
    }

    public void setAllowedInterval(long j7) {
        this.lock.lock();
        try {
            this.allowedInterval = j7;
        } finally {
            this.lock.unlock();
        }
    }

    public ConnectionThrottleFilter(long j7) {
        this.lock = new ReentrantLock();
        this.allowedInterval = j7;
        this.clients = new ConcurrentHashMap();
        ExpiredSessionThread expiredSessionThread = new ExpiredSessionThread();
        expiredSessionThread.setDaemon(true);
        expiredSessionThread.start();
    }
}
