package kotlinx.coroutines.scheduling;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.work.WorkRequest;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.internal.w;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Executor, Closeable {

    @NotNull
    private volatile /* synthetic */ int _isTerminated;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53165b;

    @NotNull
    volatile /* synthetic */ long controlState;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f53166f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final long f53167g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final String f53168h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f53169i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f53170j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final w f53171k0;

    @NotNull
    private volatile /* synthetic */ long parkedWorkersStack;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final C0254a f53160l0 = new C0254a(null);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final z f53164p0 = new z("NOT_IN_STACK");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f53161m0 = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    static final /* synthetic */ AtomicLongFieldUpdater f53162n0 = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f53163o0 = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* JADX INFO: renamed from: kotlinx.coroutines.scheduling.a$a, reason: collision with other inner class name */
    public static final class C0254a {
        public /* synthetic */ C0254a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0254a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53172a;

        static {
            int[] iArr = new int[d.values().length];
            iArr[d.PARKING.ordinal()] = 1;
            iArr[d.BLOCKING.ordinal()] = 2;
            iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            iArr[d.DORMANT.ordinal()] = 4;
            iArr[d.TERMINATED.ordinal()] = 5;
            f53172a = iArr;
        }
    }

    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public a(int i7, int i8, long j7, String str) {
        this.f53165b = i7;
        this.f53166f0 = i8;
        this.f53167g0 = j7;
        this.f53168h0 = str;
        if (i7 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i7 + " should be at least 1").toString());
        }
        if (i8 < i7) {
            throw new IllegalArgumentException(("Max pool size " + i8 + " should be greater than or equals to core pool size " + i7).toString());
        }
        if (i8 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i8 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j7 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j7 + " must be positive").toString());
        }
        this.f53169i0 = new kotlinx.coroutines.scheduling.d();
        this.f53170j0 = new kotlinx.coroutines.scheduling.d();
        this.parkedWorkersStack = 0L;
        this.f53171k0 = new w(i7 + 1);
        this.controlState = ((long) i7) << 42;
        this._isTerminated = 0;
    }

    private final boolean a(h hVar) {
        return hVar.f53191f0.b() == 1 ? this.f53170j0.a(hVar) : this.f53169i0.a(hVar);
    }

    private final int d() {
        synchronized (this.f53171k0) {
            if (isTerminated()) {
                return -1;
            }
            long j7 = this.controlState;
            int i7 = (int) (j7 & 2097151);
            int iF = kotlin.ranges.d.f(i7 - ((int) ((j7 & 4398044413952L) >> 21)), 0);
            if (iF >= this.f53165b) {
                return 0;
            }
            if (i7 >= this.f53166f0) {
                return 0;
            }
            int i8 = ((int) (this.controlState & 2097151)) + 1;
            if (i8 <= 0 || this.f53171k0.b(i8) != null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            c cVar = new c(this, i8);
            this.f53171k0.c(i8, cVar);
            if (i8 != ((int) (2097151 & f53162n0.incrementAndGet(this)))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            cVar.start();
            return iF + 1;
        }
    }

    private final c k() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !Intrinsics.e(a.this, this)) {
            return null;
        }
        return cVar;
    }

    public static /* synthetic */ void m(a aVar, Runnable runnable, i iVar, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            iVar = l.f53199f;
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        aVar.l(runnable, iVar, z6);
    }

    private final int n(c cVar) {
        Object objI = cVar.i();
        while (objI != f53164p0) {
            if (objI == null) {
                return 0;
            }
            c cVar2 = (c) objI;
            int iH = cVar2.h();
            if (iH != 0) {
                return iH;
            }
            objI = cVar2.i();
        }
        return -1;
    }

    private final c p() {
        while (true) {
            long j7 = this.parkedWorkersStack;
            c cVar = (c) this.f53171k0.b((int) (2097151 & j7));
            if (cVar == null) {
                return null;
            }
            long j8 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j7) & (-2097152);
            int iN = n(cVar);
            if (iN >= 0 && f53161m0.compareAndSet(this, j7, ((long) iN) | j8)) {
                cVar.q(f53164p0);
                return cVar;
            }
        }
    }

    private final void u(boolean z6) {
        long jAddAndGet = f53162n0.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
        if (z6 || z() || x(jAddAndGet)) {
            return;
        }
        z();
    }

    private final h w(c cVar, h hVar, boolean z6) {
        if (cVar == null || cVar.f53175f0 == d.TERMINATED) {
            return hVar;
        }
        if (hVar.f53191f0.b() == 0 && cVar.f53175f0 == d.BLOCKING) {
            return hVar;
        }
        cVar.f53179j0 = true;
        return cVar.f53174b.a(hVar, z6);
    }

    private final boolean x(long j7) {
        if (kotlin.ranges.d.f(((int) (2097151 & j7)) - ((int) ((j7 & 4398044413952L) >> 21)), 0) < this.f53165b) {
            int iD = d();
            if (iD == 1 && this.f53165b > 1) {
                d();
            }
            if (iD > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean y(a aVar, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = aVar.controlState;
        }
        return aVar.x(j7);
    }

    private final boolean z() {
        c cVarP;
        do {
            cVarP = p();
            if (cVarP == null) {
                return false;
            }
        } while (!c.f53173l0.compareAndSet(cVarP, -1, 0));
        LockSupport.unpark(cVarP);
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        t(WorkRequest.MIN_BACKOFF_MILLIS);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m(this, runnable, null, false, 6, null);
    }

    public final h f(Runnable runnable, i iVar) {
        long jA = l.f53198e.a();
        if (!(runnable instanceof h)) {
            return new k(runnable, jA, iVar);
        }
        h hVar = (h) runnable;
        hVar.f53190b = jA;
        hVar.f53191f0 = iVar;
        return hVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final void l(Runnable runnable, i iVar, boolean z6) {
        kotlinx.coroutines.c.a();
        h hVarF = f(runnable, iVar);
        c cVarK = k();
        h hVarW = w(cVarK, hVarF, z6);
        if (hVarW != null && !a(hVarW)) {
            throw new RejectedExecutionException(this.f53168h0 + " was terminated");
        }
        boolean z7 = z6 && cVarK != null;
        if (hVarF.f53191f0.b() != 0) {
            u(z7);
        } else {
            if (z7) {
                return;
            }
            v();
        }
    }

    public final boolean q(c cVar) {
        long j7;
        long j8;
        int iH;
        if (cVar.i() != f53164p0) {
            return false;
        }
        do {
            j7 = this.parkedWorkersStack;
            j8 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j7) & (-2097152);
            iH = cVar.h();
            cVar.q(this.f53171k0.b((int) (2097151 & j7)));
        } while (!f53161m0.compareAndSet(this, j7, j8 | ((long) iH)));
        return true;
    }

    public final void r(c cVar, int i7, int i8) {
        while (true) {
            long j7 = this.parkedWorkersStack;
            int iN = (int) (2097151 & j7);
            long j8 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j7) & (-2097152);
            if (iN == i7) {
                iN = i8 == 0 ? n(cVar) : i8;
            }
            if (iN >= 0 && f53161m0.compareAndSet(this, j7, j8 | ((long) iN))) {
                return;
            }
        }
    }

    public final void s(h hVar) {
        try {
            hVar.run();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                kotlinx.coroutines.c.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    public final void t(long j7) throws InterruptedException {
        int i7;
        h hVarG;
        if (f53163o0.compareAndSet(this, 0, 1)) {
            c cVarK = k();
            synchronized (this.f53171k0) {
                i7 = (int) (this.controlState & 2097151);
            }
            if (1 <= i7) {
                int i8 = 1;
                while (true) {
                    Object objB = this.f53171k0.b(i8);
                    Intrinsics.g(objB);
                    c cVar = (c) objB;
                    if (cVar != cVarK) {
                        while (cVar.isAlive()) {
                            LockSupport.unpark(cVar);
                            cVar.join(j7);
                        }
                        cVar.f53174b.g(this.f53170j0);
                    }
                    if (i8 == i7) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            this.f53170j0.b();
            this.f53169i0.b();
            while (true) {
                if (cVarK == null) {
                    hVarG = (h) this.f53169i0.d();
                    if (hVarG == null && (hVarG = (h) this.f53170j0.d()) == null) {
                        break;
                    }
                } else {
                    hVarG = cVarK.g(true);
                    if (hVarG == null) {
                        hVarG = (h) this.f53169i0.d();
                        if (hVarG == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                s(hVarG);
            }
            if (cVarK != null) {
                cVarK.t(d.TERMINATED);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f53171k0.a();
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 1; i12 < iA; i12++) {
            c cVar = (c) this.f53171k0.b(i12);
            if (cVar != null) {
                int iF = cVar.f53174b.f();
                int i13 = b.f53172a[cVar.f53175f0.ordinal()];
                if (i13 == 1) {
                    i9++;
                } else if (i13 == 2) {
                    i8++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iF);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i13 == 3) {
                    i7++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iF);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i13 == 4) {
                    i10++;
                    if (iF > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iF);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i13 == 5) {
                    i11++;
                }
            }
        }
        long j7 = this.controlState;
        return this.f53168h0 + '@' + r0.b(this) + "[Pool Size {core = " + this.f53165b + ", max = " + this.f53166f0 + "}, Worker States {CPU = " + i7 + ", blocking = " + i8 + ", parked = " + i9 + ", dormant = " + i10 + ", terminated = " + i11 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f53169i0.c() + ", global blocking queue size = " + this.f53170j0.c() + ", Control State {created workers= " + ((int) (2097151 & j7)) + ", blocking tasks = " + ((int) ((4398044413952L & j7) >> 21)) + ", CPUs acquired = " + (this.f53165b - ((int) ((9223367638808264704L & j7) >> 42))) + "}]";
    }

    public final void v() {
        if (z() || y(this, 0L, 1, null)) {
            return;
        }
        z();
    }

    public final class c extends Thread {

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        static final /* synthetic */ AtomicIntegerFieldUpdater f53173l0 = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n f53174b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public d f53175f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private long f53176g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private long f53177h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f53178i0;
        private volatile int indexInArray;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f53179j0;

        @Nullable
        private volatile Object nextParkedWorker;

        @NotNull
        volatile /* synthetic */ int workerCtl;

        private c() {
            setDaemon(true);
            this.f53174b = new n();
            this.f53175f0 = d.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = a.f53164p0;
            this.f53178i0 = Random.INSTANCE.h();
        }

        private final void b(int i7) {
            if (i7 == 0) {
                return;
            }
            a.f53162n0.addAndGet(a.this, -2097152L);
            if (this.f53175f0 != d.TERMINATED) {
                this.f53175f0 = d.DORMANT;
            }
        }

        private final void c(int i7) {
            if (i7 != 0 && t(d.BLOCKING)) {
                a.this.v();
            }
        }

        private final void d(h hVar) {
            int iB = hVar.f53191f0.b();
            j(iB);
            c(iB);
            a.this.s(hVar);
            b(iB);
        }

        private final h e(boolean z6) {
            h hVarN;
            h hVarN2;
            if (z6) {
                boolean z7 = l(a.this.f53165b * 2) == 0;
                if (z7 && (hVarN2 = n()) != null) {
                    return hVarN2;
                }
                h hVarH = this.f53174b.h();
                if (hVarH != null) {
                    return hVarH;
                }
                if (!z7 && (hVarN = n()) != null) {
                    return hVarN;
                }
            } else {
                h hVarN3 = n();
                if (hVarN3 != null) {
                    return hVarN3;
                }
            }
            return u(false);
        }

        private final void j(int i7) {
            this.f53176g0 = 0L;
            if (this.f53175f0 == d.PARKING) {
                this.f53175f0 = d.BLOCKING;
            }
        }

        private final boolean k() {
            return this.nextParkedWorker != a.f53164p0;
        }

        private final void m() {
            if (this.f53176g0 == 0) {
                this.f53176g0 = System.nanoTime() + a.this.f53167g0;
            }
            LockSupport.parkNanos(a.this.f53167g0);
            if (System.nanoTime() - this.f53176g0 >= 0) {
                this.f53176g0 = 0L;
                v();
            }
        }

        private final h n() {
            if (l(2) == 0) {
                h hVar = (h) a.this.f53169i0.d();
                return hVar != null ? hVar : (h) a.this.f53170j0.d();
            }
            h hVar2 = (h) a.this.f53170j0.d();
            return hVar2 != null ? hVar2 : (h) a.this.f53169i0.d();
        }

        private final void o() {
            loop0: while (true) {
                boolean z6 = false;
                while (true) {
                    if (a.this.isTerminated() || this.f53175f0 == d.TERMINATED) {
                        break loop0;
                    }
                    h hVarG = g(this.f53179j0);
                    if (hVarG != null) {
                        this.f53177h0 = 0L;
                        d(hVarG);
                        break;
                    }
                    this.f53179j0 = false;
                    if (this.f53177h0 == 0) {
                        s();
                    } else {
                        if (z6) {
                            t(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f53177h0);
                            this.f53177h0 = 0L;
                            break;
                        }
                        z6 = true;
                    }
                }
            }
            t(d.TERMINATED);
        }

        private final boolean r() {
            long j7;
            if (this.f53175f0 == d.CPU_ACQUIRED) {
                return true;
            }
            a aVar = a.this;
            do {
                j7 = aVar.controlState;
                if (((int) ((9223367638808264704L & j7) >> 42)) == 0) {
                    return false;
                }
            } while (!a.f53162n0.compareAndSet(aVar, j7, j7 - 4398046511104L));
            this.f53175f0 = d.CPU_ACQUIRED;
            return true;
        }

        private final void s() {
            if (!k()) {
                a.this.q(this);
                return;
            }
            this.workerCtl = -1;
            while (k() && this.workerCtl == -1 && !a.this.isTerminated() && this.f53175f0 != d.TERMINATED) {
                t(d.PARKING);
                Thread.interrupted();
                m();
            }
        }

        private final h u(boolean z6) {
            int i7 = (int) (a.this.controlState & 2097151);
            if (i7 < 2) {
                return null;
            }
            int iL = l(i7);
            a aVar = a.this;
            long jMin = Long.MAX_VALUE;
            for (int i8 = 0; i8 < i7; i8++) {
                iL++;
                if (iL > i7) {
                    iL = 1;
                }
                c cVar = (c) aVar.f53171k0.b(iL);
                if (cVar != null && cVar != this) {
                    long jK = z6 ? this.f53174b.k(cVar.f53174b) : this.f53174b.l(cVar.f53174b);
                    if (jK == -1) {
                        return this.f53174b.h();
                    }
                    if (jK > 0) {
                        jMin = Math.min(jMin, jK);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f53177h0 = jMin;
            return null;
        }

        private final void v() {
            a aVar = a.this;
            synchronized (aVar.f53171k0) {
                try {
                    if (aVar.isTerminated()) {
                        return;
                    }
                    if (((int) (aVar.controlState & 2097151)) <= aVar.f53165b) {
                        return;
                    }
                    if (f53173l0.compareAndSet(this, -1, 1)) {
                        int i7 = this.indexInArray;
                        p(0);
                        aVar.r(this, i7, 0);
                        int andDecrement = (int) (a.f53162n0.getAndDecrement(aVar) & 2097151);
                        if (andDecrement != i7) {
                            Object objB = aVar.f53171k0.b(andDecrement);
                            Intrinsics.g(objB);
                            c cVar = (c) objB;
                            aVar.f53171k0.c(i7, cVar);
                            cVar.p(i7);
                            aVar.r(cVar, andDecrement, i7);
                        }
                        aVar.f53171k0.c(andDecrement, null);
                        Unit unit = Unit.f48771a;
                        this.f53175f0 = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final h g(boolean z6) {
            h hVarH;
            if (r()) {
                return e(z6);
            }
            if (!z6 || (hVarH = this.f53174b.h()) == null) {
                hVarH = (h) a.this.f53170j0.d();
            }
            return hVarH == null ? u(true) : hVarH;
        }

        public final int h() {
            return this.indexInArray;
        }

        public final Object i() {
            return this.nextParkedWorker;
        }

        public final int l(int i7) {
            int i8 = this.f53178i0;
            int i9 = i8 ^ (i8 << 13);
            int i10 = i9 ^ (i9 >> 17);
            int i11 = i10 ^ (i10 << 5);
            this.f53178i0 = i11;
            int i12 = i7 - 1;
            return (i12 & i7) == 0 ? i11 & i12 : (i11 & Integer.MAX_VALUE) % i7;
        }

        public final void p(int i7) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.f53168h0);
            sb.append("-worker-");
            sb.append(i7 == 0 ? "TERMINATED" : String.valueOf(i7));
            setName(sb.toString());
            this.indexInArray = i7;
        }

        public final void q(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            o();
        }

        public final boolean t(d dVar) {
            d dVar2 = this.f53175f0;
            boolean z6 = dVar2 == d.CPU_ACQUIRED;
            if (z6) {
                a.f53162n0.addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f53175f0 = dVar;
            }
            return z6;
        }

        public c(a aVar, int i7) {
            this();
            p(i7);
        }
    }
}
