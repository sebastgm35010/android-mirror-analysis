package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderException;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ShortIntegerDecodingState implements DecodingState {
    private int counter;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        short unsigned = 0;
        while (ioBuffer.hasRemaining()) {
            int i7 = this.counter;
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new InternalError();
                }
                this.counter = 0;
                return finishDecode((short) (ioBuffer.getUnsigned() | (unsigned << 8)), protocolDecoderOutput);
            }
            unsigned = ioBuffer.getUnsigned();
            this.counter++;
        }
        return this;
    }

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        throw new ProtocolDecoderException("Unexpected end of session while waiting for a short integer.");
    }

    protected abstract DecodingState finishDecode(short s6, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;
}
