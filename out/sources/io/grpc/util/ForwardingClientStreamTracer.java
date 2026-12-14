package io.grpc.util;

import com.google.common.base.MoreObjects;
import io.grpc.ClientStreamTracer;
import io.grpc.ExperimentalApi;
import io.grpc.Metadata;
import io.grpc.Status;

/* JADX INFO: loaded from: classes7.dex */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/2861")
public abstract class ForwardingClientStreamTracer extends ClientStreamTracer {
    protected abstract ClientStreamTracer delegate();

    @Override // io.grpc.ClientStreamTracer
    public void inboundHeaders() {
        delegate().inboundHeaders();
    }

    @Override // io.grpc.StreamTracer
    public void inboundMessage(int i7) {
        delegate().inboundMessage(i7);
    }

    @Override // io.grpc.StreamTracer
    public void inboundMessageRead(int i7, long j7, long j8) {
        delegate().inboundMessageRead(i7, j7, j8);
    }

    @Override // io.grpc.ClientStreamTracer
    public void inboundTrailers(Metadata metadata) {
        delegate().inboundTrailers(metadata);
    }

    @Override // io.grpc.StreamTracer
    public void inboundUncompressedSize(long j7) {
        delegate().inboundUncompressedSize(j7);
    }

    @Override // io.grpc.StreamTracer
    public void inboundWireSize(long j7) {
        delegate().inboundWireSize(j7);
    }

    @Override // io.grpc.ClientStreamTracer
    public void outboundHeaders() {
        delegate().outboundHeaders();
    }

    @Override // io.grpc.StreamTracer
    public void outboundMessage(int i7) {
        delegate().outboundMessage(i7);
    }

    @Override // io.grpc.StreamTracer
    public void outboundMessageSent(int i7, long j7, long j8) {
        delegate().outboundMessageSent(i7, j7, j8);
    }

    @Override // io.grpc.StreamTracer
    public void outboundUncompressedSize(long j7) {
        delegate().outboundUncompressedSize(j7);
    }

    @Override // io.grpc.StreamTracer
    public void outboundWireSize(long j7) {
        delegate().outboundWireSize(j7);
    }

    @Override // io.grpc.StreamTracer
    public void streamClosed(Status status) {
        delegate().streamClosed(status);
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
    }
}
