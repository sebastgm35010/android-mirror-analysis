package com.google.android.libraries.navigation.internal.oj;

import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public class x implements com.google.android.libraries.navigation.internal.ok.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.my.a f30024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected long f30025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f30026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile int f30027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final w f30028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final w f30029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final w f30030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final w f30031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final w f30032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final w[] f30033l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ol.d f30034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30035o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final TimeInterpolator f30022b = com.google.android.libraries.navigation.internal.j.b.f26776a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TypeEvaluator f30021a = new u();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final TypeEvaluator f30023m = new v();

    public x(com.google.android.libraries.navigation.internal.my.a aVar) {
        this(aVar, null);
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public int a(long j7) {
        int i7;
        if (this.f30034n == null || this.f30027f == 0) {
            return 0;
        }
        long j8 = j7 - this.f30025d;
        if (j8 < 0) {
            i7 = 0;
            j8 = 0;
        } else {
            long j9 = this.f30026e;
            if (j8 >= j9) {
                i7 = 0;
                j8 = j9;
            } else {
                i7 = 6;
            }
        }
        synchronized (this.f30033l) {
            try {
                int[] iArrB = com.google.android.libraries.navigation.internal.ol.b.b();
                for (int i8 = 0; i8 < 5; i8++) {
                    int i9 = iArrB[i8];
                    if (s(i9)) {
                        w[] wVarArr = this.f30033l;
                        int i10 = i9 - 1;
                        if (i9 == 0) {
                            throw null;
                        }
                        w wVar = wVarArr[i10];
                        wVar.setCurrentPlayTime(Math.max(0L, Math.min(j8 - wVar.getStartDelay(), wVar.getDuration())));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public int b() {
        return this.f30027f;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public long c() {
        return this.f30026e;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public boolean d() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public boolean e() {
        return false;
    }

    public void f(TimeInterpolator timeInterpolator) {
        ar.l(this.f30035o, "Cannot set time interpolator outside of initialization window.");
        synchronized (this.f30033l) {
            try {
                for (w wVar : this.f30033l) {
                    wVar.setInterpolator(timeInterpolator);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public Object g(int i7) {
        Object animatedValue;
        synchronized (this.f30033l) {
            try {
                w[] wVarArr = this.f30033l;
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                animatedValue = wVarArr[i8].getAnimatedValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return animatedValue;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public Object h(int i7) {
        com.google.android.libraries.navigation.internal.ol.d dVar = this.f30034n;
        if (dVar == null) {
            return null;
        }
        return dVar.d(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final void i(com.google.android.libraries.navigation.internal.ok.b bVar, int i7) {
        if (bVar != this) {
            r(i7, false);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final void j() {
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public boolean k(com.google.android.libraries.navigation.internal.ok.b bVar) {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public void l(int i7) {
        this.f30035o = false;
        this.f30025d = this.f30024c.a();
        this.f30027f = i7;
        synchronized (this.f30033l) {
            try {
                int[] iArrB = com.google.android.libraries.navigation.internal.ol.b.b();
                for (int i8 = 0; i8 < 5; i8++) {
                    int i9 = iArrB[i8];
                    if (s(i9)) {
                        w[] wVarArr = this.f30033l;
                        int i10 = i9 - 1;
                        if (i9 == 0) {
                            throw null;
                        }
                        wVarArr[i10].start();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean m(com.google.android.libraries.navigation.internal.ol.d dVar, com.google.android.libraries.navigation.internal.ol.d dVar2) {
        this.f30035o = true;
        this.f30027f = 0;
        if (dVar2 == null) {
            return false;
        }
        if (dVar == null && (dVar = this.f30034n) == null) {
            this.f30034n = dVar2;
            return false;
        }
        this.f30034n = new com.google.android.libraries.navigation.internal.ol.a(dVar2).a();
        com.google.android.libraries.geo.mapcore.api.model.z zVarD = dVar2.f30061j.D(dVar.f30061j);
        float f7 = dVar2.f30064m;
        float f8 = dVar.f30064m;
        float fAbs = Math.abs(f7 - f8);
        if (fAbs >= 360.0f - fAbs) {
            f7 = f7 < f8 ? f7 + 360.0f : f7 - 360.0f;
        }
        synchronized (this.f30033l) {
            this.f30028g.setObjectValues(dVar.f30061j, zVarD);
            this.f30028g.setEvaluator(f30021a);
            this.f30028g.setCurrentPlayTime(0L);
            this.f30029h.setFloatValues(dVar.f30062k, dVar2.f30062k);
            this.f30029h.setCurrentPlayTime(0L);
            this.f30030i.setFloatValues(dVar.f30063l, dVar2.f30063l);
            this.f30030i.setCurrentPlayTime(0L);
            this.f30031j.setFloatValues(dVar.f30064m, f7);
            this.f30031j.setCurrentPlayTime(0L);
            this.f30032k.setObjectValues(dVar.f30065n, dVar2.f30065n);
            this.f30032k.setEvaluator(f30023m);
            this.f30032k.setCurrentPlayTime(0L);
        }
        p(1000L);
        f(f30022b);
        r(1, !dVar.f30061j.equals(dVar2.f30061j));
        r(2, dVar.f30062k != dVar2.f30062k);
        r(3, dVar.f30063l != dVar2.f30063l);
        r(4, dVar.f30064m != dVar2.f30064m);
        r(5, !dVar.f30065n.equals(dVar2.f30065n));
        return true;
    }

    public final void o(com.google.android.libraries.navigation.internal.ol.a aVar) {
        int[] iArrB = com.google.android.libraries.navigation.internal.ol.b.b();
        for (int i7 = 0; i7 < 5; i7++) {
            int i8 = iArrB[i7];
            if (s(i8)) {
                aVar.c(i8, g(i8));
            }
        }
    }

    public final void p(long j7) {
        ar.l(this.f30035o, "Cannot set duration outside of initialization window.");
        this.f30026e = j7;
        synchronized (this.f30033l) {
            try {
                for (w wVar : this.f30033l) {
                    wVar.a(j7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q() {
        synchronized (this.f30033l) {
            try {
                this.f30026e = 0L;
                int[] iArrB = com.google.android.libraries.navigation.internal.ol.b.b();
                for (int i7 = 0; i7 < 5; i7++) {
                    int i8 = iArrB[i7];
                    if (s(i8)) {
                        long j7 = this.f30026e;
                        w[] wVarArr = this.f30033l;
                        int i9 = i8 - 1;
                        if (i8 == 0) {
                            throw null;
                        }
                        this.f30026e = Math.max(j7, wVarArr[i9].getStartDelay() + this.f30033l[i9].getDuration());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void r(int i7, boolean z6) {
        int i8;
        int i9 = i7 - 1;
        if (z6) {
            i8 = (1 << i9) | this.f30027f;
        } else {
            i8 = (~(1 << i9)) & this.f30027f;
        }
        this.f30027f = i8;
    }

    protected final boolean s(int i7) {
        int i8 = this.f30027f;
        if (i7 != 0) {
            return ((1 << (i7 + (-1))) & i8) != 0;
        }
        throw null;
    }

    public x(com.google.android.libraries.navigation.internal.my.a aVar, byte[] bArr) {
        w[] wVarArr = new w[com.google.android.libraries.navigation.internal.ol.d.f30053b];
        this.f30033l = wVarArr;
        ar.q(aVar);
        this.f30024c = aVar;
        w wVar = new w(this);
        this.f30028g = wVar;
        w wVar2 = new w(this);
        this.f30029h = wVar2;
        w wVar3 = new w(this);
        this.f30030i = wVar3;
        w wVar4 = new w(this);
        this.f30031j = wVar4;
        w wVar5 = new w(this);
        this.f30032k = wVar5;
        wVarArr[0] = wVar;
        wVarArr[1] = wVar2;
        wVarArr[2] = wVar3;
        wVarArr[3] = wVar4;
        wVarArr[4] = wVar5;
    }
}
