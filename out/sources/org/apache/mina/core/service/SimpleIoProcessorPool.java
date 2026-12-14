package org.apache.mina.core.service;

import i6.a;
import i6.b;
import java.lang.reflect.Constructor;
import java.nio.channels.spi.SelectorProvider;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.write.WriteRequest;

/* JADX INFO: loaded from: classes8.dex */
public class SimpleIoProcessorPool<S extends AbstractIoSession> implements IoProcessor<S> {
    private final boolean createdExecutor;
    private final Object disposalLock;
    private volatile boolean disposed;
    private volatile boolean disposing;
    private final Executor executor;
    private final IoProcessor<S>[] pool;
    private static final a LOGGER = b.i(SimpleIoProcessorPool.class);
    private static final int DEFAULT_SIZE = Runtime.getRuntime().availableProcessors() + 1;
    private static final AttributeKey PROCESSOR = new AttributeKey(SimpleIoProcessorPool.class, "processor");

    public SimpleIoProcessorPool(Class<? extends IoProcessor<S>> cls) {
        this(cls, null, DEFAULT_SIZE, null);
    }

    private IoProcessor<S> getProcessor(S s6) {
        Object obj = PROCESSOR;
        IoProcessor<S> ioProcessor = (IoProcessor) s6.getAttribute(obj);
        if (ioProcessor == null) {
            if (this.disposed || this.disposing) {
                throw new IllegalStateException("A disposed processor cannot be accessed.");
            }
            ioProcessor = this.pool[Math.abs((int) s6.getId()) % this.pool.length];
            if (ioProcessor == null) {
                throw new IllegalStateException("A disposed processor cannot be accessed.");
            }
            s6.setAttributeIfAbsent(obj, ioProcessor);
        }
        return ioProcessor;
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final void dispose() {
        if (this.disposed) {
            return;
        }
        synchronized (this.disposalLock) {
            if (this.disposing) {
                Arrays.fill(this.pool, (Object) null);
                this.disposed = true;
            } else {
                this.disposing = true;
                for (IoProcessor<S> ioProcessor : this.pool) {
                    if (ioProcessor != null && !ioProcessor.isDisposing()) {
                        try {
                            ioProcessor.dispose();
                        } catch (Exception e7) {
                            LOGGER.d("Failed to dispose the {} IoProcessor.", ioProcessor.getClass().getSimpleName(), e7);
                        }
                    }
                }
                if (this.createdExecutor) {
                    ((ExecutorService) this.executor).shutdown();
                }
                Arrays.fill(this.pool, (Object) null);
                this.disposed = true;
            }
            throw th;
        }
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public boolean isDisposed() {
        return this.disposed;
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public boolean isDisposing() {
        return this.disposing;
    }

    public SimpleIoProcessorPool(Class<? extends IoProcessor<S>> cls, int i7) {
        this(cls, null, i7, null);
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final void add(S s6) {
        getProcessor(s6).add(s6);
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final void flush(S s6) {
        getProcessor(s6).flush(s6);
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final void remove(S s6) {
        getProcessor(s6).remove(s6);
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final void updateTrafficControl(S s6) {
        getProcessor(s6).updateTrafficControl(s6);
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final void write(S s6, WriteRequest writeRequest) {
        getProcessor(s6).write(s6, writeRequest);
    }

    public SimpleIoProcessorPool(Class<? extends IoProcessor<S>> cls, int i7, SelectorProvider selectorProvider) {
        this(cls, null, i7, selectorProvider);
    }

    public SimpleIoProcessorPool(Class<? extends IoProcessor<S>> cls, Executor executor) {
        this(cls, executor, DEFAULT_SIZE, null);
    }

    public SimpleIoProcessorPool(Class<? extends IoProcessor<S>> cls, Executor executor, int i7, SelectorProvider selectorProvider) {
        boolean z6;
        this.disposalLock = new Object();
        if (cls == null) {
            throw new IllegalArgumentException("processorType");
        }
        if (i7 > 0) {
            boolean z7 = executor == null;
            this.createdExecutor = z7;
            if (z7) {
                ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
                this.executor = executorServiceNewCachedThreadPool;
                ((ThreadPoolExecutor) executorServiceNewCachedThreadPool).setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
            } else {
                this.executor = executor;
            }
            IoProcessor<S>[] ioProcessorArr = new IoProcessor[i7];
            this.pool = ioProcessorArr;
            Constructor<? extends IoProcessor<S>> constructor = null;
            try {
                try {
                    try {
                        try {
                            try {
                                constructor = cls.getConstructor(ExecutorService.class);
                                ioProcessorArr[0] = constructor.newInstance(this.executor);
                            } catch (NoSuchMethodException unused) {
                            }
                        } catch (NoSuchMethodException unused2) {
                            constructor = cls.getConstructor(new Class[0]);
                            try {
                                this.pool[0] = constructor.newInstance(new Object[0]);
                            } catch (NoSuchMethodException unused3) {
                            }
                            z6 = false;
                        }
                    } catch (NoSuchMethodException unused4) {
                        if (selectorProvider == null) {
                            constructor = cls.getConstructor(Executor.class);
                            this.pool[0] = constructor.newInstance(this.executor);
                        } else {
                            constructor = cls.getConstructor(Executor.class, SelectorProvider.class);
                            this.pool[0] = constructor.newInstance(this.executor, selectorProvider);
                        }
                    }
                    z6 = true;
                    if (constructor == null) {
                        String str = String.valueOf(cls) + " must have a public constructor with one " + ExecutorService.class.getSimpleName() + " parameter, a public constructor with one " + Executor.class.getSimpleName() + " parameter or a public default constructor.";
                        LOGGER.b(str);
                        throw new IllegalArgumentException(str);
                    }
                    int i8 = 1;
                    while (true) {
                        IoProcessor<S>[] ioProcessorArr2 = this.pool;
                        if (i8 >= ioProcessorArr2.length) {
                            return;
                        }
                        if (!z6) {
                            ioProcessorArr2[i8] = constructor.newInstance(new Object[0]);
                        } else if (selectorProvider == null) {
                            try {
                                ioProcessorArr2[i8] = constructor.newInstance(this.executor);
                            } catch (Exception unused5) {
                            }
                        } else {
                            ioProcessorArr2[i8] = constructor.newInstance(this.executor, selectorProvider);
                        }
                        i8++;
                    }
                } catch (RuntimeException e7) {
                    LOGGER.m("Cannot create an IoProcessor :{}", e7.getMessage());
                    throw e7;
                } catch (Exception e8) {
                    String str2 = "Failed to create a new instance of " + cls.getName() + ":" + e8.getMessage();
                    LOGGER.error(str2, e8);
                    throw new RuntimeIoException(str2, e8);
                }
            } catch (Throwable th) {
                dispose();
                throw th;
            }
        } else {
            throw new IllegalArgumentException("size: " + i7 + " (expected: positive integer)");
        }
    }
}
