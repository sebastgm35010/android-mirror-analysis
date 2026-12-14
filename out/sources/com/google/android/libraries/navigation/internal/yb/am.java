package com.google.android.libraries.navigation.internal.yb;

import com.google.android.libraries.navigation.internal.ya.bz;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class am extends l implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final aq f39575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final aq f39576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.y f39577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.y f39578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f39579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f39580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final long f39581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f39582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final bz f39583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final j f39584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    transient b f39585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final g f39586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final f f39587n;

    public am(bi biVar) {
        aq aqVar = biVar.f39660j;
        aq aqVar2 = biVar.f39661k;
        com.google.android.libraries.navigation.internal.ya.y yVar = biVar.f39658h;
        com.google.android.libraries.navigation.internal.ya.y yVar2 = biVar.f39659i;
        long j7 = biVar.f39664n;
        long j8 = biVar.f39663m;
        long j9 = biVar.f39662l;
        g gVar = biVar.f39673w;
        int i7 = biVar.f39657g;
        f fVar = biVar.f39674x;
        bz bzVar = biVar.f39667q;
        j jVar = biVar.f39669s;
        this.f39575b = aqVar;
        this.f39576c = aqVar2;
        this.f39577d = yVar;
        this.f39578e = yVar2;
        this.f39579f = j7;
        this.f39580g = j8;
        this.f39581h = j9;
        this.f39586m = gVar;
        this.f39582i = i7;
        this.f39587n = fVar;
        this.f39583j = (bzVar == bz.f39521a || bzVar == h.f39687b) ? null : bzVar;
        this.f39584k = jVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f39585l = d().a();
    }

    private Object readResolve() {
        return this.f39585l;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.l, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f39585l;
    }

    final h d() {
        h hVar = new h();
        hVar.g(this.f39575b);
        aq aqVar = hVar.f39694i;
        com.google.android.libraries.navigation.internal.ya.ar.o(aqVar == null, "Value strength was already set to %s", aqVar);
        aq aqVar2 = this.f39576c;
        com.google.android.libraries.navigation.internal.ya.ar.q(aqVar2);
        hVar.f39694i = aqVar2;
        com.google.android.libraries.navigation.internal.ya.y yVar = hVar.f39698m;
        com.google.android.libraries.navigation.internal.ya.ar.o(yVar == null, "key equivalence was already set to %s", yVar);
        com.google.android.libraries.navigation.internal.ya.y yVar2 = this.f39577d;
        com.google.android.libraries.navigation.internal.ya.ar.q(yVar2);
        hVar.f39698m = yVar2;
        com.google.android.libraries.navigation.internal.ya.y yVar3 = hVar.f39699n;
        com.google.android.libraries.navigation.internal.ya.ar.o(yVar3 == null, "value equivalence was already set to %s", yVar3);
        com.google.android.libraries.navigation.internal.ya.y yVar4 = this.f39578e;
        com.google.android.libraries.navigation.internal.ya.ar.q(yVar4);
        hVar.f39699n = yVar4;
        int i7 = hVar.f39690e;
        com.google.android.libraries.navigation.internal.ya.ar.m(i7 == -1, "concurrency level was already set to %s", i7);
        int i8 = this.f39582i;
        com.google.android.libraries.navigation.internal.ya.ar.a(i8 > 0);
        hVar.f39690e = i8;
        com.google.android.libraries.navigation.internal.ya.ar.k(hVar.f39703r == null);
        f fVar = this.f39587n;
        com.google.android.libraries.navigation.internal.ya.ar.q(fVar);
        hVar.f39703r = fVar;
        hVar.f39688c = false;
        long j7 = this.f39579f;
        if (j7 > 0) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long j8 = hVar.f39695j;
            com.google.android.libraries.navigation.internal.ya.ar.n(j8 == -1, "expireAfterWrite was already set to %s ns", j8);
            hVar.f39695j = timeUnit.toNanos(j7);
        }
        long j9 = this.f39580g;
        if (j9 > 0) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            long j10 = hVar.f39696k;
            com.google.android.libraries.navigation.internal.ya.ar.n(j10 == -1, "expireAfterAccess was already set to %s ns", j10);
            hVar.f39696k = timeUnit2.toNanos(j9);
        }
        g gVar = this.f39586m;
        if (gVar != g.INSTANCE) {
            com.google.android.libraries.navigation.internal.ya.ar.k(hVar.f39702q == null);
            if (hVar.f39688c) {
                long j11 = hVar.f39691f;
                com.google.android.libraries.navigation.internal.ya.ar.n(j11 == -1, "weigher can not be combined with maximum size (%s provided)", j11);
            }
            com.google.android.libraries.navigation.internal.ya.ar.q(gVar);
            hVar.f39702q = gVar;
            long j12 = this.f39581h;
            if (j12 != -1) {
                long j13 = hVar.f39692g;
                com.google.android.libraries.navigation.internal.ya.ar.n(j13 == -1, "maximum weight was already set to %s", j13);
                long j14 = hVar.f39691f;
                com.google.android.libraries.navigation.internal.ya.ar.n(j14 == -1, "maximum size was already set to %s", j14);
                com.google.android.libraries.navigation.internal.ya.ar.b(true, "maximum weight must not be negative");
                hVar.f39692g = j12;
            }
        } else {
            long j15 = this.f39581h;
            if (j15 != -1) {
                hVar.f(j15);
            }
        }
        bz bzVar = this.f39583j;
        if (bzVar != null) {
            com.google.android.libraries.navigation.internal.ya.ar.k(hVar.f39700o == null);
            com.google.android.libraries.navigation.internal.ya.ar.q(bzVar);
            hVar.f39700o = bzVar;
        }
        return hVar;
    }
}
