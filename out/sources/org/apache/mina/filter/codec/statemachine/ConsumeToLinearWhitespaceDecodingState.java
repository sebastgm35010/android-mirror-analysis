package org.apache.mina.filter.codec.statemachine;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ConsumeToLinearWhitespaceDecodingState extends ConsumeToDynamicTerminatorDecodingState {
    @Override // org.apache.mina.filter.codec.statemachine.ConsumeToDynamicTerminatorDecodingState
    protected boolean isTerminator(byte b7) {
        return b7 == 32 || b7 == 9;
    }
}
