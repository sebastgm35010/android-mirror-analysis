package io.grpc.internal;

/* JADX INFO: loaded from: classes7.dex */
abstract class ForwardingDeframerListener implements MessageDeframer.Listener {
    ForwardingDeframerListener() {
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public void bytesRead(int i7) {
        delegate().bytesRead(i7);
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public void deframeFailed(Throwable th) {
        delegate().deframeFailed(th);
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public void deframerClosed(boolean z6) {
        delegate().deframerClosed(z6);
    }

    protected abstract MessageDeframer.Listener delegate();

    @Override // io.grpc.internal.MessageDeframer.Listener
    public void messagesAvailable(StreamListener.MessageProducer messageProducer) {
        delegate().messagesAvailable(messageProducer);
    }
}
