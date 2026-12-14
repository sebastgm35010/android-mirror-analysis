package io.grpc.okhttp;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.FrameWriter;
import io.grpc.okhttp.internal.framed.Header;
import io.grpc.okhttp.internal.framed.Settings;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.f;
import okio.i;

/* JADX INFO: loaded from: classes7.dex */
final class ExceptionHandlingFrameWriter implements FrameWriter {
    private static final Logger log = Logger.getLogger(OkHttpClientTransport.class.getName());
    private final OkHttpFrameLogger frameLogger;
    private final FrameWriter frameWriter;
    private final TransportExceptionHandler transportExceptionHandler;

    interface TransportExceptionHandler {
        void onException(Throwable th);
    }

    ExceptionHandlingFrameWriter(TransportExceptionHandler transportExceptionHandler, FrameWriter frameWriter) {
        this(transportExceptionHandler, frameWriter, new OkHttpFrameLogger(Level.FINE, (Class<?>) OkHttpClientTransport.class));
    }

    @VisibleForTesting
    static Level getLogLevel(Throwable th) {
        return th.getClass().equals(IOException.class) ? Level.FINE : Level.INFO;
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void ackSettings(Settings settings) {
        this.frameLogger.logSettingsAck(OkHttpFrameLogger.Direction.OUTBOUND);
        try {
            this.frameWriter.ackSettings(settings);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.frameWriter.close();
        } catch (IOException e7) {
            log.log(getLogLevel(e7), "Failed closing connection", (Throwable) e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void connectionPreface() {
        try {
            this.frameWriter.connectionPreface();
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void data(boolean z6, int i7, f fVar, int i8) {
        this.frameLogger.logData(OkHttpFrameLogger.Direction.OUTBOUND, i7, fVar.E(), i8, z6);
        try {
            this.frameWriter.data(z6, i7, fVar, i8);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void flush() {
        try {
            this.frameWriter.flush();
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void goAway(int i7, ErrorCode errorCode, byte[] bArr) {
        this.frameLogger.logGoAway(OkHttpFrameLogger.Direction.OUTBOUND, i7, errorCode, i.I(bArr));
        try {
            this.frameWriter.goAway(i7, errorCode, bArr);
            this.frameWriter.flush();
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void headers(int i7, List<Header> list) {
        this.frameLogger.logHeaders(OkHttpFrameLogger.Direction.OUTBOUND, i7, list, false);
        try {
            this.frameWriter.headers(i7, list);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public int maxDataLength() {
        return this.frameWriter.maxDataLength();
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void ping(boolean z6, int i7, int i8) {
        if (z6) {
            this.frameLogger.logPingAck(OkHttpFrameLogger.Direction.OUTBOUND, (4294967295L & ((long) i8)) | (((long) i7) << 32));
        } else {
            this.frameLogger.logPing(OkHttpFrameLogger.Direction.OUTBOUND, (4294967295L & ((long) i8)) | (((long) i7) << 32));
        }
        try {
            this.frameWriter.ping(z6, i7, i8);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void pushPromise(int i7, int i8, List<Header> list) {
        this.frameLogger.logPushPromise(OkHttpFrameLogger.Direction.OUTBOUND, i7, i8, list);
        try {
            this.frameWriter.pushPromise(i7, i8, list);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void rstStream(int i7, ErrorCode errorCode) {
        this.frameLogger.logRstStream(OkHttpFrameLogger.Direction.OUTBOUND, i7, errorCode);
        try {
            this.frameWriter.rstStream(i7, errorCode);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void settings(Settings settings) {
        this.frameLogger.logSettings(OkHttpFrameLogger.Direction.OUTBOUND, settings);
        try {
            this.frameWriter.settings(settings);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void synReply(boolean z6, int i7, List<Header> list) {
        try {
            this.frameWriter.synReply(z6, i7, list);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void synStream(boolean z6, boolean z7, int i7, int i8, List<Header> list) {
        try {
            this.frameWriter.synStream(z6, z7, i7, i8, list);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @Override // io.grpc.okhttp.internal.framed.FrameWriter
    public void windowUpdate(int i7, long j7) {
        this.frameLogger.logWindowsUpdate(OkHttpFrameLogger.Direction.OUTBOUND, i7, j7);
        try {
            this.frameWriter.windowUpdate(i7, j7);
        } catch (IOException e7) {
            this.transportExceptionHandler.onException(e7);
        }
    }

    @VisibleForTesting
    ExceptionHandlingFrameWriter(TransportExceptionHandler transportExceptionHandler, FrameWriter frameWriter, OkHttpFrameLogger okHttpFrameLogger) {
        this.transportExceptionHandler = (TransportExceptionHandler) Preconditions.checkNotNull(transportExceptionHandler, "transportExceptionHandler");
        this.frameWriter = (FrameWriter) Preconditions.checkNotNull(frameWriter, "frameWriter");
        this.frameLogger = (OkHttpFrameLogger) Preconditions.checkNotNull(okHttpFrameLogger, "frameLogger");
    }
}
