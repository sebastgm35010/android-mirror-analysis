package com.squareup.okhttp.internal.http;

import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.squareup.okhttp.internal.Util;
import java.io.IOException;
import java.net.ProtocolException;
import okio.b0;
import okio.e0;
import okio.f;

/* JADX INFO: loaded from: classes7.dex */
public final class RetryableSink implements b0 {
    private boolean closed;
    private final f content;
    private final int limit;

    public RetryableSink(int i7) {
        this.content = new f();
        this.limit = i7;
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        if (this.content.g0() >= this.limit) {
            return;
        }
        throw new ProtocolException("content-length promised " + this.limit + " bytes, but received " + this.content.g0());
    }

    public long contentLength() throws IOException {
        return this.content.g0();
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // okio.b0
    public e0 timeout() {
        return e0.NONE;
    }

    @Override // okio.b0
    public void write(f fVar, long j7) throws IOException {
        if (this.closed) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        Util.checkOffsetAndCount(fVar.g0(), 0L, j7);
        if (this.limit == -1 || this.content.g0() <= ((long) this.limit) - j7) {
            this.content.write(fVar, j7);
            return;
        }
        throw new ProtocolException("exceeded content-length limit of " + this.limit + " bytes");
    }

    public void writeToSocket(b0 b0Var) throws IOException {
        f fVar = new f();
        f fVar2 = this.content;
        fVar2.p(fVar, 0L, fVar2.g0());
        b0Var.write(fVar, fVar.g0());
    }

    public RetryableSink() {
        this(-1);
    }
}
