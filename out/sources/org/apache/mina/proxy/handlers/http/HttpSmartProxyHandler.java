package org.apache.mina.proxy.handlers.http;

import com.google.common.net.HttpHeaders;
import i6.a;
import i6.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.security.sasl.SaslException;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.proxy.ProxyAuthException;
import org.apache.mina.proxy.session.ProxyIoSession;
import org.apache.mina.proxy.utils.StringUtilities;

/* JADX INFO: loaded from: classes8.dex */
public class HttpSmartProxyHandler extends AbstractHttpLogicHandler {
    private static final a logger = b.i(HttpSmartProxyHandler.class);
    private AbstractAuthLogicHandler authHandler;
    private boolean requestSent;

    public HttpSmartProxyHandler(ProxyIoSession proxyIoSession) {
        super(proxyIoSession);
        this.requestSent = false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.SaslException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    private void autoSelectAuthHandler(HttpProxyResponse httpProxyResponse) throws SaslException {
        HttpAuthenticationMethods httpAuthenticationMethods;
        HttpAuthenticationMethods httpAuthenticationMethods2;
        HttpAuthenticationMethods httpAuthenticationMethods3;
        List<String> list = httpProxyResponse.getHeaders().get(HttpHeaders.PROXY_AUTHENTICATE);
        ProxyIoSession proxyIoSession = getProxyIoSession();
        if (list == null || list.size() == 0) {
            this.authHandler = HttpAuthenticationMethods.NO_AUTH.getNewHandler(proxyIoSession);
        } else if (getProxyIoSession().getPreferedOrder() != null) {
            for (HttpAuthenticationMethods httpAuthenticationMethods4 : proxyIoSession.getPreferedOrder()) {
                if (this.authHandler != null) {
                    break;
                }
                HttpAuthenticationMethods httpAuthenticationMethods5 = HttpAuthenticationMethods.NO_AUTH;
                if (httpAuthenticationMethods4 == httpAuthenticationMethods5) {
                    this.authHandler = httpAuthenticationMethods5.getNewHandler(proxyIoSession);
                    break;
                }
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    String lowerCase = it.next().toLowerCase();
                    try {
                        if (!lowerCase.contains("basic") || httpAuthenticationMethods4 != (httpAuthenticationMethods3 = HttpAuthenticationMethods.BASIC)) {
                            if (!lowerCase.contains(com.mapbox.common.HttpHeaders.DIGEST) || httpAuthenticationMethods4 != (httpAuthenticationMethods2 = HttpAuthenticationMethods.DIGEST)) {
                                if (lowerCase.contains("ntlm") && httpAuthenticationMethods4 == (httpAuthenticationMethods = HttpAuthenticationMethods.NTLM)) {
                                    this.authHandler = httpAuthenticationMethods.getNewHandler(proxyIoSession);
                                    break;
                                }
                            } else {
                                this.authHandler = httpAuthenticationMethods2.getNewHandler(proxyIoSession);
                                break;
                            }
                        } else {
                            this.authHandler = httpAuthenticationMethods3.getNewHandler(proxyIoSession);
                            break;
                        }
                    } catch (Exception e7) {
                        logger.debug("Following exception occured:", e7);
                    }
                }
            }
        } else {
            Iterator<String> it2 = list.iterator();
            int id = -1;
            while (it2.hasNext()) {
                String lowerCase2 = it2.next().toLowerCase();
                if (lowerCase2.contains("ntlm")) {
                    id = HttpAuthenticationMethods.NTLM.getId();
                    break;
                } else if (lowerCase2.contains(com.mapbox.common.HttpHeaders.DIGEST) && id != HttpAuthenticationMethods.NTLM.getId()) {
                    id = HttpAuthenticationMethods.DIGEST.getId();
                } else if (lowerCase2.contains("basic") && id == -1) {
                    id = HttpAuthenticationMethods.BASIC.getId();
                }
            }
            if (id != -1) {
                try {
                    this.authHandler = HttpAuthenticationMethods.getNewHandler(id, proxyIoSession);
                } catch (Exception e8) {
                    logger.debug("Following exception occured:", e8);
                }
            }
            if (this.authHandler == null) {
                this.authHandler = HttpAuthenticationMethods.NO_AUTH.getNewHandler(proxyIoSession);
            }
        }
        if (this.authHandler != null) {
            return;
        }
        throw new ProxyAuthException("Unknown authentication mechanism(s): " + list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.SaslException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    @Override // org.apache.mina.proxy.ProxyLogicHandler
    public void doHandshake(IoFilter.NextFilter nextFilter) throws SaslException {
        a aVar = logger;
        aVar.debug(" doHandshake()");
        AbstractAuthLogicHandler abstractAuthLogicHandler = this.authHandler;
        if (abstractAuthLogicHandler != null) {
            abstractAuthLogicHandler.doHandshake(nextFilter);
            return;
        }
        if (this.requestSent) {
            throw new ProxyAuthException("Authentication request already sent");
        }
        aVar.debug("  sending HTTP request");
        HttpProxyRequest httpProxyRequest = (HttpProxyRequest) getProxyIoSession().getRequest();
        Map<String, List<String>> headers = httpProxyRequest.getHeaders() != null ? httpProxyRequest.getHeaders() : new HashMap<>();
        AbstractAuthLogicHandler.addKeepAliveHeaders(headers);
        httpProxyRequest.setHeaders(headers);
        writeRequest(nextFilter, httpProxyRequest);
        this.requestSent = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.SaslException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    @Override // org.apache.mina.proxy.handlers.http.AbstractHttpLogicHandler
    public void handleResponse(HttpProxyResponse httpProxyResponse) throws SaslException {
        if (!isHandshakeComplete() && ("close".equalsIgnoreCase(StringUtilities.getSingleValuedHeader(httpProxyResponse.getHeaders(), "Proxy-Connection")) || "close".equalsIgnoreCase(StringUtilities.getSingleValuedHeader(httpProxyResponse.getHeaders(), HttpHeaders.CONNECTION)))) {
            getProxyIoSession().setReconnectionNeeded(true);
        }
        if (httpProxyResponse.getStatusCode() == 407) {
            if (this.authHandler == null) {
                autoSelectAuthHandler(httpProxyResponse);
            }
            this.authHandler.handleResponse(httpProxyResponse);
        } else {
            throw new ProxyAuthException("Error: unexpected response code " + httpProxyResponse.getStatusLine() + " received from proxy.");
        }
    }
}
