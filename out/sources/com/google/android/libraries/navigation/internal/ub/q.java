package com.google.android.libraries.navigation.internal.ub;

import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.SpeedAlertSeverity;
import com.google.android.libraries.navigation.environment.co;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.ju.y;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.ys.ca;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.yw.ai;
import com.google.android.libraries.navigation.internal.yw.ak;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class q {
    private final a B;
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f37319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f37320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f37321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cf f37322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f37323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f37324f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public al f37326h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f37329k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f37330l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ue.e f37331m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ue.c f37332n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f37336r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f37337s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f37339u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ue.d f37342x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ue.f f37343y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f37344z = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bm.a f37325g = bm.a.KILOMETERS;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37327i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f37328j = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f37333o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f37334p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f37335q = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f37338t = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final View.OnAttachStateChangeListener f37340v = new n(this);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final k f37341w = new o(this);
    public final p A = new p(this);

    public q(com.google.android.libraries.navigation.internal.hi.d dVar, l lVar, t tVar, cf cfVar, r rVar) {
        com.google.android.libraries.navigation.internal.ue.d dVar2 = new com.google.android.libraries.navigation.internal.ue.d() { // from class: com.google.android.libraries.navigation.internal.ub.q.1
            @Override // com.google.android.libraries.navigation.internal.ue.d
            public com.google.android.libraries.navigation.internal.ue.f a() {
                return q.this.f37343y;
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void b(@ColorInt int i7) {
                q.this.f37343y.C(i7);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void c(@ColorInt int i7) {
                q.this.f37343y.D(i7);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void d(@ColorInt int i7) {
                q.this.f37343y.E(i7);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void e(@ColorInt int i7) {
                q.this.f37343y.F(i7);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void f(@ColorInt int i7) {
                q.this.f37343y.G(i7);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void g(@ColorInt int i7) {
                q.this.f37343y.H(i7);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void h(@ColorInt int i7) {
                q.this.f37343y.I(i7);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void i(@ColorInt int i7) {
                q.this.f37343y.J(i7);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void j(boolean z6) {
                q qVar = q.this;
                qVar.f37336r = z6;
                qVar.f37334p = true;
                qVar.f37324f.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.d
            public void k(boolean z6) {
                q qVar = q.this;
                qVar.f37337s = z6;
                qVar.f37333o = true;
                qVar.f37324f.b();
            }
        };
        this.f37342x = dVar2;
        com.google.android.libraries.navigation.internal.ue.f fVar = new com.google.android.libraries.navigation.internal.ue.f() { // from class: com.google.android.libraries.navigation.internal.ub.q.2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f37347b = ViewCompat.MEASURED_SIZE_MASK;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f37348c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f37349d = 14233637;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f37350e = 14233637;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f37351f = 14233637;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f37352g = 14233637;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private int f37353h = ViewCompat.MEASURED_SIZE_MASK;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f37354i = ViewCompat.MEASURED_SIZE_MASK;

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer A() {
                if (q.this.f37325g != bm.a.MILES) {
                    return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.bj);
                }
                n().booleanValue();
                return Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.bh);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public String B() {
                int i7 = q.this.f37328j;
                return i7 == -1 ? "--" : Integer.toString(i7);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public void C(@ColorInt int i7) {
                this.f37351f = i7;
                q qVar = q.this;
                qVar.f37333o = true;
                qVar.f37324f.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public void D(@ColorInt int i7) {
                this.f37352g = i7;
                q qVar = q.this;
                qVar.f37333o = true;
                qVar.f37324f.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public void E(@ColorInt int i7) {
                this.f37353h = i7;
                q qVar = q.this;
                qVar.f37333o = true;
                qVar.f37324f.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public void F(@ColorInt int i7) {
                this.f37354i = i7;
                q qVar = q.this;
                qVar.f37333o = true;
                qVar.f37324f.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public void G(@ColorInt int i7) {
                this.f37347b = i7;
                q qVar = q.this;
                qVar.f37333o = true;
                qVar.f37324f.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public void H(@ColorInt int i7) {
                this.f37348c = i7;
                q qVar = q.this;
                qVar.f37333o = true;
                qVar.f37324f.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public void I(@ColorInt int i7) {
                this.f37349d = i7;
                q qVar = q.this;
                qVar.f37333o = true;
                qVar.f37324f.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public void J(@ColorInt int i7) {
                this.f37350e = i7;
                q qVar = q.this;
                qVar.f37333o = true;
                qVar.f37324f.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public View.OnAttachStateChangeListener a() {
                return q.this.f37340v;
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public ab b() {
                q qVar = q.this;
                if (qVar.f37327i < 0 || !qVar.f37329k) {
                    return null;
                }
                y yVar = new y();
                ai aiVar = (ai) com.google.android.libraries.navigation.internal.yw.al.f42010a.q();
                int i7 = q.this.f37330l ? ak.f42007b : ak.f42008c;
                if (!aiVar.f15117b.G()) {
                    aiVar.x();
                }
                com.google.android.libraries.navigation.internal.yw.al alVar = (com.google.android.libraries.navigation.internal.yw.al) aiVar.f15117b;
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                alVar.f42013c = i8;
                alVar.f42012b |= 1;
                yVar.f27001a = (com.google.android.libraries.navigation.internal.yw.al) aiVar.v();
                yVar.f27003c = q.this.f37322d;
                if (!k().booleanValue()) {
                    yVar.i(ca.VISIBILITY_REPRESSED_COUNTERFACTUAL);
                }
                return yVar.a();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public ab c() {
                if (!q.this.f37330l) {
                    return null;
                }
                y yVar = new y();
                ai aiVar = (ai) com.google.android.libraries.navigation.internal.yw.al.f42010a.q();
                int i7 = k().booleanValue() ? ak.f42007b : ak.f42008c;
                if (!aiVar.f15117b.G()) {
                    aiVar.x();
                }
                com.google.android.libraries.navigation.internal.yw.al alVar = (com.google.android.libraries.navigation.internal.yw.al) aiVar.f15117b;
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                alVar.f42013c = i8;
                alVar.f42012b |= 1;
                yVar.f27001a = (com.google.android.libraries.navigation.internal.yw.al) aiVar.v();
                yVar.f27003c = com.google.android.libraries.navigation.internal.adz.i.f15875f;
                return yVar.a();
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public com.google.android.libraries.navigation.internal.mk.d d() {
                int i7;
                q qVar = q.this;
                com.google.android.libraries.navigation.internal.ue.c cVar = qVar.f37332n;
                if (cVar != null && !cVar.f37412g) {
                    return cVar;
                }
                if (qVar.f37333o) {
                    qVar.f37333o = false;
                    i7 = 1;
                } else if (qVar.f37334p) {
                    qVar.f37334p = false;
                    i7 = 2;
                } else if (qVar.f37335q) {
                    qVar.f37335q = false;
                    i7 = 3;
                } else {
                    i7 = 4;
                }
                qVar.f37332n = new com.google.android.libraries.navigation.internal.ue.c(i7, this);
                return q.this.f37332n;
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public cs.a e() {
                n().booleanValue();
                if (k().booleanValue()) {
                    q qVar = q.this;
                    qVar.f37319a.n(com.google.android.libraries.navigation.internal.hi.y.aO, !qVar.f37330l);
                }
                return cs.a.f28838a;
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public com.google.android.libraries.navigation.internal.ue.e f() {
                return q.this.f37331m;
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean g() {
                n().booleanValue();
                return Boolean.valueOf(k().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean h() {
                return Boolean.valueOf(q.this.f37339u);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002e  */
            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean i() {
                if (!k().booleanValue()) {
                    return Boolean.FALSE;
                }
                q qVar = q.this;
                co coVar = (co) qVar.f37323e;
                Map map = coVar.f5876a;
                int i7 = qVar.f37328j;
                int i8 = qVar.f37327i;
                bm.a aVar = qVar.f37325g;
                Float f7 = (Float) map.get(SpeedAlertSeverity.MAJOR);
                boolean z6 = true;
                if (f7 != null) {
                    if (i7 < com.google.android.libraries.navigation.internal.wg.n.a(f7.floatValue(), i8)) {
                        if (coVar.f5877b.g() && coVar.f5878c.g()) {
                            if (coVar.f5879d.c() - ((Long) coVar.f5878c.c()).longValue() < ((Double) coVar.f5877b.c()).doubleValue() * 1000.0d) {
                                z6 = false;
                            }
                        } else {
                            z6 = false;
                        }
                    }
                } else if (i7 < com.google.android.libraries.navigation.internal.wg.n.b(i8, aVar)) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean j() {
                return Boolean.valueOf(q.this.f37344z == 3);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean k() {
                q qVar = q.this;
                boolean z6 = false;
                if (qVar.f37336r && qVar.f37339u) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean l() {
                return Boolean.valueOf(q.this.f37328j >= 100);
            }

            /* JADX WARN: Code duplicated, block: B:10:0x002d  */
            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean m() {
                if (!k().booleanValue()) {
                    return Boolean.FALSE;
                }
                q qVar = q.this;
                Map map = ((co) qVar.f37323e).f5876a;
                int i7 = qVar.f37328j;
                int i8 = qVar.f37327i;
                bm.a aVar = qVar.f37325g;
                Float f7 = (Float) map.get(SpeedAlertSeverity.MINOR);
                boolean z6 = false;
                if (f7 != null) {
                    if (i7 >= com.google.android.libraries.navigation.internal.wg.n.a(f7.floatValue(), i8)) {
                        z6 = true;
                    }
                } else if (i7 >= com.google.android.libraries.navigation.internal.wg.n.c(i8, aVar)) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean n() {
                return Boolean.TRUE;
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean o() {
                al alVar;
                n().booleanValue();
                q qVar = q.this;
                boolean z6 = false;
                if (qVar.f37337s && qVar.f37330l && ((alVar = qVar.f37326h) == al.TWO_WHEELER || alVar == al.DRIVE || alVar == al.TAXICAB || alVar == al.BICYCLE)) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Boolean p() {
                boolean z6 = true;
                if (!k().booleanValue() && !o().booleanValue()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer q() {
                return Integer.valueOf(this.f37351f);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer r() {
                return Integer.valueOf(this.f37352g);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer s() {
                return Integer.valueOf(this.f37353h);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer t() {
                return Integer.valueOf(this.f37354i);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer u() {
                return Integer.valueOf(this.f37347b);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer v() {
                return Integer.valueOf(this.f37348c);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer w() {
                return Integer.valueOf(this.f37349d);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer x() {
                return Integer.valueOf(this.f37350e);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer y() {
                return Integer.valueOf(q.this.f37325g == bm.a.MILES ? com.google.android.libraries.navigation.internal.f.g.f24280n : com.google.android.libraries.navigation.internal.f.g.f24279m);
            }

            @Override // com.google.android.libraries.navigation.internal.ue.f
            public Integer z() {
                return Integer.valueOf(q.this.f37328j);
            }
        };
        this.f37343y = fVar;
        this.f37319a = dVar;
        this.f37320b = lVar;
        this.f37321c = tVar;
        this.f37322d = cfVar;
        this.f37323e = rVar;
        this.f37336r = false;
        this.f37337s = false;
        this.f37331m = new com.google.android.libraries.navigation.internal.ud.c(com.google.android.libraries.navigation.internal.rl.i.f34128a, false, false);
        this.f37324f = new a(fVar);
        this.B = new a(dVar2);
        this.C = dVar.x(com.google.android.libraries.navigation.internal.hi.y.aN, false);
    }

    public final void a() {
        int i7 = this.f37327i;
        this.f37331m = new com.google.android.libraries.navigation.internal.ud.c(new com.google.android.libraries.navigation.internal.rl.i(i7 >= 0 ? Integer.valueOf(i7) : null, this.f37325g, this.f37344z == 3), false, false);
    }

    public final void b() {
        boolean z6 = false;
        if (this.f37327i >= 0 && this.f37329k) {
            z6 = true;
        }
        if (z6 == this.f37339u) {
            return;
        }
        this.f37339u = z6;
        this.f37334p = true;
        this.B.c();
        if (this.f37339u && !this.C) {
            this.C = true;
            this.f37319a.n(com.google.android.libraries.navigation.internal.hi.y.aN, true);
        }
        this.B.b();
        this.B.a();
        this.f37324f.b();
    }
}
