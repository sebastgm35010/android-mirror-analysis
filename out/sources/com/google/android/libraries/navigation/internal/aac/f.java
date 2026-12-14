package com.google.android.libraries.navigation.internal.aac;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.z;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Runnable, com.google.android.libraries.navigation.internal.aae.f, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    static final long f6045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    static final long f6046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    static final long f6047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final long f6048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    static final long f6049e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f6050k = "f";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f6051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f6054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f6055j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.a f6056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ScheduledExecutorService f6057m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Future f6058n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Random f6059o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6060p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f6061q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Set f6062r = new HashSet();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Executor f6063s;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f6045a = timeUnit.toMillis(5L);
        f6046b = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        f6047c = timeUnit2.toMillis(10L);
        f6048d = TimeUnit.HOURS.toMillis(1L);
        f6049e = timeUnit2.toMillis(5L);
    }

    @VisibleForTesting
    public f(Context context, String str, com.google.android.libraries.navigation.internal.aad.a aVar, Random random, ScheduledExecutorService scheduledExecutorService, i iVar, h hVar, Executor executor) {
        this.f6051f = context;
        this.f6052g = str;
        this.f6056l = aVar;
        this.f6059o = random;
        this.f6057m = scheduledExecutorService;
        this.f6054i = iVar;
        this.f6055j = hVar;
        this.f6063s = executor;
    }

    public static boolean g(Context context) {
        if (context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private final void i(long j7) {
        Future future = this.f6058n;
        if (future != null) {
            future.cancel(true);
        }
        if (j7 != 0) {
            this.f6058n = this.f6057m.schedule(this, j7, TimeUnit.MILLISECONDS);
        } else {
            this.f6058n = null;
            run();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aae.f
    @Nullable
    public final synchronized String a() {
        if (!f()) {
            return null;
        }
        return this.f6061q.f6033a;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.f
    public final void b(com.google.android.libraries.navigation.internal.aae.e eVar) {
        boolean zIsEmpty;
        if (f()) {
            eVar.a(this);
            return;
        }
        synchronized (this.f6062r) {
            zIsEmpty = this.f6062r.isEmpty();
            this.f6062r.add(eVar);
        }
        if (zIsEmpty) {
            i(0L);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aae.f
    public final void c() {
        p.f(f6050k, 4);
        synchronized (this) {
            try {
                this.f6061q = null;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis < this.f6053h + f6046b) {
                    return;
                }
                this.f6053h = jCurrentTimeMillis;
                this.f6054i.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        i(Math.min(f6048d, (long) ((f6047c * Math.pow(1.6d, this.f6060p)) + (this.f6059o.nextDouble() * f6049e))));
        this.f6060p++;
    }

    public final void e(String str, long j7, long j8) {
        this.f6060p = 0;
        long j9 = j8 - f6045a;
        if (j9 > 0) {
            p.f(f6050k, 4);
            i(j9);
        }
        synchronized (this) {
            this.f6061q = new a(str, j7);
        }
        synchronized (this.f6062r) {
            try {
                for (com.google.android.libraries.navigation.internal.aae.e eVar : this.f6062r) {
                    if (eVar != null) {
                        eVar.a(this);
                    }
                }
                this.f6062r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean f() {
        return this.f6061q != null;
    }

    @Override // com.google.android.libraries.navigation.internal.aac.g
    public final void h() {
        p.f(f6050k, 6);
        Future future = this.f6058n;
        if (future != null) {
            future.cancel(true);
        }
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        try {
            a aVarA = this.f6054i.a(this.f6052g);
            if (aVarA != null) {
                long j7 = aVarA.f6034b;
                long jCurrentTimeMillis = j7 - System.currentTimeMillis();
                if (jCurrentTimeMillis > f6045a) {
                    String str = aVarA.f6033a;
                    p.f(f6050k, 4);
                    e(str, j7, jCurrentTimeMillis);
                    return;
                }
                p.f(f6050k, 4);
                c();
            }
            if (g(this.f6051f)) {
                this.f6055j.b(this);
            } else {
                p.f(f6050k, 4);
                this.f6063s.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aac.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        f fVar = this.f6042a;
                        e eVar = new e(fVar);
                        z.f6127a.a();
                        eVar.f6043a = true;
                        fVar.f6051f.registerReceiver(eVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
