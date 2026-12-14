package org.apache.mina.proxy.session;

import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.util.List;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.proxy.ProxyConnector;
import org.apache.mina.proxy.ProxyLogicHandler;
import org.apache.mina.proxy.event.IoSessionEventQueue;
import org.apache.mina.proxy.filter.ProxyFilter;
import org.apache.mina.proxy.handlers.ProxyRequest;
import org.apache.mina.proxy.handlers.http.HttpAuthenticationMethods;

/* JADX INFO: loaded from: classes8.dex */
public class ProxyIoSession {
    private static final String DEFAULT_ENCODING = "ISO-8859-1";
    public static final String PROXY_SESSION = ProxyConnector.class.getName() + ".ProxySession";
    private boolean authenticationFailed;
    private String charsetName;
    private ProxyConnector connector;
    private ProxyLogicHandler handler;
    private List<HttpAuthenticationMethods> preferedOrder;
    private ProxyFilter proxyFilter;
    private ProxyRequest request;
    private IoSession session;
    private InetSocketAddress proxyAddress = null;
    private boolean reconnectionNeeded = false;
    private IoSessionEventQueue eventQueue = new IoSessionEventQueue(this);

    public ProxyIoSession(InetSocketAddress inetSocketAddress, ProxyRequest proxyRequest) {
        setProxyAddress(inetSocketAddress);
        setRequest(proxyRequest);
    }

    private void setProxyAddress(InetSocketAddress inetSocketAddress) {
        if (inetSocketAddress == null) {
            throw new IllegalArgumentException("proxyAddress object cannot be null");
        }
        this.proxyAddress = inetSocketAddress;
    }

    private void setRequest(ProxyRequest proxyRequest) {
        if (proxyRequest == null) {
            throw new IllegalArgumentException("request cannot be null");
        }
        this.request = proxyRequest;
    }

    public Charset getCharset() {
        return Charset.forName(getCharsetName());
    }

    public String getCharsetName() {
        if (this.charsetName == null) {
            this.charsetName = "ISO-8859-1";
        }
        return this.charsetName;
    }

    public ProxyConnector getConnector() {
        return this.connector;
    }

    public IoSessionEventQueue getEventQueue() {
        return this.eventQueue;
    }

    public ProxyLogicHandler getHandler() {
        return this.handler;
    }

    public List<HttpAuthenticationMethods> getPreferedOrder() {
        return this.preferedOrder;
    }

    public InetSocketAddress getProxyAddress() {
        return this.proxyAddress;
    }

    public ProxyFilter getProxyFilter() {
        return this.proxyFilter;
    }

    public ProxyRequest getRequest() {
        return this.request;
    }

    public IoSession getSession() {
        return this.session;
    }

    public boolean isAuthenticationFailed() {
        return this.authenticationFailed;
    }

    public boolean isReconnectionNeeded() {
        return this.reconnectionNeeded;
    }

    public void setAuthenticationFailed(boolean z6) {
        this.authenticationFailed = z6;
    }

    public void setCharsetName(String str) {
        this.charsetName = str;
    }

    public void setConnector(ProxyConnector proxyConnector) {
        this.connector = proxyConnector;
    }

    public void setHandler(ProxyLogicHandler proxyLogicHandler) {
        this.handler = proxyLogicHandler;
    }

    public void setPreferedOrder(List<HttpAuthenticationMethods> list) {
        this.preferedOrder = list;
    }

    public void setProxyFilter(ProxyFilter proxyFilter) {
        this.proxyFilter = proxyFilter;
    }

    public void setReconnectionNeeded(boolean z6) {
        this.reconnectionNeeded = z6;
    }

    public void setSession(IoSession ioSession) {
        this.session = ioSession;
    }
}
