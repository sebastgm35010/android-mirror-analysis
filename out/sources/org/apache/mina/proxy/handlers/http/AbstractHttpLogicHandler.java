package org.apache.mina.proxy.handlers.http;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.common.net.HttpHeaders;
import i6.a;
import i6.b;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.future.ConnectFuture;
import org.apache.mina.core.future.IoFutureListener;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.session.IoSessionInitializer;
import org.apache.mina.proxy.AbstractProxyLogicHandler;
import org.apache.mina.proxy.ProxyAuthException;
import org.apache.mina.proxy.session.ProxyIoSession;
import org.apache.mina.proxy.utils.IoBufferDecoder;
import org.apache.mina.proxy.utils.StringUtilities;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractHttpLogicHandler extends AbstractProxyLogicHandler {
    private int contentLength;
    private int entityBodyLimitPosition;
    private int entityBodyStartPosition;
    private boolean hasChunkedData;
    private HttpProxyResponse parsedResponse;
    private IoBuffer responseData;
    private boolean waitingChunkedData;
    private boolean waitingFooters;
    private static final a LOGGER = b.i(AbstractHttpLogicHandler.class);
    private static final String DECODER = AbstractHttpLogicHandler.class.getName() + ".Decoder";
    private static final byte[] HTTP_DELIMITER = {13, 10, 13, 10};
    private static final byte[] CRLF_DELIMITER = {13, 10};

    public AbstractHttpLogicHandler(ProxyIoSession proxyIoSession) {
        super(proxyIoSession);
        this.responseData = null;
        this.parsedResponse = null;
        this.contentLength = -1;
    }

    private void reconnect(final IoFilter.NextFilter nextFilter, final HttpProxyRequest httpProxyRequest) {
        LOGGER.debug("Reconnecting to proxy ...");
        final ProxyIoSession proxyIoSession = getProxyIoSession();
        proxyIoSession.getConnector().connect(new IoSessionInitializer<ConnectFuture>() { // from class: org.apache.mina.proxy.handlers.http.AbstractHttpLogicHandler.1
            @Override // org.apache.mina.core.session.IoSessionInitializer
            public void initializeSession(IoSession ioSession, ConnectFuture connectFuture) {
                AbstractHttpLogicHandler.LOGGER.l("Initializing new session: {}", ioSession);
                ioSession.setAttribute(ProxyIoSession.PROXY_SESSION, proxyIoSession);
                proxyIoSession.setSession(ioSession);
                AbstractHttpLogicHandler.LOGGER.l("  setting up proxyIoSession: {}", proxyIoSession);
                connectFuture.addListener((IoFutureListener<?>) new IoFutureListener<ConnectFuture>() { // from class: org.apache.mina.proxy.handlers.http.AbstractHttpLogicHandler.1.1
                    @Override // org.apache.mina.core.future.IoFutureListener
                    public void operationComplete(ConnectFuture connectFuture2) {
                        proxyIoSession.setReconnectionNeeded(false);
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        AbstractHttpLogicHandler.this.writeRequest0(nextFilter, httpProxyRequest);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeRequest0(IoFilter.NextFilter nextFilter, HttpProxyRequest httpProxyRequest) {
        try {
            String httpString = httpProxyRequest.toHttpString();
            IoBuffer ioBufferWrap = IoBuffer.wrap(httpString.getBytes(getProxyIoSession().getCharsetName()));
            LOGGER.l("   write:\n{}", httpString.replace("\r", "\\r").replace("\n", "\\n\n"));
            writeData(nextFilter, ioBufferWrap);
        } catch (UnsupportedEncodingException e7) {
            closeSession("Unable to send HTTP request: ", e7);
        }
    }

    protected HttpProxyResponse decodeResponse(String str) throws Exception {
        LOGGER.debug("  parseResponse()");
        String[] strArrSplit = str.split(HttpProxyConstants.CRLF);
        String[] strArrSplit2 = strArrSplit[0].trim().split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, 2);
        if (strArrSplit2.length < 2) {
            throw new Exception("Invalid response status line (" + strArrSplit2 + "). Response: " + str);
        }
        if (!strArrSplit2[1].matches("^\\d\\d\\d")) {
            throw new Exception("Invalid response code (" + strArrSplit2[1] + "). Response: " + str);
        }
        HashMap map = new HashMap();
        for (int i7 = 1; i7 < strArrSplit.length; i7++) {
            String[] strArrSplit3 = strArrSplit[i7].split(":\\s?", 2);
            StringUtilities.addValueToHeader(map, strArrSplit3[0], strArrSplit3[1], false);
        }
        return new HttpProxyResponse(strArrSplit2[0], strArrSplit2[1], map);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    public abstract void handleResponse(HttpProxyResponse httpProxyResponse);

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.apache.mina.proxy.ProxyAuthException] */
    @Override // org.apache.mina.proxy.ProxyLogicHandler
    public synchronized void messageReceived(IoFilter.NextFilter nextFilter, IoBuffer ioBuffer) {
        a aVar = LOGGER;
        aVar.debug(" messageReceived()");
        IoSession session = getSession();
        String str = DECODER;
        IoBufferDecoder ioBufferDecoder = (IoBufferDecoder) session.getAttribute(str);
        if (ioBufferDecoder == null) {
            ioBufferDecoder = new IoBufferDecoder(HTTP_DELIMITER);
            getSession().setAttribute(str, ioBufferDecoder);
        }
        try {
            if (this.parsedResponse == null) {
                IoBuffer ioBufferDecodeFully = ioBufferDecoder.decodeFully(ioBuffer);
                this.responseData = ioBufferDecodeFully;
                if (ioBufferDecodeFully == null) {
                    return;
                }
                String string = ioBufferDecodeFully.getString(getProxyIoSession().getCharset().newDecoder());
                this.entityBodyStartPosition = this.responseData.position();
                aVar.l("  response header received:\n{}", string.replace("\r", "\\r").replace("\n", "\\n\n"));
                HttpProxyResponse httpProxyResponseDecodeResponse = decodeResponse(string);
                this.parsedResponse = httpProxyResponseDecodeResponse;
                if (httpProxyResponseDecodeResponse.getStatusCode() != 200 && (this.parsedResponse.getStatusCode() < 300 || this.parsedResponse.getStatusCode() > 307)) {
                    String singleValuedHeader = StringUtilities.getSingleValuedHeader(this.parsedResponse.getHeaders(), HttpHeaders.CONTENT_LENGTH);
                    if (singleValuedHeader == null) {
                        this.contentLength = 0;
                    } else {
                        int i7 = Integer.parseInt(singleValuedHeader.trim());
                        this.contentLength = i7;
                        ioBufferDecoder.setContentLength(i7, true);
                    }
                }
                ioBuffer.position(0);
                setHandshakeComplete();
                return;
            }
            if (!this.hasChunkedData) {
                if (this.contentLength > 0) {
                    IoBuffer ioBufferDecodeFully2 = ioBufferDecoder.decodeFully(ioBuffer);
                    if (ioBufferDecodeFully2 == null) {
                        return;
                    }
                    this.responseData.setAutoExpand(true);
                    this.responseData.put(ioBufferDecodeFully2);
                    this.contentLength = 0;
                }
                if ("chunked".equalsIgnoreCase(StringUtilities.getSingleValuedHeader(this.parsedResponse.getHeaders(), HttpHeaders.TRANSFER_ENCODING))) {
                    aVar.debug("Retrieving additional http response chunks");
                    this.hasChunkedData = true;
                    this.waitingChunkedData = true;
                }
            }
            if (this.hasChunkedData) {
                while (this.waitingChunkedData) {
                    if (this.contentLength == 0) {
                        ioBufferDecoder.setDelimiter(CRLF_DELIMITER, false);
                        IoBuffer ioBufferDecodeFully3 = ioBufferDecoder.decodeFully(ioBuffer);
                        if (ioBufferDecodeFully3 == null) {
                            return;
                        }
                        String string2 = ioBufferDecodeFully3.getString(getProxyIoSession().getCharset().newDecoder());
                        int iIndexOf = string2.indexOf(59);
                        int iIntValue = Integer.decode("0x" + (iIndexOf >= 0 ? string2.substring(0, iIndexOf) : string2.substring(0, string2.length() - 2))).intValue();
                        this.contentLength = iIntValue;
                        if (iIntValue > 0) {
                            int i8 = iIntValue + 2;
                            this.contentLength = i8;
                            ioBufferDecoder.setContentLength(i8, true);
                        }
                    }
                    if (this.contentLength == 0) {
                        this.waitingChunkedData = false;
                        this.waitingFooters = true;
                        this.entityBodyLimitPosition = this.responseData.position();
                        break;
                    } else {
                        IoBuffer ioBufferDecodeFully4 = ioBufferDecoder.decodeFully(ioBuffer);
                        if (ioBufferDecodeFully4 == null) {
                            return;
                        }
                        this.contentLength = 0;
                        this.responseData.put(ioBufferDecodeFully4);
                        ioBuffer.position(ioBuffer.position());
                    }
                }
                while (this.waitingFooters) {
                    byte[] bArr = CRLF_DELIMITER;
                    ioBufferDecoder.setDelimiter(bArr, false);
                    IoBuffer ioBufferDecodeFully5 = ioBufferDecoder.decodeFully(ioBuffer);
                    if (ioBufferDecodeFully5 == null) {
                        return;
                    }
                    if (ioBufferDecodeFully5.remaining() == 2) {
                        this.waitingFooters = false;
                        break;
                    }
                    String[] strArrSplit = ioBufferDecodeFully5.getString(getProxyIoSession().getCharset().newDecoder()).split(":\\s?", 2);
                    StringUtilities.addValueToHeader(this.parsedResponse.getHeaders(), strArrSplit[0], strArrSplit[1], false);
                    this.responseData.put(ioBufferDecodeFully5);
                    this.responseData.put(bArr);
                }
            }
            this.responseData.flip();
            LOGGER.l("  end of response received:\n{}", this.responseData.getString(getProxyIoSession().getCharset().newDecoder()));
            this.responseData.position(this.entityBodyStartPosition);
            this.responseData.limit(this.entityBodyLimitPosition);
            this.parsedResponse.setBody(this.responseData.getString(getProxyIoSession().getCharset().newDecoder()));
            this.responseData.free();
            this.responseData = null;
            handleResponse(this.parsedResponse);
            this.parsedResponse = null;
            this.hasChunkedData = false;
            this.contentLength = -1;
            ioBufferDecoder.setDelimiter(HTTP_DELIMITER, true);
            if (!isHandshakeComplete()) {
                doHandshake(nextFilter);
            }
        } catch (Exception e7) {
            if (!(e7 instanceof ProxyAuthException)) {
                throw new ProxyAuthException("Handshake failed", e7);
            }
            throw ((ProxyAuthException) e7);
        }
    }

    public void writeRequest(IoFilter.NextFilter nextFilter, HttpProxyRequest httpProxyRequest) {
        if (getProxyIoSession().isReconnectionNeeded()) {
            reconnect(nextFilter, httpProxyRequest);
        } else {
            writeRequest0(nextFilter, httpProxyRequest);
        }
    }
}
