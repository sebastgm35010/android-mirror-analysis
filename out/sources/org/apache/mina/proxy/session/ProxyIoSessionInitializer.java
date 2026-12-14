package org.apache.mina.proxy.session;

import org.apache.mina.core.future.ConnectFuture;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.session.IoSessionInitializer;

/* JADX INFO: loaded from: classes8.dex */
public class ProxyIoSessionInitializer<T extends ConnectFuture> implements IoSessionInitializer<T> {
    private final ProxyIoSession proxyIoSession;
    private final IoSessionInitializer<T> wrappedSessionInitializer;

    public ProxyIoSessionInitializer(IoSessionInitializer<T> ioSessionInitializer, ProxyIoSession proxyIoSession) {
        this.wrappedSessionInitializer = ioSessionInitializer;
        this.proxyIoSession = proxyIoSession;
    }

    public ProxyIoSession getProxySession() {
        return this.proxyIoSession;
    }

    @Override // org.apache.mina.core.session.IoSessionInitializer
    public void initializeSession(IoSession ioSession, T t6) {
        IoSessionInitializer<T> ioSessionInitializer = this.wrappedSessionInitializer;
        if (ioSessionInitializer != null) {
            ioSessionInitializer.initializeSession(ioSession, t6);
        }
        ProxyIoSession proxyIoSession = this.proxyIoSession;
        if (proxyIoSession != null) {
            proxyIoSession.setSession(ioSession);
            ioSession.setAttribute(ProxyIoSession.PROXY_SESSION, this.proxyIoSession);
        }
    }
}
