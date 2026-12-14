package org.chromium.net.impl;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends CronetEngineBase {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f59343h = "g";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f59345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f59346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f59347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicInteger f59348e = new AtomicInteger();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f59349f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f59350g;

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f59351b;

        /* JADX INFO: renamed from: org.chromium.net.impl.g$a$a, reason: collision with other inner class name */
        class RunnableC0320a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f59353b;

            RunnableC0320a(Runnable runnable) {
                this.f59353b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Thread.currentThread().setName("JavaCronetEngine");
                Process.setThreadPriority(a.this.f59351b);
                this.f59353b.run();
            }
        }

        a(int i7) {
            this.f59351b = i7;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return Executors.defaultThreadFactory().newThread(new RunnableC0320a(runnable));
        }
    }

    public g(CronetEngineBuilderImpl cronetEngineBuilderImpl) {
        this.f59350g = cronetEngineBuilderImpl.v();
        int iHashCode = hashCode();
        this.f59346c = iHashCode;
        int I = cronetEngineBuilderImpl.I(9);
        this.f59344a = cronetEngineBuilderImpl.x();
        this.f59345b = new ThreadPoolExecutor(10, 10, 50L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(I));
        c cVarA = d.a();
        this.f59347d = cVarA;
        try {
            cVarA.a(iHashCode, new c.a(cronetEngineBuilderImpl), i(), c.b.CRONET_SOURCE_FALLBACK);
        } catch (RuntimeException e7) {
            Log.e(f59343h, "Error while trying to log JavaCronetEngine creation: ", e7);
        }
        Log.w(f59343h, "using the fallback Cronet Engine implementation. Performance will suffer and many HTTP client features, including caching, will not work.");
    }

    private c.d i() {
        return new c.d(n().split("/")[1].split("@")[0]);
    }

    @Override // e6.b
    public int d() {
        return 0;
    }

    @Override // e6.b
    public byte[] e() {
        return new byte[0];
    }

    @Override // e6.b
    public /* bridge */ /* synthetic */ e6.q.a f(String str, e6.q.b bVar, Executor executor) {
        return super.h(str, bVar, executor);
    }

    @Override // org.chromium.net.impl.CronetEngineBase
    public UrlRequestBase g(String str, e6.q.b bVar, Executor executor, int i7, Collection collection, boolean z6, boolean z7, boolean z8, boolean z9, int i8, boolean z10, int i9, e6.m.a aVar, int i10, long j7) {
        if (j7 != -1) {
            this.f59349f = j7;
        }
        return new i(this, bVar, this.f59345b, executor, str, this.f59344a, z8, z9, i8, z10, i9, this.f59349f);
    }

    void j() {
        this.f59348e.decrementAndGet();
    }

    Context k() {
        return this.f59350g;
    }

    int l() {
        return this.f59346c;
    }

    c m() {
        return this.f59347d;
    }

    public String n() {
        return "CronetHttpURLConnection/" + e.b();
    }

    void o() {
        this.f59348e.incrementAndGet();
    }

    @Override // e6.b
    public void a(e6.m.a aVar) {
    }

    @Override // e6.b
    public void b(e6.k kVar) {
    }

    @Override // e6.b
    public void c(e6.l lVar) {
    }
}
