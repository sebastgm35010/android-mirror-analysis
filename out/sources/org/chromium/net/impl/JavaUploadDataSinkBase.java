package org.chromium.net.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class JavaUploadDataSinkBase extends e6.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f59300a = new AtomicInteger(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f59301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f59302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e6.o f59303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ByteBuffer f59304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f59305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f59306g;

    @Retention(RetentionPolicy.SOURCE)
    @interface SinkState {
        public static final int AWAITING_READ_RESULT = 0;
        public static final int AWAITING_REWIND_RESULT = 1;
        public static final int NOT_STARTED = 3;
        public static final int UPLOADING = 2;
    }

    class a implements Executor {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f59307b;

        a(Executor executor) {
            this.f59307b = executor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f59307b.execute(runnable);
            } catch (RejectedExecutionException e7) {
                JavaUploadDataSinkBase.this.t(e7);
            }
        }
    }

    class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f59309a;

        class a implements j {
            a() {
            }

            @Override // org.chromium.net.impl.j
            public void run() {
                e6.o oVar = JavaUploadDataSinkBase.this.f59303d;
                JavaUploadDataSinkBase javaUploadDataSinkBase = JavaUploadDataSinkBase.this;
                oVar.read(javaUploadDataSinkBase, javaUploadDataSinkBase.f59304e);
            }
        }

        b(boolean z6) {
            this.f59309a = z6;
        }

        @Override // org.chromium.net.impl.j
        public void run() {
            if (JavaUploadDataSinkBase.this.f59305f != -1 && JavaUploadDataSinkBase.this.f59305f - JavaUploadDataSinkBase.this.f59306g < JavaUploadDataSinkBase.this.f59304e.remaining()) {
                JavaUploadDataSinkBase.this.t(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(JavaUploadDataSinkBase.this.f59306g + ((long) JavaUploadDataSinkBase.this.f59304e.remaining())), Long.valueOf(JavaUploadDataSinkBase.this.f59305f))));
                return;
            }
            JavaUploadDataSinkBase javaUploadDataSinkBase = JavaUploadDataSinkBase.this;
            long j7 = javaUploadDataSinkBase.f59306g;
            JavaUploadDataSinkBase javaUploadDataSinkBase2 = JavaUploadDataSinkBase.this;
            javaUploadDataSinkBase.f59306g = j7 + ((long) javaUploadDataSinkBase2.s(javaUploadDataSinkBase2.f59304e));
            if (JavaUploadDataSinkBase.this.f59306g < JavaUploadDataSinkBase.this.f59305f || (JavaUploadDataSinkBase.this.f59305f == -1 && !this.f59309a)) {
                JavaUploadDataSinkBase.this.f59300a.set(0);
                JavaUploadDataSinkBase.this.m(new a());
            } else if (JavaUploadDataSinkBase.this.f59305f == -1) {
                JavaUploadDataSinkBase.this.n();
            } else if (JavaUploadDataSinkBase.this.f59305f == JavaUploadDataSinkBase.this.f59306g) {
                JavaUploadDataSinkBase.this.n();
            } else {
                JavaUploadDataSinkBase.this.t(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(JavaUploadDataSinkBase.this.f59306g), Long.valueOf(JavaUploadDataSinkBase.this.f59305f))));
            }
        }
    }

    class c implements j {

        class a implements j {
            a() {
            }

            @Override // org.chromium.net.impl.j
            public void run() {
                e6.o oVar = JavaUploadDataSinkBase.this.f59303d;
                JavaUploadDataSinkBase javaUploadDataSinkBase = JavaUploadDataSinkBase.this;
                oVar.read(javaUploadDataSinkBase, javaUploadDataSinkBase.f59304e);
            }
        }

        c() {
        }

        @Override // org.chromium.net.impl.j
        public void run() {
            JavaUploadDataSinkBase.this.q();
            JavaUploadDataSinkBase.this.f59300a.set(0);
            JavaUploadDataSinkBase.this.m(new a());
        }
    }

    class d implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f59314a;

        d(boolean z6) {
            this.f59314a = z6;
        }

        @Override // org.chromium.net.impl.j
        public void run() {
            JavaUploadDataSinkBase javaUploadDataSinkBase = JavaUploadDataSinkBase.this;
            javaUploadDataSinkBase.f59305f = javaUploadDataSinkBase.f59303d.getLength();
            if (JavaUploadDataSinkBase.this.f59305f == 0) {
                JavaUploadDataSinkBase.this.n();
                return;
            }
            if (JavaUploadDataSinkBase.this.f59305f <= 0 || JavaUploadDataSinkBase.this.f59305f >= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                JavaUploadDataSinkBase.this.f59304e = ByteBuffer.allocateDirect(8192);
            } else {
                JavaUploadDataSinkBase javaUploadDataSinkBase2 = JavaUploadDataSinkBase.this;
                javaUploadDataSinkBase2.f59304e = ByteBuffer.allocateDirect(((int) javaUploadDataSinkBase2.f59305f) + 1);
            }
            JavaUploadDataSinkBase javaUploadDataSinkBase3 = JavaUploadDataSinkBase.this;
            javaUploadDataSinkBase3.r(javaUploadDataSinkBase3.f59305f);
            if (this.f59314a) {
                JavaUploadDataSinkBase.this.v();
            } else {
                JavaUploadDataSinkBase.this.f59300a.set(1);
                JavaUploadDataSinkBase.this.f59303d.rewind(JavaUploadDataSinkBase.this);
            }
        }
    }

    public JavaUploadDataSinkBase(Executor executor, Executor executor2, e6.o oVar) {
        this.f59301b = new a(executor);
        this.f59302c = executor2;
        this.f59303d = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(j jVar) {
        try {
            this.f59301b.execute(p(jVar));
        } catch (RejectedExecutionException e7) {
            t(e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        this.f59302c.execute(o(new c()));
    }

    @Override // e6.p
    public void a(boolean z6) {
        if (this.f59300a.compareAndSet(0, 2)) {
            this.f59302c.execute(o(new b(z6)));
            return;
        }
        throw new IllegalStateException("onReadSucceeded() called when not awaiting a read result; in state: " + this.f59300a.get());
    }

    @Override // e6.p
    public void b() {
        if (this.f59300a.compareAndSet(1, 2)) {
            v();
            return;
        }
        throw new IllegalStateException("onRewindSucceeded() called when not awaiting a rewind; in state: " + this.f59300a.get());
    }

    protected abstract void n();

    protected abstract Runnable o(j jVar);

    protected abstract Runnable p(j jVar);

    protected abstract void q();

    protected abstract void r(long j7);

    protected abstract int s(ByteBuffer byteBuffer);

    protected abstract void t(Throwable th);

    public void u(boolean z6) {
        m(new d(z6));
    }
}
