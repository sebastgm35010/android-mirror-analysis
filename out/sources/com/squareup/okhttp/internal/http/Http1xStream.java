package com.squareup.okhttp.internal.http;

import com.google.common.net.HttpHeaders;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.io.RealConnection;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.b0;
import okio.d0;
import okio.e0;
import okio.f;
import okio.g;
import okio.h;
import okio.m;
import okio.q;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Http1xStream implements HttpStream {
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;
    private HttpEngine httpEngine;
    private final g sink;
    private final h source;
    private int state = 0;
    private final StreamAllocation streamAllocation;

    private abstract class AbstractSource implements d0 {
        protected boolean closed;
        protected final m timeout;

        private AbstractSource() {
            this.timeout = new m(Http1xStream.this.source.getTimeout());
        }

        @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public abstract /* synthetic */ void close() throws IOException;

        protected final void endOfInput() throws IOException {
            if (Http1xStream.this.state != 5) {
                throw new IllegalStateException("state: " + Http1xStream.this.state);
            }
            Http1xStream.this.detachTimeout(this.timeout);
            Http1xStream.this.state = 6;
            if (Http1xStream.this.streamAllocation != null) {
                Http1xStream.this.streamAllocation.streamFinished(Http1xStream.this);
            }
        }

        @Override // okio.d0
        public abstract /* synthetic */ long read(@NotNull f fVar, long j7) throws IOException;

        @Override // okio.d0
        /* JADX INFO: renamed from: timeout */
        public e0 getTimeout() {
            return this.timeout;
        }

        protected final void unexpectedEndOfInput() {
            if (Http1xStream.this.state == 6) {
                return;
            }
            Http1xStream.this.state = 6;
            if (Http1xStream.this.streamAllocation != null) {
                Http1xStream.this.streamAllocation.noNewStreams();
                Http1xStream.this.streamAllocation.streamFinished(Http1xStream.this);
            }
        }
    }

    private final class ChunkedSink implements b0 {
        private boolean closed;
        private final m timeout;

        private ChunkedSink() {
            this.timeout = new m(Http1xStream.this.sink.timeout());
        }

        @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Http1xStream.this.sink.V("0\r\n\r\n");
            Http1xStream.this.detachTimeout(this.timeout);
            Http1xStream.this.state = 3;
        }

        @Override // okio.b0, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.closed) {
                return;
            }
            Http1xStream.this.sink.flush();
        }

        @Override // okio.b0
        public e0 timeout() {
            return this.timeout;
        }

        @Override // okio.b0
        public void write(f fVar, long j7) throws IOException {
            if (this.closed) {
                throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (j7 == 0) {
                return;
            }
            Http1xStream.this.sink.J(j7);
            Http1xStream.this.sink.V(HttpProxyConstants.CRLF);
            Http1xStream.this.sink.write(fVar, j7);
            Http1xStream.this.sink.V(HttpProxyConstants.CRLF);
        }
    }

    private class ChunkedSource extends AbstractSource {
        private static final long NO_CHUNK_YET = -1;
        private long bytesRemainingInChunk;
        private boolean hasMoreChunks;
        private final HttpEngine httpEngine;

        ChunkedSource(HttpEngine httpEngine) throws IOException {
            super();
            this.bytesRemainingInChunk = -1L;
            this.hasMoreChunks = true;
            this.httpEngine = httpEngine;
        }

        private void readChunkSize() throws IOException {
            if (this.bytesRemainingInChunk != -1) {
                Http1xStream.this.source.X();
            }
            try {
                this.bytesRemainingInChunk = Http1xStream.this.source.Q();
                String strTrim = Http1xStream.this.source.X().trim();
                if (this.bytesRemainingInChunk < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + strTrim + "\"");
                }
                if (this.bytesRemainingInChunk == 0) {
                    this.hasMoreChunks = false;
                    this.httpEngine.receiveHeaders(Http1xStream.this.readHeaders());
                    endOfInput();
                }
            } catch (NumberFormatException e7) {
                throw new ProtocolException(e7.getMessage());
            }
        }

        @Override // com.squareup.okhttp.internal.http.Http1xStream.AbstractSource, okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            if (this.hasMoreChunks && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                unexpectedEndOfInput();
            }
            this.closed = true;
        }

        @Override // com.squareup.okhttp.internal.http.Http1xStream.AbstractSource, okio.d0
        public long read(f fVar, long j7) throws IOException {
            if (j7 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j7);
            }
            if (this.closed) {
                throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (!this.hasMoreChunks) {
                return -1L;
            }
            long j8 = this.bytesRemainingInChunk;
            if (j8 == 0 || j8 == -1) {
                readChunkSize();
                if (!this.hasMoreChunks) {
                    return -1L;
                }
            }
            long j9 = Http1xStream.this.source.read(fVar, Math.min(j7, this.bytesRemainingInChunk));
            if (j9 != -1) {
                this.bytesRemainingInChunk -= j9;
                return j9;
            }
            unexpectedEndOfInput();
            throw new ProtocolException("unexpected end of stream");
        }
    }

    private final class FixedLengthSink implements b0 {
        private long bytesRemaining;
        private boolean closed;
        private final m timeout;

        @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            if (this.bytesRemaining > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            Http1xStream.this.detachTimeout(this.timeout);
            Http1xStream.this.state = 3;
        }

        @Override // okio.b0, java.io.Flushable
        public void flush() throws IOException {
            if (this.closed) {
                return;
            }
            Http1xStream.this.sink.flush();
        }

        @Override // okio.b0
        public e0 timeout() {
            return this.timeout;
        }

        @Override // okio.b0
        public void write(f fVar, long j7) throws IOException {
            if (this.closed) {
                throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            Util.checkOffsetAndCount(fVar.g0(), 0L, j7);
            if (j7 <= this.bytesRemaining) {
                Http1xStream.this.sink.write(fVar, j7);
                this.bytesRemaining -= j7;
                return;
            }
            throw new ProtocolException("expected " + this.bytesRemaining + " bytes but received " + j7);
        }

        private FixedLengthSink(long j7) {
            this.timeout = new m(Http1xStream.this.sink.timeout());
            this.bytesRemaining = j7;
        }
    }

    private class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;

        public FixedLengthSource(long j7) throws IOException {
            super();
            this.bytesRemaining = j7;
            if (j7 == 0) {
                endOfInput();
            }
        }

        @Override // com.squareup.okhttp.internal.http.Http1xStream.AbstractSource, okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            if (this.bytesRemaining != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                unexpectedEndOfInput();
            }
            this.closed = true;
        }

        @Override // com.squareup.okhttp.internal.http.Http1xStream.AbstractSource, okio.d0
        public long read(f fVar, long j7) throws IOException {
            if (j7 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j7);
            }
            if (this.closed) {
                throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (this.bytesRemaining == 0) {
                return -1L;
            }
            long j8 = Http1xStream.this.source.read(fVar, Math.min(this.bytesRemaining, j7));
            if (j8 == -1) {
                unexpectedEndOfInput();
                throw new ProtocolException("unexpected end of stream");
            }
            long j9 = this.bytesRemaining - j8;
            this.bytesRemaining = j9;
            if (j9 == 0) {
                endOfInput();
            }
            return j8;
        }
    }

    private class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;

        private UnknownLengthSource() {
            super();
        }

        @Override // com.squareup.okhttp.internal.http.Http1xStream.AbstractSource, okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            if (!this.inputExhausted) {
                unexpectedEndOfInput();
            }
            this.closed = true;
        }

        @Override // com.squareup.okhttp.internal.http.Http1xStream.AbstractSource, okio.d0
        public long read(f fVar, long j7) throws IOException {
            if (j7 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j7);
            }
            if (this.closed) {
                throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (this.inputExhausted) {
                return -1L;
            }
            long j8 = Http1xStream.this.source.read(fVar, j7);
            if (j8 != -1) {
                return j8;
            }
            this.inputExhausted = true;
            endOfInput();
            return -1L;
        }
    }

    public Http1xStream(StreamAllocation streamAllocation, h hVar, g gVar) {
        this.streamAllocation = streamAllocation;
        this.source = hVar;
        this.sink = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void detachTimeout(m mVar) {
        e0 e0VarA = mVar.a();
        mVar.b(e0.NONE);
        e0VarA.clearDeadline();
        e0VarA.clearTimeout();
    }

    private d0 getTransferStream(Response response) throws IOException {
        if (!HttpEngine.hasBody(response)) {
            return newFixedLengthSource(0L);
        }
        if ("chunked".equalsIgnoreCase(response.header(HttpHeaders.TRANSFER_ENCODING))) {
            return newChunkedSource(this.httpEngine);
        }
        long jContentLength = OkHeaders.contentLength(response);
        return jContentLength != -1 ? newFixedLengthSource(jContentLength) : newUnknownLengthSource();
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void cancel() {
        RealConnection realConnectionConnection = this.streamAllocation.connection();
        if (realConnectionConnection != null) {
            realConnectionConnection.cancel();
        }
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public b0 createRequestBody(Request request, long j7) throws IOException {
        if ("chunked".equalsIgnoreCase(request.header(HttpHeaders.TRANSFER_ENCODING))) {
            return newChunkedSink();
        }
        if (j7 != -1) {
            return newFixedLengthSink(j7);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void finishRequest() throws IOException {
        this.sink.flush();
    }

    public boolean isClosed() {
        return this.state == 6;
    }

    public b0 newChunkedSink() {
        if (this.state == 1) {
            this.state = 2;
            return new ChunkedSink();
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public d0 newChunkedSource(HttpEngine httpEngine) throws IOException {
        if (this.state == 4) {
            this.state = 5;
            return new ChunkedSource(httpEngine);
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public b0 newFixedLengthSink(long j7) {
        if (this.state == 1) {
            this.state = 2;
            return new FixedLengthSink(j7);
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public d0 newFixedLengthSource(long j7) throws IOException {
        if (this.state == 4) {
            this.state = 5;
            return new FixedLengthSource(j7);
        }
        throw new IllegalStateException("state: " + this.state);
    }

    public d0 newUnknownLengthSource() throws IOException {
        if (this.state != 4) {
            throw new IllegalStateException("state: " + this.state);
        }
        StreamAllocation streamAllocation = this.streamAllocation;
        if (streamAllocation == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.state = 5;
        streamAllocation.noNewStreams();
        return new UnknownLengthSource();
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public ResponseBody openResponseBody(Response response) throws IOException {
        return new RealResponseBody(response.headers(), q.d(getTransferStream(response)));
    }

    public Headers readHeaders() throws IOException {
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String strX = this.source.X();
            if (strX.length() == 0) {
                return builder.build();
            }
            Internal.instance.addLenient(builder, strX);
        }
    }

    public Response.Builder readResponse() throws IOException {
        StatusLine statusLine;
        Response.Builder builderHeaders;
        int i7 = this.state;
        if (i7 != 1 && i7 != 3) {
            throw new IllegalStateException("state: " + this.state);
        }
        do {
            try {
                statusLine = StatusLine.parse(this.source.X());
                builderHeaders = new Response.Builder().protocol(statusLine.protocol).code(statusLine.code).message(statusLine.message).headers(readHeaders());
            } catch (EOFException e7) {
                IOException iOException = new IOException("unexpected end of stream on " + this.streamAllocation);
                iOException.initCause(e7);
                throw iOException;
            }
        } while (statusLine.code == 100);
        this.state = 4;
        return builderHeaders;
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public Response.Builder readResponseHeaders() throws IOException {
        return readResponse();
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void setHttpEngine(HttpEngine httpEngine) {
        this.httpEngine = httpEngine;
    }

    public void writeRequest(Headers headers, String str) throws IOException {
        if (this.state != 0) {
            throw new IllegalStateException("state: " + this.state);
        }
        this.sink.V(str).V(HttpProxyConstants.CRLF);
        int size = headers.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.sink.V(headers.name(i7)).V(": ").V(headers.value(i7)).V(HttpProxyConstants.CRLF);
        }
        this.sink.V(HttpProxyConstants.CRLF);
        this.state = 1;
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void writeRequestBody(RetryableSink retryableSink) throws IOException {
        if (this.state == 1) {
            this.state = 3;
            retryableSink.writeToSocket(this.sink);
        } else {
            throw new IllegalStateException("state: " + this.state);
        }
    }

    @Override // com.squareup.okhttp.internal.http.HttpStream
    public void writeRequestHeaders(Request request) throws IOException {
        this.httpEngine.writingRequestHeaders();
        writeRequest(request.headers(), RequestLine.get(request, this.httpEngine.getConnection().getRoute().getProxy().type()));
    }
}
