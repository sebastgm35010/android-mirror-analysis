package com.google.android.libraries.navigation.internal.ov;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class n {
    private final ArrayDeque A;
    private long B;
    private float C;
    private float D;
    private float E;
    private float F;
    private float G;
    private float H;
    private float I;
    private float J;
    private float K;
    private float L;
    private float M;
    private float N;
    private float O;
    private final bg P;
    private final bg Q;
    private final bg R;
    private boolean S;
    private boolean T;
    private final boolean U;
    private float V;
    private float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MotionEvent f30247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MotionEvent f30248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f30249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f30250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f30251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f30252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f30253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f30254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f30255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f30256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f30257k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f30258l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f30259m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f30260n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f30261o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f30262p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final VelocityTracker f30263q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public q f30264r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f30265s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final j f30266t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final View f30267u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Context f30268v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f30269w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final b f30270x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final b f30271y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final b f30272z;

    public n(j jVar, View view) {
        ArrayList arrayList = new ArrayList();
        this.f30269w = arrayList;
        this.f30249c = new ArrayList();
        this.A = new ArrayDeque();
        this.P = new bg();
        this.Q = new bg();
        this.R = new bg();
        this.f30261o = true;
        this.f30262p = 0L;
        Context context = view.getContext();
        this.f30268v = context;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f30256j = viewConfiguration.getScaledEdgeSlop();
        this.f30266t = jVar;
        this.f30267u = view;
        float f7 = 160.0f;
        this.V = 160.0f;
        this.W = 160.0f;
        if (context != null) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            this.V = displayMetrics.xdpi;
            f7 = displayMetrics.ydpi;
            this.W = f7;
        }
        v vVar = new v(2, jVar, this.V, f7);
        this.f30271y = vVar;
        arrayList.add(vVar);
        v vVar2 = new v(3, jVar, this.V, this.W);
        this.f30272z = vVar2;
        arrayList.add(vVar2);
        arrayList.add(new w(jVar, this.V, this.W, viewConfiguration.getScaledTouchSlop()));
        boolean z6 = !context.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch.distinct");
        this.U = z6;
        if (z6) {
            t tVar = new t(jVar, this.V, this.W);
            this.f30250d = tVar;
            arrayList.add(tVar);
        } else {
            r rVar = new r(jVar, this.V, this.W);
            this.f30250d = rVar;
            arrayList.add(rVar);
        }
        s sVar = new s(jVar, this.V, this.W);
        this.f30270x = sVar;
        arrayList.add(sVar);
        f fVar = new f(context, jVar, new Handler(Looper.getMainLooper()));
        this.f30265s = fVar;
        fVar.f30233x = true;
        fVar.f30221l = jVar;
        this.f30263q = VelocityTracker.obtain();
    }

    public static float d(float f7, float f8) {
        if (f8 == 0.0f) {
            return 1.0f;
        }
        return (float) (1.0d / (Math.exp(((Math.abs(f7) / Math.abs(f8)) - 2.0f) * (-2.0f)) + 1.0d));
    }

    private static boolean m(b bVar) {
        return bVar.f30206b;
    }

    public final float a() {
        float f7 = 0.0f;
        if (m(this.f30250d)) {
            MotionEvent motionEvent = this.f30248b;
            ar.q(motionEvent);
            MotionEvent motionEvent2 = this.f30247a;
            ar.q(motionEvent2);
            if (motionEvent.getPointerCount() == motionEvent2.getPointerCount()) {
                if (!this.T) {
                    this.M = b.a(h.a(motionEvent2.getX(0), motionEvent2.getY(0), motionEvent2.getX(motionEvent2.getPointerCount() - 1), motionEvent2.getY(motionEvent2.getPointerCount() - 1)), h.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(motionEvent.getPointerCount() - 1), motionEvent.getY(motionEvent.getPointerCount() - 1))) * 57.295776f;
                    this.T = true;
                }
                f7 = this.M;
            }
        }
        return this.f30261o ? f7 : f7 * d(this.O, this.N);
    }

    public final float b() {
        if (!m(this.f30270x)) {
            return 1.0f;
        }
        MotionEvent motionEvent = this.f30248b;
        ar.q(motionEvent);
        MotionEvent motionEvent2 = this.f30247a;
        ar.q(motionEvent2);
        if (motionEvent.getPointerCount() != motionEvent2.getPointerCount()) {
            return 1.0f;
        }
        float f7 = this.K;
        if (f7 != -1.0f) {
            return f7;
        }
        float fHypot = this.G;
        if (fHypot == -1.0f) {
            fHypot = (float) Math.hypot(this.E, this.F);
            this.G = fHypot;
        }
        float fHypot2 = this.H;
        if (fHypot2 == -1.0f) {
            fHypot2 = (float) Math.hypot(this.C, this.D);
            this.H = fHypot2;
        }
        if (fHypot == 0.0f || fHypot2 == 0.0f) {
            return 1.0f;
        }
        float f8 = fHypot / fHypot2;
        this.K = f8;
        return f8;
    }

    public final float c() {
        if (!m(this.f30271y)) {
            return 0.0f;
        }
        if (!this.S) {
            this.L = (this.J - this.I) * 0.25f;
            this.S = true;
        }
        return this.L;
    }

    public final EnumSet e() {
        EnumSet enumSetNoneOf = EnumSet.noneOf(m.class);
        if (this.f30271y.f30206b || this.f30272z.f30206b) {
            enumSetNoneOf.add(m.TILT);
        } else if (!this.U) {
            enumSetNoneOf.add(m.PAN);
        }
        if (this.f30270x.f30206b) {
            enumSetNoneOf.add(m.ZOOM);
        }
        if (this.f30250d.f30206b && !this.U) {
            enumSetNoneOf.add(m.ROTATE);
        }
        return enumSetNoneOf;
    }

    public final void f(MotionEvent motionEvent) {
        float f7 = this.f30257k;
        float f8 = this.f30258l;
        float x6 = motionEvent.getX(0);
        float y6 = motionEvent.getY(0);
        float x7 = motionEvent.getX(motionEvent.getPointerCount() - 1);
        int pointerCount = motionEvent.getPointerCount() - 1;
        float f9 = this.f30256j;
        float y7 = motionEvent.getY(pointerCount);
        boolean z6 = x6 < f9 || y6 < f9 || x6 > f7 || y6 > f8;
        boolean z7 = x7 < f9 || y7 < f9 || x7 > f7 || y7 > f8;
        if (z6 && z7) {
            this.f30251e = -1.0f;
            this.f30252f = -1.0f;
            this.f30259m = true;
        } else if (z6) {
            this.f30251e = motionEvent.getX(motionEvent.getPointerCount() - 1);
            this.f30252f = motionEvent.getY(motionEvent.getPointerCount() - 1);
            this.f30259m = true;
        } else if (!z7) {
            this.f30260n = true;
            this.f30259m = false;
        } else {
            this.f30251e = motionEvent.getX(0);
            this.f30252f = motionEvent.getY(0);
            this.f30259m = true;
        }
    }

    public final void g() {
        int size = this.f30249c.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = (b) this.f30249c.get(i7);
            ar.o(bVar.f30206b, "Ending inactive gesture: %s", bVar);
            bVar.b(this);
        }
        this.f30249c.clear();
    }

    public final void h() {
        this.f30247a = null;
        this.f30248b = null;
        this.f30259m = false;
        this.f30260n = false;
        this.f30249c.clear();
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            ((h) it.next()).d();
        }
        this.A.clear();
        int size = this.f30269w.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = (b) this.f30269w.get(i7);
            if (bVar.f30206b) {
                bVar.b(this);
            }
        }
    }

    public final void i(MotionEvent motionEvent) {
        this.f30248b = MotionEvent.obtain(motionEvent);
        this.G = -1.0f;
        this.H = -1.0f;
        this.K = -1.0f;
        this.L = 0.0f;
        this.S = false;
        this.T = false;
        MotionEvent motionEvent2 = this.f30247a;
        ar.q(motionEvent2);
        float x6 = motionEvent2.getX(0);
        float y6 = motionEvent2.getY(0);
        float x7 = motionEvent2.getX(motionEvent2.getPointerCount() - 1);
        float y7 = motionEvent2.getY(motionEvent2.getPointerCount() - 1);
        float x8 = motionEvent.getX(0);
        float y8 = motionEvent.getY(0);
        float x9 = motionEvent.getX(motionEvent.getPointerCount() - 1);
        float f7 = x7 - x6;
        float f8 = x9 - x8;
        float y9 = motionEvent.getY(motionEvent.getPointerCount() - 1);
        float f9 = y9 - y8;
        this.C = f7;
        this.D = y7 - y6;
        this.E = f8;
        this.F = f9;
        this.I = y6;
        this.J = y8;
        this.f30251e = (f8 * 0.5f) + x8;
        this.f30252f = (f9 * 0.5f) + y8;
        this.f30253g = (f7 * 0.5f) + x6;
        motionEvent.getEventTime();
        motionEvent2.getEventTime();
        this.f30254h = motionEvent.getPressure(0) + motionEvent.getPressure(motionEvent.getPointerCount() - 1);
        this.f30255i = motionEvent2.getPressure(0) + motionEvent2.getPressure(motionEvent2.getPointerCount() - 1);
        this.P.p(this.C, this.D);
        this.Q.p(x8 - x6, y8 - y6);
        this.R.p(x9 - x7, y9 - y7);
        bg bgVar = this.P;
        this.N = bgVar.c(this.R) - bgVar.c(this.Q);
        bg bgVar2 = bg.f3712a;
        this.O = bg.a(bgVar2, this.P, this.R) - bg.a(bgVar2, this.P, this.Q);
    }

    public final boolean j() {
        return !this.f30249c.isEmpty();
    }

    public final boolean k(MotionEvent motionEvent) {
        return motionEvent.getEventTime() <= this.f30262p + 100;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    public final void l(MotionEvent motionEvent) {
        boolean z6;
        int i7;
        int action = motionEvent.getAction();
        if (this.A.isEmpty()) {
            this.B = motionEvent.getEventTime();
        }
        this.A.addLast(new h(motionEvent));
        if (this.A.size() > 20) {
            ((h) this.A.removeFirst()).d();
        }
        while (((h) this.A.getLast()).f30239c - ((h) this.A.getFirst()).f30239c >= 250 && this.A.size() > 3) {
            ((h) this.A.removeFirst()).d();
        }
        if (action == 1) {
            z6 = true;
        } else {
            if (action == 3) {
                this.f30260n = false;
            } else if (action == 6 || action == 262) {
                z6 = true;
            }
            z6 = false;
        }
        if (this.f30260n) {
            int size = this.f30269w.size();
            for (int i8 = 0; i8 < size; i8++) {
                b bVar = (b) this.f30269w.get(i8);
                if (!bVar.f30206b) {
                    long j7 = this.B;
                    ArrayDeque arrayDeque = this.A;
                    List list = this.f30249c;
                    if (bVar.e() && !list.isEmpty()) {
                        i7 = 1;
                        break;
                    }
                    int size2 = list.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size2) {
                            if (z6 == bVar.g()) {
                                i7 = bVar.i(j7, arrayDeque, list);
                                break;
                            }
                            break;
                        } else if (((b) list.get(i9)).e()) {
                            ar.k(list.size() == 1);
                        } else {
                            i9++;
                        }
                        i7 = 1;
                        break;
                    }
                    int i10 = i7 - 1;
                    if (i10 == 1) {
                        break;
                    }
                    if (i10 != 2) {
                        continue;
                    } else {
                        if (bVar.f30206b) {
                            throw new IllegalStateException("Gesture already active: ".concat(bVar.getClass().getName()));
                        }
                        boolean zD = bVar.d(this);
                        bVar.f30206b = zD;
                        if (zD) {
                            this.f30249c.add(bVar);
                        }
                    }
                }
            }
        }
        if (z6) {
            g();
            this.f30260n = false;
        }
    }
}
