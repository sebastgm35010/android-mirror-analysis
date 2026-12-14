package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k1 extends l1 implements w0 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53130h0 = AtomicReferenceFieldUpdater.newUpdater(k1.class, Object.class, "_queue");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f53131i0 = AtomicReferenceFieldUpdater.newUpdater(k1.class, Object.class, "_delayed");

    @NotNull
    private volatile /* synthetic */ Object _queue = null;

    @NotNull
    private volatile /* synthetic */ Object _delayed = null;

    @NotNull
    private volatile /* synthetic */ int _isCompleted = 0;

    private final class a extends c {

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final p f53132g0;

        public a(long j7, p pVar) {
            super(j7);
            this.f53132g0 = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f53132g0.B(k1.this, Unit.f48771a);
        }

        @Override // kotlinx.coroutines.k1.c
        public String toString() {
            return super.toString() + this.f53132g0;
        }
    }

    private static final class b extends c {

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final Runnable f53134g0;

        public b(long j7, Runnable runnable) {
            super(j7);
            this.f53134g0 = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f53134g0.run();
        }

        @Override // kotlinx.coroutines.k1.c
        public String toString() {
            return super.toString() + this.f53134g0;
        }
    }

    public static abstract class c implements Runnable, Comparable, f1, kotlinx.coroutines.internal.h0 {

        @Nullable
        private volatile Object _heap;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f53135b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private int f53136f0 = -1;

        public c(long j7) {
            this.f53135b = j7;
        }

        @Override // kotlinx.coroutines.internal.h0
        public void a(kotlinx.coroutines.internal.g0 g0Var) {
            if (this._heap == n1.f53141a) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = g0Var;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j7 = this.f53135b - cVar.f53135b;
            if (j7 > 0) {
                return 1;
            }
            return j7 < 0 ? -1 : 0;
        }

        @Override // kotlinx.coroutines.f1
        public final synchronized void dispose() {
            try {
                Object obj = this._heap;
                if (obj == n1.f53141a) {
                    return;
                }
                d dVar = obj instanceof d ? (d) obj : null;
                if (dVar != null) {
                    dVar.g(this);
                }
                this._heap = n1.f53141a;
            } catch (Throwable th) {
                throw th;
            }
        }

        public final synchronized int e(long j7, d dVar, k1 k1Var) {
            if (this._heap == n1.f53141a) {
                return 2;
            }
            synchronized (dVar) {
                try {
                    c cVar = (c) dVar.b();
                    if (k1Var.n0()) {
                        return 1;
                    }
                    if (cVar == null) {
                        dVar.f53137b = j7;
                    } else {
                        long j8 = cVar.f53135b;
                        if (j8 - j7 < 0) {
                            j7 = j8;
                        }
                        if (j7 - dVar.f53137b > 0) {
                            dVar.f53137b = j7;
                        }
                    }
                    long j9 = this.f53135b;
                    long j10 = dVar.f53137b;
                    if (j9 - j10 < 0) {
                        this.f53135b = j10;
                    }
                    dVar.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // kotlinx.coroutines.internal.h0
        public kotlinx.coroutines.internal.g0 g() {
            Object obj = this._heap;
            if (obj instanceof kotlinx.coroutines.internal.g0) {
                return (kotlinx.coroutines.internal.g0) obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.h0
        public int getIndex() {
            return this.f53136f0;
        }

        public final boolean i(long j7) {
            return j7 - this.f53135b >= 0;
        }

        @Override // kotlinx.coroutines.internal.h0
        public void setIndex(int i7) {
            this.f53136f0 = i7;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f53135b + ']';
        }
    }

    public static final class d extends kotlinx.coroutines.internal.g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f53137b;

        public d(long j7) {
            this.f53137b = j7;
        }
    }

    private final void j0() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(f53130h0, this, null, n1.f53142b)) {
                    return;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.o) {
                ((kotlinx.coroutines.internal.o) obj).d();
                return;
            } else {
                if (obj == n1.f53142b) {
                    return;
                }
                kotlinx.coroutines.internal.o oVar = new kotlinx.coroutines.internal.o(8, true);
                oVar.a((Runnable) obj);
                if (androidx.concurrent.futures.a.a(f53130h0, this, obj, oVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable k0() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof kotlinx.coroutines.internal.o) {
                kotlinx.coroutines.internal.o oVar = (kotlinx.coroutines.internal.o) obj;
                Object objJ = oVar.j();
                if (objJ != kotlinx.coroutines.internal.o.f53107h) {
                    return (Runnable) objJ;
                }
                androidx.concurrent.futures.a.a(f53130h0, this, obj, oVar.i());
            } else {
                if (obj == n1.f53142b) {
                    return null;
                }
                if (androidx.concurrent.futures.a.a(f53130h0, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean m0(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (n0()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(f53130h0, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.o) {
                kotlinx.coroutines.internal.o oVar = (kotlinx.coroutines.internal.o) obj;
                int iA = oVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.a.a(f53130h0, this, obj, oVar.i());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == n1.f53142b) {
                    return false;
                }
                kotlinx.coroutines.internal.o oVar2 = new kotlinx.coroutines.internal.o(8, true);
                oVar2.a((Runnable) obj);
                oVar2.a(runnable);
                if (androidx.concurrent.futures.a.a(f53130h0, this, obj, oVar2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean n0() {
        return this._isCompleted;
    }

    private final void p0() {
        c cVar;
        kotlinx.coroutines.c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) this._delayed;
            if (dVar == null || (cVar = (c) dVar.i()) == null) {
                return;
            } else {
                g0(jNanoTime, cVar);
            }
        }
    }

    private final int s0(long j7, c cVar) {
        if (n0()) {
            return 1;
        }
        d dVar = (d) this._delayed;
        if (dVar == null) {
            androidx.concurrent.futures.a.a(f53131i0, this, null, new d(j7));
            Object obj = this._delayed;
            Intrinsics.g(obj);
            dVar = (d) obj;
        }
        return cVar.e(j7, dVar, this);
    }

    private final void u0(boolean z6) {
        this._isCompleted = z6 ? 1 : 0;
    }

    private final boolean v0(c cVar) {
        d dVar = (d) this._delayed;
        return (dVar != null ? (c) dVar.e() : null) == cVar;
    }

    @Override // kotlinx.coroutines.j1
    public long D() {
        kotlinx.coroutines.internal.h0 h0VarH;
        if (O()) {
            return 0L;
        }
        d dVar = (d) this._delayed;
        if (dVar != null && !dVar.d()) {
            kotlinx.coroutines.c.a();
            long jNanoTime = System.nanoTime();
            do {
                synchronized (dVar) {
                    kotlinx.coroutines.internal.h0 h0VarB = dVar.b();
                    h0VarH = null;
                    if (h0VarB != null) {
                        c cVar = (c) h0VarB;
                        if (cVar.i(jNanoTime) && m0(cVar)) {
                            h0VarH = dVar.h(0);
                        }
                    }
                }
            } while (((c) h0VarH) != null);
        }
        Runnable runnableK0 = k0();
        if (runnableK0 == null) {
            return w();
        }
        runnableK0.run();
        return 0L;
    }

    @Override // kotlinx.coroutines.j0
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        l0(runnable);
    }

    @Override // kotlinx.coroutines.w0
    public void k(long j7, p pVar) {
        long jC = n1.c(j7);
        if (jC < 4611686018427387903L) {
            kotlinx.coroutines.c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, pVar);
            r0(jNanoTime, aVar);
            s.a(pVar, aVar);
        }
    }

    public void l0(Runnable runnable) {
        if (m0(runnable)) {
            h0();
        } else {
            s0.f53156j0.l0(runnable);
        }
    }

    @Override // kotlinx.coroutines.w0
    public f1 m(long j7, Runnable runnable, CoroutineContext coroutineContext) {
        return w0.a.a(this, j7, runnable, coroutineContext);
    }

    protected boolean o0() {
        if (!C()) {
            return false;
        }
        d dVar = (d) this._delayed;
        if (dVar != null && !dVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.o) {
                return ((kotlinx.coroutines.internal.o) obj).g();
            }
            if (obj != n1.f53142b) {
                return false;
            }
        }
        return true;
    }

    protected final void q0() {
        this._queue = null;
        this._delayed = null;
    }

    public final void r0(long j7, c cVar) {
        int iS0 = s0(j7, cVar);
        if (iS0 == 0) {
            if (v0(cVar)) {
                h0();
            }
        } else if (iS0 == 1) {
            g0(j7, cVar);
        } else if (iS0 != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    @Override // kotlinx.coroutines.j1
    public void shutdown() {
        a3.f52808a.c();
        u0(true);
        j0();
        while (D() <= 0) {
        }
        p0();
    }

    protected final f1 t0(long j7, Runnable runnable) {
        long jC = n1.c(j7);
        if (jC >= 4611686018427387903L) {
            return o2.f53144b;
        }
        kotlinx.coroutines.c.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jC + jNanoTime, runnable);
        r0(jNanoTime, bVar);
        return bVar;
    }

    @Override // kotlinx.coroutines.j1
    protected long w() {
        c cVar;
        if (super.w() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof kotlinx.coroutines.internal.o)) {
                return obj == n1.f53142b ? Long.MAX_VALUE : 0L;
            }
            if (!((kotlinx.coroutines.internal.o) obj).g()) {
                return 0L;
            }
        }
        d dVar = (d) this._delayed;
        if (dVar == null || (cVar = (c) dVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j7 = cVar.f53135b;
        kotlinx.coroutines.c.a();
        return kotlin.ranges.d.g(j7 - System.nanoTime(), 0L);
    }
}
