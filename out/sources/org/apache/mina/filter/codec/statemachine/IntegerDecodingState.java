package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderException;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public abstract class IntegerDecodingState implements DecodingState {
    private int counter;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        short unsigned = 0;
        short unsigned2 = 0;
        short unsigned3 = 0;
        while (ioBuffer.hasRemaining()) {
            int i7 = this.counter;
            if (i7 == 0) {
                unsigned = ioBuffer.getUnsigned();
            } else if (i7 == 1) {
                unsigned2 = ioBuffer.getUnsigned();
            } else {
                if (i7 != 2) {
                    if (i7 != 3) {
                        throw new InternalError();
                    }
                    this.counter = 0;
                    return finishDecode(ioBuffer.getUnsigned() | (unsigned << 24) | (unsigned2 << 16) | (unsigned3 << 8), protocolDecoderOutput);
                }
                unsigned3 = ioBuffer.getUnsigned();
            }
            this.counter++;
        }
        return this;
    }

    protected abstract DecodingState finishDecode(int i7, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        throw new ProtocolDecoderException("Unexpected end of session while waiting for an integer.");
    }
}
