package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderException;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CrLfDecodingState implements DecodingState {
    private static final byte CR = 13;
    private static final byte LF = 10;
    private boolean hasCR;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        boolean z6;
        boolean z7;
        while (true) {
            if (!ioBuffer.hasRemaining()) {
                z6 = false;
                z7 = false;
                break;
            }
            byte b7 = ioBuffer.get();
            z7 = true;
            if (!this.hasCR) {
                if (b7 != 13) {
                    if (b7 != 10) {
                        ioBuffer.position(ioBuffer.position() - 1);
                        z6 = false;
                        break;
                    }
                    break;
                }
                this.hasCR = true;
            } else if (b7 != 10) {
                throw new ProtocolDecoderException("Expected LF after CR but was: " + (b7 & 255));
            }
            z6 = true;
            break;
        }
        if (!z7) {
            return this;
        }
        this.hasCR = false;
        return finishDecode(z6, protocolDecoderOutput);
    }

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        return finishDecode(false, protocolDecoderOutput);
    }

    protected abstract DecodingState finishDecode(boolean z6, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;
}
