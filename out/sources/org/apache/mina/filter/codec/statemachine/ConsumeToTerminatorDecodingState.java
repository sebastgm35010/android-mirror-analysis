package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ConsumeToTerminatorDecodingState implements DecodingState {
    private IoBuffer buffer;
    private final byte terminator;

    public ConsumeToTerminatorDecodingState(byte b7) {
        this.terminator = b7;
    }

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        IoBuffer ioBufferFlip;
        int iIndexOf = ioBuffer.indexOf(this.terminator);
        if (iIndexOf < 0) {
            if (this.buffer == null) {
                IoBuffer ioBufferAllocate = IoBuffer.allocate(ioBuffer.remaining());
                this.buffer = ioBufferAllocate;
                ioBufferAllocate.setAutoExpand(true);
            }
            this.buffer.put(ioBuffer);
            return this;
        }
        int iLimit = ioBuffer.limit();
        if (ioBuffer.position() < iIndexOf) {
            ioBuffer.limit(iIndexOf);
            IoBuffer ioBuffer2 = this.buffer;
            if (ioBuffer2 == null) {
                ioBufferFlip = ioBuffer.slice();
            } else {
                ioBuffer2.put(ioBuffer);
                ioBufferFlip = this.buffer.flip();
                this.buffer = null;
            }
            ioBuffer.limit(iLimit);
        } else {
            IoBuffer ioBuffer3 = this.buffer;
            if (ioBuffer3 == null) {
                ioBufferFlip = IoBuffer.allocate(0);
            } else {
                ioBufferFlip = ioBuffer3.flip();
                this.buffer = null;
            }
        }
        ioBuffer.position(iIndexOf + 1);
        return finishDecode(ioBufferFlip, protocolDecoderOutput);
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
