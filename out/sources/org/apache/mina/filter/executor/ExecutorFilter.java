package org.apache.mina.filter.executor;

import java.util.EnumSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterAdapter;
import org.apache.mina.core.filterchain.IoFilterChain;
import org.apache.mina.core.filterchain.IoFilterEvent;
import org.apache.mina.core.session.IdleStatus;
import org.apache.mina.core.session.IoEventType;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.write.WriteRequest;

/* JADX INFO: loaded from: classes8.dex */
public class ExecutorFilter extends IoFilterAdapter {
    private static final int BASE_THREAD_NUMBER = 0;
    private static final IoEventType[] DEFAULT_EVENT_SET = {IoEventType.EXCEPTION_CAUGHT, IoEventType.MESSAGE_RECEIVED, IoEventType.MESSAGE_SENT, IoEventType.SESSION_CLOSED, IoEventType.SESSION_IDLE, IoEventType.SESSION_OPENED};
    private static final long DEFAULT_KEEPALIVE_TIME = 30;
    private static final int DEFAULT_MAX_POOL_SIZE = 16;
    private static final boolean MANAGEABLE_EXECUTOR = true;
    private static final boolean NOT_MANAGEABLE_EXECUTOR = false;
    private EnumSet<IoEventType> eventTypes;
    private Executor executor;
    private boolean manageableExecutor;

    public ExecutorFilter() {
        init(createDefaultExecutor(0, 16, DEFAULT_KEEPALIVE_TIME, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null), true, new IoEventType[0]);
    }

    private Executor createDefaultExecutor(int i7, int i8, long j7, TimeUnit timeUnit, ThreadFactory threadFactory, IoEventQueueHandler ioEventQueueHandler) {
        return new OrderedThreadPoolExecutor(i7, i8, j7, timeUnit, threadFactory, ioEventQueueHandler);
    }

    private void init(Executor executor, boolean z6, IoEventType... ioEventTypeArr) {
        if (executor == null) {
            throw new IllegalArgumentException("executor");
        }
        initEventTypes(ioEventTypeArr);
        this.executor = executor;
        this.manageableExecutor = z6;
    }

