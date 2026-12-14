package com.google.android.libraries.navigation.internal.ec;

import com.google.android.libraries.geo.mapcore.api.model.bm;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f23678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f23681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z f23684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f23686i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f23687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f23688k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f23689l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f23691n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f23692o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d f23694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private d f23695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f23696s;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f23690m = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f23693p = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final z f23697t = new z();

    public e() {
        b();
    }

    public final z a() {
        z zVar = this.f23684g;
        return zVar == null ? this.f23678a : zVar;
    }

    public final void b() {
        this.f23678a = null;
        this.f23694q = null;
        this.f23695r = null;
        this.f23696s = null;
        this.f23679b = 0.0f;
        this.f23680c = false;
        this.f23682e = false;
        this.f23681d = 0.0f;
        this.f23683f = -1;
        this.f23684g = null;
        this.f23685h = -1.0f;
        this.f23686i = false;
        this.f23687j = 0.0f;
        this.f23688k = 0L;
        this.f23689l = 0L;
        this.f23691n = 1.0f;
        this.f23692o = 1.0f;
        this.f23690m = 1.0f;
        this.f23693p = true;
    }

    public final void c(e eVar) {
        if (eVar == null) {
            b();
            return;
        }
        d(eVar.f23678a, eVar.f23679b, eVar.f23683f, eVar.f23680c);
        d dVar = eVar.f23694q;
        if (dVar == null) {
            this.f23694q = null;
        } else {
            d dVar2 = this.f23694q;
            if (dVar2 == null) {
                this.f23694q = new d(dVar);
            } else {
                dVar2.a(dVar);
            }
        }
        d dVar3 = eVar.f23695r;
        if (dVar3 == null) {
            this.f23695r = null;
        } else {
            d dVar4 = this.f23695r;
            if (dVar4 == null) {
                this.f23695r = new d(dVar3);
            } else {
                dVar4.a(dVar3);
            }
        }
        d dVar5 = eVar.f23696s;
        if (dVar5 == null) {
            this.f23696s = null;
        } else {
            d dVar6 = this.f23696s;
            if (dVar6 == null) {
                this.f23696s = new d(dVar5);
            } else {
                dVar6.a(dVar5);
            }
        }
        z zVar = eVar.f23684g;
        this.f23684g = zVar != null ? new z(zVar) : null;
        this.f23682e = eVar.f23682e;
        this.f23681d = eVar.f23681d;
        this.f23685h = eVar.f23685h;
        this.f23686i = eVar.f23686i;
        this.f23687j = eVar.f23687j;
        this.f23691n = eVar.f23691n;
        this.f23692o = eVar.f23692o;
        this.f23690m = eVar.f23690m;
        this.f23693p = eVar.f23693p;
        this.f23688k = eVar.f23688k;
        this.f23689l = eVar.f23689l;
    }

    public final void d(z zVar, float f7, int i7, boolean z6) {
        this.f23678a = zVar == null ? null : new z(zVar);
        this.f23679b = f7;
        this.f23683f = i7;
        this.f23680c = z6;
    }

    public final boolean e(bm bmVar) {
        if (!f()) {
            return false;
        }
        z zVar = this.f23678a;
        ar.q(zVar);
        if (bmVar.g(zVar)) {
            return true;
        }
        z zVarA = a();
        ar.q(zVarA);
        int iE = this.f23683f * ((int) zVarA.e());
        this.f23697t.J(zVarA.f3783a + iE, zVarA.f3784b + iE);
        if (bmVar.g(this.f23697t)) {
            return true;
        }
        this.f23697t.J(zVarA.f3783a - iE, zVarA.f3784b - iE);
        if (bmVar.g(this.f23697t)) {
            return true;
        }
        d dVar = this.f23694q;
        if (dVar != null && bmVar.g(dVar.f23674a)) {
            return true;
        }
        d dVar2 = this.f23695r;
        if (dVar2 != null && bmVar.g(dVar2.f23674a)) {
            return true;
        }
        d dVar3 = this.f23696s;
        return dVar3 != null && bmVar.g(dVar3.f23674a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return am.a(this.f23678a, eVar.f23678a) && this.f23679b == eVar.f23679b && this.f23680c == eVar.f23680c && this.f23682e == eVar.f23682e && this.f23681d == eVar.f23681d && this.f23683f == eVar.f23683f && am.a(this.f23684g, eVar.f23684g) && this.f23685h == eVar.f23685h && this.f23686i == eVar.f23686i && this.f23687j == eVar.f23687j && this.f23691n == eVar.f23691n && this.f23692o == eVar.f23692o && this.f23690m == eVar.f23690m && this.f23693p == eVar.f23693p && this.f23688k == eVar.f23688k && this.f23689l == eVar.f23689l;
    }

    public final boolean f() {
        return this.f23678a != null;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23678a, Float.valueOf(this.f23679b), Boolean.valueOf(this.f23680c), Boolean.valueOf(this.f23682e), Float.valueOf(this.f23681d), Integer.valueOf(this.f23683f), Float.valueOf(this.f23685h), Boolean.valueOf(this.f23686i), null, Float.valueOf(this.f23687j), Float.valueOf(this.f23691n), Float.valueOf(this.f23692o), Float.valueOf(this.f23690m), Boolean.valueOf(this.f23693p)});
    }

    public final String toString() {
        z zVar = this.f23678a;
        if (zVar == null) {
            return "Invalid point";
        }
        ak akVarB = al.b(this);
        akVarB.g("@", zVar.E());
        akVarB.c("Accuracy (meters)", this.f23683f);
        z zVar2 = this.f23684g;
        if (zVar2 != null) {
            akVarB.g("Accuracy point", zVar2.E());
        }
        akVarB.e("Use angle", this.f23680c);
        if (this.f23680c) {
            akVarB.b("Angle (degrees)", this.f23679b);
        }
        akVarB.e("Use GPS angle", this.f23686i);
        if (this.f23686i) {
            akVarB.b("GPS angle (degrees)", this.f23685h);
        }
        akVarB.e("Moving", this.f23682e);
        akVarB.b("ThrobFactor", this.f23691n);
        akVarB.d("Absolute time of last location update (ms)", this.f23688k);
        akVarB.d("Relative time of last location update (ms)", this.f23689l);
        akVarB.b("Staleness (0=not stale, 1=stale)", this.f23687j);
        akVarB.b("Scaling factor", this.f23690m);
        akVarB.e("Currently displayed", this.f23693p);
        return akVarB.toString();
    }

    public e(e eVar) {
        c(eVar);
    }
}
