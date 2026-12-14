package org.apache.mina.proxy.utils;

import org.apache.mina.core.buffer.IoBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class IoBufferDecoder {
    private DecodingContext ctx = new DecodingContext();

    public class DecodingContext {
        private IoBuffer decodedBuffer;
        private IoBuffer delimiter;
        private int matchCount = 0;
        private int contentLength = -1;

        public DecodingContext() {
        }

        public int getContentLength() {
            return this.contentLength;
        }

        public IoBuffer getDecodedBuffer() {
            return this.decodedBuffer;
        }

        public IoBuffer getDelimiter() {
            return this.delimiter;
        }

        public int getMatchCount() {
            return this.matchCount;
        }

        public void reset() {
            this.contentLength = -1;
            this.matchCount = 0;
            this.decodedBuffer = null;
        }

        public void setContentLength(int i7) {
            this.contentLength = i7;
        }

        public void setDecodedBuffer(IoBuffer ioBuffer) {
            this.decodedBuffer = ioBuffer;
        }

        public void setDelimiter(IoBuffer ioBuffer) {
            this.delimiter = ioBuffer;
        }

        public void setMatchCount(int i7) {
            this.matchCount = i7;
        }
    }

    public IoBufferDecoder(byte[] bArr) {
        setDelimiter(bArr, true);
    }

    public IoBuffer decodeFully(IoBuffer ioBuffer) {
        int contentLength = this.ctx.getContentLength();
        IoBuffer decodedBuffer = this.ctx.getDecodedBuffer();
        int iLimit = ioBuffer.limit();
        if (contentLength > -1) {
            if (decodedBuffer == null) {
                decodedBuffer = IoBuffer.allocate(contentLength).setAutoExpand(true);
            }
            if (ioBuffer.remaining() < contentLength) {
                int iRemaining = ioBuffer.remaining();
                decodedBuffer.put(ioBuffer);
                this.ctx.setDecodedBuffer(decodedBuffer);
                this.ctx.setContentLength(contentLength - iRemaining);
                return null;
            }
            ioBuffer.limit(ioBuffer.position() + contentLength);
            decodedBuffer.put(ioBuffer);
            decodedBuffer.flip();
            ioBuffer.limit(iLimit);
            this.ctx.reset();
            return decodedBuffer;
        }
        int iPosition = ioBuffer.position();
        int matchCount = this.ctx.getMatchCount();
        IoBuffer delimiter = this.ctx.getDelimiter();
        while (ioBuffer.hasRemaining()) {
            if (delimiter.get(matchCount) == ioBuffer.get()) {
                matchCount++;
                if (matchCount == delimiter.limit()) {
                    int iPosition2 = ioBuffer.position();
                    ioBuffer.position(iPosition);
                    ioBuffer.limit(iPosition2);
                    if (decodedBuffer == null) {
                        decodedBuffer = IoBuffer.allocate(ioBuffer.remaining()).setAutoExpand(true);
                    }
                    decodedBuffer.put(ioBuffer);
                    decodedBuffer.flip();
                    ioBuffer.limit(iLimit);
                    this.ctx.reset();
                    return decodedBuffer;
                }
            } else {
                int iPosition3 = ioBuffer.position() - matchCount;
                matchCount = 0;
                ioBuffer.position(Math.max(0, iPosition3));
            }
        }
        if (ioBuffer.remaining() > 0) {
            ioBuffer.position(iPosition);
            decodedBuffer.put(ioBuffer);
            ioBuffer.position(ioBuffer.limit());
        }
        this.ctx.setMatchCount(matchCount);
        this.ctx.setDecodedBuffer(decodedBuffer);
        return decodedBuffer;
    }

    public void setContentLength(int i7, boolean z6) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("contentLength: " + i7);
        }
        this.ctx.setContentLength(i7);
        if (z6) {
            this.ctx.setMatchCount(0);
        }
    }

    public void setDelimiter(byte[] bArr, boolean z6) {
        if (bArr == null) {
            throw new IllegalArgumentException("Null delimiter not allowed");
        }
        IoBuffer ioBufferAllocate = IoBuffer.allocate(bArr.length);
        ioBufferAllocate.put(bArr);
        ioBufferAllocate.flip();
        this.ctx.setDelimiter(ioBufferAllocate);
        this.ctx.setContentLength(-1);
        if (z6) {
            this.ctx.setMatchCount(0);
        }
    }

    public IoBufferDecoder(int i7) {
        setContentLength(i7, false);
    }
}
