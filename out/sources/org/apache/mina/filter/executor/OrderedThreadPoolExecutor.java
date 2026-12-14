package org.apache.mina.filter.executor;

import com.mapbox.search.result.SearchAddress;
import i6.a;
import i6.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.DummySession;
import org.apache.mina.core.session.IoEvent;
import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public class OrderedThreadPoolExecutor extends ThreadPoolExecutor {
    private static final int DEFAULT_INITIAL_THREAD_POOL_SIZE = 0;
    private static final int DEFAULT_KEEP_ALIVE = 30;
    private static final int DEFAULT_MAX_THREAD_POOL = 16;
    private final AttributeKey TASKS_QUEUE;
    private long completedTaskCount;
    private final IoEventQueueHandler eventQueueHandler;
    private final AtomicInteger idleWorkers;
    private volatile int largestPoolSize;
    private volatile boolean shutdown;
    private final BlockingQueue<IoSession> waitingSessions;
    private final Set<Worker> workers;
    private static final a LOGGER = b.i(OrderedThreadPoolExecutor.class);
    private static final IoSession EXIT_SIGNAL = new DummySession();

    private class SessionTasksQueue {
        private boolean processingCompleted;
        private final Queue<Runnable> tasksQueue;

        private SessionTasksQueue() {
            this.tasksQueue = new ConcurrentLinkedQueue();
            this.processingCompleted = true;
        }
    }

    private class Worker implements Runnable {
        private AtomicLong completedTaskCount;
        private Thread thread;

        private Worker() {
            this.completedTaskCount = new AtomicLong(0L);
        }

        private IoSession fetchSession() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long keepAliveTime = OrderedThreadPoolExecutor.this.getKeepAliveTime(TimeUnit.MILLISECONDS) + jCurrentTimeMillis;
            IoSession ioSession = null;
            while (true) {
                long j7 = keepAliveTime - jCurrentTimeMillis;
                if (j7 <= 0) {
                    return ioSession;
                }
                try {
                    IoSession ioSession2 = (IoSession) OrderedThreadPoolExecutor.this.waitingSessions.poll(j7, TimeUnit.MILLISECONDS);
                    if (ioSession2 == null) {
                        try {
                            System.currentTimeMillis();
                        } catch (InterruptedException unused) {
                            ioSession = ioSession2;
                        }
                    }
                    return ioSession2;
                } catch (Throwable th) {
                    if (ioSession == null) {
                        try {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        } catch (InterruptedException unused2) {
                            continue;
                        }
                    }
                    throw th;
                }
            }
        }

        private void runTask(Runnable runnable) {
            boolean z6;
            OrderedThreadPoolExecutor.this.beforeExecute(this.thread, runnable);
            try {
                runnable.run();
                z6 = true;
                try {
                    OrderedThreadPoolExecutor.this.afterExecute(runnable, null);
                    this.completedTaskCount.incrementAndGet();
                } catch (RuntimeException e7) {
                    e = e7;
                    if (!z6) {
                        OrderedThreadPoolExecutor.this.afterExecute(runnable, e);
                    }
                    throw e;
                }
            } catch (RuntimeException e8) {
                e = e8;
                z6 = false;
            }
        }

        private void runTasks(SessionTasksQueue sessionTasksQueue) {
            Runnable runnable;
            while (true) {
                Queue queue = sessionTasksQueue.tasksQueue;
                synchronized (queue) {
                    try {
                        runnable = (Runnable) queue.poll();
                        if (runnable == null) {
                            sessionTasksQueue.processingCompleted = true;
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                OrderedThreadPoolExecutor.this.eventQueueHandler.polled(OrderedThreadPoolExecutor.this, (IoEvent) runnable);
                runTask(runnable);
            }
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0075 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:46:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:56:0x0047 A[EDGE_INSN: B:56:0x0047->B:22:0x0047 BREAK  A[LOOP:0: B:54:0x0006->B:36:0x008c], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x008c A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() {
            this.thread = Thread.currentThread();
            while (true) {
                try {
                    IoSession ioSessionFetchSession = fetchSession();
                    OrderedThreadPoolExecutor.this.idleWorkers.decrementAndGet();
                    if (ioSessionFetchSession == null) {
                        synchronized (OrderedThreadPoolExecutor.this.workers) {
                            try {
                                if (OrderedThreadPoolExecutor.this.workers.size() > OrderedThreadPoolExecutor.this.getCorePoolSize()) {
                                    OrderedThreadPoolExecutor.this.workers.remove(this);
                                    break;
                                }
                                if (ioSessionFetchSession == OrderedThreadPoolExecutor.EXIT_SIGNAL) {
                                    break;
                                }
                                if (ioSessionFetchSession != null) {
                                    try {
                                        runTasks(OrderedThreadPoolExecutor.this.getSessionTasksQueue(ioSessionFetchSession));
                                    } catch (Throwable th) {
                                        OrderedThreadPoolExecutor.this.idleWorkers.incrementAndGet();
                                        throw th;
                                    }
                                }
                                OrderedThreadPoolExecutor.this.idleWorkers.incrementAndGet();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else if (ioSessionFetchSession == OrderedThreadPoolExecutor.EXIT_SIGNAL) {
                        break;
                        break;
                    } else {
                        if (ioSessionFetchSession != null) {
                            runTasks(OrderedThreadPoolExecutor.this.getSessionTasksQueue(ioSessionFetchSession));
                        }
                        OrderedThreadPoolExecutor.this.idleWorkers.incrementAndGet();
                    }
                } catch (Throwable th3) {
                    synchronized (OrderedThreadPoolExecutor.this.workers) {
                        OrderedThreadPoolExecutor.this.workers.remove(this);
                        OrderedThreadPoolExecutor.this.completedTaskCount += this.completedTaskCount.get();
                        OrderedThreadPoolExecutor.this.workers.notifyAll();
                        throw th3;
                    }
                }
            }
            synchronized (OrderedThreadPoolExecutor.this.workers) {
                OrderedThreadPoolExecutor.this.workers.remove(this);
                OrderedThreadPoolExecutor.this.completedTaskCount += this.completedTaskCount.get();
                OrderedThreadPoolExecutor.this.workers.notifyAll();
            }
        }
    }

    public OrderedThreadPoolExecutor() {
        this(0, 16, 30L, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null);
    }

    private void addWorker() {
        synchronized (this.workers) {
            try {
                if (this.workers.size() >= super.getMaximumPoolSize()) {
                    return;
                }
                Worker worker = new Worker();
                Thread threadNewThread = getThreadFactory().newThread(worker);
                this.idleWorkers.incrementAndGet();
                threadNewThread.start();
                this.workers.add(worker);
                if (this.workers.size() > this.largestPoolSize) {
                    this.largestPoolSize = this.workers.size();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void addWorkerIfNecessary() {
        if (this.idleWorkers.get() == 0) {
            synchronized (this.workers) {
                try {
                    if (this.workers.isEmpty() || this.idleWorkers.get() == 0) {
                        addWorker();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void checkTaskType(Runnable runnable) {
        if (!(runnable instanceof IoEvent)) {
            throw new IllegalArgumentException("task must be an IoEvent or its subclass.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SessionTasksQueue getSessionTasksQueue(IoSession ioSession) {
        SessionTasksQueue sessionTasksQueue = (SessionTasksQueue) ioSession.getAttribute(this.TASKS_QUEUE);
        if (sessionTasksQueue != null) {
            return sessionTasksQueue;
        }
        SessionTasksQueue sessionTasksQueue2 = new SessionTasksQueue();
        SessionTasksQueue sessionTasksQueue3 = (SessionTasksQueue) ioSession.setAttributeIfAbsent(this.TASKS_QUEUE, sessionTasksQueue2);
        return sessionTasksQueue3 != null ? sessionTasksQueue3 : sessionTasksQueue2;
    }

    private void print(Queue<Runnable> queue, IoEvent ioEvent) {
        StringBuilder sb = new StringBuilder();
        sb.append("Adding event ");
        sb.append(ioEvent.getType());
        sb.append(" to session ");
        sb.append(ioEvent.getSession().getId());
        sb.append("\nQueue : [");
        boolean z6 = true;
        for (Runnable runnable : queue) {
            if (z6) {
                z6 = false;
            } else {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(((IoEvent) runnable).getType());
            sb.append(SearchAddress.SEPARATOR);
        }
        sb.append("]\n");
        LOGGER.debug(sb.toString());
    }

    private void rejectTask(Runnable runnable) {
        getRejectedExecutionHandler().rejectedExecution(runnable, this);
    }

    private void removeWorker() {
        synchronized (this.workers) {
            try {
                if (this.workers.size() <= super.getCorePoolSize()) {
                    return;
                }
                this.waitingSessions.offer(EXIT_SIGNAL);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j7, TimeUnit timeUnit) throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis() + timeUnit.toMillis(j7);
        synchronized (this.workers) {
            while (!isTerminated()) {
                try {
                    long jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis();
                    if (jCurrentTimeMillis2 <= 0) {
                        break;
                    }
                    this.workers.wait(jCurrentTimeMillis2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return isTerminated();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        boolean z6;
        if (this.shutdown) {
            rejectTask(runnable);
        }
        checkTaskType(runnable);
        IoEvent ioEvent = (IoEvent) runnable;
        IoSession session = ioEvent.getSession();
        SessionTasksQueue sessionTasksQueue = getSessionTasksQueue(session);
        Queue<Runnable> queue = sessionTasksQueue.tasksQueue;
        boolean zAccept = this.eventQueueHandler.accept(this, ioEvent);
        if (zAccept) {
            synchronized (queue) {
                try {
                    queue.offer(ioEvent);
                    z6 = false;
                    if (sessionTasksQueue.processingCompleted) {
                        sessionTasksQueue.processingCompleted = false;
                        z6 = true;
                    }
                    if (LOGGER.q()) {
                        print(queue, ioEvent);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z6) {
                this.waitingSessions.offer(session);
            }
        }
        addWorkerIfNecessary();
        if (zAccept) {
            this.eventQueueHandler.offered(this, ioEvent);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getActiveCount() {
        int size;
        synchronized (this.workers) {
            size = this.workers.size() - this.idleWorkers.get();
        }
        return size;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public long getCompletedTaskCount() {
        long j7;
        synchronized (this.workers) {
            try {
                j7 = this.completedTaskCount;
                Iterator<Worker> it = this.workers.iterator();
                while (it.hasNext()) {
                    j7 += it.next().completedTaskCount.get();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j7;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getCorePoolSize() {
        return super.getCorePoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getLargestPoolSize() {
        return this.largestPoolSize;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getMaximumPoolSize() {
        return super.getMaximumPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getPoolSize() {
        int size;
        synchronized (this.workers) {
            size = this.workers.size();
        }
        return size;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public BlockingQueue<Runnable> getQueue() {
        throw new UnsupportedOperationException();
    }

    public IoEventQueueHandler getQueueHandler() {
        return this.eventQueueHandler;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public long getTaskCount() {
        return getCompletedTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.shutdown;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        boolean zIsEmpty;
        if (!this.shutdown) {
            return false;
        }
        synchronized (this.workers) {
            zIsEmpty = this.workers.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean isTerminating() {
        boolean z6;
        synchronized (this.workers) {
            try {
                z6 = isShutdown() && !isTerminated();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int prestartAllCoreThreads() {
        int i7;
        synchronized (this.workers) {
            try {
                i7 = 0;
                for (int corePoolSize = super.getCorePoolSize() - this.workers.size(); corePoolSize > 0; corePoolSize--) {
                    addWorker();
                    i7++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i7;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean prestartCoreThread() {
        synchronized (this.workers) {
            try {
                if (this.workers.size() >= super.getCorePoolSize()) {
                    return false;
                }
                addWorker();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void purge() {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean remove(Runnable runnable) {
        boolean zRemove;
        checkTaskType(runnable);
        IoEvent ioEvent = (IoEvent) runnable;
        SessionTasksQueue sessionTasksQueue = (SessionTasksQueue) ioEvent.getSession().getAttribute(this.TASKS_QUEUE);
        if (sessionTasksQueue == null) {
            return false;
        }
        Queue queue = sessionTasksQueue.tasksQueue;
        synchronized (queue) {
            zRemove = queue.remove(runnable);
        }
        if (zRemove) {
            getQueueHandler().polled(this, ioEvent);
        }
        return zRemove;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("corePoolSize: " + i7);
        }
        if (i7 > super.getMaximumPoolSize()) {
            throw new IllegalArgumentException("corePoolSize exceeds maximumPoolSize");
        }
        synchronized (this.workers) {
            try {
                if (super.getCorePoolSize() > i7) {
                    for (int corePoolSize = super.getCorePoolSize() - i7; corePoolSize > 0; corePoolSize--) {
                        removeWorker();
                    }
                }
                super.setCorePoolSize(i7);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setMaximumPoolSize(int i7) {
        if (i7 <= 0 || i7 < super.getCorePoolSize()) {
            throw new IllegalArgumentException("maximumPoolSize: " + i7);
        }
        synchronized (this.workers) {
            try {
                super.setMaximumPoolSize(i7);
                for (int size = this.workers.size() - i7; size > 0; size--) {
                    removeWorker();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (this.shutdown) {
            return;
        }
        this.shutdown = true;
        synchronized (this.workers) {
            try {
                for (int size = this.workers.size(); size > 0; size--) {
                    this.waitingSessions.offer(EXIT_SIGNAL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        shutdown();
        ArrayList arrayList = new ArrayList();
        while (true) {
            IoSession ioSessionPoll = this.waitingSessions.poll();
            if (ioSessionPoll == null) {
                return arrayList;
            }
            IoSession ioSession = EXIT_SIGNAL;
            if (ioSessionPoll == ioSession) {
                this.waitingSessions.offer(ioSession);
                Thread.yield();
            } else {
                SessionTasksQueue sessionTasksQueue = (SessionTasksQueue) ioSessionPoll.getAttribute(this.TASKS_QUEUE);
                synchronized (sessionTasksQueue.tasksQueue) {
                    try {
                        for (Runnable runnable : sessionTasksQueue.tasksQueue) {
                            getQueueHandler().polled(this, (IoEvent) runnable);
                            arrayList.add(runnable);
                        }
                        sessionTasksQueue.tasksQueue.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public OrderedThreadPoolExecutor(int i7) {
        this(0, i7, 30L, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null);
    }

    public OrderedThreadPoolExecutor(int i7, int i8) {
        this(i7, i8, 30L, TimeUnit.SECONDS, Executors.defaultThreadFactory(), null);
    }

    public OrderedThreadPoolExecutor(int i7, int i8, long j7, TimeUnit timeUnit) {
        this(i7, i8, j7, timeUnit, Executors.defaultThreadFactory(), null);
    }

    public OrderedThreadPoolExecutor(int i7, int i8, long j7, TimeUnit timeUnit, IoEventQueueHandler ioEventQueueHandler) {
        this(i7, i8, j7, timeUnit, Executors.defaultThreadFactory(), ioEventQueueHandler);
    }

    public OrderedThreadPoolExecutor(int i7, int i8, long j7, TimeUnit timeUnit, ThreadFactory threadFactory) {
        this(i7, i8, j7, timeUnit, threadFactory, null);
    }

    public OrderedThreadPoolExecutor(int i7, int i8, long j7, TimeUnit timeUnit, ThreadFactory threadFactory, IoEventQueueHandler ioEventQueueHandler) {
        super(0, 1, j7, timeUnit, new SynchronousQueue(), threadFactory, new ThreadPoolExecutor.AbortPolicy());
        this.TASKS_QUEUE = new AttributeKey(getClass(), "tasksQueue");
        this.waitingSessions = new LinkedBlockingQueue();
        this.workers = new HashSet();
        this.idleWorkers = new AtomicInteger();
        if (i7 < 0) {
            throw new IllegalArgumentException("corePoolSize: " + i7);
        }
        if (i8 != 0 && i8 >= i7) {
            super.setCorePoolSize(i7);
            super.setMaximumPoolSize(i8);
            if (ioEventQueueHandler == null) {
                this.eventQueueHandler = IoEventQueueHandler.NOOP;
                return;
            } else {
                this.eventQueueHandler = ioEventQueueHandler;
                return;
            }
        }
        throw new IllegalArgumentException("maximumPoolSize: " + i8);
    }
}
