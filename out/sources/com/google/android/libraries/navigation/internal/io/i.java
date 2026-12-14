package com.google.android.libraries.navigation.internal.io;

import androidx.core.internal.view.SupportMenu;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
final class i extends b implements an {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ThreadLocal f26635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f26636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ap f26637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ConcurrentLinkedQueue f26638i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicReference f26639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicReference f26640k;

    public i(String str, int i7, Executor executor, com.google.android.libraries.navigation.internal.mb.b bVar, ScheduledExecutorService scheduledExecutorService, ap apVar) {
        super(str, i7, bVar, scheduledExecutorService);
        this.f26638i = new ConcurrentLinkedQueue();
        this.f26635f = new h();
        this.f26639j = new AtomicReference(null);
        this.f26640k = new AtomicReference(null);
        this.f26636g = executor;
        this.f26637h = apVar;
        ar.a(i7 > 0);
        ar.a(i7 <= 255);
    }

    private final void s(final b.a aVar) {
        try {
            this.f26636g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.io.g
                @Override // java.lang.Runnable
                public final void run() {
                    i iVar = this.f26633a;
                    b.a aVar2 = aVar;
                    try {
                        ((List) ap.K.get()).add(iVar);
                        aVar2.run();
                    } finally {
                        iVar.f26609c.getAndAdd(SupportMenu.CATEGORY_MASK);
                        iVar.r();
                        ap.h(iVar);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            this.f26609c.getAndAdd(SupportMenu.CATEGORY_MASK);
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(700)).x("Delegation rejected:  %s  -->  %s", this, this.f26636g);
            r();
        }
    }

    private final void t() {
        if (this.f26609c.get() == 33554432) {
            i();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.io.b
    protected final c a() {
        int i7 = this.f26609c.get();
        return new c((i7 >>> 16) & 255, 0, this.f26607a, (char) i7);
    }

    @Override // com.google.android.libraries.navigation.internal.io.b
    protected final void h(b.a aVar) {
        int i7;
        do {
            int i8 = this.f26609c.get();
            i7 = (-16777216) & i8;
            if (i7 >= 33554432) {
                throw new RejectedExecutionException("Delegator shut down:  ".concat(toString()));
            }
            if (((char) i8) == 65535) {
                throw new RejectedExecutionException("Too many tasks:  ".concat(toString()));
            }
        } while (!n(i7, 1));
        this.f26638i.offer(aVar);
        r();
    }

    @Override // com.google.android.libraries.navigation.internal.io.b
    protected final void j() {
        Executor executor = this.f26636g;
        if (executor instanceof b) {
            ((b) executor).f26610d.remove(this);
        }
        t();
    }

    @Override // com.google.android.libraries.navigation.internal.io.an
    public final ap q() {
        return this.f26637h;
    }

    final void r() {
        ThreadLocal threadLocal = this.f26635f;
        Thread threadCurrentThread = Thread.currentThread();
        boolean zBooleanValue = ((Boolean) threadLocal.get()).booleanValue();
        this.f26635f.set(Boolean.TRUE);
        if (zBooleanValue) {
            return;
        }
        try {
            com.google.android.libraries.navigation.internal.xt.ah ahVarA = com.google.android.libraries.navigation.internal.xw.f.a();
            try {
                this.f26639j.set(threadCurrentThread);
                while (threadCurrentThread == this.f26639j.get()) {
                    if (f.a(this.f26640k, null, threadCurrentThread)) {
                        try {
                            int i7 = this.f26609c.get();
                            char c7 = (char) i7;
                            int i8 = i7 >>> 16;
                            if (c7 != 0 && (i8 & 255) < this.f26607a) {
                                b.a aVar = (b.a) this.f26638i.poll();
                                if (aVar != null) {
                                    if (aVar.isDone()) {
                                        this.f26609c.addAndGet(-1);
                                    } else {
                                        this.f26609c.addAndGet(65535);
                                        s(aVar);
                                    }
                                }
                                this.f26640k.set(null);
                            }
                            this.f26640k.set(null);
                            break;
                        } catch (Throwable th) {
                            this.f26640k.set(null);
                            throw th;
                        }
                    }
                }
                ahVarA.close();
                this.f26635f.set(Boolean.FALSE);
                f.a(this.f26639j, threadCurrentThread, null);
                t();
            } catch (Throwable th2) {
                try {
                    ahVarA.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            this.f26635f.set(Boolean.FALSE);
            f.a(this.f26639j, threadCurrentThread, null);
            throw th4;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.io.b, java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        List listShutdownNow = super.shutdownNow();
        em emVar = new em();
        emVar.j(listShutdownNow);
        while (((char) this.f26609c.get()) > 0) {
            b.a aVar = (b.a) this.f26638i.poll();
            if (aVar != null) {
                this.f26609c.getAndAdd(-1);
                if (!aVar.isDone()) {
                    emVar.h(aVar);
                }
            }
        }
        t();
        return emVar.g();
    }
}
