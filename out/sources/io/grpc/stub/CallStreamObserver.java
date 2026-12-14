package io.grpc.stub;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CallStreamObserver<V> implements StreamObserver<V> {
    public abstract void disableAutoInboundFlowControl();

    public abstract boolean isReady();

    public abstract void request(int i7);

    public abstract void setMessageCompression(boolean z6);

    public abstract void setOnReadyHandler(Runnable runnable);
}
