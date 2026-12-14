package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public abstract class FixedLengthDecodingState implements DecodingState {
    private IoBuffer buffer;
    private final int length;

    public FixedLengthDecodingState(int i7) {
        this.length = i7;
    }

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        if (this.buffer != null) {
            if (ioBuffer.remaining() < this.length - this.buffer.position()) {
                this.buffer.put(ioBuffer);
                return this;
            }
            int iLimit = ioBuffer.limit();
            ioBuffer.limit((ioBuffer.position() + this.length) - this.buffer.position());
            this.buffer.put(ioBuffer);
            ioBuffer.limit(iLimit);
            IoBuffer ioBuffer2 = this.buffer;
            this.buffer = null;
            return finishDecode(ioBuffer2.flip(), protocolDecoderOutput);
        }
        int iRemaining = ioBuffer.remaining();
        int i7 = this.length;
        if (iRemaining < i7) {
            IoBuffer ioBufferAllocate = IoBuffer.allocate(i7);
            this.buffer = ioBufferAllocate;
            ioBufferAllocate.put(ioBuffer);
            return this;
        }
        int iLimit2 = ioBuffer.limit();
        ioBuffer.limit(ioBuffer.position() + this.length);
        IoBuffer ioBufferSlice = ioBuffer.slice();
        ioBuffer.position(ioBuffer.position() + this.length);
        ioBuffer.limit(iLimit2);
        return finishDecode(ioBufferSlice, protocolDecoderOutput);
    }

    protected abstract DecodingState finishDecode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        IoBuffer ioBufferFlip;
        IoBuffer ioBuffer = this.buffer;
        if (ioBuffer == null) {
            ioBufferFlip = IoBuffer.allocate(0);
        } else {
            ioBufferFlip = ioBuffer.flip();
            this.buffer = null;
        }
        return finishDecode(ioBufferFlip, protocolDecoderOutput);
    }
}
