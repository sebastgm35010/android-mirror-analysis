package io.grpc.internal;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.Context;
import io.grpc.Metadata;
import io.grpc.ServerStreamTracer;
import io.grpc.Status;
import io.grpc.StreamTracer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public final class StatsTraceContext {
    public static final StatsTraceContext NOOP = new StatsTraceContext(new StreamTracer[0]);
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final StreamTracer[] tracers;

    @VisibleForTesting
    StatsTraceContext(StreamTracer[] streamTracerArr) {
        this.tracers = streamTracerArr;
    }

    public static StatsTraceContext newClientContext(CallOptions callOptions, Attributes attributes, Metadata metadata) {
        List<ClientStreamTracer.Factory> streamTracerFactories = callOptions.getStreamTracerFactories();
        if (streamTracerFactories.isEmpty()) {
            return NOOP;
        }
        ClientStreamTracer.StreamInfo streamInfoBuild = ClientStreamTracer.StreamInfo.newBuilder().setTransportAttrs(attributes).setCallOptions(callOptions).build();
        int size = streamTracerFactories.size();
        StreamTracer[] streamTracerArr = new StreamTracer[size];
        for (int i7 = 0; i7 < size; i7++) {
            streamTracerArr[i7] = streamTracerFactories.get(i7).newClientStreamTracer(streamInfoBuild, metadata);
        }
        return new StatsTraceContext(streamTracerArr);
    }

    public static StatsTraceContext newServerContext(List<? extends ServerStreamTracer.Factory> list, String str, Metadata metadata) {
        if (list.isEmpty()) {
            return NOOP;
        }
        int size = list.size();
        StreamTracer[] streamTracerArr = new StreamTracer[size];
        for (int i7 = 0; i7 < size; i7++) {
            streamTracerArr[i7] = list.get(i7).newServerStreamTracer(str, metadata);
        }
        return new StatsTraceContext(streamTracerArr);
    }

    public void clientInboundHeaders() {
        for (StreamTracer streamTracer : this.tracers) {
            ((ClientStreamTracer) streamTracer).inboundHeaders();
        }
    }

    public void clientInboundTrailers(Metadata metadata) {
        for (StreamTracer streamTracer : this.tracers) {
            ((ClientStreamTracer) streamTracer).inboundTrailers(metadata);
        }
    }

    public void clientOutboundHeaders() {
        for (StreamTracer streamTracer : this.tracers) {
            ((ClientStreamTracer) streamTracer).outboundHeaders();
        }
    }

    @VisibleForTesting
    public List<StreamTracer> getTracersForTest() {
        return new ArrayList(Arrays.asList(this.tracers));
    }

    public void inboundMessage(int i7) {
        for (StreamTracer streamTracer : this.tracers) {
            streamTracer.inboundMessage(i7);
        }
    }

    public void inboundMessageRead(int i7, long j7, long j8) {
        for (StreamTracer streamTracer : this.tracers) {
            streamTracer.inboundMessageRead(i7, j7, j8);
        }
    }

    public void inboundUncompressedSize(long j7) {
        for (StreamTracer streamTracer : this.tracers) {
            streamTracer.inboundUncompressedSize(j7);
        }
    }

    public void inboundWireSize(long j7) {
        for (StreamTracer streamTracer : this.tracers) {
            streamTracer.inboundWireSize(j7);
        }
    }

    public void outboundMessage(int i7) {
        for (StreamTracer streamTracer : this.tracers) {
            streamTracer.outboundMessage(i7);
        }
    }

    public void outboundMessageSent(int i7, long j7, long j8) {
        for (StreamTracer streamTracer : this.tracers) {
            streamTracer.outboundMessageSent(i7, j7, j8);
        }
    }

    public void outboundUncompressedSize(long j7) {
        for (StreamTracer streamTracer : this.tracers) {
            streamTracer.outboundUncompressedSize(j7);
        }
    }

    public void outboundWireSize(long j7) {
        for (StreamTracer streamTracer : this.tracers) {
            streamTracer.outboundWireSize(j7);
        }
    }

    public void serverCallStarted(ServerStreamTracer.ServerCallInfo<?, ?> serverCallInfo) {
        for (StreamTracer streamTracer : this.tracers) {
            ((ServerStreamTracer) streamTracer).serverCallStarted(serverCallInfo);
        }
    }

    public <ReqT, RespT> Context serverFilterContext(Context context) {
        Context contextFilterContext = (Context) Preconditions.checkNotNull(context, "context");
        for (StreamTracer streamTracer : this.tracers) {
            contextFilterContext = ((ServerStreamTracer) streamTracer).filterContext(contextFilterContext);
            Preconditions.checkNotNull(contextFilterContext, "%s returns null context", streamTracer);
        }
        return contextFilterContext;
    }

    public void streamClosed(Status status) {
        if (this.closed.compareAndSet(false, true)) {
            for (StreamTracer streamTracer : this.tracers) {
                streamTracer.streamClosed(status);
            }
        }
    }
}
