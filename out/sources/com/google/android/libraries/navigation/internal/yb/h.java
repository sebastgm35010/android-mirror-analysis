package com.google.android.libraries.navigation.internal.yb;

import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bv;
import com.google.android.libraries.navigation.internal.ya.bz;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final br f39686a = new bv(new c());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final bz f39687b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    aq f39693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    aq f39694i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ya.y f39698m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ya.y f39699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    bz f39700o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    g f39702q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    f f39703r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f39688c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f39689d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f39690e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f39691f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f39692g = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f39695j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f39696k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f39697l = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final br f39701p = f39686a;

    static {
        new k();
        f39687b = new d();
    }

    private final void h() {
        if (this.f39702q == null) {
            com.google.android.libraries.navigation.internal.ya.ar.l(this.f39692g == -1, "maximumWeight requires weigher");
        } else if (this.f39688c) {
            com.google.android.libraries.navigation.internal.ya.ar.l(this.f39692g != -1, "weigher requires maximumWeight");
        } else if (this.f39692g == -1) {
            e.f39681a.logp(Level.WARNING, "com.google.common.cache.CacheBuilder", "checkWeightWithWeigher", "ignoring weigher specified without maximumWeight");
        }
    }

    public final b a() {
        h();
        com.google.android.libraries.navigation.internal.ya.ar.l(true, "refreshAfterWrite requires a LoadingCache");
        return new al(new bi(this, null));
    }

    public final h b() {
        g(aq.WEAK);
        return this;
    }

    public final m c(j jVar) {
        h();
        return new aj(this, jVar);
    }

    final aq d() {
        return (aq) com.google.android.libraries.navigation.internal.ya.al.c(this.f39693h, aq.STRONG);
    }

    final aq e() {
        return (aq) com.google.android.libraries.navigation.internal.ya.al.c(this.f39694i, aq.STRONG);
    }

    public final void f(long j7) {
        long j8 = this.f39691f;
        com.google.android.libraries.navigation.internal.ya.ar.n(j8 == -1, "maximum size was already set to %s", j8);
        long j9 = this.f39692g;
        com.google.android.libraries.navigation.internal.ya.ar.n(j9 == -1, "maximum weight was already set to %s", j9);
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f39702q == null, "maximum size can not be combined with weigher");
        com.google.android.libraries.navigation.internal.ya.ar.b(true, "maximum size must not be negative");
        this.f39691f = j7;
    }

    final void g(aq aqVar) {
        aq aqVar2 = this.f39693h;
        com.google.android.libraries.navigation.internal.ya.ar.o(aqVar2 == null, "Key strength was already set to %s", aqVar2);
        com.google.android.libraries.navigation.internal.ya.ar.q(aqVar);
        this.f39693h = aqVar;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        int i7 = this.f39690e;
        if (i7 != -1) {
            akVarB.c("concurrencyLevel", i7);
        }
        long j7 = this.f39691f;
        if (j7 != -1) {
            akVarB.d("maximumSize", j7);
        }
        long j8 = this.f39692g;
        if (j8 != -1) {
            akVarB.d("maximumWeight", j8);
        }
        long j9 = this.f39695j;
        if (j9 != -1) {
            akVarB.g("expireAfterWrite", j9 + "ns");
        }
        long j10 = this.f39696k;
        if (j10 != -1) {
            akVarB.g("expireAfterAccess", j10 + "ns");
        }
        aq aqVar = this.f39693h;
        if (aqVar != null) {
            akVarB.g("keyStrength", com.google.android.libraries.navigation.internal.ya.c.a(aqVar.toString()));
        }
        aq aqVar2 = this.f39694i;
        if (aqVar2 != null) {
            akVarB.g("valueStrength", com.google.android.libraries.navigation.internal.ya.c.a(aqVar2.toString()));
        }
        if (this.f39698m != null) {
            akVarB.f("keyEquivalence");
        }
        if (this.f39699n != null) {
            akVarB.f("valueEquivalence");
        }
        if (this.f39703r != null) {
            akVarB.f("removalListener");
        }
        return akVarB.toString();
    }
}
