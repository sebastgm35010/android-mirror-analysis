package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import io.grpc.internal.SerializingExecutor;
import j0.b;
import j0.c;
import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import okio.b0;
import okio.e0;
import okio.f;

/* JADX INFO: loaded from: classes7.dex */
final class AsyncSink implements b0 {
    private final SerializingExecutor serializingExecutor;

    @Nullable
    private b0 sink;

    @Nullable
    private Socket socket;
    private final ExceptionHandlingFrameWriter.TransportExceptionHandler transportExceptionHandler;
    private final Object lock = new Object();
    private final f buffer = new f();

    @GuardedBy("lock")
    private boolean writeEnqueued = false;

    @GuardedBy("lock")
    private boolean flushEnqueued = false;
    private boolean closed = false;

    private abstract class WriteRunnable implements Runnable {
        private WriteRunnable() {
        }

        public abstract void doRun() throws IOException;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (AsyncSink.this.sink == null) {
                    throw new IOException("Unable to perform write due to unavailable sink.");
                }
                doRun();
            } catch (Exception e7) {
                AsyncSink.this.transportExceptionHandler.onException(e7);
            }
        }
    }

    private AsyncSink(SerializingExecutor serializingExecutor, ExceptionHandlingFrameWriter.TransportExceptionHandler transportExceptionHandler) {
        this.serializingExecutor = (SerializingExecutor) Preconditions.checkNotNull(serializingExecutor, "executor");
        this.transportExceptionHandler = (ExceptionHandlingFrameWriter.TransportExceptionHandler) Preconditions.checkNotNull(transportExceptionHandler, "exceptionHandler");
    }

    static AsyncSink sink(SerializingExecutor serializingExecutor, ExceptionHandlingFrameWriter.TransportExceptionHandler transportExceptionHandler) {
        return new AsyncSink(serializingExecutor, transportExceptionHandler);
    }

    void becomeConnected(b0 b0Var, Socket socket) {
        Preconditions.checkState(this.sink == null, "AsyncSink's becomeConnected should only be called once.");
        this.sink = (b0) Preconditions.checkNotNull(b0Var, "sink");
        this.socket = (Socket) Preconditions.checkNotNull(socket, "socket");
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.serializingExecutor.execute(new Runnable() { // from class: io.grpc.okhttp.AsyncSink.3
            @Override // java.lang.Runnable
            public void run() {
                AsyncSink.this.buffer.close();
                try {
                    if (AsyncSink.this.sink != null) {
                        AsyncSink.this.sink.close();
                    }
                } catch (IOException e7) {
                    AsyncSink.this.transportExceptionHandler.onException(e7);
                }
                try {
                    if (AsyncSink.this.socket != null) {
                        AsyncSink.this.socket.close();
                    }
                } catch (IOException e8) {
                    AsyncSink.this.transportExceptionHandler.onException(e8);
                }
            }
        });
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() throws IOException {
        if (this.closed) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        c.g("AsyncSink.flush");
        try {
            synchronized (this.lock) {
                if (this.flushEnqueued) {
                    c.i("AsyncSink.flush");
                    return;
                }
                this.flushEnqueued = true;
                this.serializingExecutor.execute(new WriteRunnable() { // from class: io.grpc.okhttp.AsyncSink.2
                    final b link = c.f();

                    @Override // io.grpc.okhttp.AsyncSink.WriteRunnable
                    public void doRun() throws IOException {
                        c.g("WriteRunnable.runFlush");
                        c.e(this.link);
                        f fVar = new f();
                        try {
                            synchronized (AsyncSink.this.lock) {
                                fVar.write(AsyncSink.this.buffer, AsyncSink.this.buffer.g0());
                                AsyncSink.this.flushEnqueued = false;
                            }
                            AsyncSink.this.sink.write(fVar, fVar.g0());
                            AsyncSink.this.sink.flush();
                            c.i("WriteRunnable.runFlush");
                        } catch (Throwable th) {
                            c.i("WriteRunnable.runFlush");
                            throw th;
                        }
                    }
                });
                c.i("AsyncSink.flush");
            }
        } catch (Throwable th) {
            c.i("AsyncSink.flush");
            throw th;
        }
    }

    @Override // okio.b0
    public e0 timeout() {
        return e0.NONE;
    }

    @Override // okio.b0
    public void write(f fVar, long j7) throws IOException {
        Preconditions.checkNotNull(fVar, "source");
        if (this.closed) {
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
        c.g("AsyncSink.write");
        try {
            synchronized (this.lock) {
                this.buffer.write(fVar, j7);
                if (!this.writeEnqueued && !this.flushEnqueued && this.buffer.m() > 0) {
                    this.writeEnqueued = true;
                    this.serializingExecutor.execute(new WriteRunnable() { // from class: io.grpc.okhttp.AsyncSink.1
                        final b link = c.f();

                        @Override // io.grpc.okhttp.AsyncSink.WriteRunnable
                        public void doRun() throws IOException {
                            c.g("WriteRunnable.runWrite");
                            c.e(this.link);
                            f fVar2 = new f();
                            try {
                                synchronized (AsyncSink.this.lock) {
                                    fVar2.write(AsyncSink.this.buffer, AsyncSink.this.buffer.m());
                                    AsyncSink.this.writeEnqueued = false;
                                }
                                AsyncSink.this.sink.write(fVar2, fVar2.g0());
                                c.i("WriteRunnable.runWrite");
                            } catch (Throwable th) {
                                c.i("WriteRunnable.runWrite");
                                throw th;
                            }
                        }
                    });
                    c.i("AsyncSink.write");
                    return;
                }
                c.i("AsyncSink.write");
            }
        } catch (Throwable th) {
            c.i("AsyncSink.write");
            throw th;
        }
    }
}
