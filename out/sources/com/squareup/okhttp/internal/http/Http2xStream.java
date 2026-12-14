package com.squareup.okhttp.internal.http;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.framed.ErrorCode;
import com.squareup.okhttp.internal.framed.FramedConnection;
import com.squareup.okhttp.internal.framed.FramedStream;
import com.squareup.okhttp.internal.framed.Header;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okio.b0;
import okio.d0;
import okio.e0;
import okio.i;
import okio.l;
import okio.q;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class Http2xStream implements HttpStream {
    private static final i CONNECTION;
    private static final i ENCODING;
    private static final i HOST;
    private static final List<i> HTTP_2_SKIPPED_REQUEST_HEADERS;
    private static final List<i> HTTP_2_SKIPPED_RESPONSE_HEADERS;
    private static final i KEEP_ALIVE;
    private static final i PROXY_CONNECTION;
    private static final List<i> SPDY_3_SKIPPED_REQUEST_HEADERS;
    private static final List<i> SPDY_3_SKIPPED_RESPONSE_HEADERS;
    private static final i TE;
    private static final i TRANSFER_ENCODING;
    private static final i UPGRADE;
    private final FramedConnection framedConnection;
    private HttpEngine httpEngine;
    private FramedStream stream;
    private final StreamAllocation streamAllocation;

    class StreamFinishingSource extends l {
        public StreamFinishingSource(d0 d0Var) {
            super(d0Var);
        }

        @Override // okio.l, okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Http2xStream.this.streamAllocation.streamFinished(Http2xStream.this);
            super.close();
        }
    }

    static {
        i iVarK = i.k("connection");
        CONNECTION = iVarK;
        i iVarK2 = i.k("host");
        HOST = iVarK2;
        i iVarK3 = i.k("keep-alive");
        KEEP_ALIVE = iVarK3;
        i iVarK4 = i.k("proxy-connection");
        PROXY_CONNECTION = iVarK4;
        i iVarK5 = i.k("transfer-encoding");
        TRANSFER_ENCODING = iVarK5;
        i iVarK6 = i.k("te");
        TE = iVarK6;
        i iVarK7 = i.k("encoding");
        ENCODING = iVarK7;
        i iVarK8 = i.k("upgrade");
        UPGRADE = iVarK8;
        i iVar = Header.TARGET_METHOD;
        i iVar2 = Header.TARGET_PATH;
        i iVar3 = Header.TARGET_SCHEME;
        i iVar4 = Header.TARGET_AUTHORITY;
        i iVar5 = Header.TARGET_HOST;
        i iVar6 = Header.VERSION;
        SPDY_3_SKIPPED_REQUEST_HEADERS = Util.immutableList(iVarK, iVarK2, iVarK3, iVarK4, iVarK5, iVar, iVar2, iVar3, iVar4, iVar5, iVar6);
        SPDY_3_SKIPPED_RESPONSE_HEADERS = Util.immutableList(iVarK, iVarK2, iVarK3, iVarK4, iVarK5);
        HTTP_2_SKIPPED_REQUEST_HEADERS = Util.immutableList(iVarK, iVarK2, iVarK3, iVarK4, iVarK6, iVarK5, iVarK7, iVarK8, iVar, iVar2, iVar3, iVar4, iVar5, iVar6);
        HTTP_2_SKIPPED_RESPONSE_HEADERS = Util.immutableList(iVarK, iVarK2, iVarK3, iVarK4, iVarK6, iVarK5, iVarK7, iVarK8);
    }

    public Http2xStream(StreamAllocation streamAllocation, FramedConnection framedConnection) {
        this.streamAllocation = streamAllocation;
        this.framedConnection = framedConnection;
    }

    public static List<Header> http2HeadersList(Request request) {
        Headers headers = request.headers();
        ArrayList arrayList = new ArrayList(headers.size() + 4);
        arrayList.add(new Header(Header.TARGET_METHOD, request.method()));
        arrayList.add(new Header(Header.TARGET_PATH, RequestLine.requestPath(request.httpUrl())));
        arrayList.add(new Header(Header.TARGET_AUTHORITY, Util.hostHeader(request.httpUrl())));
        arrayList.add(new Header(Header.TARGET_SCHEME, request.httpUrl().scheme()));
        int size = headers.size();
        for (int i7 = 0; i7 < size; i7++) {
            i iVarK = i.k(headers.name(i7).toLowerCase(Locale.US));
            if (!HTTP_2_SKIPPED_REQUEST_HEADERS.contains(iVarK)) {
                arrayList.add(new Header(iVarK, headers.value(i7)));
            }
        }
        return arrayList;
    }

    private static String joinOnNull(String str, String str2) {
        return str + (char) 0 + str2;
    }

    public static Response.Builder readHttp2HeadersList(List<Header> list) throws IOException {
        Headers.Builder builder = new Headers.Builder();
        int size = list.size();
        String str = null;
        for (int i7 = 0; i7 < size; i7++) {
            i iVar = list.get(i7).name;
            String strU = list.get(i7).value.U();
            if (iVar.equals(Header.RESPONSE_STATUS)) {
                str = strU;
            } else if (!HTTP_2_SKIPPED_RESPONSE_HEADERS.contains(iVar)) {
                builder.add(iVar.U(), strU);
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        StatusLine statusLine = StatusLine.parse("HTTP/1.1 " + str);
        return new Response.Builder().protocol(Protocol.HTTP_2).code(statusLine.code).message(statusLine.message).headers(builder.build());
    }

    public static Response.Builder readSpdy3HeadersList(List<Header> list) throws IOException {
        Headers.Builder builder = new Headers.Builder();
        int size = list.size();
        String str = null;
        String str2 = HttpProxyConstants.HTTP_1_1;
        for (int i7 = 0; i7 < size; i7++) {
            i iVar = list.get(i7).name;
            String strU = list.get(i7).value.U();
            int i8 = 0;
            while (i8 < strU.length()) {
                int iIndexOf = strU.indexOf(0, i8);
                if (iIndexOf == -1) {
                    iIndexOf = strU.length();
                }
                String strSubstring = strU.substring(i8, iIndexOf);
                if (iVar.equals(Header.RESPONSE_STATUS)) {
                    str = strSubstring;
                } else if (iVar.equals(Header.VERSION)) {
                    str2 = strSubstring;
                } else if (!SPDY_3_SKIPPED_RESPONSE_HEADERS.contains(iVar)) {
                    builder.add(iVar.U(), strSubstring);
                }
                i8 = iIndexOf + 1;
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        StatusLine statusLine = StatusLine.parse(str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
        return new Response.Builder().protocol(Protocol.SPDY_3).code(statusLine.code).message(statusLine.message).headers(builder.build());
    }

    public static List<Header> spdy3HeadersList(Request request) {
        Headers headers = request.headers();
        ArrayList arrayList = new ArrayList(headers.size() + 5);
        arrayList.add(new Header(Header.TARGET_METHOD, request.method()));
        arrayList.add(new Header(Header.TARGET_PATH, RequestLine.requestPath(request.httpUrl())));
        arrayList.add(new Header(Header.VERSION, HttpProxyConstants.HTTP_1_1));
        arrayList.add(new Header(Header.TARGET_HOST, Util.hostHeader(request.httpUrl())));
        arrayList.add(new Header(Header.TARGET_SCHEME, request.httpUrl().scheme()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = headers.size();
        for (int i7 = 0; i7 < size; i7++) {
            i iVarK = i.k(headers.name(i7).toLowerCase(Locale.US));
            if (!SPDY_3_SKIPPED_REQUEST_HEADERS.contains(iVarK)) {
                String strValue = headers.value(i7);
                if (linkedHashSet.add(iVarK)) {
                    arrayList.add(new Header(iVarK, strValue));
                } else {
                    for (int i8 = 0; i8 < arrayList.size(); i8++) {
                        if (((Header) arrayList.get(i8)).name.equals(iVarK)) {
                            arrayList.set(i8, new Header(iVarK, joinOnNull(((Header) arrayList.get(i8)).value.U(), strValue)));
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void cancel() {
        FramedStream framedStream = this.stream;
        if (framedStream != null) {
            framedStream.closeLater(ErrorCode.CANCEL);
        }
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public b0 createRequestBody(Request request, long j7) throws IOException {
        return this.stream.getSink();
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void finishRequest() throws IOException {
        this.stream.getSink().close();
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public ResponseBody openResponseBody(Response response) throws IOException {
        return new RealResponseBody(response.headers(), q.d(new StreamFinishingSource(this.stream.getSource())));
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public Response.Builder readResponseHeaders() throws IOException {
        return this.framedConnection.getProtocol() == Protocol.HTTP_2 ? readHttp2HeadersList(this.stream.getResponseHeaders()) : readSpdy3HeadersList(this.stream.getResponseHeaders());
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void setHttpEngine(HttpEngine httpEngine) {
        this.httpEngine = httpEngine;
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void writeRequestBody(RetryableSink retryableSink) throws IOException {
        retryableSink.writeToSocket(this.stream.getSink());
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void writeRequestHeaders(Request request) throws IOException {
        if (this.stream != null) {
            return;
        }
        this.httpEngine.writingRequestHeaders();
        FramedStream framedStreamNewStream = this.framedConnection.newStream(this.framedConnection.getProtocol() == Protocol.HTTP_2 ? http2HeadersList(request) : spdy3HeadersList(request), this.httpEngine.permitsRequestBody(request), true);
        this.stream = framedStreamNewStream;
        e0 timeout = framedStreamNewStream.readTimeout();
        long readTimeout = this.httpEngine.client.getReadTimeout();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.timeout(readTimeout, timeUnit);
        this.stream.writeTimeout().timeout(this.httpEngine.client.getWriteTimeout(), timeUnit);
    }
}