    private void initEventTypes(IoEventType... ioEventTypeArr) {
        if (ioEventTypeArr == null || ioEventTypeArr.length == 0) {
            ioEventTypeArr = DEFAULT_EVENT_SET;
        }
        EnumSet<IoEventType> enumSetOf = EnumSet.of(ioEventTypeArr[0], ioEventTypeArr);
        this.eventTypes = enumSetOf;
        IoEventType ioEventType = IoEventType.SESSION_CREATED;
        if (enumSetOf.contains(ioEventType)) {
            this.eventTypes = null;
            throw new IllegalArgumentException(ioEventType + " is not allowed.");
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void destroy() {
        if (this.manageableExecutor) {
            ((ExecutorService) this.executor).shutdown();
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public final void exceptionCaught(IoFilter.NextFilter nextFilter, IoSession ioSession, Throwable th) {
        EnumSet<IoEventType> enumSet = this.eventTypes;
        IoEventType ioEventType = IoEventType.EXCEPTION_CAUGHT;
        if (enumSet.contains(ioEventType)) {
            fireEvent(new IoFilterEvent(nextFilter, ioEventType, ioSession, th));
        } else {
            nextFilter.exceptionCaught(ioSession, th);
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public final void filterClose(IoFilter.NextFilter nextFilter, IoSession ioSession) throws Exception {
        EnumSet<IoEventType> enumSet = this.eventTypes;
        IoEventType ioEventType = IoEventType.CLOSE;
        if (enumSet.contains(ioEventType)) {
            fireEvent(new IoFilterEvent(nextFilter, ioEventType, ioSession, null));
        } else {
            nextFilter.filterClose(ioSession);
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public final void filterWrite(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) {
        EnumSet<IoEventType> enumSet = this.eventTypes;
        IoEventType ioEventType = IoEventType.WRITE;
        if (enumSet.contains(ioEventType)) {
            fireEvent(new IoFilterEvent(nextFilter, ioEventType, ioSession, writeRequest));
        } else {
            nextFilter.filterWrite(ioSession, writeRequest);
        }
    }

    protected void fireEvent(IoFilterEvent ioFilterEvent) {
        this.executor.execute(ioFilterEvent);
    }

    public final Executor getExecutor() {
        return this.executor;
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public final void messageReceived(IoFilter.NextFilter nextFilter, IoSession ioSession, Object obj) {
        EnumSet<IoEventType> enumSet = this.eventTypes;
        IoEventType ioEventType = IoEventType.MESSAGE_RECEIVED;
        if (enumSet.contains(ioEventType)) {
            fireEvent(new IoFilterEvent(nextFilter, ioEventType, ioSession, obj));
        } else {
            nextFilter.messageReceived(ioSession, obj);
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public final void messageSent(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) {
        EnumSet<IoEventType> enumSet = this.eventTypes;
        IoEventType ioEventType = IoEventType.MESSAGE_SENT;
        if (enumSet.contains(ioEventType)) {
            fireEvent(new IoFilterEvent(nextFilter, ioEventType, ioSession, writeRequest));
        } else {
            nextFilter.messageSent(ioSession, writeRequest);
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void onPreAdd(IoFilterChain ioFilterChain, String str, IoFilter.NextFilter nextFilter) throws Exception {
        if (ioFilterChain.contains(this)) {
            throw new IllegalArgumentException("You can't add the same filter instance more than once.  Create another instance and add it.");
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public final void sessionClosed(IoFilter.NextFilter nextFilter, IoSession ioSession) {
        EnumSet<IoEventType> enumSet = this.eventTypes;
        IoEventType ioEventType = IoEventType.SESSION_CLOSED;
        if (enumSet.contains(ioEventType)) {
            fireEvent(new IoFilterEvent(nextFilter, ioEventType, ioSession, null));
        } else {
            nextFilter.sessionClosed(ioSession);
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public final void sessionIdle(IoFilter.NextFilter nextFilter, IoSession ioSession, IdleStatus idleStatus) {
        EnumSet<IoEventType> enumSet = this.eventTypes;
        IoEventType ioEventType = IoEventType.SESSION_IDLE;
        if (enumSet.contains(ioEventType)) {
            fireEvent(new IoFilterEvent(nextFilter, ioEventType, ioSession, idleStatus));
        } else {
            nextFilter.sessionIdle(ioSession, idleStatus);
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public final void sessionOpened(IoFilter.NextFilter nextFilter, IoSession ioSession) {
        EnumSet<IoEventType> enumSet = this.eventTypes;
        IoEventType ioEventType = IoEventType.SESSION_OPENED;
        if (enumSet.contains(ioEventType)) {
            fireEvent(new IoFilterEvent(nextFilter, ioEventType, ioSession, null));
        } else {
            nextFilter.sessionOpened(ioSession);
        }
    }

    public ExecutorFilter(int i7) {
        init(createDefaultExecutor(0, i7, DEFAULT_KEEPALIVE_TIME, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null), true, new IoEventType[0]);
    }

    public ExecutorFilter(int i7, int i8) {
        init(createDefaultExecutor(i7, i8, DEFAULT_KEEPALIVE_TIME, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null), true, new IoEventType[0]);
    }

    public ExecutorFilter(int i7, int i8, long j7, TimeUnit timeUnit) {
        init(createDefaultExecutor(i7, i8, j7, timeUnit, Executors.defaultThreadFactory(), null), true, new IoEventType[0]);
    }

    public ExecutorFilter(int i7, int i8, long j7, TimeUnit timeUnit, IoEventQueueHandler ioEventQueueHandler) {
        init(createDefaultExecutor(i7, i8, j7, timeUnit, Executors.defaultThreadFactory(), ioEventQueueHandler), true, new IoEventType[0]);
    }

    public ExecutorFilter(int i7, int i8, long j7, TimeUnit timeUnit, ThreadFactory threadFactory) {
        init(createDefaultExecutor(i7, i8, j7, timeUnit, threadFactory, null), true, new IoEventType[0]);
    }

    public ExecutorFilter(int i7, int i8, long j7, TimeUnit timeUnit, ThreadFactory threadFactory, IoEventQueueHandler ioEventQueueHandler) {
        init(new OrderedThreadPoolExecutor(i7, i8, j7, timeUnit, threadFactory, ioEventQueueHandler), true, new IoEventType[0]);
    }

    public ExecutorFilter(IoEventType... ioEventTypeArr) {
        init(createDefaultExecutor(0, 16, DEFAULT_KEEPALIVE_TIME, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null), true, ioEventTypeArr);
    }

    public ExecutorFilter(int i7, IoEventType... ioEventTypeArr) {
        init(createDefaultExecutor(0, i7, DEFAULT_KEEPALIVE_TIME, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null), true, ioEventTypeArr);
    }

    public ExecutorFilter(int i7, int i8, IoEventType... ioEventTypeArr) {
        init(createDefaultExecutor(i7, i8, DEFAULT_KEEPALIVE_TIME, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null), true, ioEventTypeArr);
    }

    public ExecutorFilter(int i7, int i8, long j7, TimeUnit timeUnit, IoEventType... ioEventTypeArr) {
        init(createDefaultExecutor(i7, i8, j7, timeUnit, Executors.defaultThreadFactory(), null), true, ioEventTypeArr);
    }

    public ExecutorFilter(int i7, int i8, long j7, TimeUnit timeUnit, IoEventQueueHandler ioEventQueueHandler, IoEventType... ioEventTypeArr) {
        init(createDefaultExecutor(i7, i8, j7, timeUnit, Executors.defaultThreadFactory(), ioEventQueueHandler), true, ioEventTypeArr);
    }

    public ExecutorFilter(int i7, int i8, long j7, TimeUnit timeUnit, ThreadFactory threadFactory, IoEventType... ioEventTypeArr) {
        init(createDefaultExecutor(i7, i8, j7, timeUnit, threadFactory, null), true, ioEventTypeArr);
    }

    public ExecutorFilter(int i7, int i8, long j7, TimeUnit timeUnit, ThreadFactory threadFactory, IoEventQueueHandler ioEventQueueHandler, IoEventType... ioEventTypeArr) {
        init(new OrderedThreadPoolExecutor(i7, i8, j7, timeUnit, threadFactory, ioEventQueueHandler), true, ioEventTypeArr);
    }

    public ExecutorFilter(Executor executor) {
        init(executor, false, new IoEventType[0]);
    }

    public ExecutorFilter(Executor executor, IoEventType... ioEventTypeArr) {
        init(executor, false, ioEventTypeArr);
    }
}
