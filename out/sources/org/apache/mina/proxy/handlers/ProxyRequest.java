package org.apache.mina.proxy.handlers;

import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ProxyRequest {
    private InetSocketAddress endpointAddress;

    public ProxyRequest() {
        this.endpointAddress = null;
    }

    public InetSocketAddress getEndpointAddress() {
        return this.endpointAddress;
    }

    public ProxyRequest(InetSocketAddress inetSocketAddress) {
        this.endpointAddress = inetSocketAddress;
    }
}
