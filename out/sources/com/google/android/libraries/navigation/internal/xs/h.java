package com.google.android.libraries.navigation.internal.xs;

import com.google.android.libraries.navigation.internal.xt.ak;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bx;
import com.google.android.libraries.navigation.internal.ze.by;
import com.google.android.libraries.navigation.internal.ze.s;
import com.google.android.libraries.navigation.internal.ze.t;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f39317a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final by f39320d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Executor f39322f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f39318b = new AtomicLong(b(Integer.MIN_VALUE, Integer.MIN_VALUE));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f39319c = new AtomicReference(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference f39321e = new AtomicReference(null);

    public h(s sVar, Executor executor) {
        ac acVar = ac.INSTANCE;
        this.f39322f = new bx(acVar);
        by byVar = new by();
        this.f39320d = byVar;
        e eVar = new e(sVar, executor);
        this.f39317a = eVar;
        byVar.l(eVar, acVar);
    }

    public static int a(long j7) {
        return (int) (j7 >>> 32);
    }

    public static long b(int i7, int i8) {
        return (((long) i8) & 4294967295L) | (i7 << 32);
    }

    public final bh c() {
        long j7;
        final int iA;
        if (this.f39320d.isDone()) {
            return this.f39320d;
        }
        do {
            j7 = this.f39318b.get();
            iA = a(j7);
        } while (!this.f39318b.compareAndSet(j7, b(iA, ((int) j7) + 1)));
        final by byVar = new by();
        bh bhVar = (bh) this.f39321e.getAndSet(byVar);
        byVar.aC(bhVar == null ? ax.j(ak.c(new s() { // from class: com.google.android.libraries.navigation.internal.xs.b
            @Override // com.google.android.libraries.navigation.internal.ze.s
            public final bh a() {
                return this.f39305a.d(iA);
            }
        }), ac.INSTANCE) : com.google.android.libraries.navigation.internal.ze.c.i(bhVar, Throwable.class, ak.d(new t() { // from class: com.google.android.libraries.navigation.internal.xs.c
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                return this.f39307a.d(iA);
            }
        }), this.f39322f));
        final f fVar = new f(this, iA);
        byVar.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.xs.d
            @Override // java.lang.Runnable
            public final void run() {
                f fVar2 = fVar;
                by byVar2 = byVar;
                try {
                    Object objL = ax.l(byVar2);
                    h hVar = this.f39309a;
                    hVar.f39320d.d(objL);
                    fVar2.aC(hVar.f39320d);
                } catch (Throwable unused) {
                    fVar2.aC(byVar2);
                }
            }
        }, ac.INSTANCE);
        return fVar;
    }

    public final bh d(int i7) {
        g gVar;
        if (a(this.f39318b.get()) > i7) {
            return ax.e();
        }
        g gVar2 = new g(i7);
        do {
            gVar = (g) this.f39319c.get();
            if (gVar != null && gVar.f39316a > i7) {
                return ax.e();
            }
        } while (!a.a(this.f39319c, gVar, gVar2));
        if (a(this.f39318b.get()) > i7) {
            gVar2.cancel(true);
            a.a(this.f39319c, gVar2, null);
            return gVar2;
        }
        e eVar = this.f39317a;
        s sVar = eVar.f39312a;
        Executor executor = eVar.f39313b;
        if (sVar == null || executor == null) {
            gVar2.aC(this.f39320d);
        } else {
            gVar2.aC(ax.j(ak.c(sVar), executor));
        }
        return gVar2;
    }
}
