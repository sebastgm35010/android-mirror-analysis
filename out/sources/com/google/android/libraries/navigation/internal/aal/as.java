package com.google.android.libraries.navigation.internal.aal;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aaf.co;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class as implements com.google.android.libraries.navigation.internal.ov.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f7733a = Math.log(2.0d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f7734g = "as";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public bl f7737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public co f7738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.ov.i f7739f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f7740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f7741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MotionEvent f7742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final z f7743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c f7744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.z f7745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final aq f7746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f7747o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7748p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7749q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a f7750r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f7751s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f7752t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    private at[] f7753u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private ab f7754v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f7755w;

    public as(z zVar, c cVar) {
        com.google.android.libraries.navigation.internal.aad.z zVar2 = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        aq aqVar = aq.f7730a;
        this.f7755w = 1;
        synchronized (this) {
            this.f7743k = zVar;
            this.f7744l = cVar;
            this.f7745m = zVar2;
            this.f7746n = aqVar;
            this.f7747o = false;
            this.f7748p = false;
            this.f7749q = false;
            this.f7750r = new a();
            this.f7751s = new ArrayList();
            this.f7752t = new ArrayList();
            this.f7737d = null;
            this.f7738e = null;
            this.f7753u = null;
            this.f7754v = null;
            this.f7739f = null;
            this.f7741i = com.google.android.libraries.navigation.internal.aad.e.a(20.0d);
            this.f7740h = com.google.android.libraries.navigation.internal.aad.e.a(20.0d);
        }
    }

    private static int G(MotionEvent motionEvent) {
        return motionEvent.getPointerCount() < 2 ? 1 : 2;
    }

    private final void H(v vVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(this.f7737d, "worldStateProvider");
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7737d.d(new am());
        } else {
            this.f7737d.c().v(null);
        }
        com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
        ab abVar = this.f7754v;
        if (abVar == null) {
            this.f7754v = new ab(vVar);
        } else if (vVar != abVar.f7659a) {
            abVar.b();
            this.f7754v = new ab(vVar);
        }
        this.f7737d.e(this.f7754v);
    }

    private final void I(float f7, float f8, float f9) {
        au auVarC = C();
        auVarC.b(0.0f, f9, f7, f8, 0.0f, 0.0f);
        H(auVarC);
    }

    private final boolean J(float f7, float f8, float f9) {
        this.f7745m.a();
        com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
        synchronized (this) {
            try {
                if (!this.f7750r.f30295g) {
                    return false;
                }
                I(f8, f9, f7);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean K(float f7) {
        this.f7745m.a();
        com.google.android.libraries.navigation.internal.aeo.d.r();
        synchronized (this) {
            try {
                if (!this.f7750r.f30294f) {
                    return false;
                }
                H(new ay(-f7));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final synchronized at[] L() {
        try {
            if (this.f7753u == null) {
                this.f7753u = M();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7753u;
    }

    private final synchronized at[] M() {
        at[] atVarArr;
        try {
            atVarArr = new at[this.f7751s.size() + this.f7752t.size()];
            for (int i7 = 0; i7 < this.f7751s.size(); i7++) {
                atVarArr[i7] = (at) this.f7751s.get(i7);
            }
            for (int i8 = 0; i8 < this.f7752t.size(); i8++) {
                atVarArr[this.f7751s.size() + i8] = (at) this.f7752t.get(i8);
            }
        } catch (Throwable th) {
            throw th;
        }
        return atVarArr;
    }

    private final void N(boolean z6, float f7, float f8, float f9) {
        ac acVarO;
        bl blVar;
        boolean z7;
        boolean z8 = false;
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7745m.a();
            if (!z6) {
                z7 = false;
            } else if (this.f7748p) {
                return;
            } else {
                z7 = true;
            }
            com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
            if (this.f7750r.f30290b) {
                an anVar = new an(this, f8, f9, z7, f7);
                this.f7737d.d(anVar);
                ar arVar = anVar.f7713a;
                if (arVar != null) {
                    com.google.android.libraries.navigation.internal.ov.i iVar = this.f7739f;
                    ac acVar = arVar.f7732b;
                    iVar.l(arVar.f7731a, (float) acVar.f7661a, (float) acVar.f7662b, true);
                    return;
                }
                return;
            }
            return;
        }
        this.f7745m.a();
        if (z6) {
            if (this.f7748p) {
                return;
            } else {
                z8 = true;
            }
        }
        com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
        synchronized (this) {
            try {
                if (this.f7750r.f30290b) {
                    if (y().f7656j) {
                        acVarO = null;
                    } else {
                        acVarO = this.f7737d.c().o();
                        f8 = (float) acVarO.f7661a;
                        f9 = (float) acVarO.f7662b;
                    }
                    if (z8) {
                        E(-1.0f, acVarO, 330);
                        return;
                    }
                    double dLog = Math.log(f7) / f7733a;
                    au auVarC = C();
                    float f10 = (float) dLog;
                    auVarC.b(f10, 0.0f, f8, f9, 0.0f, 0.0f);
                    H(auVarC);
                    if (this.f7739f == null || (blVar = this.f7737d) == null) {
                        return;
                    }
                    this.f7739f.l(blVar.c().b() + f10, f8, f9, true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final synchronized a y() {
        return this.f7750r;
    }

    @Nullable
    @VisibleForTesting
    final ar B(aw awVar, float f7, @Nullable ac acVar, int i7) {
        D(new ak(f7, acVar, i7, this.f7744l), awVar);
        if (this.f7739f == null || this.f7737d == null) {
            return null;
        }
        float fC = awVar.c() + f7;
        if (acVar == null) {
            acVar = awVar.i();
        }
        return new ar(fC, acVar);
    }

    public final synchronized au C() {
        v vVarG = this.f7754v;
        while (vVarG != null) {
            if (vVarG instanceof au) {
                return (au) vVarG;
            }
            vVarG = vVarG instanceof w ? ((w) vVarG).g() : null;
        }
        return new au(this.f7744l);
    }

    public final void D(v vVar, aw awVar) {
        awVar.k(null);
        com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
        synchronized (this.f7743k) {
            try {
                ab abVar = this.f7754v;
                if (abVar == null) {
                    this.f7754v = new ab(vVar);
                } else if (vVar != abVar.f7659a) {
                    abVar.b();
                    this.f7754v = new ab(vVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f7737d.e(this.f7754v);
    }

    @VisibleForTesting
    final void E(float f7, @Nullable ac acVar, int i7) {
        bl blVar;
        H(new ak(f7, acVar, i7, this.f7744l));
        if (this.f7739f == null || (blVar = this.f7737d) == null) {
            return;
        }
        be beVarC = blVar.c();
        float fB = beVarC.b() + f7;
        if (acVar == null) {
            acVar = beVarC.o();
        }
        this.f7739f.l(fB, (float) acVar.f7661a, (float) acVar.f7662b, true);
    }

    public final synchronized void F(at atVar) {
        this.f7751s.add(atVar);
        this.f7753u = null;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final void a(MotionEvent motionEvent) {
        this.f7745m.a();
        com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
        if (this.f7742j == null) {
            int x6 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            com.google.android.libraries.navigation.internal.ov.i iVar = this.f7739f;
            if (iVar != null) {
                iVar.f(x6, y6);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final boolean b(MotionEvent motionEvent) {
        this.f7745m.a();
        co coVar = this.f7738e;
        if (coVar != null && coVar.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f7739f;
        if (iVar != null) {
            iVar.i(motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final boolean c(MotionEvent motionEvent) {
        this.f7745m.a();
        co coVar = this.f7738e;
        if (coVar != null && coVar.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f7739f;
        if (iVar != null) {
            iVar.j(motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final boolean d(MotionEvent motionEvent) {
        this.f7745m.a();
        String str = f7734g;
        com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
        G(motionEvent);
        double x6 = motionEvent.getX();
        double y6 = motionEvent.getY();
        com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
        for (at atVar : L()) {
            if (atVar.b(x6, y6)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final void e() {
        this.f7745m.a();
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f7739f;
        if (iVar != null) {
            iVar.h();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final void f() {
        com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f7739f;
        if (iVar != null) {
            iVar.d();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final void g(MotionEvent motionEvent, MotionEvent motionEvent2, float f7, float f8) {
        this.f7745m.a();
        if (com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3)) {
            String.valueOf(motionEvent);
            String.valueOf(motionEvent2);
        }
        synchronized (this) {
            try {
                if (this.f7750r.f30289a) {
                    if (d(motionEvent2)) {
                        return;
                    }
                    H(new af(f7, f8));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[Catch: all -> 0x0057, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {all -> 0x0057, blocks: (B:22:0x0050, B:29:0x005f, B:27:0x0059, B:31:0x0061), top: B:38:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final void h(MotionEvent motionEvent, MotionEvent motionEvent2, float f7, float f8) {
        com.google.android.libraries.navigation.internal.ov.i iVar;
        this.f7745m.a();
        com.google.android.libraries.navigation.internal.aeo.d.r();
        if (this.f7747o) {
            return;
        }
        String str = f7734g;
        if (com.google.android.libraries.navigation.internal.aad.p.f(str, 3)) {
            String.valueOf(motionEvent);
            String.valueOf(motionEvent2);
        }
        boolean z6 = true;
        if (!this.f7748p && !this.f7749q) {
            z6 = false;
        }
        if (!z6) {
            G(motionEvent2);
            double x6 = motionEvent2.getX();
            double y6 = motionEvent2.getY();
            com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
            for (at atVar : L()) {
                if (atVar.c(x6, y6)) {
                    return;
                }
            }
        }
        synchronized (this) {
            if (z6) {
                try {
                    if (this.f7750r.f7656j) {
                        if (this.f7750r.f30289a) {
                            au auVarC = C();
                            auVarC.b(0.0f, 0.0f, 0.0f, 0.0f, f7, f8);
                            H(auVarC);
                            iVar = this.f7739f;
                            if (iVar != null) {
                                iVar.k();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else if (this.f7750r.f30289a) {
                au auVarC2 = C();
                auVarC2.b(0.0f, 0.0f, 0.0f, 0.0f, f7, f8);
                H(auVarC2);
                iVar = this.f7739f;
                if (iVar != null) {
                    iVar.k();
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.ov.d
    public final void j() {
        this.f7745m.a();
        for (at atVar : L()) {
            atVar.d();
        }
        z zVar = this.f7743k;
        zVar.f7888b.a();
        com.google.android.libraries.navigation.internal.aaf.af afVar = zVar.f7889c;
        afVar.f6229c.a();
        if (afVar.f6231e) {
            afVar.f6231e = false;
            afVar.a();
        } else {
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aaf.af.f6227a, 5);
        }
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f7739f;
        if (iVar != null) {
            iVar.e();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void k(com.google.android.libraries.navigation.internal.ov.n nVar) {
        this.f7745m.a();
        J(nVar.a(), nVar.f30251e, nVar.f30252f);
        this.f7749q = false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void l(com.google.android.libraries.navigation.internal.ov.n nVar, boolean z6) {
        this.f7745m.a();
        this.f7748p = false;
        N(z6, nVar.b(), nVar.f30251e, nVar.f30252f);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void m(com.google.android.libraries.navigation.internal.ov.n nVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void n(com.google.android.libraries.navigation.internal.ov.n nVar) {
        this.f7745m.a();
        K(nVar.c());
        this.f7747o = false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void o(com.google.android.libraries.navigation.internal.pu.a aVar) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        this.f7745m.a();
        com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
        this.f7755w = 2;
        this.f7742j = motionEvent;
        this.f7735b = motionEvent.getX();
        this.f7736c = motionEvent.getY();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bc A[PHI: r7
  0x00bc: PHI (r7v12 boolean) = (r7v11 boolean), (r7v11 boolean), (r7v11 boolean), (r7v13 boolean) binds: [B:25:0x0089, B:27:0x0093, B:29:0x009b, B:33:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c5 A[PHI: r9
  0x01c5: PHI (r9v1 boolean) = (r9v0 boolean), (r9v0 boolean), (r9v0 boolean), (r9v2 boolean) binds: [B:67:0x018f, B:69:0x0199, B:71:0x01a1, B:75:0x01c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ee A[RETURN] */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        boolean z6;
        boolean z7;
        boolean z8;
        ar arVar;
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            this.f7745m.a();
            com.google.android.libraries.navigation.internal.aad.s.k(this.f7737d, "worldStateProvider");
            com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
            a aVar = this.f7750r;
            boolean z9 = aVar.f30289a;
            boolean z10 = aVar.f30293e;
            boolean z11 = aVar.f30291c;
            if (this.f7742j == null || motionEvent.getAction() != 1) {
                if (this.f7742j == null && motionEvent.getAction() == 2) {
                    float y6 = motionEvent.getY() - this.f7736c;
                    float x6 = motionEvent.getX() - this.f7735b;
                    if (this.f7755w == 2) {
                        float fAbs = Math.abs(y6);
                        float f7 = this.f7741i;
                        if (fAbs >= f7 || Math.abs(x6) >= f7) {
                            if (this.f7755w == 3 && z10) {
                                ap apVar = new ap(this, y6);
                                this.f7737d.d(apVar);
                                arVar = apVar.f7726a;
                                if (arVar != null) {
                                    com.google.android.libraries.navigation.internal.ov.i iVar = this.f7739f;
                                    ac acVar = arVar.f7732b;
                                    iVar.l(arVar.f7731a, (float) acVar.f7661a, (float) acVar.f7662b, true);
                                }
                            }
                            this.f7735b = motionEvent.getX();
                            this.f7736c = motionEvent.getY();
                        } else if (Math.round(Math.abs(this.f7742j.getY() - motionEvent.getY())) > this.f7740h && z10) {
                            this.f7755w = 3;
                            z10 = true;
                            if (this.f7755w == 3) {
                                ap apVar2 = new ap(this, y6);
                                this.f7737d.d(apVar2);
                                arVar = apVar2.f7726a;
                                if (arVar != null) {
                                    com.google.android.libraries.navigation.internal.ov.i iVar2 = this.f7739f;
                                    ac acVar2 = arVar.f7732b;
                                    iVar2.l(arVar.f7731a, (float) acVar2.f7661a, (float) acVar2.f7662b, true);
                                }
                            }
                            this.f7735b = motionEvent.getX();
                            this.f7736c = motionEvent.getY();
                        }
                    } else {
                        if (this.f7755w == 3) {
                            ap apVar3 = new ap(this, y6);
                            this.f7737d.d(apVar3);
                            arVar = apVar3.f7726a;
                            if (arVar != null) {
                                com.google.android.libraries.navigation.internal.ov.i iVar3 = this.f7739f;
                                ac acVar3 = arVar.f7732b;
                                iVar3.l(arVar.f7731a, (float) acVar3.f7661a, (float) acVar3.f7662b, true);
                            }
                        }
                        this.f7735b = motionEvent.getX();
                        this.f7736c = motionEvent.getY();
                    }
                }
            } else {
                if (!z11 || this.f7755w != 2) {
                    this.f7742j = null;
                    this.f7755w = 1;
                    return this.f7742j == null ? false : false;
                }
                ao aoVar = new ao(this, z9 ? new ac(motionEvent.getX(), motionEvent.getY()) : null);
                this.f7737d.d(aoVar);
                ar arVar2 = aoVar.f7723a;
                if (arVar2 != null) {
                    com.google.android.libraries.navigation.internal.ov.i iVar4 = this.f7739f;
                    ac acVar4 = arVar2.f7732b;
                    iVar4.l(arVar2.f7731a, (float) acVar4.f7661a, (float) acVar4.f7662b, true);
                }
                this.f7742j = null;
                this.f7755w = 1;
            }
        } else {
            this.f7745m.a();
            com.google.android.libraries.navigation.internal.aad.s.k(this.f7737d, "worldStateProvider");
            String str = f7734g;
            com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
            com.google.android.libraries.navigation.internal.aad.ak akVarK = this.f7737d.c().k();
            synchronized (this) {
                a aVar2 = this.f7750r;
                z6 = aVar2.f30289a;
                z7 = aVar2.f30293e;
                z8 = aVar2.f30291c;
            }
            if (com.google.android.libraries.navigation.internal.aad.p.f(str, 3)) {
                String.valueOf(this.f7742j);
                String.valueOf(motionEvent);
                String.valueOf(this.f7739f);
                String.valueOf(this.f7737d);
            }
            if (this.f7742j != null && motionEvent.getAction() == 1) {
                com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                if (!z8 || this.f7755w != 2) {
                    com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                    this.f7742j = null;
                    this.f7755w = 1;
                    return this.f7742j == null ? false : false;
                }
                com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                if (z6) {
                    com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                    E(1.0f, new ac(motionEvent.getX(), motionEvent.getY()), 330);
                } else {
                    com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                    E(1.0f, null, 330);
                }
                com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                this.f7742j = null;
                this.f7755w = 1;
            } else if (this.f7742j == null && motionEvent.getAction() == 2) {
                float y7 = motionEvent.getY() - this.f7736c;
                float x7 = motionEvent.getX() - this.f7735b;
                com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                if (this.f7755w == 2) {
                    float fAbs2 = Math.abs(y7);
                    float f8 = this.f7741i;
                    if (fAbs2 >= f8 || Math.abs(x7) >= f8) {
                        if (this.f7755w == 3 && z7) {
                            float height = y7 / akVarK.getHeight();
                            com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                            E(height * 6.0f, null, 0);
                        }
                        this.f7735b = motionEvent.getX();
                        this.f7736c = motionEvent.getY();
                        if (com.google.android.libraries.navigation.internal.aad.p.f(str, 3)) {
                            return true;
                        }
                    } else {
                        int iRound = Math.round(Math.abs(this.f7742j.getY() - motionEvent.getY()));
                        com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                        if (iRound > this.f7740h && z7) {
                            this.f7755w = 3;
                            z7 = true;
                            if (this.f7755w == 3) {
                                float height2 = y7 / akVarK.getHeight();
                                com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                                E(height2 * 6.0f, null, 0);
                            }
                            this.f7735b = motionEvent.getX();
                            this.f7736c = motionEvent.getY();
                            if (com.google.android.libraries.navigation.internal.aad.p.f(str, 3)) {
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.f7755w == 3) {
                        float height3 = y7 / akVarK.getHeight();
                        com.google.android.libraries.navigation.internal.aad.p.f(str, 3);
                        E(height3 * 6.0f, null, 0);
                    }
                    this.f7735b = motionEvent.getX();
                    this.f7736c = motionEvent.getY();
                    if (com.google.android.libraries.navigation.internal.aad.p.f(str, 3)) {
                        return true;
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        this.f7745m.a();
        com.google.android.libraries.navigation.internal.aad.p.f(f7734g, 3);
        int x6 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f7739f;
        if (iVar == null) {
            return true;
        }
        iVar.g(x6, y6);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void p(@NonNull com.google.android.libraries.navigation.internal.ov.i iVar) {
        this.f7745m.a();
        this.f7739f = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean q(com.google.android.libraries.navigation.internal.ov.n nVar) {
        this.f7745m.a();
        return J(nVar.a(), nVar.f30251e, nVar.f30252f);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean r(com.google.android.libraries.navigation.internal.ov.n nVar) {
        this.f7745m.a();
        com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().I();
        this.f7749q = true;
        return J(nVar.a(), nVar.f30251e, nVar.f30252f);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean s(com.google.android.libraries.navigation.internal.ov.n nVar, boolean z6) {
        this.f7745m.a();
        N(z6, nVar.b(), nVar.f30251e, nVar.f30252f);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean t(com.google.android.libraries.navigation.internal.ov.n nVar, boolean z6) {
        this.f7745m.a();
        this.f7748p = true;
        N(z6, nVar.b(), nVar.f30251e, nVar.f30252f);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean u(com.google.android.libraries.navigation.internal.ov.n nVar) {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean v(com.google.android.libraries.navigation.internal.ov.n nVar) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean w(com.google.android.libraries.navigation.internal.ov.n nVar) {
        this.f7745m.a();
        return K(nVar.c());
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean x(com.google.android.libraries.navigation.internal.ov.n nVar) {
        this.f7745m.a();
        synchronized (this) {
            this.f7747o = this.f7750r.f30294f;
        }
        return K(nVar.c());
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void z(com.google.android.libraries.navigation.internal.ov.q qVar) {
    }
}
