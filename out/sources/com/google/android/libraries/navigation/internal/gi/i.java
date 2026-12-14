package com.google.android.libraries.navigation.internal.gi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import com.google.android.libraries.navigation.internal.wf.dw;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class i implements com.google.android.libraries.navigation.internal.gh.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f24984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f24985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f24986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final long f24987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final long f24988e;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24989s = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gi.i");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f24990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f24992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Future f24993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Random f24994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f24995k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f24996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f24997m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f24998n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f25000p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public dw f25001q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final bl f25003t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Set f25004u = new HashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public short f24999o = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final f f25002r = new f(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f25005v = new g(this);

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f24984a = timeUnit.toMillis(5L);
        f24985b = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        f24986c = timeUnit2.toMillis(10L);
        f24987d = TimeUnit.HOURS.toMillis(1L);
        f24988e = timeUnit2.toMillis(5L);
    }

    public i(Context context, String str, com.google.android.libraries.navigation.internal.mb.b bVar, Random random, bl blVar, k kVar, e eVar) {
        this.f24990f = context;
        this.f24991g = str;
        this.f24992h = bVar;
        this.f24994j = random;
        this.f25003t = blVar;
        this.f24997m = kVar;
        this.f25000p = eVar;
    }

    public static boolean g(Context context) {
        if (context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // com.google.android.libraries.navigation.internal.gh.b
    public final synchronized String a() {
        a aVar = this.f24998n;
        if (aVar == null) {
            return null;
        }
        return aVar.f24964a;
    }

    @Override // com.google.android.libraries.navigation.internal.gh.b
    public final void b(com.google.android.libraries.navigation.internal.gh.a aVar) {
        boolean zIsEmpty;
        ar.r(aVar, "callback");
        if (f()) {
            aVar.a();
            return;
        }
        synchronized (this.f25004u) {
            zIsEmpty = this.f25004u.isEmpty();
            this.f25004u.add(aVar);
        }
        if (zIsEmpty) {
            d(0L);
        }
    }

    public final synchronized short c() {
        return this.f24999o;
    }

    public final void d(long j7) {
        Future future = this.f24993i;
        if (future != null) {
            future.cancel(true);
        }
        if (j7 != 0) {
            this.f24993i = this.f25003t.schedule(this.f25005v, j7, TimeUnit.MILLISECONDS);
        } else {
            this.f24993i = null;
            this.f25005v.run();
        }
    }

    public final void e(String str, long j7, long j8) {
        this.f24995k = 0;
        long j9 = j8 - f24984a;
        if (j9 > 0) {
            d(j9);
        }
        synchronized (this) {
            this.f24998n = new a(str, j7);
        }
        synchronized (this.f25004u) {
            try {
                for (com.google.android.libraries.navigation.internal.gh.a aVar : this.f25004u) {
                    if (aVar != null) {
                        aVar.a();
                    }
                }
                this.f25004u.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean f() {
        return this.f24998n != null;
    }

    public final synchronized void h(dw dwVar) {
        this.f25001q = dwVar;
    }
}
