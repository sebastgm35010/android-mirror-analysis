package com.google.android.libraries.navigation.internal.di;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22678a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public o f22692o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public z f22693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f22694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pb.d f22695r;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f22700w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.mb.b f22702y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f22679b = Double.NaN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f22680c = Double.NaN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22681d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f22682e = Double.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22683f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22684g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22685h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22686i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22687j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f22688k = Long.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f22689l = Long.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ai f22690m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r f22691n = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f22696s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f22697t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f22698u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f22699v = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f22701x = false;

    public n(com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f22702y = bVar;
    }

    public final long a() {
        return (b() + 500000) / 1000000;
    }

    public final long b() {
        if (l()) {
            return this.f22688k;
        }
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f22702y;
        com.google.android.libraries.navigation.internal.ya.ar.q(bVar);
        return bVar.d();
    }

    public final o c() {
        if (m()) {
            return new o(this);
        }
        throw new IllegalStateException("latitude and longitude must be set");
    }

    public final r d() {
        if (this.f22691n == null) {
            this.f22691n = new r();
        }
        return this.f22691n;
    }

    public final s e() {
        r rVar = this.f22691n;
        return rVar == null ? s.f22727a : rVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.di.ah
    public final ai f() {
        if (this.f22690m == null) {
            this.f22690m = new ai();
        }
        return this.f22690m;
    }

    public final ai g() {
        ai aiVar = this.f22690m;
        return aiVar == null ? ai.f22597a : aiVar;
    }

    public final com.google.android.libraries.geo.mapcore.api.model.z h() {
        double d7 = this.f22679b;
        if (!Double.isNaN(d7)) {
            double d8 = this.f22680c;
            if (!Double.isNaN(d8)) {
                return com.google.android.libraries.geo.mapcore.api.model.z.A(d7, d8);
            }
        }
        throw new IllegalStateException("latitude and longitude must be set to generate point.");
    }

    public final boolean i() {
        return !Float.isNaN(this.f22681d);
    }

    public final boolean j() {
        return !Float.isNaN(this.f22684g);
    }

    public final boolean k() {
        return !Float.isNaN(this.f22685h);
    }

    public final boolean l() {
        return this.f22688k != Long.MIN_VALUE;
    }

    public final boolean m() {
        return (Double.isNaN(this.f22679b) || Double.isNaN(this.f22680c)) ? false : true;
    }

    public final boolean n() {
        return !Float.isNaN(this.f22686i);
    }

    public final boolean o() {
        return !Float.isNaN(this.f22687j);
    }

    public final void p() {
        this.f22684g = Float.NaN;
    }

    public final void q() {
        this.f22686i = Float.NaN;
    }

    public final void r(long j7) {
        this.f22688k = TimeUnit.MILLISECONDS.toNanos(j7);
    }

    public final void s() {
        this.f22698u = true;
    }

    public final void t(boolean z6) {
        d().f22724a = z6;
    }

    public final void u(double d7, double d8) {
        this.f22679b = d7;
        this.f22680c = d8;
    }

    public final void v(com.google.android.libraries.navigation.internal.pb.d dVar) {
        this.f22696s = 3;
        this.f22695r = dVar;
    }

    public final void w(int i7) {
        d().f22725b = i7;
    }

    public final void x(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        u(zVar.b(), zVar.d());
    }

    public final void y(o oVar) {
        if (oVar != null && oVar.f22712j != null) {
            throw new IllegalArgumentException("GmmLocations used as the rawLocation field cannot themselves have a rawLocation.");
        }
        this.f22692o = oVar;
    }

    public n(long j7) {
        r(j7);
    }
}
