package io.grpc.okhttp;

import androidx.core.app.NotificationCompat;
import com.google.common.base.Preconditions;
import io.grpc.okhttp.internal.framed.FrameWriter;
import java.io.IOException;
import javax.annotation.Nullable;
import okio.f;

/* JADX INFO: loaded from: classes7.dex */
class OutboundFlowController {
    private final FrameWriter frameWriter;
    private final OkHttpClientTransport transport;
    private int initialWindowSize = 65535;
    private final OutboundFlowState connectionState = new OutboundFlowState(0, 65535);

    private static final class WriteStatus {
        int numWrites;

        private WriteStatus() {
        }

        boolean hasWritten() {
            return this.numWrites > 0;
        }

        void incrementNumWrites() {
            this.numWrites++;
        }
    }

    OutboundFlowController(OkHttpClientTransport okHttpClientTransport, FrameWriter frameWriter) {
        this.transport = (OkHttpClientTransport) Preconditions.checkNotNull(okHttpClientTransport, NotificationCompat.CATEGORY_TRANSPORT);
        this.frameWriter = (FrameWriter) Preconditions.checkNotNull(frameWriter, "frameWriter");
    }

    private OutboundFlowState state(OkHttpClientStream okHttpClientStream) {
        OutboundFlowState outboundFlowState = (OutboundFlowState) okHttpClientStream.getOutboundFlowState();
        if (outboundFlowState != null) {
            return outboundFlowState;
        }
        OutboundFlowState outboundFlowState2 = new OutboundFlowState(this, okHttpClientStream, this.initialWindowSize);
        okHttpClientStream.setOutboundFlowState(outboundFlowState2);
        return outboundFlowState2;
    }

    void data(boolean z6, int i7, f fVar, boolean z7) {
        Preconditions.checkNotNull(fVar, "source");
        OkHttpClientStream stream = this.transport.getStream(i7);
        if (stream == null) {
            return;
        }
        OutboundFlowState outboundFlowStateState = state(stream);
        int iWritableWindow = outboundFlowStateState.writableWindow();
        boolean zHasPendingData = outboundFlowStateState.hasPendingData();
        int iG0 = (int) fVar.g0();
        if (zHasPendingData || iWritableWindow < iG0) {
            if (!zHasPendingData && iWritableWindow > 0) {
                outboundFlowStateState.write(fVar, iWritableWindow, false);
            }
            outboundFlowStateState.enqueue(fVar, (int) fVar.g0(), z6);
        } else {
            outboundFlowStateState.write(fVar, iG0, z6);
        }
        if (z7) {
            flush();
        }
    }

