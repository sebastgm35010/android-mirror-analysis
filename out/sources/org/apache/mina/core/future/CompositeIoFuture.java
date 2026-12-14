package org.apache.mina.core.future;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.mina.core.future.IoFuture;

/* JADX INFO: loaded from: classes8.dex */
public class CompositeIoFuture<E extends IoFuture> extends DefaultIoFuture {
    private volatile boolean constructionFinished;
    private final CompositeIoFuture<E>.NotifyingListener listener;
    private final AtomicInteger unnotified;

    private class NotifyingListener implements IoFutureListener<IoFuture> {
        private NotifyingListener() {
        }

        @Override // org.apache.mina.core.future.IoFutureListener
        public void operationComplete(IoFuture ioFuture) {
            if (CompositeIoFuture.this.unnotified.decrementAndGet() == 0 && CompositeIoFuture.this.constructionFinished) {
                CompositeIoFuture.this.setValue(Boolean.TRUE);
            }
        }
    }

    public CompositeIoFuture(Iterable<E> iterable) {
        super(null);
        this.listener = new NotifyingListener();
        this.unnotified = new AtomicInteger();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            it.next().addListener(this.listener);
            this.unnotified.incrementAndGet();
        }
        this.constructionFinished = true;
        if (this.unnotified.get() == 0) {
            setValue(Boolean.TRUE);
        }
    }
}
