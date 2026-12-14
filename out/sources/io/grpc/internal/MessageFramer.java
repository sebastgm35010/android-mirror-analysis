package io.grpc.internal;

import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import io.grpc.Codec;
import io.grpc.Compressor;
import io.grpc.Drainable;
import io.grpc.KnownLength;
import io.grpc.Status;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class MessageFramer implements Framer {
    private static final byte COMPRESSED = 1;
    private static final int HEADER_LENGTH = 5;
    private static final int NO_MAX_OUTBOUND_MESSAGE_SIZE = -1;
    private static final byte UNCOMPRESSED = 0;
    private WritableBuffer buffer;
    private final WritableBufferAllocator bufferAllocator;
    private boolean closed;
    private long currentMessageWireSize;
    private int messagesBuffered;
    private final Sink sink;
    private final StatsTraceContext statsTraceCtx;
    private int maxOutboundMessageSize = -1;
    private Compressor compressor = Codec.Identity.NONE;
    private boolean messageCompression = true;
    private final OutputStreamAdapter outputStreamAdapter = new OutputStreamAdapter();
    private final byte[] headerScratch = new byte[5];
    private int currentMessageSeqNo = -1;

    public interface Sink {
        void deliverFrame(@Nullable WritableBuffer writableBuffer, boolean z6, boolean z7, int i7);
    }

    public MessageFramer(Sink sink, WritableBufferAllocator writableBufferAllocator, StatsTraceContext statsTraceContext) {
        this.sink = (Sink) Preconditions.checkNotNull(sink, "sink");
        this.bufferAllocator = (WritableBufferAllocator) Preconditions.checkNotNull(writableBufferAllocator, "bufferAllocator");
        this.statsTraceCtx = (StatsTraceContext) Preconditions.checkNotNull(statsTraceContext, "statsTraceCtx");
    }

    private void commitToSink(boolean z6, boolean z7) {
        WritableBuffer writableBuffer = this.buffer;
        this.buffer = null;
        this.sink.deliverFrame(writableBuffer, z6, z7, this.messagesBuffered);
        this.messagesBuffered = 0;
    }

    private int getKnownLength(InputStream inputStream) throws IOException {
        if ((inputStream instanceof KnownLength) || (inputStream instanceof ByteArrayInputStream)) {
            return inputStream.available();
        }
        return -1;
    }

    private void releaseBuffer() {
        WritableBuffer writableBuffer = this.buffer;
        if (writableBuffer != null) {
            writableBuffer.release();
            this.buffer = null;
        }
    }

    private void verifyNotClosed() {
        if (isClosed()) {
            throw new IllegalStateException("Framer already closed");
        }
    }

    private void writeBufferChain(BufferChainOutputStream bufferChainOutputStream, boolean z6) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.headerScratch);
        byteBufferWrap.put(z6 ? (byte) 1 : (byte) 0);
        int i7 = bufferChainOutputStream.readableBytes();
        byteBufferWrap.putInt(i7);
        WritableBuffer writableBufferAllocate = this.bufferAllocator.allocate(5);
        writableBufferAllocate.write(this.headerScratch, 0, byteBufferWrap.position());
        if (i7 == 0) {
            this.buffer = writableBufferAllocate;
            return;
        }
        this.sink.deliverFrame(writableBufferAllocate, false, false, this.messagesBuffered - 1);
        this.messagesBuffered = 1;
        List list = bufferChainOutputStream.bufferList;
        for (int i8 = 0; i8 < list.size() - 1; i8++) {
            this.sink.deliverFrame((WritableBuffer) list.get(i8), false, false, 0);
        }
        this.buffer = (WritableBuffer) list.get(list.size() - 1);
        this.currentMessageWireSize = i7;
    }

    private int writeCompressed(InputStream inputStream, int i7) throws IOException {
        BufferChainOutputStream bufferChainOutputStream = new BufferChainOutputStream();
        OutputStream outputStreamCompress = this.compressor.compress(bufferChainOutputStream);
        try {
            int iWriteToOutputStream = writeToOutputStream(inputStream, outputStreamCompress);
            outputStreamCompress.close();
            int i8 = this.maxOutboundMessageSize;
            if (i8 >= 0 && iWriteToOutputStream > i8) {
                throw Status.RESOURCE_EXHAUSTED.withDescription(String.format("message too large %d > %d", Integer.valueOf(iWriteToOutputStream), Integer.valueOf(this.maxOutboundMessageSize))).asRuntimeException();
            }
            writeBufferChain(bufferChainOutputStream, true);
            return iWriteToOutputStream;
        } catch (Throwable th) {
            outputStreamCompress.close();
            throw th;
        }
    }

    private int writeKnownLengthUncompressed(InputStream inputStream, int i7) throws IOException {
        int i8 = this.maxOutboundMessageSize;
        if (i8 >= 0 && i7 > i8) {
            throw Status.RESOURCE_EXHAUSTED.withDescription(String.format("message too large %d > %d", Integer.valueOf(i7), Integer.valueOf(this.maxOutboundMessageSize))).asRuntimeException();
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.headerScratch);
        byteBufferWrap.put((byte) 0);
        byteBufferWrap.putInt(i7);
        if (this.buffer == null) {
            this.buffer = this.bufferAllocator.allocate(byteBufferWrap.position() + i7);
        }
        writeRaw(this.headerScratch, 0, byteBufferWrap.position());
        return writeToOutputStream(inputStream, this.outputStreamAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeRaw(byte[] bArr, int i7, int i8) {
        while (i8 > 0) {
            WritableBuffer writableBuffer = this.buffer;
            if (writableBuffer != null && writableBuffer.writableBytes() == 0) {
                commitToSink(false, false);
            }
            if (this.buffer == null) {
                this.buffer = this.bufferAllocator.allocate(i8);
            }
            int iMin = Math.min(i8, this.buffer.writableBytes());
            this.buffer.write(bArr, i7, iMin);
            i7 += iMin;
            i8 -= iMin;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int writeToOutputStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream instanceof Drainable) {
            return ((Drainable) inputStream).drainTo(outputStream);
        }
        long jCopy = ByteStreams.copy(inputStream, outputStream);
        Preconditions.checkArgument(jCopy <= 2147483647L, "Message size overflow: %s", jCopy);
        return (int) jCopy;
    }

    private int writeUncompressed(InputStream inputStream, int i7) throws IOException {
        if (i7 != -1) {
            this.currentMessageWireSize = i7;
            return writeKnownLengthUncompressed(inputStream, i7);
        }
        BufferChainOutputStream bufferChainOutputStream = new BufferChainOutputStream();
        int iWriteToOutputStream = writeToOutputStream(inputStream, bufferChainOutputStream);
        int i8 = this.maxOutboundMessageSize;
        if (i8 >= 0 && iWriteToOutputStream > i8) {
            throw Status.RESOURCE_EXHAUSTED.withDescription(String.format("message too large %d > %d", Integer.valueOf(iWriteToOutputStream), Integer.valueOf(this.maxOutboundMessageSize))).asRuntimeException();
        }
        writeBufferChain(bufferChainOutputStream, false);
        return iWriteToOutputStream;
    }

    @Override // io.grpc.internal.Framer
    public void close() {
        if (isClosed()) {
            return;
        }
        this.closed = true;
        WritableBuffer writableBuffer = this.buffer;
        if (writableBuffer != null && writableBuffer.readableBytes() == 0) {
            releaseBuffer();
        }
        commitToSink(true, true);
    }

    @Override // io.grpc.internal.Framer
    public void dispose() {
        this.closed = true;
        releaseBuffer();
    }

    @Override // io.grpc.internal.Framer
    public void flush() {
        WritableBuffer writableBuffer = this.buffer;
        if (writableBuffer == null || writableBuffer.readableBytes() <= 0) {
            return;
        }
        commitToSink(false, true);
    }

    @Override // io.grpc.internal.Framer
    public boolean isClosed() {
        return this.closed;
    }

    @Override // io.grpc.internal.Framer
    public void setMaxOutboundMessageSize(int i7) {
        Preconditions.checkState(this.maxOutboundMessageSize == -1, "max size already set");
        this.maxOutboundMessageSize = i7;
    }

    @Override // io.grpc.internal.Framer
    public void writePayload(InputStream inputStream) {
        verifyNotClosed();
        this.messagesBuffered++;
        int i7 = this.currentMessageSeqNo + 1;
        this.currentMessageSeqNo = i7;
        this.currentMessageWireSize = 0L;
        this.statsTraceCtx.outboundMessage(i7);
        boolean z6 = this.messageCompression && this.compressor != Codec.Identity.NONE;
        try {
            int knownLength = getKnownLength(inputStream);
            int iWriteUncompressed = (knownLength == 0 || !z6) ? writeUncompressed(inputStream, knownLength) : writeCompressed(inputStream, knownLength);
            if (knownLength != -1 && iWriteUncompressed != knownLength) {
                throw Status.INTERNAL.withDescription(String.format("Message length inaccurate %s != %s", Integer.valueOf(iWriteUncompressed), Integer.valueOf(knownLength))).asRuntimeException();
            }
            long j7 = iWriteUncompressed;
            this.statsTraceCtx.outboundUncompressedSize(j7);
            this.statsTraceCtx.outboundWireSize(this.currentMessageWireSize);
            this.statsTraceCtx.outboundMessageSent(this.currentMessageSeqNo, this.currentMessageWireSize, j7);
        } catch (IOException e7) {
            throw Status.INTERNAL.withDescription("Failed to frame message").withCause(e7).asRuntimeException();
        } catch (RuntimeException e8) {
            throw Status.INTERNAL.withDescription("Failed to frame message").withCause(e8).asRuntimeException();
        }
    }

    private class OutputStreamAdapter extends OutputStream {
        private OutputStreamAdapter() {
        }

        @Override // java.io.OutputStream
        public void write(int i7) {
            write(new byte[]{(byte) i7}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i7, int i8) {
            MessageFramer.this.writeRaw(bArr, i7, i8);
        }
    }

    @Override // io.grpc.internal.Framer
    public MessageFramer setCompressor(Compressor compressor) {
        this.compressor = (Compressor) Preconditions.checkNotNull(compressor, "Can't pass an empty compressor");
        return this;
    }

    @Override // io.grpc.internal.Framer
    public MessageFramer setMessageCompression(boolean z6) {
        this.messageCompression = z6;
        return this;
    }

    private final class BufferChainOutputStream extends OutputStream {
        private final List<WritableBuffer> bufferList;
        private WritableBuffer current;

        private BufferChainOutputStream() {
            this.bufferList = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int readableBytes() {
            Iterator<WritableBuffer> it = this.bufferList.iterator();
            int i7 = 0;
            while (it.hasNext()) {
                i7 += it.next().readableBytes();
            }
            return i7;
        }

        @Override // java.io.OutputStream
        public void write(int i7) throws IOException {
            WritableBuffer writableBuffer = this.current;
            if (writableBuffer == null || writableBuffer.writableBytes() <= 0) {
                write(new byte[]{(byte) i7}, 0, 1);
            } else {
                this.current.write((byte) i7);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i7, int i8) {
            if (this.current == null) {
                WritableBuffer writableBufferAllocate = MessageFramer.this.bufferAllocator.allocate(i8);
                this.current = writableBufferAllocate;
                this.bufferList.add(writableBufferAllocate);
            }
            while (i8 > 0) {
                int iMin = Math.min(i8, this.current.writableBytes());
                if (iMin == 0) {
                    WritableBuffer writableBufferAllocate2 = MessageFramer.this.bufferAllocator.allocate(Math.max(i8, this.current.readableBytes() * 2));
                    this.current = writableBufferAllocate2;
                    this.bufferList.add(writableBufferAllocate2);
                } else {
                    this.current.write(bArr, i7, iMin);
                    i7 += iMin;
                    i8 -= iMin;
                }
            }
        }
    }
}
