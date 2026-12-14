package org.apache.mina.proxy.handlers.http;

import i6.a;
import i6.b;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import javax.security.sasl.SaslException;
import org.apache.mina.proxy.ProxyAuthException;
import org.apache.mina.proxy.handlers.ProxyRequest;

/* JADX INFO: loaded from: classes8.dex */
public class HttpProxyRequest extends ProxyRequest {
    private static final a logger = b.i(HttpProxyRequest.class);
    private Map<String, List<String>> headers;
    private String host;
    private final String httpURI;
    private final String httpVerb;
    private String httpVersion;
    private transient Map<String, String> properties;

    public HttpProxyRequest(InetSocketAddress inetSocketAddress) {
        this(inetSocketAddress, HttpProxyConstants.HTTP_1_0, (Map<String, List<String>>) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.SaslException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    public void checkRequiredProperties(String... strArr) throws SaslException {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (this.properties.get(str) == null) {
                sb.append(str);
                sb.append(' ');
            }
        }
        if (sb.length() <= 0) {
            return;
        }
        sb.append("property(ies) missing in request");
        throw new ProxyAuthException(sb.toString());
    }

    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final synchronized String getHost() {
        try {
            if (this.host == null) {
                if (getEndpointAddress() != null && !getEndpointAddress().isUnresolved()) {
                    this.host = getEndpointAddress().getHostName();
                }
                if (this.host == null && this.httpURI != null) {
                    try {
                        this.host = new URL(this.httpURI).getHost();
                    } catch (MalformedURLException e7) {
                        logger.debug("Malformed URL", e7);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.host;
    }

    public final String getHttpURI() {
        return this.httpURI;
    }

    public final String getHttpVerb() {
        return this.httpVerb;
    }

    public String getHttpVersion() {
        return this.httpVersion;
    }

    public Map<String, String> getProperties() {
        return this.properties;
    }

    public final void setHeaders(Map<String, List<String>> map) {
        this.headers = map;
    }

    public void setHttpVersion(String str) {
        this.httpVersion = str;
    }

    public void setProperties(Map<String, String> map) {
        this.properties = map;
    }

    public String toHttpString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getHttpVerb());
        sb.append(' ');
        sb.append(getHttpURI());
        sb.append(' ');
        sb.append(getHttpVersion());
        sb.append(HttpProxyConstants.CRLF);
        if (getHeaders() != null) {
            boolean zEqualsIgnoreCase = false;
            for (Map.Entry<String, List<String>> entry : getHeaders().entrySet()) {
                if (!zEqualsIgnoreCase) {
                    zEqualsIgnoreCase = entry.getKey().equalsIgnoreCase("host");
                }
                for (String str : entry.getValue()) {
                    sb.append(entry.getKey());
                    sb.append(": ");
                    sb.append(str);
                    sb.append(HttpProxyConstants.CRLF);
                }
            }
            if (!zEqualsIgnoreCase && getHttpVersion() == HttpProxyConstants.HTTP_1_1) {
                sb.append("Host: ");
                sb.append(getHost());
                sb.append(HttpProxyConstants.CRLF);
            }
        }
        sb.append(HttpProxyConstants.CRLF);
        return sb.toString();
    }

    public HttpProxyRequest(InetSocketAddress inetSocketAddress, String str) {
        this(inetSocketAddress, str, (Map<String, List<String>>) null);
    }

    public HttpProxyRequest(InetSocketAddress inetSocketAddress, String str, Map<String, List<String>> map) {
        this.httpVerb = "CONNECT";
        if (!inetSocketAddress.isUnresolved()) {
            this.httpURI = inetSocketAddress.getHostName() + ":" + inetSocketAddress.getPort();
        } else {
            this.httpURI = inetSocketAddress.getAddress().getHostAddress() + ":" + inetSocketAddress.getPort();
        }
        this.httpVersion = str;
        this.headers = map;
    }

    public HttpProxyRequest(String str) {
        this("GET", str, HttpProxyConstants.HTTP_1_0, null);
    }

    public HttpProxyRequest(String str, String str2) {
        this("GET", str, str2, null);
    }

    public HttpProxyRequest(String str, String str2, String str3) {
        this(str, str2, str3, null);
    }

    public HttpProxyRequest(String str, String str2, String str3, Map<String, List<String>> map) {
        this.httpVerb = str;
        this.httpURI = str2;
        this.httpVersion = str3;
        this.headers = map;
    }
}
