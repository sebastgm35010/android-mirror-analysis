package io.grpc.internal;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.net.HttpHeaders;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.Attributes;
import io.grpc.BinaryLog;
import io.grpc.CompressorRegistry;
import io.grpc.Context;
import io.grpc.Contexts;
import io.grpc.Deadline;
import io.grpc.Decompressor;
import io.grpc.DecompressorRegistry;
import io.grpc.HandlerRegistry;
import io.grpc.InternalChannelz;
import io.grpc.InternalInstrumented;
import io.grpc.InternalLogId;
import io.grpc.InternalServerInterceptors;
import io.grpc.Metadata;
import io.grpc.Server;
import io.grpc.ServerCall;
import io.grpc.ServerCallHandler;
import io.grpc.ServerInterceptor;
import io.grpc.ServerMethodDefinition;
import io.grpc.ServerServiceDefinition;
import io.grpc.ServerTransportFilter;
import io.grpc.Status;
import j0.b;
import j0.c;
import j0.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes7.dex */
public final class ServerImpl extends Server implements InternalInstrumented<InternalChannelz.ServerStats> {

    @GuardedBy("lock")
    private int activeTransportServers;
    private final BinaryLog binlog;
    private final InternalChannelz channelz;
    private final CompressorRegistry compressorRegistry;
    private final DecompressorRegistry decompressorRegistry;
    private Executor executor;
    private final ObjectPool<? extends Executor> executorPool;
    private final HandlerRegistry fallbackRegistry;
    private final long handshakeTimeoutMillis;
    private final ServerInterceptor[] interceptors;
    private final InternalLogId logId;
    private final HandlerRegistry registry;
    private final Context rootContext;
    private final CallTracer serverCallTracer;

    @GuardedBy("lock")
    private boolean serverShutdownCallbackInvoked;

    @GuardedBy("lock")
    private boolean shutdown;

    @GuardedBy("lock")
    private Status shutdownNowStatus;

    @GuardedBy("lock")
    private boolean started;

    @GuardedBy("lock")
    private boolean terminated;
    private final Deadline.Ticker ticker;
    private final List<ServerTransportFilter> transportFilters;
    private final List<? extends InternalServer> transportServers;

    @GuardedBy("lock")
    private boolean transportServersTerminated;
    private static final Logger log = Logger.getLogger(ServerImpl.class.getName());
    private static final ServerStreamListener NOOP_LISTENER = new NoopListener();
    private final Object lock = new Object();

    @GuardedBy("lock")
    private final Set<ServerTransport> transports = new HashSet();

    @VisibleForTesting
    static final class ContextCloser implements Runnable {
        private final Throwable cause;
        private final Context.CancellableContext context;

        ContextCloser(Context.CancellableContext cancellableContext, Throwable th) {
            this.context = cancellableContext;
            this.cause = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.context.cancel(this.cause);
        }
    }

    @VisibleForTesting
    static final class JumpToApplicationThreadServerStreamListener implements ServerStreamListener {
        private final Executor callExecutor;
        private final Executor cancelExecutor;
        private final Context.CancellableContext context;
        private ServerStreamListener listener;
        private final ServerStream stream;
        private final d tag;

        public JumpToApplicationThreadServerStreamListener(Executor executor, Executor executor2, ServerStream serverStream, Context.CancellableContext cancellableContext, d dVar) {
            this.callExecutor = executor;
            this.cancelExecutor = executor2;
            this.stream = serverStream;
            this.context = cancellableContext;
            this.tag = dVar;
        }

