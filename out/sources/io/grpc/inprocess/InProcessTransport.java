package io.grpc.inprocess;

import com.google.common.base.MoreObjects;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.Compressor;
import io.grpc.Deadline;
import io.grpc.Decompressor;
import io.grpc.DecompressorRegistry;
import io.grpc.Grpc;
import io.grpc.InternalChannelz;
import io.grpc.InternalLogId;
import io.grpc.InternalMetadata;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.SecurityLevel;
import io.grpc.ServerStreamTracer;
import io.grpc.Status;
import io.grpc.internal.ClientStream;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.ClientTransport;
import io.grpc.internal.ConnectionClientTransport;
import io.grpc.internal.GrpcAttributes;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.InUseStateAggregator;
import io.grpc.internal.InsightBuilder;
import io.grpc.internal.ManagedClientTransport;
import io.grpc.internal.NoopClientStream;
import io.grpc.internal.ObjectPool;
import io.grpc.internal.ServerListener;
import io.grpc.internal.ServerStream;
import io.grpc.internal.ServerStreamListener;
import io.grpc.internal.ServerTransport;
import io.grpc.internal.ServerTransportListener;
import io.grpc.internal.StatsTraceContext;
import io.grpc.internal.StreamListener;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
final class InProcessTransport implements ServerTransport, ConnectionClientTransport {
    private static final Logger log = Logger.getLogger(InProcessTransport.class.getName());
    private final Attributes attributes;
    private final String authority;
    private final int clientMaxInboundMetadataSize;
    private ManagedClientTransport.Listener clientTransportListener;

    @GuardedBy("this")
    private final InUseStateAggregator<InProcessStream> inUseState;
    private final boolean includeCauseWithStatus;
    private final InternalLogId logId;
    private final String name;
    private final Optional<ServerListener> optionalServerListener;
    private int serverMaxInboundMetadataSize;
    private ScheduledExecutorService serverScheduler;
    private ObjectPool<ScheduledExecutorService> serverSchedulerPool;
    private Attributes serverStreamAttributes;

    @GuardedBy("this")
    private List<ServerStreamTracer.Factory> serverStreamTracerFactories;
    private ServerTransportListener serverTransportListener;

    @GuardedBy("this")
    private boolean shutdown;

    @GuardedBy("this")
    private Status shutdownStatus;

    @GuardedBy("this")
    private Set<InProcessStream> streams;

    @GuardedBy("this")
    private boolean terminated;
    private final String userAgent;

    private class InProcessStream {
        private volatile String authority;
        private final CallOptions callOptions;
        private final InProcessClientStream clientStream;
        private final Metadata headers;
        private final MethodDescriptor<?, ?> method;
        private final InProcessServerStream serverStream;

        private class InProcessClientStream implements ClientStream {
            final CallOptions callOptions;

            @GuardedBy("this")
            private boolean closed;

            @GuardedBy("this")
            private int outboundSeqNo;

            @GuardedBy("this")
            private boolean serverNotifyHalfClose;

            @GuardedBy("this")
            private ArrayDeque<StreamListener.MessageProducer> serverReceiveQueue = new ArrayDeque<>();

            @GuardedBy("this")
            private int serverRequested;

            @GuardedBy("this")
            private ServerStreamListener serverStreamListener;
            final StatsTraceContext statsTraceCtx;

            InProcessClientStream(CallOptions callOptions, Metadata metadata) {
                this.callOptions = callOptions;
                this.statsTraceCtx = StatsTraceContext.newClientContext(callOptions, InProcessTransport.this.attributes, metadata);
            }

