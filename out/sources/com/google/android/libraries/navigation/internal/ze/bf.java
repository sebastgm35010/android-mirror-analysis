package com.google.android.libraries.navigation.internal.ze;

import com.mapbox.search.result.SearchAddress;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes4.dex */
abstract class bf extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Runnable f42324a = new be();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Runnable f42325b = new be();

    private final void c(Thread thread) {
        Runnable runnable = (Runnable) get();
        bd bdVar = null;
        boolean z6 = false;
        int i7 = 0;
        while (true) {
            if (!(runnable instanceof bd)) {
                if (runnable != f42325b) {
                    break;
                }
            } else {
                bdVar = (bd) runnable;
            }
            i7++;
            if (i7 > 1000) {
                Runnable runnable2 = f42325b;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z6 = Thread.interrupted() || z6;
                    LockSupport.park(bdVar);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z6) {
            thread.interrupt();
        }
    }

    public abstract Object a() throws Exception;

    public abstract String b();

    public abstract void d(Throwable th);

    public abstract void e(Object obj);

    public abstract boolean g();

    final void h() {
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            bd bdVar = new bd(this);
            bdVar.a(Thread.currentThread());
            if (compareAndSet(runnable, bdVar)) {
                try {
                    ((Thread) runnable).interrupt();
                    if (((Runnable) getAndSet(f42324a)) == f42325b) {
                    }
                } finally {
                    if (((Runnable) getAndSet(f42324a)) == f42325b) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objA = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean z6 = !g();
            if (z6) {
                try {
                    objA = a();
                } catch (Throwable th) {
                    try {
                        bs.a(th);
                        if (!compareAndSet(threadCurrentThread, f42324a)) {
                            c(threadCurrentThread);
                        }
                        d(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, f42324a)) {
                            c(threadCurrentThread);
                        }
                        e(null);
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, f42324a)) {
                c(threadCurrentThread);
            }
            if (z6) {
                e(objA);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f42324a) {
            str = "running=[DONE]";
        } else if (runnable instanceof bd) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + SearchAddress.SEPARATOR + b();
    }
}
