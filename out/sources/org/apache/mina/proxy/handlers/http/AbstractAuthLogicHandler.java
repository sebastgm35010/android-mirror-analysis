package org.apache.mina.proxy.handlers.http;

import com.google.common.net.HttpHeaders;
import i6.a;
import i6.b;
import java.util.List;
import java.util.Map;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.proxy.handlers.ProxyRequest;
import org.apache.mina.proxy.session.ProxyIoSession;
import org.apache.mina.proxy.utils.StringUtilities;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractAuthLogicHandler {
    private static final a logger = b.i(AbstractAuthLogicHandler.class);
    protected ProxyIoSession proxyIoSession;
    protected ProxyRequest request;
    protected int step = 0;

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    protected AbstractAuthLogicHandler(ProxyIoSession proxyIoSession) {
        this.proxyIoSession = proxyIoSession;
        ProxyRequest request = proxyIoSession.getRequest();
        this.request = request;
        if (request == null || !(request instanceof HttpProxyRequest)) {
            throw new IllegalArgumentException("request parameter should be a non null HttpProxyRequest instance");
        }
    }

    public static void addKeepAliveHeaders(Map<String, List<String>> map) {
        StringUtilities.addValueToHeader(map, HttpHeaders.KEEP_ALIVE, HttpProxyConstants.DEFAULT_KEEP_ALIVE_TIME, true);
        StringUtilities.addValueToHeader(map, "Proxy-Connection", "keep-Alive", true);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    public abstract void doHandshake(IoFilter.NextFilter nextFilter);

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    public abstract void handleResponse(HttpProxyResponse httpProxyResponse);

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    protected void writeRequest(IoFilter.NextFilter nextFilter, HttpProxyRequest httpProxyRequest) {
        logger.debug("  sending HTTP request");
        ((AbstractHttpLogicHandler) this.proxyIoSession.getHandler()).writeRequest(nextFilter, httpProxyRequest);
    }
}