        private void closedInternal(final Status status) {
            if (!status.isOk()) {
                this.cancelExecutor.execute(new ContextCloser(this.context, status.getCause()));
            }
            final b bVarF = c.f();
            this.callExecutor.execute(new ContextRunnable() { // from class: io.grpc.internal.ServerImpl.JumpToApplicationThreadServerStreamListener.1Closed
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(JumpToApplicationThreadServerStreamListener.this.context);
                }

                @Override // io.grpc.internal.ContextRunnable
                public void runInContext() {
                    c.h("ServerCallListener(app).closed", JumpToApplicationThreadServerStreamListener.this.tag);
                    c.e(bVarF);
                    try {
                        JumpToApplicationThreadServerStreamListener.this.getListener().closed(status);
                    } finally {
                        c.j("ServerCallListener(app).closed", JumpToApplicationThreadServerStreamListener.this.tag);
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ServerStreamListener getListener() {
            ServerStreamListener serverStreamListener = this.listener;
            if (serverStreamListener != null) {
                return serverStreamListener;
            }
            throw new IllegalStateException("listener unset");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void internalClose(Throwable th) {
            this.stream.close(Status.UNKNOWN.withCause(th), new Metadata());
        }

        @Override // io.grpc.internal.ServerStreamListener
        public void closed(Status status) {
            c.h("ServerStreamListener.closed", this.tag);
            try {
                closedInternal(status);
            } finally {
                c.j("ServerStreamListener.closed", this.tag);
            }
        }

        @Override // io.grpc.internal.ServerStreamListener
        public void halfClosed() {
            c.h("ServerStreamListener.halfClosed", this.tag);
            final b bVarF = c.f();
            try {
                this.callExecutor.execute(new ContextRunnable() { // from class: io.grpc.internal.ServerImpl.JumpToApplicationThreadServerStreamListener.1HalfClosed
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(JumpToApplicationThreadServerStreamListener.this.context);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public void runInContext() {
                        c.h("ServerCallListener(app).halfClosed", JumpToApplicationThreadServerStreamListener.this.tag);
                        c.e(bVarF);
                        try {
                            JumpToApplicationThreadServerStreamListener.this.getListener().halfClosed();
                            c.j("ServerCallListener(app).halfClosed", JumpToApplicationThreadServerStreamListener.this.tag);
                        } catch (Throwable th) {
                            try {
                                JumpToApplicationThreadServerStreamListener.this.internalClose(th);
                                throw th;
                            } catch (Throwable th2) {
                                c.j("ServerCallListener(app).halfClosed", JumpToApplicationThreadServerStreamListener.this.tag);
                                throw th2;
                            }
                        }
                    }
                });
            } finally {
                c.j("ServerStreamListener.halfClosed", this.tag);
            }
        }

        @Override // io.grpc.internal.StreamListener
        public void messagesAvailable(final StreamListener.MessageProducer messageProducer) {
            c.h("ServerStreamListener.messagesAvailable", this.tag);
            final b bVarF = c.f();
            try {
                this.callExecutor.execute(new ContextRunnable() { // from class: io.grpc.internal.ServerImpl.JumpToApplicationThreadServerStreamListener.1MessagesAvailable
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(JumpToApplicationThreadServerStreamListener.this.context);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public void runInContext() {
                        c.h("ServerCallListener(app).messagesAvailable", JumpToApplicationThreadServerStreamListener.this.tag);
                        c.e(bVarF);
                        try {
                            JumpToApplicationThreadServerStreamListener.this.getListener().messagesAvailable(messageProducer);
                            c.j("ServerCallListener(app).messagesAvailable", JumpToApplicationThreadServerStreamListener.this.tag);
                        } catch (Throwable th) {
                            try {
                                JumpToApplicationThreadServerStreamListener.this.internalClose(th);
                                throw th;
                            } catch (Throwable th2) {
                                c.j("ServerCallListener(app).messagesAvailable", JumpToApplicationThreadServerStreamListener.this.tag);
                                throw th2;
                            }
                        }
                    }
                });
            } finally {
                c.j("ServerStreamListener.messagesAvailable", this.tag);
            }
        }

        @Override // io.grpc.internal.StreamListener
        public void onReady() {
            c.h("ServerStreamListener.onReady", this.tag);
            final b bVarF = c.f();
            try {
                this.callExecutor.execute(new ContextRunnable() { // from class: io.grpc.internal.ServerImpl.JumpToApplicationThreadServerStreamListener.1OnReady
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(JumpToApplicationThreadServerStreamListener.this.context);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public void runInContext() {
                        c.h("ServerCallListener(app).onReady", JumpToApplicationThreadServerStreamListener.this.tag);
                        c.e(bVarF);
                        try {
                            JumpToApplicationThreadServerStreamListener.this.getListener().onReady();
                            c.j("ServerCallListener(app).onReady", JumpToApplicationThreadServerStreamListener.this.tag);
                        } catch (Throwable th) {
                            try {
                                JumpToApplicationThreadServerStreamListener.this.internalClose(th);
                                throw th;
                            } catch (Throwable th2) {
                                c.j("ServerCallListener(app).onReady", JumpToApplicationThreadServerStreamListener.this.tag);
                                throw th2;
                            }
                        }
                    }
                });
            } finally {
                c.j("ServerStreamListener.onReady", this.tag);
            }
        }

        @VisibleForTesting
        void setListener(ServerStreamListener serverStreamListener) {
            Preconditions.checkNotNull(serverStreamListener, "listener must not be null");
            Preconditions.checkState(this.listener == null, "Listener already set");
            this.listener = serverStreamListener;
        }
    }

    private static final class NoopListener implements ServerStreamListener {
        private NoopListener() {
        }

        @Override // io.grpc.internal.ServerStreamListener
        public void closed(Status status) {
        }

        @Override // io.grpc.internal.ServerStreamListener
        public void halfClosed() {
        }

        @Override // io.grpc.internal.StreamListener
        public void messagesAvailable(StreamListener.MessageProducer messageProducer) {
            while (true) {
                InputStream next = messageProducer.next();
                if (next == null) {
                    return;
                }
                try {
                    next.close();
                } catch (IOException e7) {
                    while (true) {
                        InputStream next2 = messageProducer.next();
                        if (next2 == null) {
                            throw new RuntimeException(e7);
                        }
                        try {
                            next2.close();
                        } catch (IOException e8) {
                            ServerImpl.log.log(Level.WARNING, "Exception closing stream", (Throwable) e8);
                        }
                    }
                }
            }
        }

        @Override // io.grpc.internal.StreamListener
        public void onReady() {
        }
    }

    private final class ServerListenerImpl implements ServerListener {
        private ServerListenerImpl() {
        }

        @Override // io.grpc.internal.ServerListener
        public void serverShutdown() {
            synchronized (ServerImpl.this.lock) {
                try {
                    ServerImpl.access$410(ServerImpl.this);
                    if (ServerImpl.this.activeTransportServers != 0) {
                        return;
                    }
                    ArrayList<ServerTransport> arrayList = new ArrayList(ServerImpl.this.transports);
                    Status status = ServerImpl.this.shutdownNowStatus;
                    ServerImpl.this.serverShutdownCallbackInvoked = true;
                    for (ServerTransport serverTransport : arrayList) {
                        if (status == null) {
                            serverTransport.shutdown();
                        } else {
                            serverTransport.shutdownNow(status);
                        }
                    }
                    synchronized (ServerImpl.this.lock) {
                        ServerImpl.this.transportServersTerminated = true;
                        ServerImpl.this.checkForTermination();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.grpc.internal.ServerListener
        public ServerTransportListener transportCreated(ServerTransport serverTransport) {
            synchronized (ServerImpl.this.lock) {
                ServerImpl.this.transports.add(serverTransport);
            }
            ServerTransportListenerImpl serverTransportListenerImpl = ServerImpl.this.new ServerTransportListenerImpl(serverTransport);
            serverTransportListenerImpl.init();
            return serverTransportListenerImpl;
        }
    }

    private final class ServerTransportListenerImpl implements ServerTransportListener {
        private Attributes attributes;
        private Future<?> handshakeTimeoutFuture;
        private final ServerTransport transport;

        ServerTransportListenerImpl(ServerTransport serverTransport) {
            this.transport = serverTransport;
        }

        private Context.CancellableContext createContext(Metadata metadata, StatsTraceContext statsTraceContext) {
            Long l6 = (Long) metadata.get(GrpcUtil.TIMEOUT_KEY);
            Context contextWithValue = statsTraceContext.serverFilterContext(ServerImpl.this.rootContext).withValue(io.grpc.InternalServer.SERVER_CONTEXT_KEY, ServerImpl.this);
            return l6 == null ? contextWithValue.withCancellation() : contextWithValue.withDeadline(Deadline.after(l6.longValue(), TimeUnit.NANOSECONDS, ServerImpl.this.ticker), this.transport.getScheduledExecutorService());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <ReqT, RespT> ServerStreamListener startCall(ServerStream serverStream, String str, ServerMethodDefinition<ReqT, RespT> serverMethodDefinition, Metadata metadata, Context.CancellableContext cancellableContext, StatsTraceContext statsTraceContext, d dVar) {
            statsTraceContext.serverCallStarted(new ServerCallInfoImpl(serverMethodDefinition.getMethodDescriptor(), serverStream.getAttributes(), serverStream.getAuthority()));
            ServerCallHandler<ReqT, RespT> serverCallHandler = serverMethodDefinition.getServerCallHandler();
            for (ServerInterceptor serverInterceptor : ServerImpl.this.interceptors) {
                serverCallHandler = InternalServerInterceptors.interceptCallHandler(serverInterceptor, serverCallHandler);
            }
            ServerMethodDefinition<ReqT, RespT> serverMethodDefinitionWithServerCallHandler = serverMethodDefinition.withServerCallHandler(serverCallHandler);
            if (ServerImpl.this.binlog != null) {
                serverMethodDefinitionWithServerCallHandler = (ServerMethodDefinition<ReqT, RespT>) ServerImpl.this.binlog.wrapMethodDefinition(serverMethodDefinitionWithServerCallHandler);
            }
            return startWrappedCall(str, serverMethodDefinitionWithServerCallHandler, serverStream, metadata, cancellableContext, dVar);
        }

        private <WReqT, WRespT> ServerStreamListener startWrappedCall(String str, ServerMethodDefinition<WReqT, WRespT> serverMethodDefinition, ServerStream serverStream, Metadata metadata, Context.CancellableContext cancellableContext, d dVar) {
            ServerCallImpl serverCallImpl = new ServerCallImpl(serverStream, serverMethodDefinition.getMethodDescriptor(), metadata, cancellableContext, ServerImpl.this.decompressorRegistry, ServerImpl.this.compressorRegistry, ServerImpl.this.serverCallTracer, dVar);
            ServerCall.Listener<WReqT> listenerStartCall = serverMethodDefinition.getServerCallHandler().startCall(serverCallImpl, metadata);
            if (listenerStartCall != null) {
                return serverCallImpl.newServerStreamListener(listenerStartCall);
            }
            throw new NullPointerException("startCall() returned a null listener for method " + str);
        }

        private void streamCreatedInternal(ServerStream serverStream, String str, Metadata metadata, d dVar) {
            Executor serializingExecutor;
            if (ServerImpl.this.executor == MoreExecutors.directExecutor()) {
                serializingExecutor = new SerializeReentrantCallsDirectExecutor();
                serverStream.optimizeForDirectExecutor();
            } else {
                serializingExecutor = new SerializingExecutor(ServerImpl.this.executor);
            }
            Executor executor = serializingExecutor;
            Metadata.Key<String> key = GrpcUtil.MESSAGE_ENCODING_KEY;
            if (metadata.containsKey(key)) {
                String str2 = (String) metadata.get(key);
                Decompressor decompressorLookupDecompressor = ServerImpl.this.decompressorRegistry.lookupDecompressor(str2);
                if (decompressorLookupDecompressor == null) {
                    serverStream.setListener(ServerImpl.NOOP_LISTENER);
                    serverStream.close(Status.UNIMPLEMENTED.withDescription(String.format("Can't find decompressor for %s", str2)), new Metadata());
                    return;
                }
                serverStream.setDecompressor(decompressorLookupDecompressor);
            }
            StatsTraceContext statsTraceContext = (StatsTraceContext) Preconditions.checkNotNull(serverStream.statsTraceContext(), "statsTraceCtx not present from stream");
            Context.CancellableContext cancellableContextCreateContext = createContext(metadata, statsTraceContext);
            b bVarF = c.f();
            JumpToApplicationThreadServerStreamListener jumpToApplicationThreadServerStreamListener = new JumpToApplicationThreadServerStreamListener(executor, ServerImpl.this.executor, serverStream, cancellableContextCreateContext, dVar);
            serverStream.setListener(jumpToApplicationThreadServerStreamListener);
            executor.execute(new ContextRunnable(cancellableContextCreateContext, dVar, bVarF, str, serverStream, metadata, statsTraceContext, jumpToApplicationThreadServerStreamListener) { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1StreamCreated
                final /* synthetic */ Context.CancellableContext val$context;
                final /* synthetic */ Metadata val$headers;
                final /* synthetic */ JumpToApplicationThreadServerStreamListener val$jumpListener;
                final /* synthetic */ b val$link;
                final /* synthetic */ String val$methodName;
                final /* synthetic */ StatsTraceContext val$statsTraceCtx;
                final /* synthetic */ ServerStream val$stream;
                final /* synthetic */ d val$tag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(cancellableContextCreateContext);
                    this.val$context = cancellableContextCreateContext;
                    this.val$tag = dVar;
                    this.val$link = bVarF;
                    this.val$methodName = str;
                    this.val$stream = serverStream;
                    this.val$headers = metadata;
                    this.val$statsTraceCtx = statsTraceContext;
                    this.val$jumpListener = jumpToApplicationThreadServerStreamListener;
                }

                private void runInternal() {
                    ServerStreamListener serverStreamListener = ServerImpl.NOOP_LISTENER;
                    try {
                        ServerMethodDefinition<?, ?> serverMethodDefinitionLookupMethod = ServerImpl.this.registry.lookupMethod(this.val$methodName);
                        if (serverMethodDefinitionLookupMethod == null) {
                            serverMethodDefinitionLookupMethod = ServerImpl.this.fallbackRegistry.lookupMethod(this.val$methodName, this.val$stream.getAuthority());
                        }
                        ServerMethodDefinition<?, ?> serverMethodDefinition = serverMethodDefinitionLookupMethod;
                        if (serverMethodDefinition != null) {
                            this.val$jumpListener.setListener(ServerTransportListenerImpl.this.startCall(this.val$stream, this.val$methodName, serverMethodDefinition, this.val$headers, this.val$context, this.val$statsTraceCtx, this.val$tag));
                            this.val$context.addListener(new Context.CancellationListener() { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1StreamCreated.1ServerStreamCancellationListener
                                @Override // io.grpc.Context.CancellationListener
                                public void cancelled(Context context) {
                                    Status statusStatusFromCancelled = Contexts.statusFromCancelled(context);
                                    if (Status.DEADLINE_EXCEEDED.getCode().equals(statusStatusFromCancelled.getCode())) {
                                        C1StreamCreated.this.val$stream.cancel(statusStatusFromCancelled);
                                    }
                                }
                            }, MoreExecutors.directExecutor());
                            return;
                        }
                        this.val$stream.close(Status.UNIMPLEMENTED.withDescription("Method not found: " + this.val$methodName), new Metadata());
                        this.val$context.cancel(null);
                        this.val$jumpListener.setListener(serverStreamListener);
                    } catch (Throwable th) {
                        try {
                            this.val$stream.close(Status.fromThrowable(th), new Metadata());
                            this.val$context.cancel(null);
                            throw th;
                        } catch (Throwable th2) {
                            this.val$jumpListener.setListener(serverStreamListener);
                            throw th2;
                        }
                    }
                }

                @Override // io.grpc.internal.ContextRunnable
                public void runInContext() {
                    c.h("ServerTransportListener$StreamCreated.startCall", this.val$tag);
                    c.e(this.val$link);
                    try {
                        runInternal();
                    } finally {
                        c.j("ServerTransportListener$StreamCreated.startCall", this.val$tag);
                    }
                }
            });
        }

        public void init() {
            if (ServerImpl.this.handshakeTimeoutMillis != Long.MAX_VALUE) {
                this.handshakeTimeoutFuture = this.transport.getScheduledExecutorService().schedule(new Runnable() { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1TransportShutdownNow
                    @Override // java.lang.Runnable
                    public void run() {
                        ServerTransportListenerImpl.this.transport.shutdownNow(Status.CANCELLED.withDescription("Handshake timeout exceeded"));
                    }
                }, ServerImpl.this.handshakeTimeoutMillis, TimeUnit.MILLISECONDS);
            } else {
                this.handshakeTimeoutFuture = new FutureTask(new Runnable() { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                }, null);
            }
            ServerImpl.this.channelz.addServerSocket(ServerImpl.this, this.transport);
        }

        @Override // io.grpc.internal.ServerTransportListener
        public void streamCreated(ServerStream serverStream, String str, Metadata metadata) {
            d dVarB = c.b(str, serverStream.streamId());
            c.h("ServerTransportListener.streamCreated", dVarB);
            try {
                streamCreatedInternal(serverStream, str, metadata, dVarB);
            } finally {
                c.j("ServerTransportListener.streamCreated", dVarB);
            }
        }

        @Override // io.grpc.internal.ServerTransportListener
        public Attributes transportReady(Attributes attributes) {
            this.handshakeTimeoutFuture.cancel(false);
            this.handshakeTimeoutFuture = null;
            for (ServerTransportFilter serverTransportFilter : ServerImpl.this.transportFilters) {
                attributes = (Attributes) Preconditions.checkNotNull(serverTransportFilter.transportReady(attributes), "Filter %s returned null", serverTransportFilter);
            }
            this.attributes = attributes;
            return attributes;
        }

        @Override // io.grpc.internal.ServerTransportListener
        public void transportTerminated() {
            Future<?> future = this.handshakeTimeoutFuture;
            if (future != null) {
                future.cancel(false);
                this.handshakeTimeoutFuture = null;
            }
            Iterator it = ServerImpl.this.transportFilters.iterator();
            while (it.hasNext()) {
                ((ServerTransportFilter) it.next()).transportTerminated(this.attributes);
            }
            ServerImpl.this.transportClosed(this.transport);
        }
    }

    ServerImpl(AbstractServerImplBuilder<?> abstractServerImplBuilder, List<? extends InternalServer> list, Context context) {
        this.executorPool = (ObjectPool) Preconditions.checkNotNull(abstractServerImplBuilder.executorPool, "executorPool");
        this.registry = (HandlerRegistry) Preconditions.checkNotNull(abstractServerImplBuilder.registryBuilder.build(), "registryBuilder");
        this.fallbackRegistry = (HandlerRegistry) Preconditions.checkNotNull(abstractServerImplBuilder.fallbackRegistry, "fallbackRegistry");
        Preconditions.checkNotNull(list, "transportServers");
        Preconditions.checkArgument(!list.isEmpty(), "no servers provided");
        this.transportServers = new ArrayList(list);
        this.logId = InternalLogId.allocate(HttpHeaders.SERVER, String.valueOf(getListenSocketsIgnoringLifecycle()));
        this.rootContext = ((Context) Preconditions.checkNotNull(context, "rootContext")).fork();
        this.decompressorRegistry = abstractServerImplBuilder.decompressorRegistry;
        this.compressorRegistry = abstractServerImplBuilder.compressorRegistry;
        this.transportFilters = Collections.unmodifiableList(new ArrayList(abstractServerImplBuilder.transportFilters));
        List<ServerInterceptor> list2 = abstractServerImplBuilder.interceptors;
        this.interceptors = (ServerInterceptor[]) list2.toArray(new ServerInterceptor[list2.size()]);
        this.handshakeTimeoutMillis = abstractServerImplBuilder.handshakeTimeoutMillis;
        this.binlog = abstractServerImplBuilder.binlog;
        InternalChannelz internalChannelz = abstractServerImplBuilder.channelz;
        this.channelz = internalChannelz;
        this.serverCallTracer = abstractServerImplBuilder.callTracerFactory.create();
        this.ticker = (Deadline.Ticker) Preconditions.checkNotNull(abstractServerImplBuilder.ticker, "ticker");
        internalChannelz.addServer(this);
    }

    static /* synthetic */ int access$410(ServerImpl serverImpl) {
        int i7 = serverImpl.activeTransportServers;
        serverImpl.activeTransportServers = i7 - 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForTermination() {
        synchronized (this.lock) {
            try {
                if (this.shutdown && this.transports.isEmpty() && this.transportServersTerminated) {
                    if (this.terminated) {
                        throw new AssertionError("Server already terminated");
                    }
                    this.terminated = true;
                    this.channelz.removeServer(this);
                    Executor executor = this.executor;
                    if (executor != null) {
                        this.executor = this.executorPool.returnObject(executor);
                    }
                    this.lock.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private List<SocketAddress> getListenSocketsIgnoringLifecycle() {
        List<SocketAddress> listUnmodifiableList;
        synchronized (this.lock) {
            try {
                ArrayList arrayList = new ArrayList(this.transportServers.size());
                Iterator<? extends InternalServer> it = this.transportServers.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getListenSocketAddress());
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return listUnmodifiableList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void transportClosed(ServerTransport serverTransport) {
        synchronized (this.lock) {
            try {
                if (!this.transports.remove(serverTransport)) {
                    throw new AssertionError("Transport already removed");
                }
                this.channelz.removeServerSocket(this, serverTransport);
                checkForTermination();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.grpc.Server
    public boolean awaitTermination(long j7, TimeUnit timeUnit) throws InterruptedException {
        boolean z6;
        synchronized (this.lock) {
            try {
                long jNanoTime = System.nanoTime() + timeUnit.toNanos(j7);
                while (!this.terminated) {
                    long jNanoTime2 = jNanoTime - System.nanoTime();
                    if (jNanoTime2 <= 0) {
                        break;
                    }
                    TimeUnit.NANOSECONDS.timedWait(this.lock, jNanoTime2);
                }
                z6 = this.terminated;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // io.grpc.Server
    public List<ServerServiceDefinition> getImmutableServices() {
        return this.registry.getServices();
    }

    @Override // io.grpc.Server
    public List<SocketAddress> getListenSockets() {
        List<SocketAddress> listenSocketsIgnoringLifecycle;
        synchronized (this.lock) {
            Preconditions.checkState(this.started, "Not started");
            Preconditions.checkState(!this.terminated, "Already terminated");
            listenSocketsIgnoringLifecycle = getListenSocketsIgnoringLifecycle();
        }
        return listenSocketsIgnoringLifecycle;
    }

    @Override // io.grpc.InternalWithLogId
    public InternalLogId getLogId() {
        return this.logId;
    }

    @Override // io.grpc.Server
    public List<ServerServiceDefinition> getMutableServices() {
        return Collections.unmodifiableList(this.fallbackRegistry.getServices());
    }

    @Override // io.grpc.Server
    public int getPort() {
        synchronized (this.lock) {
            try {
                Preconditions.checkState(this.started, "Not started");
                Preconditions.checkState(!this.terminated, "Already terminated");
                Iterator<? extends InternalServer> it = this.transportServers.iterator();
                while (it.hasNext()) {
                    SocketAddress listenSocketAddress = it.next().getListenSocketAddress();
                    if (listenSocketAddress instanceof InetSocketAddress) {
                        return ((InetSocketAddress) listenSocketAddress).getPort();
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.grpc.Server
    public List<ServerServiceDefinition> getServices() {
        List<ServerServiceDefinition> services = this.fallbackRegistry.getServices();
        if (services.isEmpty()) {
            return this.registry.getServices();
        }
        List<ServerServiceDefinition> services2 = this.registry.getServices();
        ArrayList arrayList = new ArrayList(services2.size() + services.size());
        arrayList.addAll(services2);
        arrayList.addAll(services);
        return Collections.unmodifiableList(arrayList);
    }

    @Override // io.grpc.InternalInstrumented
    public ListenableFuture<InternalChannelz.ServerStats> getStats() {
        InternalChannelz.ServerStats.Builder builder = new InternalChannelz.ServerStats.Builder();
        Iterator<? extends InternalServer> it = this.transportServers.iterator();
        while (it.hasNext()) {
            InternalInstrumented<InternalChannelz.SocketStats> listenSocketStats = it.next().getListenSocketStats();
            if (listenSocketStats != null) {
                builder.addListenSockets(Collections.singletonList(listenSocketStats));
            }
        }
        this.serverCallTracer.updateBuilder(builder);
        SettableFuture settableFutureCreate = SettableFuture.create();
        settableFutureCreate.set(builder.build());
        return settableFutureCreate;
    }

    @Override // io.grpc.Server
    public boolean isShutdown() {
        boolean z6;
        synchronized (this.lock) {
            z6 = this.shutdown;
        }
        return z6;
    }

    @Override // io.grpc.Server
    public boolean isTerminated() {
        boolean z6;
        synchronized (this.lock) {
            z6 = this.terminated;
        }
        return z6;
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("logId", this.logId.getId()).add("transportServers", this.transportServers).toString();
    }

    @Override // io.grpc.Server
    public ServerImpl shutdown() {
        synchronized (this.lock) {
            try {
                if (this.shutdown) {
                    return this;
                }
                this.shutdown = true;
                boolean z6 = this.started;
                if (!z6) {
                    this.transportServersTerminated = true;
                    checkForTermination();
                }
                if (z6) {
                    Iterator<? extends InternalServer> it = this.transportServers.iterator();
                    while (it.hasNext()) {
                        it.next().shutdown();
                    }
                }
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.grpc.Server
    public ServerImpl shutdownNow() {
        shutdown();
        Status statusWithDescription = Status.UNAVAILABLE.withDescription("Server shutdownNow invoked");
        synchronized (this.lock) {
            try {
                if (this.shutdownNowStatus != null) {
                    return this;
                }
                this.shutdownNowStatus = statusWithDescription;
                ArrayList arrayList = new ArrayList(this.transports);
                boolean z6 = this.serverShutdownCallbackInvoked;
                if (z6) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((ServerTransport) it.next()).shutdownNow(statusWithDescription);
                    }
                }
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.grpc.Server
    public ServerImpl start() throws IOException {
        synchronized (this.lock) {
            try {
                Preconditions.checkState(!this.started, "Already started");
                Preconditions.checkState(!this.shutdown, "Shutting down");
                ServerListenerImpl serverListenerImpl = new ServerListenerImpl();
                Iterator<? extends InternalServer> it = this.transportServers.iterator();
                while (it.hasNext()) {
                    it.next().start(serverListenerImpl);
                    this.activeTransportServers++;
                }
                this.executor = (Executor) Preconditions.checkNotNull(this.executorPool.getObject(), "executor");
                this.started = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // io.grpc.Server
    public void awaitTermination() throws InterruptedException {
        synchronized (this.lock) {
            while (!this.terminated) {
                try {
                    this.lock.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
