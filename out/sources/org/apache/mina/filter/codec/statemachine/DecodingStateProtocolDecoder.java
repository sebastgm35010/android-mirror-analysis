package org.apache.mina.filter.codec.statemachine;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolDecoder;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public class DecodingStateProtocolDecoder implements ProtocolDecoder {
    private IoSession session;
    private final DecodingState state;
    private final Queue<IoBuffer> undecodedBuffers = new ConcurrentLinkedQueue();

    public DecodingStateProtocolDecoder(DecodingState decodingState) {
        if (decodingState == null) {
            throw new IllegalArgumentException("state");
        }
        this.state = decodingState;
    }

    @Override // org.apache.mina.filter.codec.ProtocolDecoder
    public void decode(IoSession ioSession, IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        IoSession ioSession2 = this.session;
        if (ioSession2 == null) {
            this.session = ioSession;
        } else if (ioSession2 != ioSession) {
            throw new IllegalStateException(getClass().getSimpleName() + " is a stateful decoder.  You have to create one per session.");
        }
        this.undecodedBuffers.offer(ioBuffer);
        while (true) {
            IoBuffer ioBufferPeek = this.undecodedBuffers.peek();
            if (ioBufferPeek == null) {
                return;
            }
            int iRemaining = ioBufferPeek.remaining();
            this.state.decode(ioBufferPeek, protocolDecoderOutput);
            int iRemaining2 = ioBufferPeek.remaining();
            if (iRemaining2 == 0) {
                this.undecodedBuffers.poll();
            } else if (iRemaining == iRemaining2) {
                throw new IllegalStateException(DecodingState.class.getSimpleName() + " must consume at least one byte per decode().");
            }
        }
    }

    @Override // org.apache.mina.filter.codec.ProtocolDecoder
    public void dispose(IoSession ioSession) throws Exception {
    }

    @Override // org.apache.mina.filter.codec.ProtocolDecoder
    public void finishDecode(IoSession ioSession, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        this.state.finishDecode(protocolDecoderOutput);
    }
}
