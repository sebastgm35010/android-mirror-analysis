package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.Preconditions;
import io.grpc.Decompressor;
import j0.b;
import j0.c;
import java.io.Closeable;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes7.dex */
final class MigratingThreadDeframer implements ThreadOptimizedDeframer {
    private final ApplicationThreadDeframerListener appListener;
    private final MessageDeframer deframer;

    @GuardedBy("lock")
    private boolean deframerOnTransportThread;

    @GuardedBy("lock")
    private boolean messageProducerEnqueued;
    private final MigratingDeframerListener migratingListener;
    private final ApplicationThreadDeframerListener.TransportExecutor transportExecutor;
    private final MessageDeframer.Listener transportListener;
    private final DeframeMessageProducer messageProducer = new DeframeMessageProducer();
    private final Object lock = new Object();

    @GuardedBy("lock")
    private final Queue<Op> opQueue = new ArrayDeque();

    /* JADX INFO: renamed from: io.grpc.internal.MigratingThreadDeframer$1DeframeOp, reason: invalid class name */
    class C1DeframeOp implements Op, Closeable {
        final /* synthetic */ ReadableBuffer val$data;

        C1DeframeOp(ReadableBuffer readableBuffer) {
            this.val$data = readableBuffer;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.val$data.close();
        }

        @Override // io.grpc.internal.MigratingThreadDeframer.Op
        public void run(boolean z6) {
            c.g("MigratingThreadDeframer.deframe");
            try {
                if (!z6) {
                    MigratingThreadDeframer.this.deframer.deframe(this.val$data);
                } else {
                    MigratingThreadDeframer.this.deframer.deframe(this.val$data);
                    c.i("MigratingThreadDeframer.deframe");
                }
            } catch (Throwable th) {
                MigratingThreadDeframer.this.appListener.deframeFailed(th);
                MigratingThreadDeframer.this.deframer.close();
            } finally {
                c.i("MigratingThreadDeframer.deframe");
            }
        }
    }

