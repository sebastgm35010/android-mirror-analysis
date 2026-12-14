package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53202b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f53203c = AtomicIntegerFieldUpdater.newUpdater(n.class, "producerIndex");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f53204d = AtomicIntegerFieldUpdater.newUpdater(n.class, "consumerIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f53205e = AtomicIntegerFieldUpdater.newUpdater(n.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f53206a = new AtomicReferenceArray(128);

    @NotNull
    private volatile /* synthetic */ Object lastScheduledTask = null;

    @NotNull
    private volatile /* synthetic */ int producerIndex = 0;

    @NotNull
    private volatile /* synthetic */ int consumerIndex = 0;

    @NotNull
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ h b(n nVar, h hVar, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        return nVar.a(hVar, z6);
    }

    private final h c(h hVar) {
        if (hVar.f53191f0.b() == 1) {
            f53205e.incrementAndGet(this);
        }
        if (e() == 127) {
            return hVar;
        }
        int i7 = this.producerIndex & 127;
        while (this.f53206a.get(i7) != null) {
            Thread.yield();
        }
        this.f53206a.lazySet(i7, hVar);
        f53203c.incrementAndGet(this);
        return null;
    }

    private final void d(h hVar) {
        if (hVar == null || hVar.f53191f0.b() != 1) {
            return;
        }
        f53205e.decrementAndGet(this);
    }

    private final h i() {
        h hVar;
        while (true) {
            int i7 = this.consumerIndex;
            if (i7 - this.producerIndex == 0) {
                return null;
            }
            int i8 = i7 & 127;
            if (f53204d.compareAndSet(this, i7, i7 + 1) && (hVar = (h) this.f53206a.getAndSet(i8, null)) != null) {
                d(hVar);
                return hVar;
            }
        }
    }

    private final boolean j(d dVar) {
        h hVarI = i();
        if (hVarI == null) {
            return false;
        }
        dVar.a(hVarI);
        return true;
    }

    private final long m(n nVar, boolean z6) {
        h hVar;
        do {
            hVar = (h) nVar.lastScheduledTask;
            if (hVar == null) {
                return -2L;
            }
            if (z6 && hVar.f53191f0.b() != 1) {
                return -2L;
            }
            long jA = l.f53198e.a() - hVar.f53190b;
            long j7 = l.f53194a;
            if (jA < j7) {
                return j7 - jA;
            }
        } while (!androidx.concurrent.futures.a.a(f53202b, nVar, hVar, null));
        b(this, hVar, false, 2, null);
        return -1L;
    }

    public final h a(h hVar, boolean z6) {
        if (z6) {
            return c(hVar);
        }
        h hVar2 = (h) f53202b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return c(hVar2);
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        return this.lastScheduledTask != null ? e() + 1 : e();
    }

    public final void g(d dVar) {
        h hVar = (h) f53202b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        while (j(dVar)) {
        }
    }

    public final h h() {
        h hVar = (h) f53202b.getAndSet(this, null);
        return hVar == null ? i() : hVar;
    }

    public final long k(n nVar) {
        int i7 = nVar.producerIndex;
        AtomicReferenceArray atomicReferenceArray = nVar.f53206a;
        for (int i8 = nVar.consumerIndex; i8 != i7; i8++) {
            int i9 = i8 & 127;
            if (nVar.blockingTasksInBuffer == 0) {
                break;
            }
            h hVar = (h) atomicReferenceArray.get(i9);
            if (hVar != null && hVar.f53191f0.b() == 1 && com.google.common.util.concurrent.a.a(atomicReferenceArray, i9, hVar, null)) {
                f53205e.decrementAndGet(nVar);
                b(this, hVar, false, 2, null);
                return -1L;
            }
        }
        return m(nVar, true);
    }

    public final long l(n nVar) {
        h hVarI = nVar.i();
        if (hVarI == null) {
            return m(nVar, false);
        }
        b(this, hVarI, false, 2, null);
        return -1L;
    }
}
