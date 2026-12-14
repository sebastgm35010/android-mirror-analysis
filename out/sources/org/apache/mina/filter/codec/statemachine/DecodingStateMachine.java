package org.apache.mina.filter.codec.statemachine;

import i6.a;
import i6.b;
import java.util.ArrayList;
import java.util.List;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* JADX INFO: loaded from: classes8.dex */
public abstract class DecodingStateMachine implements DecodingState {
    private DecodingState currentState;
    private boolean initialized;
    private final a log = b.i(DecodingStateMachine.class);
    private final List<Object> childProducts = new ArrayList();
    private final ProtocolDecoderOutput childOutput = new ProtocolDecoderOutput() { // from class: org.apache.mina.filter.codec.statemachine.DecodingStateMachine.1
        @Override // org.apache.mina.filter.codec.ProtocolDecoderOutput
        public void flush(IoFilter.NextFilter nextFilter, IoSession ioSession) {
        }

        @Override // org.apache.mina.filter.codec.ProtocolDecoderOutput
        public void write(Object obj) {
            DecodingStateMachine.this.childProducts.add(obj);
        }
    };

    private void cleanup() {
        if (!this.initialized) {
            throw new IllegalStateException();
        }
        this.initialized = false;
        this.childProducts.clear();
        try {
            destroy();
        } catch (Exception e7) {
            this.log.f("Failed to destroy a decoding state machine.", e7);
        }
    }

    private DecodingState getCurrentState() throws Exception {
        DecodingState decodingState = this.currentState;
        if (decodingState != null) {
            return decodingState;
        }
        DecodingState decodingStateInit = init();
        this.initialized = true;
        return decodingStateInit;
    }

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        DecodingState currentState = getCurrentState();
        int iLimit = ioBuffer.limit();
        int iPosition = ioBuffer.position();
        while (iPosition != iLimit) {
            try {
                try {
                    DecodingState decodingStateDecode = currentState.decode(ioBuffer, this.childOutput);
                    if (decodingStateDecode == null) {
                        DecodingState decodingStateFinishDecode = finishDecode(this.childProducts, protocolDecoderOutput);
                        this.currentState = decodingStateDecode;
                        if (decodingStateDecode == null) {
                            cleanup();
                        }
                        return decodingStateFinishDecode;
                    }
                    try {
                        int iPosition2 = ioBuffer.position();
                        if (iPosition2 == iPosition && currentState == decodingStateDecode) {
                            currentState = decodingStateDecode;
                            break;
                        }
                        currentState = decodingStateDecode;
                        iPosition = iPosition2;
                    } catch (Throwable th) {
                        th = th;
                        currentState = decodingStateDecode;
                    }
                    th = th;
                    currentState = decodingStateDecode;
                } catch (Exception e7) {
                    try {
                        throw e7;
                    } catch (Throwable th2) {
                        th = th2;
                        currentState = null;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            this.currentState = currentState;
            if (currentState == null) {
                cleanup();
            }
            throw th;
        }
        this.currentState = currentState;
        if (currentState == null) {
            cleanup();
        }
        return this;
    }

    protected abstract void destroy() throws Exception;

    protected abstract DecodingState finishDecode(List<Object> list, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;

    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        DecodingState decodingStateFinishDecode;
        DecodingState decodingStateFinishDecode2;
        DecodingState currentState = getCurrentState();
        while (true) {
            try {
                decodingStateFinishDecode2 = currentState.finishDecode(this.childOutput);
                if (decodingStateFinishDecode2 == null || currentState == decodingStateFinishDecode2) {
                    break;
                }
                currentState = decodingStateFinishDecode2;
            } catch (Exception e7) {
                try {
                    this.log.debug("Ignoring the exception caused by a closed session.", e7);
                    this.currentState = null;
                    decodingStateFinishDecode = finishDecode(this.childProducts, protocolDecoderOutput);
                } catch (Throwable th) {
                    th = th;
                    currentState = null;
                    this.currentState = currentState;
                    finishDecode(this.childProducts, protocolDecoderOutput);
                    if (currentState == null) {
                        cleanup();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                this.currentState = currentState;
                finishDecode(this.childProducts, protocolDecoderOutput);
                if (currentState == null) {
                    cleanup();
                }
                throw th;
            }
        }
        this.currentState = decodingStateFinishDecode2;
        decodingStateFinishDecode = finishDecode(this.childProducts, protocolDecoderOutput);
        if (decodingStateFinishDecode2 == null) {
            cleanup();
        }
        return decodingStateFinishDecode;
    }

    protected abstract DecodingState init() throws Exception;
}
