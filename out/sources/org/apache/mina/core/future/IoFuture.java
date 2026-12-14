package org.apache.mina.core.future;

import java.util.concurrent.TimeUnit;
import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public interface IoFuture {
    IoFuture addListener(IoFutureListener<?> ioFutureListener);

    IoFuture await() throws InterruptedException;

    boolean await(long j7) throws InterruptedException;

    boolean await(long j7, TimeUnit timeUnit) throws InterruptedException;

    IoFuture awaitUninterruptibly();

    boolean awaitUninterruptibly(long j7);

    boolean awaitUninterruptibly(long j7, TimeUnit timeUnit);

    IoSession getSession();

    boolean isDone();

    @Deprecated
    void join();

    @Deprecated
    boolean join(long j7);

    IoFuture removeListener(IoFutureListener<?> ioFutureListener);
}
