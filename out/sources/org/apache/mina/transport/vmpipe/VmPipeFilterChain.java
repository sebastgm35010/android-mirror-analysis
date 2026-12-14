package org.apache.mina.transport.vmpipe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.DefaultIoFilterChain;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.IdleStatus;
import org.apache.mina.core.session.IoEvent;
import org.apache.mina.core.session.IoEventType;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.core.write.WriteRequestQueue;
import org.apache.mina.core.write.WriteToClosedSessionException;

/* JADX INFO: loaded from: classes8.dex */
class VmPipeFilterChain extends DefaultIoFilterChain {
    private final Queue<IoEvent> eventQueue;
    private volatile boolean flushEnabled;
    private final IoProcessor<VmPipeSession> processor;
    private volatile boolean sessionOpened;

    private class VmPipeIoProcessor implements IoProcessor<VmPipeSession> {
        private VmPipeIoProcessor() {
        }

        private Object getMessageCopy(Object obj) {
            if (!(obj instanceof IoBuffer)) {
                return obj;
            }
            IoBuffer ioBuffer = (IoBuffer) obj;
            ioBuffer.mark();
            IoBuffer ioBufferAllocate = IoBuffer.allocate(ioBuffer.remaining());
            ioBufferAllocate.put(ioBuffer);
            ioBufferAllocate.flip();
            ioBuffer.reset();
            return ioBufferAllocate;
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void add(VmPipeSession vmPipeSession) {
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void dispose() {
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public boolean isDisposed() {
            return false;
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public boolean isDisposing() {
            return false;
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void flush(VmPipeSession vmPipeSession) {
            WriteRequestQueue writeRequestQueue0 = vmPipeSession.getWriteRequestQueue0();
            if (vmPipeSession.isClosing()) {
                ArrayList arrayList = new ArrayList();
                while (true) {
                    WriteRequest writeRequestPoll = writeRequestQueue0.poll(vmPipeSession);
                    if (writeRequestPoll == null) {
                        break;
                    } else {
                        arrayList.add(writeRequestPoll);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                WriteToClosedSessionException writeToClosedSessionException = new WriteToClosedSessionException(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((WriteRequest) it.next()).getFuture().setException(writeToClosedSessionException);
                }
                vmPipeSession.getFilterChain().fireExceptionCaught(writeToClosedSessionException);
                return;
            }
            vmPipeSession.getLock().lock();
            try {
                if (writeRequestQueue0.isEmpty(vmPipeSession)) {
                    if (VmPipeFilterChain.this.flushEnabled) {
                        VmPipeFilterChain.this.flushEvents();
                    }
                    vmPipeSession.getLock().unlock();
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (true) {
                    WriteRequest writeRequestPoll2 = writeRequestQueue0.poll(vmPipeSession);
                    if (writeRequestPoll2 == null) {
                        break;
                    }
                    Object message = writeRequestPoll2.getMessage();
                    VmPipeFilterChain.this.pushEvent(new IoEvent(IoEventType.MESSAGE_SENT, vmPipeSession, writeRequestPoll2), false);
                    vmPipeSession.getRemoteSession().getFilterChain().fireMessageReceived(getMessageCopy(message));
                    if (message instanceof IoBuffer) {
                        vmPipeSession.increaseWrittenBytes0(((IoBuffer) message).remaining(), jCurrentTimeMillis);
                    }
                }
                if (VmPipeFilterChain.this.flushEnabled) {
                    VmPipeFilterChain.this.flushEvents();
                }
                vmPipeSession.getLock().unlock();
                VmPipeFilterChain.flushPendingDataQueues(vmPipeSession);
            } catch (Throwable th) {
                if (VmPipeFilterChain.this.flushEnabled) {
                    VmPipeFilterChain.this.flushEvents();
                }
                vmPipeSession.getLock().unlock();
                throw th;
            }
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void remove(VmPipeSession vmPipeSession) {
            try {
                vmPipeSession.getLock().lock();
                if (!vmPipeSession.getCloseFuture().isClosed()) {
                    vmPipeSession.getServiceListeners().fireSessionDestroyed(vmPipeSession);
                    vmPipeSession.getRemoteSession().closeNow();
                }
            } finally {
                vmPipeSession.getLock().unlock();
            }
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void updateTrafficControl(VmPipeSession vmPipeSession) {
            if (!vmPipeSession.isReadSuspended()) {
                ArrayList arrayList = new ArrayList();
                vmPipeSession.receivedMessageQueue.drainTo(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    VmPipeFilterChain.this.fireMessageReceived(it.next());
                }
            }
            if (vmPipeSession.isWriteSuspended()) {
                return;
            }
            flush(vmPipeSession);
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void write(VmPipeSession vmPipeSession, WriteRequest writeRequest) {
            vmPipeSession.getWriteRequestQueue().offer(vmPipeSession, writeRequest);
            if (vmPipeSession.isWriteSuspended()) {
                return;
            }
            flush(vmPipeSession);
        }
    }

    VmPipeFilterChain(AbstractIoSession abstractIoSession) {
        super(abstractIoSession);
        this.eventQueue = new ConcurrentLinkedQueue();
        this.processor = new VmPipeIoProcessor();
    }

    private void fireEvent(IoEvent ioEvent) {
        VmPipeSession vmPipeSession = (VmPipeSession) getSession();
        IoEventType type = ioEvent.getType();
        Object parameter = ioEvent.getParameter();
        if (type == IoEventType.MESSAGE_RECEIVED) {
            if (!this.sessionOpened || vmPipeSession.isReadSuspended() || !vmPipeSession.getLock().tryLock()) {
                vmPipeSession.receivedMessageQueue.add(parameter);
                return;
            }
            try {
                if (vmPipeSession.isReadSuspended()) {
                    vmPipeSession.receivedMessageQueue.add(parameter);
                } else {
                    super.fireMessageReceived(parameter);
                }
                return;
            } finally {
                vmPipeSession.getLock().unlock();
            }
        }
        if (type == IoEventType.WRITE) {
            super.fireFilterWrite((WriteRequest) parameter);
            return;
        }
        if (type == IoEventType.MESSAGE_SENT) {
            super.fireMessageSent((WriteRequest) parameter);
            return;
        }
        if (type == IoEventType.EXCEPTION_CAUGHT) {
            super.fireExceptionCaught((Throwable) parameter);
            return;
        }
        if (type == IoEventType.SESSION_IDLE) {
            super.fireSessionIdle((IdleStatus) parameter);
            return;
        }
        if (type == IoEventType.SESSION_OPENED) {
            super.fireSessionOpened();
            this.sessionOpened = true;
            return;
        }
        if (type == IoEventType.SESSION_CREATED) {
            vmPipeSession.getLock().lock();
            try {
                super.fireSessionCreated();
                return;
            } finally {
                vmPipeSession.getLock().unlock();
            }
        }
        if (type == IoEventType.SESSION_CLOSED) {
            flushPendingDataQueues(vmPipeSession);
            super.fireSessionClosed();
        } else if (type == IoEventType.CLOSE) {
            super.fireFilterClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flushEvents() {
        while (true) {
            IoEvent ioEventPoll = this.eventQueue.poll();
            if (ioEventPoll == null) {
                return;
            } else {
                fireEvent(ioEventPoll);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void flushPendingDataQueues(VmPipeSession vmPipeSession) {
        vmPipeSession.getProcessor().updateTrafficControl(vmPipeSession);
        vmPipeSession.getRemoteSession().getProcessor().updateTrafficControl(vmPipeSession);
    }

    private void pushEvent(IoEvent ioEvent) {
        pushEvent(ioEvent, this.flushEnabled);
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireExceptionCaught(Throwable th) {
        pushEvent(new IoEvent(IoEventType.EXCEPTION_CAUGHT, getSession(), th));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireFilterClose() {
        pushEvent(new IoEvent(IoEventType.CLOSE, getSession(), null));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireFilterWrite(WriteRequest writeRequest) {
        pushEvent(new IoEvent(IoEventType.WRITE, getSession(), writeRequest));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireMessageReceived(Object obj) {
        pushEvent(new IoEvent(IoEventType.MESSAGE_RECEIVED, getSession(), obj));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireMessageSent(WriteRequest writeRequest) {
        pushEvent(new IoEvent(IoEventType.MESSAGE_SENT, getSession(), writeRequest));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireSessionClosed() {
        pushEvent(new IoEvent(IoEventType.SESSION_CLOSED, getSession(), null));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireSessionCreated() {
        pushEvent(new IoEvent(IoEventType.SESSION_CREATED, getSession(), null));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireSessionIdle(IdleStatus idleStatus) {
        pushEvent(new IoEvent(IoEventType.SESSION_IDLE, getSession(), idleStatus));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireSessionOpened() {
        pushEvent(new IoEvent(IoEventType.SESSION_OPENED, getSession(), null));
    }

    IoProcessor<VmPipeSession> getProcessor() {
        return this.processor;
    }

    public void start() {
        this.flushEnabled = true;
        flushEvents();
        flushPendingDataQueues((VmPipeSession) getSession());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushEvent(IoEvent ioEvent, boolean z6) {
        this.eventQueue.add(ioEvent);
        if (z6) {
            flushEvents();
        }
    }
}
