package org.apache.mina.filter.codec.statemachine;

/* JADX INFO: loaded from: classes8.dex */
public abstract class LinearWhitespaceSkippingState extends SkippingState {
    @Override // org.apache.mina.filter.codec.statemachine.SkippingState
    protected boolean canSkip(byte b7) {
        return b7 == 32 || b7 == 9;
    }
}