    void flush() {
        try {
            this.frameWriter.flush();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    boolean initialOutboundWindowSize(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Invalid initial window size: " + i7);
        }
        int i8 = i7 - this.initialWindowSize;
        this.initialWindowSize = i7;
        for (OkHttpClientStream okHttpClientStream : this.transport.getActiveStreams()) {
            OutboundFlowState outboundFlowState = (OutboundFlowState) okHttpClientStream.getOutboundFlowState();
            if (outboundFlowState == null) {
                okHttpClientStream.setOutboundFlowState(new OutboundFlowState(this, okHttpClientStream, this.initialWindowSize));
            } else {
                outboundFlowState.incrementStreamWindow(i8);
            }
        }
        return i8 > 0;
    }

    int windowUpdate(@Nullable OkHttpClientStream okHttpClientStream, int i7) {
        if (okHttpClientStream == null) {
            int iIncrementStreamWindow = this.connectionState.incrementStreamWindow(i7);
            writeStreams();
            return iIncrementStreamWindow;
        }
        OutboundFlowState outboundFlowStateState = state(okHttpClientStream);
        int iIncrementStreamWindow2 = outboundFlowStateState.incrementStreamWindow(i7);
        WriteStatus writeStatus = new WriteStatus();
        outboundFlowStateState.writeBytes(outboundFlowStateState.writableWindow(), writeStatus);
        if (writeStatus.hasWritten()) {
            flush();
        }
        return iIncrementStreamWindow2;
    }

    void writeStreams() {
        int i7;
        OkHttpClientStream[] activeStreams = this.transport.getActiveStreams();
        int iWindow = this.connectionState.window();
        int length = activeStreams.length;
        while (true) {
            i7 = 0;
            if (length <= 0 || iWindow <= 0) {
                break;
            }
            int iCeil = (int) Math.ceil(iWindow / length);
            for (int i8 = 0; i8 < length && iWindow > 0; i8++) {
                OkHttpClientStream okHttpClientStream = activeStreams[i8];
                OutboundFlowState outboundFlowStateState = state(okHttpClientStream);
                int iMin = Math.min(iWindow, Math.min(outboundFlowStateState.unallocatedBytes(), iCeil));
                if (iMin > 0) {
                    outboundFlowStateState.allocateBytes(iMin);
                    iWindow -= iMin;
                }
                if (outboundFlowStateState.unallocatedBytes() > 0) {
                    activeStreams[i7] = okHttpClientStream;
                    i7++;
                }
            }
            length = i7;
        }
        WriteStatus writeStatus = new WriteStatus();
        OkHttpClientStream[] activeStreams2 = this.transport.getActiveStreams();
        int length2 = activeStreams2.length;
        while (i7 < length2) {
            OutboundFlowState outboundFlowStateState2 = state(activeStreams2[i7]);
            outboundFlowStateState2.writeBytes(outboundFlowStateState2.allocatedBytes(), writeStatus);
            outboundFlowStateState2.clearAllocatedBytes();
            i7++;
        }
        if (writeStatus.hasWritten()) {
            flush();
        }
    }

    private final class OutboundFlowState {
        int allocatedBytes;
        boolean pendingBufferHasEndOfStream;
        final f pendingWriteBuffer;
        OkHttpClientStream stream;
        final int streamId;
        int window;

        OutboundFlowState(int i7, int i8) {
            this.pendingBufferHasEndOfStream = false;
            this.streamId = i7;
            this.window = i8;
            this.pendingWriteBuffer = new f();
        }

        void allocateBytes(int i7) {
            this.allocatedBytes += i7;
        }

        int allocatedBytes() {
            return this.allocatedBytes;
        }

        void clearAllocatedBytes() {
            this.allocatedBytes = 0;
        }

        void enqueue(f fVar, int i7, boolean z6) {
            this.pendingWriteBuffer.write(fVar, i7);
            this.pendingBufferHasEndOfStream |= z6;
        }

        boolean hasPendingData() {
            return this.pendingWriteBuffer.g0() > 0;
        }

        int incrementStreamWindow(int i7) {
            if (i7 <= 0 || Integer.MAX_VALUE - i7 >= this.window) {
                int i8 = this.window + i7;
                this.window = i8;
                return i8;
            }
            throw new IllegalArgumentException("Window size overflow for stream: " + this.streamId);
        }

        int streamableBytes() {
            return Math.max(0, Math.min(this.window, (int) this.pendingWriteBuffer.g0()));
        }

        int unallocatedBytes() {
            return streamableBytes() - this.allocatedBytes;
        }

        int window() {
            return this.window;
        }

        int writableWindow() {
            return Math.min(this.window, OutboundFlowController.this.connectionState.window());
        }

        void write(f fVar, int i7, boolean z6) {
            do {
                int iMin = Math.min(i7, OutboundFlowController.this.frameWriter.maxDataLength());
                int i8 = -iMin;
                OutboundFlowController.this.connectionState.incrementStreamWindow(i8);
                incrementStreamWindow(i8);
                try {
                    OutboundFlowController.this.frameWriter.data(fVar.g0() == ((long) iMin) && z6, this.streamId, fVar, iMin);
                    this.stream.transportState().onSentBytes(iMin);
                    i7 -= iMin;
                } catch (IOException e7) {
                    throw new RuntimeException(e7);
                }
            } while (i7 > 0);
        }

        int writeBytes(int i7, WriteStatus writeStatus) {
            int iMin = Math.min(i7, writableWindow());
            int iG0 = 0;
            while (hasPendingData() && iMin > 0) {
                if (iMin >= this.pendingWriteBuffer.g0()) {
                    iG0 += (int) this.pendingWriteBuffer.g0();
                    f fVar = this.pendingWriteBuffer;
                    write(fVar, (int) fVar.g0(), this.pendingBufferHasEndOfStream);
                } else {
                    iG0 += iMin;
                    write(this.pendingWriteBuffer, iMin, false);
                }
                writeStatus.incrementNumWrites();
                iMin = Math.min(i7 - iG0, writableWindow());
            }
            return iG0;
        }

        OutboundFlowState(OutboundFlowController outboundFlowController, OkHttpClientStream okHttpClientStream, int i7) {
            this(okHttpClientStream.id(), i7);
            this.stream = okHttpClientStream;
        }
    }
}
