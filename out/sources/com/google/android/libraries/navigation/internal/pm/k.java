package com.google.android.libraries.navigation.internal.pm;

import android.view.MotionEvent;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.ov.l;
import com.google.android.libraries.navigation.internal.ov.n;
import com.google.android.libraries.navigation.internal.ov.q;
import com.google.android.libraries.navigation.internal.ov.r;
import com.google.android.libraries.navigation.internal.ov.u;
import com.google.android.libraries.navigation.internal.yw.am;
import com.google.android.libraries.navigation.internal.yw.ao;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends com.google.android.libraries.navigation.internal.ov.e implements com.google.android.libraries.navigation.internal.ov.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f32171a = Math.log(2.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f32172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pr.a f32173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f32174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ov.i f32175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f32176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f32177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f32178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f32180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f32181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f32182l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f32184n = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final u f32183m = new u();

    public k(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar, e eVar2, float f7) {
        this.f32174d = eVar2;
        this.f32173c = new com.google.android.libraries.navigation.internal.pr.a(bVar, eVar);
        this.f32172b = Math.round(f7 * 20.0f);
    }

    private final boolean A(float f7, float f8, float f9) {
        if (!this.f32183m.f30295g) {
            return false;
        }
        if (E()) {
            this.f32174d.u(f7);
        } else {
            this.f32174d.v(f8, f9, f7);
        }
        this.f32173c.a(ao.ROLL, this.f32174d.f32139b.f30062k);
        return true;
    }

    private final boolean B(boolean z6, float f7, float f8, float f9) {
        float fJ;
        if (z6 && this.f32179i) {
            return true;
        }
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar == null) {
            return false;
        }
        com.google.android.libraries.navigation.internal.ol.e eVar = this.f32174d.f32139b.f30065n;
        float fC = iVar.c() * eVar.a();
        float fB = this.f32175e.b() * eVar.b();
        if (z6) {
            if (this.f32183m.f30292d) {
                e eVar2 = this.f32174d;
                com.google.android.libraries.navigation.internal.pr.a aVar = this.f32173c;
                float fM = eVar2.m(-1.0f, 330);
                aVar.a(ao.PINCH_CLOSED, eVar2.f32139b.f30062k);
                this.f32175e.l(fM, fC, fB, true);
            }
        } else if (this.f32183m.f30290b) {
            float fLog = (float) (Math.log(f7) / f32171a);
            if (this.f32179i && f7 > 0.999f && f7 < 1.001001f) {
                fLog = 0.0f;
            }
            if (E()) {
                fJ = this.f32174d.j(fLog);
                f8 = fC;
                f9 = fB;
            } else {
                fJ = this.f32174d.l(fLog, f8, f9);
            }
            if (fLog > 0.0f) {
                this.f32173c.a(ao.PINCH_OPEN, this.f32174d.f32139b.f30062k);
            } else if (fLog < 0.0f) {
                this.f32173c.a(ao.PINCH_CLOSED, this.f32174d.f32139b.f30062k);
            }
            this.f32175e.l(fJ, f8, f9, !this.f32179i);
        }
        return true;
    }

    private final boolean C(n nVar) {
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar == null) {
            return false;
        }
        float f7 = nVar.f30251e;
        float f8 = nVar.f30252f;
        float f9 = nVar.f30253g;
        float fC = iVar.c();
        float fB = this.f32175e.b() / 2.0f;
        return A((float) ((((double) ((f7 - f9) * Math.signum(f8 - fB))) * 3.141592653589793d) / 256.0d), fC / 2.0f, fB);
    }

    private final boolean D(float f7) {
        if (!this.f32183m.f30294f) {
            return false;
        }
        float f8 = -f7;
        this.f32174d.t(f8);
        if (f8 > 0.0f) {
            this.f32173c.b(ao.TWO_FINGER_DRAG, am.f42017d, this.f32174d.f32139b.f30062k);
            return true;
        }
        this.f32173c.b(ao.TWO_FINGER_DRAG, am.f42018e, this.f32174d.f32139b.f30062k);
        return true;
    }

    private final boolean E() {
        if (this.f32181k) {
            return true;
        }
        if (this.f32182l) {
            return this.f32180j || this.f32179i;
        }
        return false;
    }

    private final boolean F() {
        return this.f32182l;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, com.google.android.libraries.navigation.internal.ov.d
    public final void a(MotionEvent motionEvent) {
        com.google.android.libraries.navigation.internal.ov.i iVar;
        if (this.f32184n != 1 || (iVar = this.f32175e) == null) {
            return;
        }
        iVar.f(motionEvent.getX(), motionEvent.getY());
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, com.google.android.libraries.navigation.internal.ov.d
    public final boolean b(MotionEvent motionEvent) {
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar != null) {
            iVar.i(motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, com.google.android.libraries.navigation.internal.ov.d
    public final boolean c(MotionEvent motionEvent) {
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar != null) {
            iVar.j(motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, com.google.android.libraries.navigation.internal.ov.d
    public final boolean d(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, com.google.android.libraries.navigation.internal.ov.d
    public final void e() {
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar != null) {
            iVar.h();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, com.google.android.libraries.navigation.internal.ov.d
    public final void f() {
        this.f32174d.s();
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar != null) {
            iVar.d();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, com.google.android.libraries.navigation.internal.ov.d
    public final void h(MotionEvent motionEvent, MotionEvent motionEvent2, float f7, float f8) {
        l lVar;
        if (E()) {
            return;
        }
        if (!this.f32183m.f30289a) {
            com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
            if (iVar == null || (lVar = ((j) iVar).f32164c) == null) {
                return;
            }
            lVar.f();
            return;
        }
        this.f32174d.q(f7, f8);
        this.f32173c.a(ao.DRAG, this.f32174d.f32139b.f30062k);
        com.google.android.libraries.navigation.internal.ov.i iVar2 = this.f32175e;
        if (iVar2 != null) {
            iVar2.k();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, com.google.android.libraries.navigation.internal.ov.d
    public final void j() {
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar != null) {
            iVar.e();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void k(n nVar) {
        A(nVar.a(), nVar.f30251e, nVar.f30252f);
        this.f32180j = false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void l(n nVar, boolean z6) {
        this.f32179i = false;
        B(z6, nVar.b(), nVar.f30251e, nVar.f30252f);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void m(n nVar) {
        C(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void n(n nVar) {
        D(nVar.c());
        this.f32181k = false;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void o(com.google.android.libraries.navigation.internal.pu.a aVar) {
        boolean z6 = aVar != com.google.android.libraries.navigation.internal.pu.a.OFF;
        this.f32182l = z6;
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar != null) {
            boolean z7 = !z6;
            n nVar = ((j) iVar).f32163b;
            nVar.f30261o = z7;
            com.google.android.libraries.navigation.internal.ov.b bVar = nVar.f30250d;
            if (bVar instanceof r) {
                ((r) bVar).f30287e = z7;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        this.f32184n = 2;
        this.f32176f = motionEvent.getX();
        this.f32177g = motionEvent.getY();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5 A[PHI: r4
  0x00b5: PHI (r4v1 int) = (r4v0 int), (r4v9 int) binds: [B:39:0x00af, B:42:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    @Override // com.google.android.libraries.navigation.internal.ov.e, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        int action;
        float y6;
        float fJ;
        com.google.android.libraries.navigation.internal.ov.i iVar;
        float x6;
        float y7;
        boolean z6 = false;
        if (this.f32184n == 1) {
            return false;
        }
        this.f32174d.o();
        int action2 = motionEvent.getAction();
        if (action2 != 1) {
            action = motionEvent.getAction();
            if (this.f32175e != null) {
                if (this.f32184n == 2 && Math.round(Math.abs(this.f32177g - motionEvent.getY())) > this.f32172b) {
                    this.f32184n = 3;
                    this.f32178h = motionEvent.getY();
                }
                if (this.f32184n == 3) {
                    if (action == 2) {
                        if (this.f32183m.f30293e) {
                            y6 = motionEvent.getY() - this.f32178h;
                            int i7 = -this.f32175e.b();
                            e eVar = this.f32174d;
                            z6 = action == 1;
                            fJ = eVar.j(-((y6 / i7) * 4.0f));
                            if (z6) {
                                fJ += this.f32174d.k();
                            }
                            if (y6 > 0.0f) {
                                this.f32173c.a(ao.PINCH_OPEN, this.f32174d.f32139b.f30062k);
                            } else if (y6 < 0.0f) {
                                this.f32173c.a(ao.PINCH_CLOSED, this.f32174d.f32139b.f30062k);
                            }
                            this.f32175e.l(fJ, this.f32176f, this.f32177g, z6);
                            this.f32178h = motionEvent.getY();
                            z6 = true;
                        }
                    } else if (action == 1) {
                        action = 1;
                        if (this.f32183m.f30293e) {
                            y6 = motionEvent.getY() - this.f32178h;
                            int i8 = -this.f32175e.b();
                            e eVar2 = this.f32174d;
                            if (action == 1) {
                            }
                            fJ = eVar2.j(-((y6 / i8) * 4.0f));
                            if (z6) {
                                fJ += this.f32174d.k();
                            }
                            if (y6 > 0.0f) {
                                this.f32173c.a(ao.PINCH_OPEN, this.f32174d.f32139b.f30062k);
                            } else if (y6 < 0.0f) {
                                this.f32173c.a(ao.PINCH_CLOSED, this.f32174d.f32139b.f30062k);
                            }
                            this.f32175e.l(fJ, this.f32176f, this.f32177g, z6);
                            this.f32178h = motionEvent.getY();
                            z6 = true;
                        }
                    }
                }
            }
        } else if (this.f32184n != 3) {
            if (this.f32183m.f30291c && (iVar = this.f32175e) != null) {
                if (F()) {
                    com.google.android.libraries.navigation.internal.ol.e eVar3 = this.f32174d.f32139b.f30065n;
                    x6 = iVar.c() * eVar3.a();
                    y7 = this.f32175e.b() * eVar3.b();
                } else {
                    x6 = motionEvent.getX();
                    y7 = motionEvent.getY();
                }
                float fM = F() ? this.f32174d.m(1.0f, 330) : this.f32174d.w(x6, y7);
                this.f32173c.a(ao.DOUBLE_TAP, this.f32174d.f32139b.f30062k);
                com.google.android.libraries.navigation.internal.ov.i iVar2 = this.f32175e;
                if (iVar2 != null) {
                    iVar2.l(fM, x6, y7, true);
                }
                z6 = true;
            }
            action2 = 1;
        } else {
            action2 = 1;
            action = motionEvent.getAction();
            if (this.f32175e != null) {
                if (this.f32184n == 2) {
                    this.f32184n = 3;
                    this.f32178h = motionEvent.getY();
                }
                if (this.f32184n == 3) {
                    if (action == 2) {
                        if (this.f32183m.f30293e) {
                            y6 = motionEvent.getY() - this.f32178h;
                            int i9 = -this.f32175e.b();
                            e eVar4 = this.f32174d;
                            if (action == 1) {
                            }
                            fJ = eVar4.j(-((y6 / i9) * 4.0f));
                            if (z6) {
                                fJ += this.f32174d.k();
                            }
                            if (y6 > 0.0f) {
                                this.f32173c.a(ao.PINCH_OPEN, this.f32174d.f32139b.f30062k);
                            } else if (y6 < 0.0f) {
                                this.f32173c.a(ao.PINCH_CLOSED, this.f32174d.f32139b.f30062k);
                            }
                            this.f32175e.l(fJ, this.f32176f, this.f32177g, z6);
                            this.f32178h = motionEvent.getY();
                            z6 = true;
                        }
                    } else if (action == 1) {
                        action = 1;
                        if (this.f32183m.f30293e) {
                            y6 = motionEvent.getY() - this.f32178h;
                            int i10 = -this.f32175e.b();
                            e eVar5 = this.f32174d;
                            if (action == 1) {
                            }
                            fJ = eVar5.j(-((y6 / i10) * 4.0f));
                            if (z6) {
                                fJ += this.f32174d.k();
                            }
                            if (y6 > 0.0f) {
                                this.f32173c.a(ao.PINCH_OPEN, this.f32174d.f32139b.f30062k);
                            } else if (y6 < 0.0f) {
                                this.f32173c.a(ao.PINCH_CLOSED, this.f32174d.f32139b.f30062k);
                            }
                            this.f32175e.l(fJ, this.f32176f, this.f32177g, z6);
                            this.f32178h = motionEvent.getY();
                            z6 = true;
                        }
                    }
                }
            }
        }
        if (action2 == 1 || action2 == 3) {
            this.f32184n = 1;
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.e, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar == null) {
            return true;
        }
        iVar.g(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void p(com.google.android.libraries.navigation.internal.ov.i iVar) {
        this.f32175e = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean q(n nVar) {
        return A(nVar.a(), nVar.f30251e, nVar.f30252f);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean r(n nVar) {
        if (this.f32183m.f30295g) {
            this.f32180j = true;
        }
        return A(nVar.a(), nVar.f30251e, nVar.f30252f);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean s(n nVar, boolean z6) {
        return B(z6, nVar.b(), nVar.f30251e, nVar.f30252f);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean t(n nVar, boolean z6) {
        this.f32179i = true;
        return B(z6, nVar.b(), nVar.f30251e, nVar.f30252f);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean u(n nVar) {
        return C(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean v(n nVar) {
        return C(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean w(n nVar) {
        return D(nVar.c());
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final boolean x(n nVar) {
        if (this.f32183m.f30294f) {
            this.f32181k = true;
        }
        return D(nVar.c());
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final u y() {
        return this.f32183m;
    }

    @Override // com.google.android.libraries.navigation.internal.ov.j
    public final void z(q qVar) {
        com.google.android.libraries.navigation.internal.ov.i iVar = this.f32175e;
        if (iVar == null) {
            return;
        }
        bg bgVar = qVar.f30282a;
        float[] fArr = {bgVar.f3713b, bgVar.f3714c, qVar.f30283b, qVar.f30284c};
        boolean z6 = this.f32184n == 3;
        if (z6) {
            float f7 = fArr[1];
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = (f7 / iVar.b()) * 4.0f;
        } else {
            fArr[0] = -fArr[0];
            fArr[1] = -fArr[1];
        }
        if (E()) {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
        } else if (!this.f32183m.f30289a && (fArr[0] != 0.0f || fArr[1] != 0.0f)) {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
        }
        if (fArr[2] != 0.0f) {
            if (z6) {
                if (!this.f32183m.f30293e) {
                    fArr[2] = 0.0f;
                }
            } else if (!this.f32183m.f30290b) {
                fArr[2] = 0.0f;
            }
        }
        if (!this.f32183m.f30295g && fArr[3] != 0.0f) {
            fArr[3] = 0.0f;
        }
        this.f32174d.r(fArr);
    }
}
