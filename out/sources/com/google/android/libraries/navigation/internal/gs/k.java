package com.google.android.libraries.navigation.internal.gs;

import com.google.android.libraries.navigation.internal.ze.by;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static final /* synthetic */ int B = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f25159a = TimeUnit.SECONDS.toMillis(2);
    public final int A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f25182x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f25160b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25161c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25162d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25163e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f25164f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f25165g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f25166h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f25167i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f25168j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f25169k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f25170l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f25171m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f25172n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f25173o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f25174p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f25175q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f25176r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f25177s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicLong f25178t = new AtomicLong();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicLong f25179u = new AtomicLong();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicLong f25180v = new AtomicLong();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AtomicLong f25181w = new AtomicLong();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final by f25184z = new by();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public m f25183y = m.INITIALIZED;

    public k(int i7) {
        this.A = i7;
    }

    public final void a() {
        if (this.f25184z.isDone()) {
            return;
        }
        this.f25184z.d(l.y(this));
    }

    public final void b(long j7) {
        this.f25180v.set(j7);
        this.f25183y = m.FIRST_BYTE_READ_FROM_WIRE;
    }

    public final void c(long j7) {
        this.f25178t.set(j7);
        this.f25183y = m.FIRST_BYTE_WRITTEN_TO_WIRE;
    }

    public final void d(long j7) {
        this.f25181w.set(j7);
        this.f25183y = m.LAST_BYTE_READ_FROM_WIRE;
    }

    public final void e(long j7) {
        this.f25179u.set(j7);
        this.f25183y = m.LAST_BYTE_WRITTEN_TO_WIRE;
    }
}
