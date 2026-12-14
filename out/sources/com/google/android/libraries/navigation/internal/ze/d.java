package com.google.android.libraries.navigation.internal.ze;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.maps.android.BuildConfig;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.easyconn.carman.common.stats.EasyDriveProp;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d<V> extends com.google.android.libraries.navigation.internal.zf.a implements bh<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f42363a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final boolean f42364k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final bg f42365l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f42366m;
    public volatile C0119d listeners;
    public volatile Object value;
    public volatile k waiters;

    abstract class a {
        public abstract C0119d a(d dVar, C0119d c0119d);

        public abstract k b(d dVar, k kVar);

        public abstract void c(k kVar, k kVar2);

        public abstract void d(k kVar, Thread thread);

        public abstract boolean e(d dVar, C0119d c0119d, C0119d c0119d2);

        public abstract boolean f(d dVar, Object obj, Object obj2);

        public abstract boolean g(d dVar, k kVar, k kVar2);
    }

    final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f42367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final b f42368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f42369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Throwable f42370d;

        static {
            if (d.f42364k) {
                f42368b = null;
                f42367a = null;
            } else {
                f42368b = new b(false, null);
                f42367a = new b(true, null);
            }
        }

        public b(boolean z6, Throwable th) {
            this.f42369c = z6;
            this.f42370d = th;
        }
    }

    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f42371a = new c(new Throwable() { // from class: com.google.android.libraries.navigation.internal.ze.d.c.1
            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f42372b;

        public c(Throwable th) {
            com.google.android.libraries.navigation.internal.ya.ar.q(th);
            this.f42372b = th;
        }
    }

    /* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.ze.d$d, reason: collision with other inner class name */
    final class C0119d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0119d f42373a = new C0119d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f42374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f42375c;
        C0119d next;

        public C0119d() {
            this.f42374b = null;
            this.f42375c = null;
        }

        public C0119d(Runnable runnable, Executor executor) {
            this.f42374b = runnable;
            this.f42375c = executor;
        }
    }

    final class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<k, Thread> f42376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<k, k> f42377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super d<?>, k> f42378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super d<?>, C0119d> f42379d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super d<?>, Object> f42380e;

        public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            this.f42376a = atomicReferenceFieldUpdater;
            this.f42377b = atomicReferenceFieldUpdater2;
            this.f42378c = atomicReferenceFieldUpdater3;
            this.f42379d = atomicReferenceFieldUpdater4;
            this.f42380e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final C0119d a(d dVar, C0119d c0119d) {
            return this.f42379d.getAndSet(dVar, c0119d);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final k b(d dVar, k kVar) {
            return this.f42378c.getAndSet(dVar, kVar);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final void c(k kVar, k kVar2) {
            this.f42377b.lazySet(kVar, kVar2);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final void d(k kVar, Thread thread) {
            this.f42376a.lazySet(kVar, thread);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final boolean e(d dVar, C0119d c0119d, C0119d c0119d2) {
            return com.google.android.libraries.navigation.internal.ze.e.a(this.f42379d, dVar, c0119d, c0119d2);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final boolean f(d dVar, Object obj, Object obj2) {
            return com.google.android.libraries.navigation.internal.ze.e.a(this.f42380e, dVar, obj, obj2);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final boolean g(d dVar, k kVar, k kVar2) {
            return com.google.android.libraries.navigation.internal.ze.e.a(this.f42378c, dVar, kVar, kVar2);
        }
    }

    final class f<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d<V> f42381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final bh<? extends V> f42382b;

        public f(d dVar, bh bhVar) {
            this.f42381a = dVar;
            this.f42382b = bhVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = d.f42366m;
            if (this.f42381a.value != this) {
                return;
            }
            bh<? extends V> bhVar = this.f42382b;
            if (d.f42366m.f(this.f42381a, this, d.j(bhVar))) {
                d.m(this.f42381a, false);
            }
        }
    }

    final class g extends a {
        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final C0119d a(d dVar, C0119d c0119d) {
            C0119d c0119d2;
            synchronized (dVar) {
                try {
                    c0119d2 = dVar.listeners;
                    if (c0119d2 != c0119d) {
                        dVar.listeners = c0119d;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0119d2;
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final k b(d dVar, k kVar) {
            k kVar2;
            synchronized (dVar) {
                try {
                    kVar2 = dVar.waiters;
                    if (kVar2 != kVar) {
                        dVar.waiters = kVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return kVar2;
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final void c(k kVar, k kVar2) {
            kVar.next = kVar2;
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final void d(k kVar, Thread thread) {
            kVar.thread = thread;
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final boolean e(d dVar, C0119d c0119d, C0119d c0119d2) {
            synchronized (dVar) {
                try {
                    if (dVar.listeners != c0119d) {
                        return false;
                    }
                    dVar.listeners = c0119d2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final boolean f(d dVar, Object obj, Object obj2) {
            synchronized (dVar) {
                try {
                    if (dVar.value != obj) {
                        return false;
                    }
                    dVar.value = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final boolean g(d dVar, k kVar, k kVar2) {
            synchronized (dVar) {
                try {
                    if (dVar.waiters != kVar) {
                        return false;
                    }
                    dVar.waiters = kVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    interface h<V> extends bh<V> {
    }

    abstract class i<V> extends d<V> implements h<V> {
    }

    final class j extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f42383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f42384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f42385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f42386d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f42387e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f42388f;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e7) {
                    throw new RuntimeException("Could not initialize intrinsics", e7.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.android.libraries.navigation.internal.ze.d.j.1
                    @Override // java.security.PrivilegedExceptionAction
                    public final /* bridge */ /* synthetic */ Unsafe run() throws Exception {
                        for (Field field : Unsafe.class.getDeclaredFields()) {
                            field.setAccessible(true);
                            Object obj = field.get(null);
                            if (Unsafe.class.isInstance(obj)) {
                                return (Unsafe) Unsafe.class.cast(obj);
                            }
                        }
                        throw new NoSuchFieldError("the Unsafe");
                    }
                });
            }
            try {
                f42385c = unsafe.objectFieldOffset(d.class.getDeclaredField("waiters"));
                f42384b = unsafe.objectFieldOffset(d.class.getDeclaredField("listeners"));
                f42386d = unsafe.objectFieldOffset(d.class.getDeclaredField(EasyDriveProp.VALUE));
                f42387e = unsafe.objectFieldOffset(k.class.getDeclaredField("thread"));
                f42388f = unsafe.objectFieldOffset(k.class.getDeclaredField("next"));
                f42383a = unsafe;
            } catch (NoSuchFieldException e8) {
                throw new RuntimeException(e8);
            }
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final C0119d a(d dVar, C0119d c0119d) {
            C0119d c0119d2;
            do {
                c0119d2 = dVar.listeners;
                if (c0119d == c0119d2) {
                    break;
                }
            } while (!e(dVar, c0119d2, c0119d));
            return c0119d2;
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final k b(d dVar, k kVar) {
            k kVar2;
            do {
                kVar2 = dVar.waiters;
                if (kVar == kVar2) {
                    break;
                }
            } while (!g(dVar, kVar2, kVar));
            return kVar2;
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final void c(k kVar, k kVar2) {
            f42383a.putObject(kVar, f42388f, kVar2);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final void d(k kVar, Thread thread) {
            f42383a.putObject(kVar, f42387e, thread);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final boolean e(d dVar, C0119d c0119d, C0119d c0119d2) {
            return com.google.android.libraries.navigation.internal.ze.f.a(f42383a, dVar, f42384b, c0119d, c0119d2);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final boolean f(d dVar, Object obj, Object obj2) {
            return com.google.android.libraries.navigation.internal.ze.f.a(f42383a, dVar, f42386d, obj, obj2);
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d.a
        public final boolean g(d dVar, k kVar, k kVar2) {
            return com.google.android.libraries.navigation.internal.ze.f.a(f42383a, dVar, f42385c, kVar, kVar2);
        }
    }

    final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k f42389a = new k(null);
        volatile k next;
        volatile Thread thread;

        public k() {
            d.f42366m.d(this, Thread.currentThread());
        }

        public k(byte[] bArr) {
        }

        final void a(k kVar) {
            d.f42366m.c(this, kVar);
        }
    }

    static {
        boolean z6;
        Throwable th;
        Throwable th2;
        a gVar;
        try {
            z6 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", DirectionsCriteria.OVERVIEW_FALSE));
        } catch (SecurityException unused) {
            z6 = false;
        }
        f42364k = z6;
        f42365l = new bg(d.class);
        try {
            gVar = new j();
            th2 = null;
            th = null;
        } catch (Error | Exception e7) {
            try {
                th = null;
                th2 = e7;
                gVar = new e(AtomicReferenceFieldUpdater.newUpdater(k.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(k.class, k.class, "next"), AtomicReferenceFieldUpdater.newUpdater(d.class, k.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(d.class, C0119d.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, EasyDriveProp.VALUE));
            } catch (Error | Exception e8) {
                th = e8;
                th2 = e7;
                gVar = new g();
            }
        }
        f42366m = gVar;
        if (th != null) {
            bg bgVar = f42365l;
            Logger loggerA = bgVar.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            bgVar.a().logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        f42363a = new Object();
    }

    protected d() {
    }

    private static Object f(Future future) throws ExecutionException {
        Object obj;
        boolean z6 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z6 = true;
            } catch (Throwable th) {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private final void g(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            if (objF == null) {
                sb.append(BuildConfig.TRAVIS);
            } else if (objF == this) {
                sb.append("this future");
            } else {
                sb.append(objF.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objF)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e7) {
            sb.append("FAILURE, cause=[");
            sb.append(e7.getCause());
            sb.append("]");
        } catch (Exception e8) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e8.getClass());
            sb.append(" thrown from get()]");
        }
    }

    private final void h(StringBuilder sb) {
        String strConcat;
        int length = sb.length();
        sb.append("PENDING");
        Object obj = this.value;
        if (obj instanceof f) {
            sb.append(", setFuture=[");
            i(sb, ((f) obj).f42382b);
            sb.append("]");
        } else {
            try {
                strConcat = com.google.android.libraries.navigation.internal.ya.aq.a(am());
            } catch (Exception | StackOverflowError e7) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e7.getClass()));
            }
            if (strConcat != null) {
                sb.append(", info=[");
                sb.append(strConcat);
                sb.append("]");
            }
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            g(sb);
        }
    }

    private final void i(StringBuilder sb, Object obj) {
        try {
            if (obj == this) {
                sb.append("this future");
            } else {
                sb.append(obj);
            }
        } catch (Exception e7) {
            e = e7;
            sb.append("Exception thrown from implementation: ");
            sb.append(e.getClass());
        } catch (StackOverflowError e8) {
            e = e8;
            sb.append("Exception thrown from implementation: ");
            sb.append(e.getClass());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object j(bh bhVar) {
        Throwable thK;
        if (bhVar instanceof h) {
            Object bVar = ((d) bhVar).value;
            if (bVar instanceof b) {
                b bVar2 = (b) bVar;
                if (bVar2.f42369c) {
                    Throwable th = bVar2.f42370d;
                    bVar = th != null ? new b(false, th) : b.f42368b;
                }
            }
            Objects.requireNonNull(bVar);
            return bVar;
        }
        if ((bhVar instanceof com.google.android.libraries.navigation.internal.zf.a) && (thK = ((com.google.android.libraries.navigation.internal.zf.a) bhVar).k()) != null) {
            return new c(thK);
        }
        boolean zIsCancelled = bhVar.isCancelled();
        if ((!f42364k) && zIsCancelled) {
            b bVar3 = b.f42368b;
            Objects.requireNonNull(bVar3);
            return bVar3;
        }
        try {
            Object objF = f(bhVar);
            if (!zIsCancelled) {
                return objF == null ? f42363a : objF;
            }
            return new b(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(bhVar)));
        } catch (Error e7) {
            e = e7;
            return new c(e);
        } catch (CancellationException e8) {
            return !zIsCancelled ? new c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(bhVar)), e8)) : new b(false, e8);
        } catch (ExecutionException e9) {
            return zIsCancelled ? new b(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(bhVar)), e9)) : new c(e9.getCause());
        } catch (Exception e10) {
            e = e10;
            return new c(e);
        }
    }

    public static void m(d dVar, boolean z6) {
        C0119d c0119d = null;
        while (true) {
            for (k kVarB = f42366m.b(dVar, k.f42389a); kVarB != null; kVarB = kVarB.next) {
                Thread thread = kVarB.thread;
                if (thread != null) {
                    kVarB.thread = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z6) {
                dVar.n();
            }
            dVar.b();
            C0119d c0119d2 = c0119d;
            C0119d c0119dA = f42366m.a(dVar, C0119d.f42373a);
            C0119d c0119d3 = c0119d2;
            while (c0119dA != null) {
                C0119d c0119d4 = c0119dA.next;
                c0119dA.next = c0119d3;
                c0119d3 = c0119dA;
                c0119dA = c0119d4;
            }
            while (c0119d3 != null) {
                c0119d = c0119d3.next;
                Runnable runnable = c0119d3.f42374b;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof f) {
                    f fVar = (f) runnable2;
                    dVar = fVar.f42381a;
                    if (dVar.value == fVar) {
                        if (f42366m.f(dVar, fVar, j(fVar.f42382b))) {
                            z6 = false;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c0119d3.f42375c;
                    Objects.requireNonNull(executor);
                    q(runnable2, executor);
                }
                c0119d3 = c0119d;
            }
            return;
        }
    }

    private static void q(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e7) {
            f42365l.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e7);
        }
    }

    private final void r(k kVar) {
        kVar.thread = null;
        while (true) {
            k kVar2 = this.waiters;
            if (kVar2 != k.f42389a) {
                k kVar3 = null;
                while (kVar2 != null) {
                    k kVar4 = kVar2.next;
                    if (kVar2.thread != null) {
                        kVar3 = kVar2;
                    } else if (kVar3 != null) {
                        kVar3.next = kVar4;
                        if (kVar3.thread == null) {
                        }
                    } else if (!f42366m.g(this, kVar2, kVar4)) {
                    }
                    kVar2 = kVar4;
                }
                return;
            }
            return;
        }
    }

    private static final Object s(Object obj) throws ExecutionException {
        if (obj instanceof b) {
            Throwable th = ((b) obj).f42370d;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f42372b);
        }
        if (obj == f42363a) {
            return null;
        }
        return obj;
    }

    public boolean aC(bh bhVar) {
        c cVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(bhVar);
        Object obj = this.value;
        if (obj == null) {
            if (bhVar.isDone()) {
                if (!f42366m.f(this, null, j(bhVar))) {
                    return false;
                }
                m(this, false);
                return true;
            }
            f fVar = new f(this, bhVar);
            if (f42366m.f(this, null, fVar)) {
                try {
                    bhVar.l(fVar, ac.INSTANCE);
                } catch (Throwable th) {
                    try {
                        cVar = new c(th);
                    } catch (Error | Exception unused) {
                        cVar = c.f42371a;
                    }
                    f42366m.f(this, fVar, cVar);
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof b) {
            bhVar.cancel(((b) obj).f42369c);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String am() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean an(Throwable th) {
        com.google.android.libraries.navigation.internal.ya.ar.q(th);
        if (!f42366m.f(this, null, new c(th))) {
            return false;
        }
        m(this, false);
        return true;
    }

    protected void b() {
    }

    public boolean cancel(boolean z6) {
        b bVar;
        Object obj = this.value;
        if (!(obj instanceof f) && !(obj == null)) {
            return false;
        }
        if (f42364k) {
            bVar = new b(z6, new CancellationException("Future.cancel() was called."));
        } else {
            bVar = z6 ? b.f42367a : b.f42368b;
            Objects.requireNonNull(bVar);
        }
        d<V> dVar = this;
        boolean z7 = false;
        while (true) {
            if (f42366m.f(dVar, obj, bVar)) {
                m(dVar, z6);
                if (obj instanceof f) {
                    bh<? extends V> bhVar = ((f) obj).f42382b;
                    if (bhVar instanceof h) {
                        dVar = (d) bhVar;
                        obj = dVar.value;
                        if ((obj == null) | (obj instanceof f)) {
                            z7 = true;
                        }
                    } else {
                        bhVar.cancel(z6);
                    }
                }
                return true;
            }
            obj = dVar.value;
            if (!(obj instanceof f)) {
                return z7;
            }
        }
    }

    protected boolean d(Object obj) {
        if (obj == null) {
            obj = f42363a;
        }
        if (!f42366m.f(this, null, obj)) {
            return false;
        }
        m(this, false);
        return true;
    }

    public Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.value;
        if ((obj2 != null) && (!(obj2 instanceof f))) {
            return s(obj2);
        }
        k kVar = this.waiters;
        if (kVar != k.f42389a) {
            k kVar2 = new k();
            do {
                kVar2.a(kVar);
                if (f42366m.g(this, kVar, kVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            r(kVar2);
                            throw new InterruptedException();
                        }
                        obj = this.value;
                    } while (!((obj != null) & (!(obj instanceof f))));
                    return s(obj);
                }
                kVar = this.waiters;
            } while (kVar != k.f42389a);
        }
        Object obj3 = this.value;
        Objects.requireNonNull(obj3);
        return s(obj3);
    }

    public boolean isCancelled() {
        return this.value instanceof b;
    }

    public boolean isDone() {
        Object obj = this.value;
        return (obj != null) & (!(obj instanceof f));
    }

    @Override // com.google.android.libraries.navigation.internal.zf.a
    public final Throwable k() {
        if (!(this instanceof h)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof c) {
            return ((c) obj).f42372b;
        }
        return null;
    }

    public void l(Runnable runnable, Executor executor) {
        C0119d c0119d;
        com.google.android.libraries.navigation.internal.ya.ar.r(runnable, "Runnable was null.");
        com.google.android.libraries.navigation.internal.ya.ar.r(executor, "Executor was null.");
        if (!isDone() && (c0119d = this.listeners) != C0119d.f42373a) {
            C0119d c0119d2 = new C0119d(runnable, executor);
            do {
                c0119d2.next = c0119d;
                if (f42366m.e(this, c0119d, c0119d2)) {
                    return;
                } else {
                    c0119d = this.listeners;
                }
            } while (c0119d != C0119d.f42373a);
        }
        q(runnable, executor);
    }

    protected void n() {
    }

    final void o(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(p());
        }
    }

    protected final boolean p() {
        Object obj = this.value;
        return (obj instanceof b) && ((b) obj).f42369c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            g(sb);
        } else {
            h(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    public Object get(long j7, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j7);
        if (!Thread.interrupted()) {
            Object obj = this.value;
            boolean z6 = true;
            if ((obj != null) & (!(obj instanceof f))) {
                return s(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                k kVar = this.waiters;
                if (kVar != k.f42389a) {
                    k kVar2 = new k();
                    while (true) {
                        kVar2.a(kVar);
                        if (f42366m.g(this, kVar, kVar2)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.value;
                                    if ((obj2 != null) && (!(obj2 instanceof f))) {
                                        return s(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    r(kVar2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            r(kVar2);
                            break;
                        }
                        kVar = this.waiters;
                        if (kVar == k.f42389a) {
                        }
                    }
                }
                Object obj3 = this.value;
                Objects.requireNonNull(obj3);
                return s(obj3);
            }
            while (nanos > 0) {
                Object obj4 = this.value;
                if ((obj4 != null) & (!(obj4 instanceof f))) {
                    return s(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j7 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j8 = -nanos;
                long jConvert = timeUnit.convert(j8, TimeUnit.NANOSECONDS);
                long nanos2 = j8 - timeUnit.toNanos(jConvert);
                if (jConvert != 0 && nanos2 <= 1000) {
                    z6 = false;
                }
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + lowerCase;
                    if (z6) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = String.valueOf(strConcat3).concat(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
                if (z6) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = String.valueOf(strConcat2).concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(String.valueOf(strConcat).concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(strConcat + " for " + string);
        }
        throw new InterruptedException();
    }
}
