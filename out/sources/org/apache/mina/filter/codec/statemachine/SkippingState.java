package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public abstract class SkippingState implements DecodingState {
    private int skippedBytes;

    protected abstract boolean canSkip(byte b7);

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        int iLimit = ioBuffer.limit();
        for (int iPosition = ioBuffer.position(); iPosition < iLimit; iPosition++) {
            if (!canSkip(ioBuffer.get(iPosition))) {
                ioBuffer.position(iPosition);
                int i7 = this.skippedBytes;
                this.skippedBytes = 0;
                return finishDecode(i7);
            }
            this.skippedBytes++;
        }
        ioBuffer.position(iLimit);
        return this;
    }

    protected abstract DecodingState finishDecode(int i7) throws Exception;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        return finishDecode(this.skippedBytes);
    }
}