            private synchronized boolean internalCancel(Status status, Status status2) {
                try {
                    if (this.closed) {
                        return false;
                    }
                    this.closed = true;
                    while (true) {
                        StreamListener.MessageProducer messageProducerPoll = this.serverReceiveQueue.poll();
                        if (messageProducerPoll == null) {
                            InProcessStream.this.serverStream.statsTraceCtx.streamClosed(status2);
                            this.serverStreamListener.closed(status);
                            return true;
                        }
                        while (true) {
                            InputStream next = messageProducerPoll.next();
                            if (next != null) {
                                try {
                                    next.close();
                                } catch (Throwable th) {
                                    InProcessTransport.log.log(Level.WARNING, "Exception closing stream", th);
                                }
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void serverClosed(Status status, Status status2) {
                internalCancel(status, status2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public synchronized boolean serverRequested(int i7) {
                try {
                    boolean z6 = false;
                    if (this.closed) {
                        return false;
                    }
                    int i8 = this.serverRequested;
                    boolean z7 = i8 > 0;
                    this.serverRequested = i8 + i7;
                    while (this.serverRequested > 0 && !this.serverReceiveQueue.isEmpty()) {
                        this.serverRequested--;
                        this.serverStreamListener.messagesAvailable(this.serverReceiveQueue.poll());
                    }
                    if (this.serverReceiveQueue.isEmpty() && this.serverNotifyHalfClose) {
                        this.serverNotifyHalfClose = false;
                        this.serverStreamListener.halfClosed();
                    }
                    boolean z8 = this.serverRequested > 0;
                    if (!z7 && z8) {
                        z6 = true;
                    }
                    return z6;
                } catch (Throwable th) {
                    throw th;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public synchronized void setListener(ServerStreamListener serverStreamListener) {
                this.serverStreamListener = serverStreamListener;
            }

            @Override // io.grpc.internal.ClientStream
            public void appendTimeoutInsight(InsightBuilder insightBuilder) {
            }

            @Override // io.grpc.internal.ClientStream
            public void cancel(Status status) {
                Status statusCleanStatus = InProcessTransport.cleanStatus(status, InProcessTransport.this.includeCauseWithStatus);
                if (internalCancel(statusCleanStatus, statusCleanStatus)) {
                    InProcessStream.this.serverStream.clientCancelled(status);
                    InProcessStream.this.streamClosed();
                }
            }

            @Override // io.grpc.internal.Stream
            public void flush() {
            }

            @Override // io.grpc.internal.ClientStream
            public Attributes getAttributes() {
                return InProcessTransport.this.attributes;
            }

            @Override // io.grpc.internal.ClientStream
            public synchronized void halfClose() {
                try {
                    if (this.closed) {
                        return;
                    }
                    if (this.serverReceiveQueue.isEmpty()) {
                        this.serverStreamListener.halfClosed();
                    } else {
                        this.serverNotifyHalfClose = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }

            @Override // io.grpc.internal.Stream
            public synchronized boolean isReady() {
                if (this.closed) {
                    return false;
                }
                return this.serverRequested > 0;
            }

            @Override // io.grpc.internal.Stream
            public void optimizeForDirectExecutor() {
            }

            @Override // io.grpc.internal.Stream
            public void request(int i7) {
                if (InProcessStream.this.serverStream.clientRequested(i7)) {
                    synchronized (this) {
                        try {
                            if (!this.closed) {
                                this.serverStreamListener.onReady();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }

            @Override // io.grpc.internal.ClientStream
            public void setAuthority(String str) {
                InProcessStream.this.authority = str;
            }

            @Override // io.grpc.internal.Stream
            public void setCompressor(Compressor compressor) {
            }

            @Override // io.grpc.internal.ClientStream
            public void setDeadline(Deadline deadline) {
                Metadata metadata = InProcessStream.this.headers;
                Metadata.Key<Long> key = GrpcUtil.TIMEOUT_KEY;
                metadata.discardAll(key);
                InProcessStream.this.headers.put(key, Long.valueOf(Math.max(0L, deadline.timeRemaining(TimeUnit.NANOSECONDS))));
            }

            @Override // io.grpc.internal.ClientStream
            public void setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {
            }

            @Override // io.grpc.internal.ClientStream
            public void setFullStreamDecompression(boolean z6) {
            }

            @Override // io.grpc.internal.ClientStream
            public void setMaxInboundMessageSize(int i7) {
            }

            @Override // io.grpc.internal.ClientStream
            public void setMaxOutboundMessageSize(int i7) {
            }

            @Override // io.grpc.internal.Stream
            public void setMessageCompression(boolean z6) {
            }

            @Override // io.grpc.internal.ClientStream
            public void start(ClientStreamListener clientStreamListener) {
                InProcessStream.this.serverStream.setListener(clientStreamListener);
                synchronized (InProcessTransport.this) {
                    try {
                        this.statsTraceCtx.clientOutboundHeaders();
                        InProcessTransport.this.streams.add(InProcessStream.this);
                        if (GrpcUtil.shouldBeCountedForInUse(this.callOptions)) {
                            InProcessTransport.this.inUseState.updateObjectInUse(InProcessStream.this, true);
                        }
                        InProcessTransport.this.serverTransportListener.streamCreated(InProcessStream.this.serverStream, InProcessStream.this.method.getFullMethodName(), InProcessStream.this.headers);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // io.grpc.internal.Stream
            public synchronized void writeMessage(InputStream inputStream) {
                try {
                    if (this.closed) {
                        return;
                    }
                    this.statsTraceCtx.outboundMessage(this.outboundSeqNo);
                    this.statsTraceCtx.outboundMessageSent(this.outboundSeqNo, -1L, -1L);
                    InProcessStream.this.serverStream.statsTraceCtx.inboundMessage(this.outboundSeqNo);
                    InProcessStream.this.serverStream.statsTraceCtx.inboundMessageRead(this.outboundSeqNo, -1L, -1L);
                    this.outboundSeqNo++;
                    SingleMessageProducer singleMessageProducer = new SingleMessageProducer(inputStream);
                    int i7 = this.serverRequested;
                    if (i7 > 0) {
                        this.serverRequested = i7 - 1;
                        this.serverStreamListener.messagesAvailable(singleMessageProducer);
                    } else {
                        this.serverReceiveQueue.add(singleMessageProducer);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void streamClosed() {
            synchronized (InProcessTransport.this) {
                try {
                    boolean zRemove = InProcessTransport.this.streams.remove(this);
                    if (GrpcUtil.shouldBeCountedForInUse(this.callOptions)) {
                        InProcessTransport.this.inUseState.updateObjectInUse(this, false);
                    }
                    if (InProcessTransport.this.streams.isEmpty() && zRemove && InProcessTransport.this.shutdown) {
                        InProcessTransport.this.notifyTerminated();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private class InProcessServerStream implements ServerStream {

            @GuardedBy("this")
            private Status clientNotifyStatus;

            @GuardedBy("this")
            private Metadata clientNotifyTrailers;

            @GuardedBy("this")
            private ArrayDeque<StreamListener.MessageProducer> clientReceiveQueue = new ArrayDeque<>();

            @GuardedBy("this")
            private int clientRequested;

            @GuardedBy("this")
            private ClientStreamListener clientStreamListener;

            @GuardedBy("this")
            private boolean closed;

            @GuardedBy("this")
            private int outboundSeqNo;
            final StatsTraceContext statsTraceCtx;

            InProcessServerStream(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata) {
                this.statsTraceCtx = StatsTraceContext.newServerContext(InProcessTransport.this.serverStreamTracerFactories, methodDescriptor.getFullMethodName(), metadata);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clientCancelled(Status status) {
                internalCancel(status);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public synchronized boolean clientRequested(int i7) {
                try {
                    boolean z6 = false;
                    if (this.closed) {
                        return false;
                    }
                    int i8 = this.clientRequested;
                    boolean z7 = i8 > 0;
                    this.clientRequested = i8 + i7;
                    while (this.clientRequested > 0 && !this.clientReceiveQueue.isEmpty()) {
                        this.clientRequested--;
                        this.clientStreamListener.messagesAvailable(this.clientReceiveQueue.poll());
                    }
                    if (this.closed) {
                        return false;
                    }
                    if (this.clientReceiveQueue.isEmpty() && this.clientNotifyStatus != null) {
                        this.closed = true;
                        InProcessStream.this.clientStream.statsTraceCtx.clientInboundTrailers(this.clientNotifyTrailers);
                        InProcessStream.this.clientStream.statsTraceCtx.streamClosed(this.clientNotifyStatus);
                        this.clientStreamListener.closed(this.clientNotifyStatus, this.clientNotifyTrailers);
                    }
                    boolean z8 = this.clientRequested > 0;
                    if (!z7 && z8) {
                        z6 = true;
                    }
                    return z6;
                } catch (Throwable th) {
                    throw th;
                }
            }

            private synchronized boolean internalCancel(Status status) {
                try {
                    if (this.closed) {
                        return false;
                    }
                    this.closed = true;
                    while (true) {
                        StreamListener.MessageProducer messageProducerPoll = this.clientReceiveQueue.poll();
                        if (messageProducerPoll == null) {
                            InProcessStream.this.clientStream.statsTraceCtx.streamClosed(status);
                            this.clientStreamListener.closed(status, new Metadata());
                            return true;
                        }
                        while (true) {
                            InputStream next = messageProducerPoll.next();
                            if (next != null) {
                                try {
                                    next.close();
                                } catch (Throwable th) {
                                    InProcessTransport.log.log(Level.WARNING, "Exception closing stream", th);
                                }
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }

            private void notifyClientClose(Status status, Metadata metadata) {
                Status statusCleanStatus = InProcessTransport.cleanStatus(status, InProcessTransport.this.includeCauseWithStatus);
                synchronized (this) {
                    try {
                        if (this.closed) {
                            return;
                        }
                        if (this.clientReceiveQueue.isEmpty()) {
                            this.closed = true;
                            InProcessStream.this.clientStream.statsTraceCtx.clientInboundTrailers(metadata);
                            InProcessStream.this.clientStream.statsTraceCtx.streamClosed(statusCleanStatus);
                            this.clientStreamListener.closed(statusCleanStatus, metadata);
                        } else {
                            this.clientNotifyStatus = statusCleanStatus;
                            this.clientNotifyTrailers = metadata;
                        }
                        InProcessStream.this.streamClosed();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public synchronized void setListener(ClientStreamListener clientStreamListener) {
                this.clientStreamListener = clientStreamListener;
            }

            @Override // io.grpc.internal.ServerStream
            public void cancel(Status status) {
                if (internalCancel(Status.CANCELLED.withDescription("server cancelled stream"))) {
                    InProcessStream.this.clientStream.serverClosed(status, status);
                    InProcessStream.this.streamClosed();
                }
            }

            @Override // io.grpc.internal.ServerStream
            public void close(Status status, Metadata metadata) {
                InProcessStream.this.clientStream.serverClosed(Status.OK, status);
                if (InProcessTransport.this.clientMaxInboundMetadataSize != Integer.MAX_VALUE) {
                    int iMetadataSize = InProcessTransport.metadataSize(metadata) + (status.getDescription() == null ? 0 : status.getDescription().length());
                    if (iMetadataSize > InProcessTransport.this.clientMaxInboundMetadataSize) {
                        status = Status.RESOURCE_EXHAUSTED.withDescription(String.format("Response header metadata larger than %d: %d", Integer.valueOf(InProcessTransport.this.clientMaxInboundMetadataSize), Integer.valueOf(iMetadataSize)));
                        metadata = new Metadata();
                    }
                }
                notifyClientClose(status, metadata);
            }

            @Override // io.grpc.internal.Stream
            public void flush() {
            }

            @Override // io.grpc.internal.ServerStream
            public Attributes getAttributes() {
                return InProcessTransport.this.serverStreamAttributes;
            }

            @Override // io.grpc.internal.ServerStream
            public String getAuthority() {
                return InProcessStream.this.authority;
            }

            @Override // io.grpc.internal.Stream
            public synchronized boolean isReady() {
                if (this.closed) {
                    return false;
                }
                return this.clientRequested > 0;
            }

            @Override // io.grpc.internal.Stream
            public void optimizeForDirectExecutor() {
            }

            @Override // io.grpc.internal.Stream
            public void request(int i7) {
                if (InProcessStream.this.clientStream.serverRequested(i7)) {
                    synchronized (this) {
                        try {
                            if (!this.closed) {
                                this.clientStreamListener.onReady();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }

            @Override // io.grpc.internal.Stream
            public void setCompressor(Compressor compressor) {
            }

            @Override // io.grpc.internal.ServerStream
            public void setDecompressor(Decompressor decompressor) {
            }

            @Override // io.grpc.internal.Stream
            public void setMessageCompression(boolean z6) {
            }

            @Override // io.grpc.internal.ServerStream
            public StatsTraceContext statsTraceContext() {
                return this.statsTraceCtx;
            }

            @Override // io.grpc.internal.ServerStream
            public int streamId() {
                return -1;
            }

            @Override // io.grpc.internal.ServerStream
            public void writeHeaders(Metadata metadata) {
                int iMetadataSize;
                if (InProcessTransport.this.clientMaxInboundMetadataSize != Integer.MAX_VALUE && (iMetadataSize = InProcessTransport.metadataSize(metadata)) > InProcessTransport.this.clientMaxInboundMetadataSize) {
                    Status statusWithDescription = Status.CANCELLED.withDescription("Client cancelled the RPC");
                    InProcessStream.this.clientStream.serverClosed(statusWithDescription, statusWithDescription);
                    notifyClientClose(Status.RESOURCE_EXHAUSTED.withDescription(String.format("Response header metadata larger than %d: %d", Integer.valueOf(InProcessTransport.this.clientMaxInboundMetadataSize), Integer.valueOf(iMetadataSize))), new Metadata());
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.closed) {
                            return;
                        }
                        InProcessStream.this.clientStream.statsTraceCtx.clientInboundHeaders();
                        this.clientStreamListener.headersRead(metadata);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // io.grpc.internal.Stream
            public synchronized void writeMessage(InputStream inputStream) {
                try {
                    if (this.closed) {
                        return;
                    }
                    this.statsTraceCtx.outboundMessage(this.outboundSeqNo);
                    this.statsTraceCtx.outboundMessageSent(this.outboundSeqNo, -1L, -1L);
                    InProcessStream.this.clientStream.statsTraceCtx.inboundMessage(this.outboundSeqNo);
                    InProcessStream.this.clientStream.statsTraceCtx.inboundMessageRead(this.outboundSeqNo, -1L, -1L);
                    this.outboundSeqNo++;
                    SingleMessageProducer singleMessageProducer = new SingleMessageProducer(inputStream);
                    int i7 = this.clientRequested;
                    if (i7 > 0) {
                        this.clientRequested = i7 - 1;
                        this.clientStreamListener.messagesAvailable(singleMessageProducer);
                    } else {
                        this.clientReceiveQueue.add(singleMessageProducer);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }

            @Override // io.grpc.internal.ServerStream
            public void setListener(ServerStreamListener serverStreamListener) {
                InProcessStream.this.clientStream.setListener(serverStreamListener);
            }
        }

        private InProcessStream(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, String str) {
            this.method = (MethodDescriptor) Preconditions.checkNotNull(methodDescriptor, "method");
            this.headers = (Metadata) Preconditions.checkNotNull(metadata, "headers");
            this.callOptions = (CallOptions) Preconditions.checkNotNull(callOptions, "callOptions");
            this.authority = str;
            this.clientStream = new InProcessClientStream(callOptions, metadata);
            this.serverStream = new InProcessServerStream(methodDescriptor, metadata);
        }
    }

    private static class SingleMessageProducer implements StreamListener.MessageProducer {
        private InputStream message;

        @Override // io.grpc.internal.StreamListener.MessageProducer
        @Nullable
        public InputStream next() {
            InputStream inputStream = this.message;
            this.message = null;
            return inputStream;
        }

        private SingleMessageProducer(InputStream inputStream) {
            this.message = inputStream;
        }
    }

    private InProcessTransport(String str, int i7, String str2, String str3, Attributes attributes, Optional<ServerListener> optional, boolean z6) {
        this.streams = new HashSet();
        this.inUseState = new InUseStateAggregator<InProcessStream>() { // from class: io.grpc.inprocess.InProcessTransport.1
            @Override // io.grpc.internal.InUseStateAggregator
            protected void handleInUse() {
                InProcessTransport.this.clientTransportListener.transportInUse(true);
            }

            @Override // io.grpc.internal.InUseStateAggregator
            protected void handleNotInUse() {
                InProcessTransport.this.clientTransportListener.transportInUse(false);
            }
        };
        this.name = str;
        this.clientMaxInboundMetadataSize = i7;
        this.authority = str2;
        this.userAgent = GrpcUtil.getGrpcUserAgent("inprocess", str3);
        Preconditions.checkNotNull(attributes, "eagAttrs");
        this.attributes = Attributes.newBuilder().set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.PRIVACY_AND_INTEGRITY).set(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS, attributes).set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, new InProcessSocketAddress(str)).set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InProcessSocketAddress(str)).build();
        this.optionalServerListener = optional;
        this.logId = InternalLogId.allocate((Class<?>) InProcessTransport.class, str);
        this.includeCauseWithStatus = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status cleanStatus(Status status, boolean z6) {
        if (status == null) {
            return null;
        }
        Status statusWithDescription = Status.fromCodeValue(status.getCode().value()).withDescription(status.getDescription());
        return z6 ? statusWithDescription.withCause(status.getCause()) : statusWithDescription;
    }

    private ClientStream failedClientStream(final StatsTraceContext statsTraceContext, final Status status) {
        return new NoopClientStream() { // from class: io.grpc.inprocess.InProcessTransport.4
            @Override // io.grpc.internal.NoopClientStream, io.grpc.internal.ClientStream
            public void start(ClientStreamListener clientStreamListener) {
                statsTraceContext.clientOutboundHeaders();
                statsTraceContext.streamClosed(status);
                clientStreamListener.closed(status, new Metadata());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int metadataSize(Metadata metadata) {
        byte[][] bArrSerialize = InternalMetadata.serialize(metadata);
        if (bArrSerialize == null) {
            return 0;
        }
        long length = 0;
        for (int i7 = 0; i7 < bArrSerialize.length; i7 += 2) {
            length += (long) (bArrSerialize[i7].length + 32 + bArrSerialize[i7 + 1].length);
        }
        return (int) Math.min(length, 2147483647L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifyShutdown(Status status) {
        if (this.shutdown) {
            return;
        }
        this.shutdown = true;
        this.clientTransportListener.transportShutdown(status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifyTerminated() {
        try {
            if (this.terminated) {
                return;
            }
            this.terminated = true;
            ScheduledExecutorService scheduledExecutorService = this.serverScheduler;
            if (scheduledExecutorService != null) {
                this.serverScheduler = this.serverSchedulerPool.returnObject(scheduledExecutorService);
            }
            this.clientTransportListener.transportTerminated();
            ServerTransportListener serverTransportListener = this.serverTransportListener;
            if (serverTransportListener != null) {
                serverTransportListener.transportTerminated();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.grpc.internal.ConnectionClientTransport
    public Attributes getAttributes() {
        return this.attributes;
    }

    @Override // io.grpc.InternalWithLogId
    public InternalLogId getLogId() {
        return this.logId;
    }

    @Override // io.grpc.internal.ServerTransport
    public ScheduledExecutorService getScheduledExecutorService() {
        return this.serverScheduler;
    }

    @Override // io.grpc.InternalInstrumented
    public ListenableFuture<InternalChannelz.SocketStats> getStats() {
        SettableFuture settableFutureCreate = SettableFuture.create();
        settableFutureCreate.set(null);
        return settableFutureCreate;
    }

    @Override // io.grpc.internal.ClientTransport
    public synchronized ClientStream newStream(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions) {
        int iMetadataSize;
        int i7;
        if (this.shutdownStatus != null) {
            return failedClientStream(StatsTraceContext.newClientContext(callOptions, this.attributes, metadata), this.shutdownStatus);
        }
        metadata.put(GrpcUtil.USER_AGENT_KEY, this.userAgent);
        return (this.serverMaxInboundMetadataSize == Integer.MAX_VALUE || (iMetadataSize = metadataSize(metadata)) <= (i7 = this.serverMaxInboundMetadataSize)) ? new InProcessStream(methodDescriptor, metadata, callOptions, this.authority).clientStream : failedClientStream(StatsTraceContext.newClientContext(callOptions, this.attributes, metadata), Status.RESOURCE_EXHAUSTED.withDescription(String.format("Request metadata larger than %d: %d", Integer.valueOf(i7), Integer.valueOf(iMetadataSize))));
    }

    @Override // io.grpc.internal.ClientTransport
    public synchronized void ping(final ClientTransport.PingCallback pingCallback, Executor executor) {
        try {
            if (this.terminated) {
                final Status status = this.shutdownStatus;
                executor.execute(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport.5
                    @Override // java.lang.Runnable
                    public void run() {
                        pingCallback.onFailure(status.asRuntimeException());
                    }
                });
            } else {
                executor.execute(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport.6
                    @Override // java.lang.Runnable
                    public void run() {
                        pingCallback.onSuccess(0L);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public synchronized void shutdown(Status status) {
        if (this.shutdown) {
            return;
        }
        this.shutdownStatus = status;
        notifyShutdown(status);
        if (this.streams.isEmpty()) {
            notifyTerminated();
        }
    }

    @Override // io.grpc.internal.ServerTransport, io.grpc.internal.ManagedClientTransport
    public void shutdownNow(Status status) {
        Preconditions.checkNotNull(status, "reason");
        synchronized (this) {
            try {
                shutdown(status);
                if (this.terminated) {
                    return;
                }
                Iterator it = new ArrayList(this.streams).iterator();
                while (it.hasNext()) {
                    ((InProcessStream) it.next()).clientStream.cancel(status);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.grpc.internal.ManagedClientTransport
    @CheckReturnValue
    public synchronized Runnable start(ManagedClientTransport.Listener listener) {
        try {
            this.clientTransportListener = listener;
            if (this.optionalServerListener.isPresent()) {
                this.serverScheduler = this.serverSchedulerPool.getObject();
                this.serverTransportListener = this.optionalServerListener.get().transportCreated(this);
            } else {
                InProcessServer inProcessServerFindServer = InProcessServer.findServer(this.name);
                if (inProcessServerFindServer != null) {
                    this.serverMaxInboundMetadataSize = inProcessServerFindServer.getMaxInboundMetadataSize();
                    ObjectPool<ScheduledExecutorService> scheduledExecutorServicePool = inProcessServerFindServer.getScheduledExecutorServicePool();
                    this.serverSchedulerPool = scheduledExecutorServicePool;
                    this.serverScheduler = scheduledExecutorServicePool.getObject();
                    this.serverStreamTracerFactories = inProcessServerFindServer.getStreamTracerFactories();
                    this.serverTransportListener = inProcessServerFindServer.register(this);
                }
            }
            if (this.serverTransportListener != null) {
                return new Runnable() { // from class: io.grpc.inprocess.InProcessTransport.3
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (InProcessTransport.this) {
                            Attributes attributesBuild = Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, new InProcessSocketAddress(InProcessTransport.this.name)).set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, new InProcessSocketAddress(InProcessTransport.this.name)).build();
                            InProcessTransport inProcessTransport = InProcessTransport.this;
                            inProcessTransport.serverStreamAttributes = inProcessTransport.serverTransportListener.transportReady(attributesBuild);
                            InProcessTransport.this.clientTransportListener.transportReady();
                        }
                    }
                };
            }
            final Status statusWithDescription = Status.UNAVAILABLE.withDescription("Could not find server: " + this.name);
            this.shutdownStatus = statusWithDescription;
            return new Runnable() { // from class: io.grpc.inprocess.InProcessTransport.2
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (InProcessTransport.this) {
                        InProcessTransport.this.notifyShutdown(statusWithDescription);
                        InProcessTransport.this.notifyTerminated();
                    }
                }
            };
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("logId", this.logId.getId()).add("name", this.name).toString();
    }

    @Override // io.grpc.internal.ServerTransport
    public synchronized void shutdown() {
        shutdown(Status.UNAVAILABLE.withDescription("InProcessTransport shutdown by the server-side"));
    }

    public InProcessTransport(String str, int i7, String str2, String str3, Attributes attributes, boolean z6) {
        this(str, i7, str2, str3, attributes, Optional.absent(), z6);
    }

    InProcessTransport(String str, int i7, String str2, String str3, Attributes attributes, ObjectPool<ScheduledExecutorService> objectPool, List<ServerStreamTracer.Factory> list, ServerListener serverListener) {
        this(str, i7, str2, str3, attributes, Optional.of(serverListener), false);
        this.serverMaxInboundMetadataSize = i7;
        this.serverSchedulerPool = objectPool;
        this.serverStreamTracerFactories = list;
    }
}
