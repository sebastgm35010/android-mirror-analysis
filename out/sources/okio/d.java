package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class d extends e0 {
    public static final a Companion = new a(null);
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    private static d head;
    private boolean inQueue;
    private d next;
    private long timeoutAt;

    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(d dVar) {
            synchronized (d.class) {
                for (d dVar2 = d.head; dVar2 != null; dVar2 = dVar2.next) {
                    if (dVar2.next == dVar) {
                        dVar2.next = dVar.next;
                        dVar.next = null;
                        return false;
                    }
                }
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(d dVar, long j7, boolean z6) {
            synchronized (d.class) {
                try {
                    if (d.head == null) {
                        d.head = new d();
                        new b().start();
                    }
                    long jNanoTime = System.nanoTime();
                    if (j7 != 0 && z6) {
                        dVar.timeoutAt = Math.min(j7, dVar.deadlineNanoTime() - jNanoTime) + jNanoTime;
                    } else if (j7 != 0) {
                        dVar.timeoutAt = j7 + jNanoTime;
                    } else {
                        if (!z6) {
                            throw new AssertionError();
                        }
                        dVar.timeoutAt = dVar.deadlineNanoTime();
                    }
                    long jA = dVar.a(jNanoTime);
                    d dVar2 = d.head;
                    Intrinsics.g(dVar2);
                    while (dVar2.next != null) {
                        d dVar3 = dVar2.next;
                        Intrinsics.g(dVar3);
                        if (jA < dVar3.a(jNanoTime)) {
                            break;
                        }
                        dVar2 = dVar2.next;
                        Intrinsics.g(dVar2);
                    }
                    dVar.next = dVar2.next;
                    dVar2.next = dVar;
                    if (dVar2 == d.head) {
                        d.class.notify();
                    }
                    Unit unit = Unit.f48771a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final d c() throws InterruptedException {
            d dVar = d.head;
            Intrinsics.g(dVar);
            d dVar2 = dVar.next;
            if (dVar2 == null) {
                long jNanoTime = System.nanoTime();
                d.class.wait(d.IDLE_TIMEOUT_MILLIS);
                d dVar3 = d.head;
                Intrinsics.g(dVar3);
                if (dVar3.next != null || System.nanoTime() - jNanoTime < d.IDLE_TIMEOUT_NANOS) {
                    return null;
                }
                return d.head;
            }
            long jA = dVar2.a(System.nanoTime());
            if (jA > 0) {
                long j7 = jA / 1000000;
                d.class.wait(j7, (int) (jA - (1000000 * j7)));
                return null;
            }
            d dVar4 = d.head;
            Intrinsics.g(dVar4);
            dVar4.next = dVar2.next;
            dVar2.next = null;
            return dVar2;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            d dVarC;
            while (true) {
                try {
                    synchronized (d.class) {
                        dVarC = d.Companion.c();
                        if (dVarC == d.head) {
                            d.head = null;
                            return;
                        }
                        Unit unit = Unit.f48771a;
                    }
                    if (dVarC != null) {
                        dVarC.timedOut();
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
            }
        }
    }

    public static final class c implements b0 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ b0 f59207f0;

        c(b0 b0Var) {
            this.f59207f0 = b0Var;
        }

        @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            d dVar = d.this;
            dVar.enter();
            try {
                try {
                    this.f59207f0.close();
                    Unit unit = Unit.f48771a;
                    if (dVar.exit()) {
                        throw dVar.access$newTimeoutException(null);
                    }
                } catch (IOException e7) {
                    if (!dVar.exit()) {
                        throw e7;
                    }
                    throw dVar.access$newTimeoutException(e7);
                }
            } catch (Throwable th) {
                dVar.exit();
                throw th;
            }
        }

        @Override // okio.b0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public d timeout() {
            return d.this;
        }

        @Override // okio.b0, java.io.Flushable
        public void flush() throws IOException {
            d dVar = d.this;
            dVar.enter();
            try {
                try {
                    this.f59207f0.flush();
                    Unit unit = Unit.f48771a;
                    if (dVar.exit()) {
                        throw dVar.access$newTimeoutException(null);
                    }
                } catch (IOException e7) {
                    if (!dVar.exit()) {
                        throw e7;
                    }
                    throw dVar.access$newTimeoutException(e7);
                }
            } catch (Throwable th) {
                dVar.exit();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f59207f0 + ')';
        }

        @Override // okio.b0
        public void write(f source, long j7) throws IOException {
            Intrinsics.j(source, "source");
            okio.c.b(source.g0(), 0L, j7);
            while (true) {
                long j8 = 0;
                if (j7 <= 0) {
                    return;
                }
                y yVar = source.f59210b;
                Intrinsics.g(yVar);
                while (j8 < 65536) {
                    j8 += (long) (yVar.f59263c - yVar.f59262b);
                    if (j8 >= j7) {
                        j8 = j7;
                        break;
                    } else {
                        yVar = yVar.f59266f;
                        Intrinsics.g(yVar);
                    }
                }
                d dVar = d.this;
                dVar.enter();
                try {
                    try {
                        this.f59207f0.write(source, j8);
                        Unit unit = Unit.f48771a;
                        if (dVar.exit()) {
                            throw dVar.access$newTimeoutException(null);
                        }
                        j7 -= j8;
                    } catch (IOException e7) {
                        if (!dVar.exit()) {
                            throw e7;
                        }
                        throw dVar.access$newTimeoutException(e7);
                    }
                } catch (Throwable th) {
                    dVar.exit();
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: okio.d$d, reason: collision with other inner class name */
    public static final class C0317d implements d0 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ d0 f59209f0;

        C0317d(d0 d0Var) {
            this.f59209f0 = d0Var;
        }

        @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            d dVar = d.this;
            dVar.enter();
            try {
                try {
                    this.f59209f0.close();
                    Unit unit = Unit.f48771a;
                    if (dVar.exit()) {
                        throw dVar.access$newTimeoutException(null);
                    }
                } catch (IOException e7) {
                    if (!dVar.exit()) {
                        throw e7;
                    }
                    throw dVar.access$newTimeoutException(e7);
                }
            } catch (Throwable th) {
                dVar.exit();
                throw th;
            }
        }

        @Override // okio.d0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public d timeout() {
            return d.this;
        }

        @Override // okio.d0
        public long read(f sink, long j7) throws IOException {
            Intrinsics.j(sink, "sink");
            d dVar = d.this;
            dVar.enter();
            try {
                try {
                    long j8 = this.f59209f0.read(sink, j7);
                    if (dVar.exit()) {
                        throw dVar.access$newTimeoutException(null);
                    }
                    return j8;
                } catch (IOException e7) {
                    if (dVar.exit()) {
                        throw dVar.access$newTimeoutException(e7);
                    }
                    throw e7;
                }
            } catch (Throwable th) {
                dVar.exit();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f59209f0 + ')';
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long a(long j7) {
        return this.timeoutAt - j7;
    }

    @PublishedApi
    @NotNull
    public final IOException access$newTimeoutException(@Nullable IOException iOException) {
        return newTimeoutException(iOException);
    }

    public final void enter() {
        if (!(!this.inQueue)) {
            throw new IllegalStateException("Unbalanced enter/exit".toString());
        }
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            this.inQueue = true;
            Companion.e(this, jTimeoutNanos, zHasDeadline);
        }
    }

    public final boolean exit() {
        if (!this.inQueue) {
            return false;
        }
        this.inQueue = false;
        return Companion.d(this);
    }

    @NotNull
    protected IOException newTimeoutException(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @NotNull
    public final b0 sink(@NotNull b0 sink) {
        Intrinsics.j(sink, "sink");
        return new c(sink);
    }

    @NotNull
    public final d0 source(@NotNull d0 source) {
        Intrinsics.j(source, "source");
        return new C0317d(source);
    }

    protected void timedOut() {
    }

    public final <T> T withTimeout(@NotNull Function0<? extends T> block) throws IOException {
        Intrinsics.j(block, "block");
        enter();
        try {
            try {
                T t6 = (T) block.invoke();
                InlineMarker.b(1);
                if (exit()) {
                    throw access$newTimeoutException(null);
                }
                InlineMarker.a(1);
                return t6;
            } catch (IOException e7) {
                if (exit()) {
                    throw access$newTimeoutException(e7);
                }
                throw e7;
            }
        } catch (Throwable th) {
            InlineMarker.b(1);
            exit();
            InlineMarker.a(1);
            throw th;
        }
    }
}