    class DeframeMessageProducer implements StreamListener.MessageProducer, Closeable {
        DeframeMessageProducer() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Op op;
            while (true) {
                synchronized (MigratingThreadDeframer.this.lock) {
                    do {
                        try {
                            op = (Op) MigratingThreadDeframer.this.opQueue.poll();
                            if (op == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } while (!(op instanceof Closeable));
                    if (op == null) {
                        MigratingThreadDeframer.this.messageProducerEnqueued = false;
                        return;
                    }
                }
                GrpcUtil.closeQuietly((Closeable) op);
            }
        }

        @Override // io.grpc.internal.StreamListener.MessageProducer
        public InputStream next() {
            Op op;
            while (true) {
                InputStream inputStreamMessageReadQueuePoll = MigratingThreadDeframer.this.appListener.messageReadQueuePoll();
                if (inputStreamMessageReadQueuePoll != null) {
                    return inputStreamMessageReadQueuePoll;
                }
                synchronized (MigratingThreadDeframer.this.lock) {
                    try {
                        op = (Op) MigratingThreadDeframer.this.opQueue.poll();
                        if (op == null) {
                            if (MigratingThreadDeframer.this.deframer.hasPendingDeliveries()) {
                                c.c("MigratingThreadDeframer.deframerOnTransportThread");
                                MigratingThreadDeframer.this.migratingListener.setDelegate(MigratingThreadDeframer.this.transportListener);
                                MigratingThreadDeframer.this.deframerOnTransportThread = true;
                            }
                            MigratingThreadDeframer.this.messageProducerEnqueued = false;
                            return null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                op.run(false);
            }
        }
    }

    static class MigratingDeframerListener extends ForwardingDeframerListener {
        private MessageDeframer.Listener delegate;

        public MigratingDeframerListener(MessageDeframer.Listener listener) {
            setDelegate(listener);
        }

        @Override // io.grpc.internal.ForwardingDeframerListener
        protected MessageDeframer.Listener delegate() {
            return this.delegate;
        }

        public void setDelegate(MessageDeframer.Listener listener) {
            this.delegate = (MessageDeframer.Listener) Preconditions.checkNotNull(listener, "delegate");
        }
    }

    private interface Op {
        void run(boolean z6);
    }

    public MigratingThreadDeframer(MessageDeframer.Listener listener, ApplicationThreadDeframerListener.TransportExecutor transportExecutor, MessageDeframer messageDeframer) {
        SquelchLateMessagesAvailableDeframerListener squelchLateMessagesAvailableDeframerListener = new SquelchLateMessagesAvailableDeframerListener((MessageDeframer.Listener) Preconditions.checkNotNull(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER));
        this.transportListener = squelchLateMessagesAvailableDeframerListener;
        this.transportExecutor = (ApplicationThreadDeframerListener.TransportExecutor) Preconditions.checkNotNull(transportExecutor, "transportExecutor");
        ApplicationThreadDeframerListener applicationThreadDeframerListener = new ApplicationThreadDeframerListener(squelchLateMessagesAvailableDeframerListener, transportExecutor);
        this.appListener = applicationThreadDeframerListener;
        MigratingDeframerListener migratingDeframerListener = new MigratingDeframerListener(applicationThreadDeframerListener);
        this.migratingListener = migratingDeframerListener;
        messageDeframer.setListener(migratingDeframerListener);
        this.deframer = messageDeframer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestFromTransportThread(final int i7) {
        runWhereAppropriate(new Op() { // from class: io.grpc.internal.MigratingThreadDeframer.1RequestAgainOp
            @Override // io.grpc.internal.MigratingThreadDeframer.Op
            public void run(boolean z6) {
                if (!z6) {
                    MigratingThreadDeframer.this.request(i7);
                    return;
                }
                try {
                    MigratingThreadDeframer.this.deframer.request(i7);
                } catch (Throwable th) {
                    MigratingThreadDeframer.this.appListener.deframeFailed(th);
                    MigratingThreadDeframer.this.deframer.close();
                }
                if (MigratingThreadDeframer.this.deframer.hasPendingDeliveries()) {
                    return;
                }
                synchronized (MigratingThreadDeframer.this.lock) {
                    c.c("MigratingThreadDeframer.deframerOnApplicationThread");
                    MigratingThreadDeframer.this.migratingListener.setDelegate(MigratingThreadDeframer.this.appListener);
                    MigratingThreadDeframer.this.deframerOnTransportThread = false;
                }
            }
        });
    }

    private boolean runWhereAppropriate(Op op) {
        return runWhereAppropriate(op, true);
    }

    @Override // io.grpc.internal.Deframer
    public void close() {
        if (runWhereAppropriate(new Op() { // from class: io.grpc.internal.MigratingThreadDeframer.1CloseOp
            @Override // io.grpc.internal.MigratingThreadDeframer.Op
            public void run(boolean z6) {
                MigratingThreadDeframer.this.deframer.close();
            }
        })) {
            return;
        }
        this.deframer.stopDelivery();
    }

    @Override // io.grpc.internal.Deframer
    public void closeWhenComplete() {
        runWhereAppropriate(new Op() { // from class: io.grpc.internal.MigratingThreadDeframer.1CloseWhenCompleteOp
            @Override // io.grpc.internal.MigratingThreadDeframer.Op
            public void run(boolean z6) {
                MigratingThreadDeframer.this.deframer.closeWhenComplete();
            }
        });
    }

    @Override // io.grpc.internal.Deframer
    public void deframe(ReadableBuffer readableBuffer) {
        runWhereAppropriate(new C1DeframeOp(readableBuffer));
    }

    @Override // io.grpc.internal.ThreadOptimizedDeframer, io.grpc.internal.Deframer
    public void request(final int i7) {
        runWhereAppropriate(new Op() { // from class: io.grpc.internal.MigratingThreadDeframer.1RequestOp
            @Override // io.grpc.internal.MigratingThreadDeframer.Op
            public void run(boolean z6) {
                if (z6) {
                    final b bVarF = c.f();
                    MigratingThreadDeframer.this.transportExecutor.runOnTransportThread(new Runnable() { // from class: io.grpc.internal.MigratingThreadDeframer.1RequestOp.1
                        @Override // java.lang.Runnable
                        public void run() {
                            c.g("MigratingThreadDeframer.request");
                            c.e(bVarF);
                            try {
                                C1RequestOp c1RequestOp = C1RequestOp.this;
                                MigratingThreadDeframer.this.requestFromTransportThread(i7);
                            } finally {
                                c.i("MigratingThreadDeframer.request");
                            }
                        }
                    });
                    return;
                }
                c.g("MigratingThreadDeframer.request");
                try {
                    MigratingThreadDeframer.this.deframer.request(i7);
                } catch (Throwable th) {
                    try {
                        MigratingThreadDeframer.this.appListener.deframeFailed(th);
                        MigratingThreadDeframer.this.deframer.close();
                    } finally {
                        c.i("MigratingThreadDeframer.request");
                    }
                }
            }
        }, false);
    }

    @Override // io.grpc.internal.Deframer
    public void setDecompressor(Decompressor decompressor) {
        this.deframer.setDecompressor(decompressor);
    }

    @Override // io.grpc.internal.Deframer
    public void setFullStreamDecompressor(GzipInflatingBuffer gzipInflatingBuffer) {
        this.deframer.setFullStreamDecompressor(gzipInflatingBuffer);
    }

    @Override // io.grpc.internal.Deframer
    public void setMaxInboundMessageSize(int i7) {
        this.deframer.setMaxInboundMessageSize(i7);
    }

    private boolean runWhereAppropriate(Op op, boolean z6) {
        boolean z7;
        boolean z8;
        synchronized (this.lock) {
            try {
                z7 = this.deframerOnTransportThread;
                z8 = this.messageProducerEnqueued;
                if (!z7) {
                    this.opQueue.offer(op);
                    this.messageProducerEnqueued = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z7) {
            op.run(true);
            return true;
        }
        if (z8) {
            return false;
        }
        if (!z6) {
            final b bVarF = c.f();
            this.transportExecutor.runOnTransportThread(new Runnable() { // from class: io.grpc.internal.MigratingThreadDeframer.1
                @Override // java.lang.Runnable
                public void run() {
                    c.g("MigratingThreadDeframer.messageAvailable");
                    c.e(bVarF);
                    try {
                        MigratingThreadDeframer.this.transportListener.messagesAvailable(MigratingThreadDeframer.this.messageProducer);
                    } finally {
                        c.i("MigratingThreadDeframer.messageAvailable");
                    }
                }
            });
            return false;
        }
        c.g("MigratingThreadDeframer.messageAvailable");
        try {
            this.transportListener.messagesAvailable(this.messageProducer);
            return false;
        } finally {
            c.i("MigratingThreadDeframer.messageAvailable");
        }
    }
}
