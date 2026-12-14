package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ConsumeToCrLfDecodingState implements DecodingState {
    private static final byte CR = 13;
    private static final byte LF = 10;
    private IoBuffer buffer;
    private boolean lastIsCR;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        IoBuffer ioBufferFlip;
        int iPosition = ioBuffer.position();
        int iLimit = ioBuffer.limit();
        int i7 = iPosition;
        while (true) {
            if (i7 >= iLimit) {
                i7 = -1;
                break;
            }
            byte b7 = ioBuffer.get(i7);
            if (b7 != 13) {
                if (b7 == 10 && this.lastIsCR) {
                    break;
                }
                this.lastIsCR = false;
            } else {
                this.lastIsCR = true;
            }
            i7++;
        }
        if (i7 < 0) {
            ioBuffer.position(iPosition);
            if (this.buffer == null) {
                IoBuffer ioBufferAllocate = IoBuffer.allocate(ioBuffer.remaining());
                this.buffer = ioBufferAllocate;
                ioBufferAllocate.setAutoExpand(true);
            }
            this.buffer.put(ioBuffer);
            if (this.lastIsCR) {
                IoBuffer ioBuffer2 = this.buffer;
                ioBuffer2.position(ioBuffer2.position() - 1);
            }
            return this;
        }
        int i8 = i7 - 1;
        if (iPosition < i8) {
            ioBuffer.limit(i8);
            IoBuffer ioBuffer3 = this.buffer;
            if (ioBuffer3 == null) {
                ioBufferFlip = ioBuffer.slice();
            } else {
                ioBuffer3.put(ioBuffer);
                ioBufferFlip = this.buffer.flip();
                this.buffer = null;
            }
            ioBuffer.limit(iLimit);
        } else {
            IoBuffer ioBuffer4 = this.buffer;
            if (ioBuffer4 == null) {
                ioBufferFlip = IoBuffer.allocate(0);
            } else {
                ioBufferFlip = ioBuffer4.flip();
                this.buffer = null;
            }
        }
        ioBuffer.position(i7 + 1);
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
