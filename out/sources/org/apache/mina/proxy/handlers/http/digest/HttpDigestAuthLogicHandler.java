package org.apache.mina.proxy.handlers.http.digest;

import com.google.common.net.HttpHeaders;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import com.mapbox.search.result.SearchAddress;
import i6.a;
import i6.b;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import javax.security.sasl.SaslException;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.proxy.ProxyAuthException;
import org.apache.mina.proxy.handlers.http.AbstractAuthLogicHandler;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;
import org.apache.mina.proxy.handlers.http.HttpProxyRequest;
import org.apache.mina.proxy.handlers.http.HttpProxyResponse;
import org.apache.mina.proxy.session.ProxyIoSession;
import org.apache.mina.proxy.utils.StringUtilities;
import org.apache.mina.util.Base64;

/* JADX INFO: loaded from: classes8.dex */
public class HttpDigestAuthLogicHandler extends AbstractAuthLogicHandler {
    private static final a logger = b.i(HttpDigestAuthLogicHandler.class);
    private static SecureRandom rnd;
    private HashMap<String, String> directives;
    private HttpProxyResponse response;

    static {
        try {
            rnd = SecureRandom.getInstance("SHA1PRNG");
        } catch (NoSuchAlgorithmException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.SaslException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    public HttpDigestAuthLogicHandler(ProxyIoSession proxyIoSession) throws SaslException {
        super(proxyIoSession);
        this.directives = null;
        ((HttpProxyRequest) this.request).checkRequiredProperties(HttpProxyConstants.USER_PROPERTY, HttpProxyConstants.PWD_PROPERTY);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.SaslException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    @Override // org.apache.mina.proxy.handlers.http.AbstractAuthLogicHandler
    public void doHandshake(IoFilter.NextFilter nextFilter) throws SaslException {
        a aVar = logger;
        aVar.debug(" doHandshake()");
        if (this.step > 0 && this.directives == null) {
            throw new ProxyAuthException("Authentication challenge not received");
        }
        HttpProxyRequest httpProxyRequest = (HttpProxyRequest) this.request;
        Map<String, List<String>> headers = httpProxyRequest.getHeaders() != null ? httpProxyRequest.getHeaders() : new HashMap<>();
        if (this.step > 0) {
            aVar.debug("  sending DIGEST challenge response");
            HashMap map = new HashMap();
            map.put("username", httpProxyRequest.getProperties().get(HttpProxyConstants.USER_PROPERTY));
            StringUtilities.copyDirective(this.directives, (HashMap<String, String>) map, "realm");
            StringUtilities.copyDirective(this.directives, (HashMap<String, String>) map, ModelSourceWrapper.URL);
            StringUtilities.copyDirective(this.directives, (HashMap<String, String>) map, "opaque");
            StringUtilities.copyDirective(this.directives, (HashMap<String, String>) map, "nonce");
            String strCopyDirective = StringUtilities.copyDirective(this.directives, (HashMap<String, String>) map, "algorithm");
            if (strCopyDirective != null && !"md5".equalsIgnoreCase(strCopyDirective) && !"md5-sess".equalsIgnoreCase(strCopyDirective)) {
                throw new ProxyAuthException("Unknown algorithm required by server");
            }
            String str = this.directives.get("qop");
            if (str != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
                String str2 = null;
                while (stringTokenizer.hasMoreTokens()) {
                    String strNextToken = stringTokenizer.nextToken();
                    if ("auth".equalsIgnoreCase(str2)) {
                        break;
                    } else if (Arrays.binarySearch(DigestUtilities.SUPPORTED_QOPS, strNextToken) > -1) {
                        str2 = strNextToken;
                    }
                }
                if (str2 == null) {
                    throw new ProxyAuthException("No supported qop option available");
                }
                map.put("qop", str2);
                byte[] bArr = new byte[8];
                rnd.nextBytes(bArr);
                try {
                    map.put("cnonce", new String(Base64.encodeBase64(bArr), this.proxyIoSession.getCharsetName()));
                } catch (UnsupportedEncodingException e7) {
                    throw new ProxyAuthException("Unable to encode cnonce", e7);
                }
            }
            map.put("nc", "00000001");
            map.put(ModelSourceWrapper.URL, httpProxyRequest.getHttpURI());
            try {
                map.put("response", DigestUtilities.computeResponseValue(this.proxyIoSession.getSession(), map, httpProxyRequest.getHttpVerb().toUpperCase(), httpProxyRequest.getProperties().get(HttpProxyConstants.PWD_PROPERTY), this.proxyIoSession.getCharsetName(), this.response.getBody()));
                StringBuilder sb = new StringBuilder("Digest ");
                boolean z6 = false;
                for (Map.Entry entry : map.entrySet()) {
                    String str3 = (String) entry.getKey();
                    if (z6) {
                        sb.append(SearchAddress.SEPARATOR);
                    } else {
                        z6 = true;
                    }
                    boolean z7 = ("qop".equals(str3) || "nc".equals(str3)) ? false : true;
                    sb.append(str3);
                    if (z7) {
                        sb.append("=\"");
                        sb.append((String) entry.getValue());
                        sb.append('\"');
                    } else {
                        sb.append('=');
                        sb.append((String) entry.getValue());
                    }
                }
                StringUtilities.addValueToHeader(headers, HttpHeaders.PROXY_AUTHORIZATION, sb.toString(), true);
            } catch (Exception e8) {
                throw new ProxyAuthException("Digest response computing failed", e8);
            }
        }
        AbstractAuthLogicHandler.addKeepAliveHeaders(headers);
        httpProxyRequest.setHeaders(headers);
        writeRequest(nextFilter, httpProxyRequest);
        this.step++;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.security.sasl.SaslException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    @Override // org.apache.mina.proxy.handlers.http.AbstractAuthLogicHandler
    public void handleResponse(HttpProxyResponse httpProxyResponse) throws SaslException {
        String next;
        this.response = httpProxyResponse;
        if (this.step != 0) {
            throw new ProxyAuthException("Received unexpected response code (" + httpProxyResponse.getStatusLine() + ").");
        }
        if (httpProxyResponse.getStatusCode() != 401 && httpProxyResponse.getStatusCode() != 407) {
            throw new ProxyAuthException("Received unexpected response code (" + httpProxyResponse.getStatusLine() + ").");
        }
        Iterator<String> it = httpProxyResponse.getHeaders().get(HttpHeaders.PROXY_AUTHENTICATE).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!next.startsWith("Digest"));
        if (next == null) {
            throw new ProxyAuthException("Server doesn't support digest authentication method !");
        }
        try {
            this.directives = StringUtilities.parseDirectives(next.substring(7).getBytes(this.proxyIoSession.getCharsetName()));
            this.step = 1;
        } catch (Exception e7) {
            throw new ProxyAuthException("Parsing of server digest directives failed", e7);
        }
    }
}
