package com.google.android.libraries.navigation.internal.gh;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.kd.am;
import com.google.android.libraries.navigation.internal.kd.ap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f24859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.a f24860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24861c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f24863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f24864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f24865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f24866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final z f24867i;

    public ac(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.a aVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("createNetworkStatsLogger");
        try {
            this.f24867i = new z();
            this.f24859a = bVar;
            this.f24860b = aVar;
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.wd.a
    public final synchronized long a() {
        return this.f24867i.f24959a;
    }

    @Override // com.google.android.libraries.navigation.internal.wd.a
    public final synchronized long b() {
        return this.f24867i.f24960b;
    }

    @Override // com.google.android.libraries.navigation.internal.gh.i
    public final synchronized long c() {
        return this.f24867i.f24961c;
    }

    @Override // com.google.android.libraries.navigation.internal.gh.i
    public final synchronized long d() {
        return this.f24867i.f24963e;
    }

    @Override // com.google.android.libraries.navigation.internal.gh.i
    public final synchronized long e() {
        return this.f24867i.f24962d;
    }

    @Override // com.google.android.libraries.navigation.internal.gh.aa
    public final void f(int i7) {
        ((com.google.android.libraries.navigation.internal.kb.i) this.f24860b.a(am.f27427v)).a();
        long j7 = i7;
        ((com.google.android.libraries.navigation.internal.kb.i) this.f24860b.a(am.f27426u)).b(j7);
        ((com.google.android.libraries.navigation.internal.kb.i) this.f24860b.a(am.f27423r)).a();
        ((com.google.android.libraries.navigation.internal.kb.i) this.f24860b.a(am.f27422q)).b(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.gh.aa
    public final void g(z zVar, long j7, long j8, long j9, Class cls) {
        synchronized (this) {
            this.f24867i.a(zVar);
        }
        com.google.android.libraries.navigation.internal.kb.k kVar = (com.google.android.libraries.navigation.internal.kb.k) this.f24860b.a(am.f27428w);
        long j10 = j8 - j7;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        kVar.a(timeUnit.toMillis(j10));
        ((com.google.android.libraries.navigation.internal.kb.k) this.f24860b.a(am.f27429x)).a(zVar.f24960b);
        ((com.google.android.libraries.navigation.internal.kb.k) this.f24860b.a(am.f27430y)).a(zVar.f24959a);
        if (j9 > j7) {
            ((com.google.android.libraries.navigation.internal.kb.k) this.f24860b.a(am.B)).a((zVar.f24959a * TimeUnit.SECONDS.toNanos(1L)) / (j9 - j7));
        }
        if (this.f24861c) {
            this.f24863e += zVar.f24960b;
            this.f24864f += zVar.f24959a;
            this.f24866h++;
        }
        if (cls != null) {
            com.google.android.libraries.navigation.internal.kd.z zVar2 = ap.b(cls).f27433b;
            if (zVar2 != null) {
                ((com.google.android.libraries.navigation.internal.kb.k) this.f24860b.a(zVar2)).a(timeUnit.toMillis(j10));
            }
            com.google.android.libraries.navigation.internal.kd.z zVar3 = ap.b(cls).f27436e;
            if (zVar3 != null) {
                ((com.google.android.libraries.navigation.internal.kb.k) this.f24860b.a(zVar3)).a(zVar.f24960b);
            }
            com.google.android.libraries.navigation.internal.kd.z zVar4 = ap.b(cls).f27437f;
            if (zVar4 != null) {
                ((com.google.android.libraries.navigation.internal.kb.k) this.f24860b.a(zVar4)).a(zVar.f24959a);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gh.aa
    public final void h(long j7) {
        ((com.google.android.libraries.navigation.internal.kb.k) this.f24860b.a(am.A)).a(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.gh.aa
    public final void i(int i7, boolean z6) {
        ((com.google.android.libraries.navigation.internal.kb.i) this.f24860b.a(am.f27423r)).a();
        long j7 = i7;
        ((com.google.android.libraries.navigation.internal.kb.i) this.f24860b.a(am.f27422q)).b(j7);
        ((com.google.android.libraries.navigation.internal.kb.k) this.f24860b.a(am.f27431z)).a(j7);
        if (z6) {
            ((com.google.android.libraries.navigation.internal.kb.i) this.f24860b.a(am.f27425t)).a();
            ((com.google.android.libraries.navigation.internal.kb.i) this.f24860b.a(am.f27424s)).b(j7);
        }
        if (this.f24861c) {
            this.f24865g++;
        }
    }
}
