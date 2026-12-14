package com.google.android.libraries.navigation.internal.io;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class ad extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f26566h = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ThreadPoolExecutor f26567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wo.b f26568g;

    /* JADX WARN: Illegal instructions before constructor call */
    public ad(ap apVar, com.google.android.libraries.navigation.internal.mb.b bVar, ScheduledExecutorService scheduledExecutorService) {
        String str = apVar.M;
        apVar.b();
        super(str, apVar.a(), bVar, scheduledExecutorService);
        int iA = apVar.a();
        ar.a(iA > 0);
        this.f26568g = com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.d("Queue-"), apVar.N);
        ac acVar = new ac(this, iA, iA, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new w(apVar));
        this.f26567f = acVar;
        acVar.allowCoreThreadTimeOut(iA > 1);
    }

    public static void q(com.google.android.libraries.navigation.internal.wo.b bVar, ThreadPoolExecutor threadPoolExecutor) {
        com.google.android.libraries.navigation.internal.nk.e.f(bVar, threadPoolExecutor.getQueue().size());
    }

    @Override // com.google.android.libraries.navigation.internal.io.b
    protected final c a() {
        ThreadPoolExecutor threadPoolExecutor = this.f26567f;
        return new c(threadPoolExecutor.getActiveCount(), threadPoolExecutor.getPoolSize(), threadPoolExecutor.getMaximumPoolSize(), threadPoolExecutor.getQueue().size());
    }

    @Override // com.google.android.libraries.navigation.internal.io.b
    protected final void h(b.a aVar) {
        this.f26567f.execute(aVar);
        q(this.f26568g, this.f26567f);
    }

    @Override // com.google.android.libraries.navigation.internal.io.b, java.util.concurrent.ExecutorService
    public final void shutdown() {
        super.l();
        this.f26567f.shutdown();
    }

    @Override // com.google.android.libraries.navigation.internal.io.b, java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        ThreadPoolExecutor threadPoolExecutor = this.f26567f;
        List listShutdownNow = super.shutdownNow();
        List<Runnable> listShutdownNow2 = threadPoolExecutor.shutdownNow();
        em emVar = new em();
        emVar.j(listShutdownNow2);
        emVar.j(listShutdownNow);
        return emVar.g();
    }
}
