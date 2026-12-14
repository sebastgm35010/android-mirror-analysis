package org.apache.mina.filter.executor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.mina.core.session.IoEvent;

/* JADX INFO: loaded from: classes8.dex */
public class UnorderedThreadPoolExecutor extends ThreadPoolExecutor {
    private static final Runnable EXIT_SIGNAL = new Runnable() { // from class: org.apache.mina.filter.executor.UnorderedThreadPoolExecutor.1
        @Override // java.lang.Runnable
        public void run() {
            throw new Error("This method shouldn't be called. Please file a bug report.");
        }
    };
    private long completedTaskCount;
    private volatile int corePoolSize;
    private final AtomicInteger idleWorkers;
    private volatile int largestPoolSize;
    private volatile int maximumPoolSize;
    private final IoEventQueueHandler queueHandler;
    private volatile boolean shutdown;
    private final Set<Worker> workers;

    private class Worker implements Runnable {
        private AtomicLong completedTaskCount;
        private Thread thread;

        private Worker() {
            this.completedTaskCount = new AtomicLong(0L);
        }

        private Runnable fetchTask() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long keepAliveTime = UnorderedThreadPoolExecutor.this.getKeepAliveTime(TimeUnit.MILLISECONDS) + jCurrentTimeMillis;
            Runnable runnable = null;
            while (true) {
                long j7 = keepAliveTime - jCurrentTimeMillis;
                if (j7 <= 0) {
                    return runnable;
                }
                try {
                    Runnable runnablePoll = UnorderedThreadPoolExecutor.this.getQueue().poll(j7, TimeUnit.MILLISECONDS);
                    if (runnablePoll == null) {
                        try {
                            System.currentTimeMillis();
                        } catch (InterruptedException unused) {
                            runnable = runnablePoll;
                        }
                    }
                    return runnablePoll;
                } catch (Throwable th) {
                    if (runnable == null) {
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
            UnorderedThreadPoolExecutor.this.beforeExecute(this.thread, runnable);
            try {
                runnable.run();
                z6 = true;
                try {
                    UnorderedThreadPoolExecutor.this.afterExecute(runnable, null);
                    this.completedTaskCount.incrementAndGet();
                } catch (RuntimeException e7) {
                    e = e7;
                    if (!z6) {
                        UnorderedThreadPoolExecutor.this.afterExecute(runnable, e);
                    }
                    throw e;
                }
            } catch (RuntimeException e8) {
                e = e8;
                z6 = false;
            }
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0075 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:48:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:56:0x0047 A[EDGE_INSN: B:56:0x0047->B:22:0x0047 BREAK  A[LOOP:0: B:54:0x0006->B:36:0x0094], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x0094 A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() {
            this.thread = Thread.currentThread();
            while (true) {
                try {
                    Runnable runnableFetchTask = fetchTask();
                    UnorderedThreadPoolExecutor.this.idleWorkers.decrementAndGet();
                    if (runnableFetchTask == null) {
                        synchronized (UnorderedThreadPoolExecutor.this.workers) {
                            try {
                                if (UnorderedThreadPoolExecutor.this.workers.size() > UnorderedThreadPoolExecutor.this.corePoolSize) {
                                    UnorderedThreadPoolExecutor.this.workers.remove(this);
                                    break;
                                }
                                if (runnableFetchTask == UnorderedThreadPoolExecutor.EXIT_SIGNAL) {
                                    break;
                                }
                                if (runnableFetchTask != null) {
                                    try {
                                        UnorderedThreadPoolExecutor.this.queueHandler.polled(UnorderedThreadPoolExecutor.this, (IoEvent) runnableFetchTask);
                                        runTask(runnableFetchTask);
                                    } catch (Throwable th) {
                                        UnorderedThreadPoolExecutor.this.idleWorkers.incrementAndGet();
                                        throw th;
                                    }
                                }
                                UnorderedThreadPoolExecutor.this.idleWorkers.incrementAndGet();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else {
                        if (runnableFetchTask == UnorderedThreadPoolExecutor.EXIT_SIGNAL) {
                            break;
                            break;
                        }
                        if (runnableFetchTask != null) {
                            UnorderedThreadPoolExecutor.this.queueHandler.polled(UnorderedThreadPoolExecutor.this, (IoEvent) runnableFetchTask);
                            runTask(runnableFetchTask);
                        }
                        UnorderedThreadPoolExecutor.this.idleWorkers.incrementAndGet();
                    }
                } catch (Throwable th3) {
                    synchronized (UnorderedThreadPoolExecutor.this.workers) {
                        UnorderedThreadPoolExecutor.this.workers.remove(this);
                        UnorderedThreadPoolExecutor.this.completedTaskCount += this.completedTaskCount.get();
                        UnorderedThreadPoolExecutor.this.workers.notifyAll();
                        throw th3;
                    }
                }
            }
            synchronized (UnorderedThreadPoolExecutor.this.workers) {
                UnorderedThreadPoolExecutor.this.workers.remove(this);
                UnorderedThreadPoolExecutor.this.completedTaskCount += this.completedTaskCount.get();
                UnorderedThreadPoolExecutor.this.workers.notifyAll();
            }
        }
    }

    public UnorderedThreadPoolExecutor() {
        this(16);
    }

    private void addWorker() {
        synchronized (this.workers) {
            try {
                if (this.workers.size() >= this.maximumPoolSize) {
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

    private void rejectTask(Runnable runnable) {
        getRejectedExecutionHandler().rejectedExecution(runnable, this);
    }

    private void removeWorker() {
        synchronized (this.workers) {
            try {
                if (this.workers.size() <= this.corePoolSize) {
                    return;
                }
                getQueue().offer(EXIT_SIGNAL);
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
        if (this.shutdown) {
            rejectTask(runnable);
        }
        checkTaskType(runnable);
        IoEvent ioEvent = (IoEvent) runnable;
        boolean zAccept = this.queueHandler.accept(this, ioEvent);
        if (zAccept) {
            getQueue().offer(ioEvent);
        }
        addWorkerIfNecessary();
        if (zAccept) {
            this.queueHandler.offered(this, ioEvent);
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
        return this.corePoolSize;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getLargestPoolSize() {
        return this.largestPoolSize;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getMaximumPoolSize() {
        return this.maximumPoolSize;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int getPoolSize() {
        int size;
        synchronized (this.workers) {
            size = this.workers.size();
        }
        return size;
    }

    public IoEventQueueHandler getQueueHandler() {
        return this.queueHandler;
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
                for (int size = this.corePoolSize - this.workers.size(); size > 0; size--) {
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
                if (this.workers.size() >= this.corePoolSize) {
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
        boolean zRemove = super.remove(runnable);
        if (zRemove) {
            getQueueHandler().polled(this, (IoEvent) runnable);
        }
        return zRemove;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("corePoolSize: " + i7);
        }
        if (i7 > this.maximumPoolSize) {
            throw new IllegalArgumentException("corePoolSize exceeds maximumPoolSize");
        }
        synchronized (this.workers) {
            try {
                if (this.corePoolSize > i7) {
                    for (int i8 = this.corePoolSize - i7; i8 > 0; i8--) {
                        removeWorker();
                    }
                }
                this.corePoolSize = i7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setMaximumPoolSize(int i7) {
        if (i7 <= 0 || i7 < this.corePoolSize) {
            throw new IllegalArgumentException("maximumPoolSize: " + i7);
        }
        synchronized (this.workers) {
            try {
                this.maximumPoolSize = i7;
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
                    getQueue().offer(EXIT_SIGNAL);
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
            Runnable runnablePoll = getQueue().poll();
            if (runnablePoll == null) {
                return arrayList;
            }
            Runnable runnable = EXIT_SIGNAL;
            if (runnablePoll == runnable) {
                getQueue().offer(runnable);
                Thread.yield();
            } else {
                getQueueHandler().polled(this, (IoEvent) runnablePoll);
                arrayList.add(runnablePoll);
            }
        }
    }

    public UnorderedThreadPoolExecutor(int i7) {
        this(0, i7);
    }

    public UnorderedThreadPoolExecutor(int i7, int i8) {
        this(i7, i8, 30L, TimeUnit.SECONDS);
    }

    public UnorderedThreadPoolExecutor(int i7, int i8, long j7, TimeUnit timeUnit) {
        this(i7, i8, j7, timeUnit, Executors.defaultThreadFactory());
    }

    public UnorderedThreadPoolExecutor(int i7, int i8, long j7, TimeUnit timeUnit, IoEventQueueHandler ioEventQueueHandler) {
        this(i7, i8, j7, timeUnit, Executors.defaultThreadFactory(), ioEventQueueHandler);
    }

    public UnorderedThreadPoolExecutor(int i7, int i8, long j7, TimeUnit timeUnit, ThreadFactory threadFactory) {
        this(i7, i8, j7, timeUnit, threadFactory, null);
    }

    public UnorderedThreadPoolExecutor(int i7, int i8, long j7, TimeUnit timeUnit, ThreadFactory threadFactory, IoEventQueueHandler ioEventQueueHandler) {
        super(0, 1, j7, timeUnit, new LinkedBlockingQueue(), threadFactory, new ThreadPoolExecutor.AbortPolicy());
        this.workers = new HashSet();
        this.idleWorkers = new AtomicInteger();
        if (i7 < 0) {
            throw new IllegalArgumentException("corePoolSize: " + i7);
        }
        if (i8 != 0 && i8 >= i7) {
            IoEventQueueHandler ioEventQueueHandler2 = ioEventQueueHandler == null ? IoEventQueueHandler.NOOP : ioEventQueueHandler;
            this.corePoolSize = i7;
            this.maximumPoolSize = i8;
            this.queueHandler = ioEventQueueHandler2;
            return;
        }
        throw new IllegalArgumentException("maximumPoolSize: " + i8);
    }
}
