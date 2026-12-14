package com.google.android.libraries.navigation.internal.ge;

import com.google.android.libraries.navigation.internal.kd.al;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bc;
import com.google.android.libraries.navigation.internal.ze.bh;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.hi.u f24843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.hi.u f24844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.hi.r f24845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.hi.r f24846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f24847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final bh f24848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ad f24849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ad f24850h;

    static {
        com.google.android.libraries.navigation.internal.iy.e eVar = com.google.android.libraries.navigation.internal.hi.y.f25880b;
        f24843a = new com.google.android.libraries.navigation.internal.hi.u("cy", eVar);
        f24844b = new com.google.android.libraries.navigation.internal.hi.u("qy", eVar);
        f24845c = new com.google.android.libraries.navigation.internal.hi.r("terms_accepted", com.google.android.libraries.navigation.internal.hi.y.f25881c);
        f24846d = new com.google.android.libraries.navigation.internal.hi.r("terms_accepted_kr", eVar);
    }

    public x(com.google.android.libraries.navigation.internal.hi.d dVar, z zVar) {
        this.f24847e = dVar;
        ad adVarA = zVar.a(al.f27404y);
        this.f24849g = adVarA;
        this.f24850h = zVar.a(al.f27405z);
        this.f24848f = ax.g(new w(dVar, adVarA));
    }

    @Override // com.google.android.libraries.navigation.internal.ge.l
    public final bh a() {
        this.f24850h.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ge.o
            @Override // java.lang.Runnable
            public final void run() {
                x xVar = this.f24830a;
                xVar.f24847e.p(x.f24845c, 0);
                xVar.f24847e.p(x.f24846d, 0);
            }
        });
        return bc.f42320a;
    }

    @Override // com.google.android.libraries.navigation.internal.ge.l
    public final bh b() {
        return this.f24848f;
    }

    @Override // com.google.android.libraries.navigation.internal.ge.l
    public final bh c(final int i7) {
        this.f24850h.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ge.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f24835a.f24847e.p(x.f24845c, i7);
            }
        });
        return bc.f42320a;
    }

    @Override // com.google.android.libraries.navigation.internal.ge.l
    public final void d() {
        this.f24850h.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ge.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f24829a.f24847e.m(x.f24844b);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ge.l
    public final void e(final String str) {
        this.f24850h.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ge.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f24833a.f24847e.s(x.f24843a, str);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ge.l
    public final void f(final String str) {
        this.f24850h.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ge.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f24831a.f24847e.s(x.f24844b, str);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ge.l
    public final bh g() {
        this.f24850h.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ge.m

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f24828b = 1;

            @Override // java.lang.Runnable
            public final void run() {
                this.f24827a.f24847e.p(x.f24846d, 1);
            }
        });
        return bc.f42320a;
    }
}
