package io.grpc.stub;

import com.google.common.base.Preconditions;
import io.grpc.CallCredentials;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ClientInterceptor;
import io.grpc.ClientInterceptors;
import io.grpc.Deadline;
import io.grpc.stub.AbstractStub;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public abstract class AbstractStub<S extends AbstractStub<S>> {
    private final CallOptions callOptions;
    private final Channel channel;

    protected AbstractStub(Channel channel) {
        this(channel, CallOptions.DEFAULT);
    }

    protected abstract S build(Channel channel, CallOptions callOptions);

    public final CallOptions getCallOptions() {
        return this.callOptions;
    }

    public final Channel getChannel() {
        return this.channel;
    }

    public final S withCallCredentials(CallCredentials callCredentials) {
        return (S) build(this.channel, this.callOptions.withCallCredentials(callCredentials));
    }

    @Deprecated
    public final S withChannel(Channel channel) {
        return (S) build(channel, this.callOptions);
    }

    public final S withCompression(String str) {
        return (S) build(this.channel, this.callOptions.withCompression(str));
    }

    public final S withDeadline(@Nullable Deadline deadline) {
        return (S) build(this.channel, this.callOptions.withDeadline(deadline));
    }

    public final S withDeadlineAfter(long j7, TimeUnit timeUnit) {
        return (S) build(this.channel, this.callOptions.withDeadlineAfter(j7, timeUnit));
    }

    public final S withInterceptors(ClientInterceptor... clientInterceptorArr) {
        return (S) build(ClientInterceptors.intercept(this.channel, clientInterceptorArr), this.callOptions);
    }

    public final S withMaxInboundMessageSize(int i7) {
        return (S) build(this.channel, this.callOptions.withMaxInboundMessageSize(i7));
    }

    public final S withMaxOutboundMessageSize(int i7) {
        return (S) build(this.channel, this.callOptions.withMaxOutboundMessageSize(i7));
    }

    public final <T> S withOption(CallOptions.Key<T> key, T t6) {
        return (S) build(this.channel, this.callOptions.withOption(key, t6));
    }

    public final S withWaitForReady() {
        return (S) build(this.channel, this.callOptions.withWaitForReady());
    }

    protected AbstractStub(Channel channel, CallOptions callOptions) {
        this.channel = (Channel) Preconditions.checkNotNull(channel, "channel");
        this.callOptions = (CallOptions) Preconditions.checkNotNull(callOptions, "callOptions");
    }
}
