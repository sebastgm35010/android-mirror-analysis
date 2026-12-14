package com.google.android.libraries.navigation.internal.pz;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.opengl.GLES20;
import android.view.WindowManager;
import androidx.tracing.Trace;
import androidx.work.WorkRequest;
import com.google.android.libraries.geo.mapcore.renderer.bg;
import com.google.android.libraries.geo.mapcore.renderer.bh;
import com.google.android.libraries.geo.mapcore.renderer.bt;
import com.google.android.libraries.geo.mapcore.renderer.bw;
import com.google.android.libraries.geo.mapcore.renderer.dy;
import com.google.android.libraries.geo.mapcore.renderer.ew;
import com.google.android.libraries.navigation.internal.abd.dd;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class al extends dy implements bh {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f33031q = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33032t = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pz.al");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float[] f33033u = {0.93f, 0.93f, 0.93f, 1.0f};
    private boolean A;
    private final com.google.android.libraries.geo.mapcore.renderer.aj B;
    private final br C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bt f33034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ak f33035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f33036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.my.a f33037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bg f33038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.jx.c f33039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f33040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f33041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.of.c f33042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bw f33043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f33044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f33045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final br f33046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final br f33047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.os.b f33048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ai f33049p;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f33050v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final cm f33051w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f33052x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Executor f33053y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f33054z;

    public al(Resources resources, Context context, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.my.a aVar, bt btVar, cm cmVar, com.google.android.libraries.navigation.internal.jx.c cVar, Executor executor, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.kc.b bVar2, final com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.geo.mapcore.renderer.aj ajVar) {
        super(resources.getDisplayMetrics().widthPixels, resources.getDisplayMetrics().heightPixels);
        this.f33050v = new ArrayList();
        this.f33054z = false;
        this.f33040g = false;
        this.A = true;
        this.f33049p = new ai(this);
        com.google.android.libraries.navigation.internal.ya.bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pz.aa
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                int i7 = al.f33031q;
                return Boolean.valueOf(((dd) aVar2.a()).f10172f);
            }
        });
        this.f33046m = com.google.android.libraries.navigation.internal.ya.bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pz.ab
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Integer.valueOf(((dd) aVar2.a()).f10174h);
            }
        });
        this.C = com.google.android.libraries.navigation.internal.ya.bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pz.ac
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                int i7 = al.f33031q;
                return Boolean.valueOf(((dd) aVar2.a()).f10178l);
            }
        });
        this.f33047n = com.google.android.libraries.navigation.internal.ya.bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pz.ad
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                int i7 = al.f33031q;
                return Boolean.valueOf(((dd) aVar2.a()).f10180n);
            }
        });
        this.f33036c = bVar;
        this.f33037d = aVar;
        this.f33034a = btVar;
        if (btVar != null) {
            btVar.s(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pz.ae
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.libraries.navigation.internal.of.c cVar2 = this.f33026a.f33042i;
                    if (cVar2 != null) {
                        cVar2.f();
                    }
                }
            });
            btVar.t(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pz.af
                @Override // java.lang.Runnable
                public final void run() {
                    bg bgVar;
                    al alVar = this.f33027a;
                    if (!((Boolean) alVar.f33047n.a()).booleanValue() || (bgVar = alVar.f33038e) == null) {
                        return;
                    }
                    bgVar.g();
                }
            });
        }
        this.f33051w = cmVar;
        this.f33039f = cVar;
        this.f33053y = executor;
        this.f33041h = eVar;
        this.B = ajVar;
        this.f33044k = (int) (context instanceof Activity ? ((Activity) context).getWindowManager().getDefaultDisplay().getRefreshRate() : ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRefreshRate());
        this.f33045l = bVar2;
        this.f33043j = new bw(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pz.ag
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.of.c cVar2 = this.f33028a.f33042i;
                if (cVar2 != null) {
                    cVar2.a();
                }
            }
        });
        float[] fArr = f33033u;
        q(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    private static void r(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) f33032t.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1078)).w("GL error set on entry to %s, error=%d", str, iGlGetError);
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final com.google.android.libraries.geo.mapcore.renderer.aj a() {
        return this.B;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final void b() {
        this.f33034a.k();
        com.google.android.libraries.navigation.internal.jx.c cVar = this.f33039f;
        cVar.f27208e = cVar.f27204a.c() - cVar.f27207d;
        int i7 = cVar.f27206c + 1;
        if (i7 >= 100) {
            cVar.f27206c = 0;
        } else {
            cVar.f27206c = i7;
        }
        cVar.f27212i.a();
        long j7 = cVar.f27208e;
        if (j7 <= 16) {
            cVar.f27217n++;
        }
        if (j7 <= 33) {
            cVar.f27216m++;
        }
        if (j7 > 50) {
            cVar.f27218o++;
        }
        cVar.f27215l++;
        int iMin = Math.min(99, (int) j7);
        if (iMin >= 0 && iMin < 100) {
            int[] iArr = cVar.f27205b;
            iArr[iMin] = iArr[iMin] + 1;
            cVar.f27211h++;
        }
        cVar.f27209f += cVar.f27208e;
        cVar.f27210g++;
        Iterator it = cVar.f27214k.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.jx.a) it.next()).a();
        }
        com.google.android.libraries.navigation.internal.of.c cVar2 = this.f33042i;
        ar.q(cVar2);
        cVar2.b();
        if (this.A) {
            this.A = false;
            this.f33053y.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pz.z
                @Override // java.lang.Runnable
                public final void run() {
                    bg bgVar = this.f33182a.f33038e;
                    ar.q(bgVar);
                    bgVar.setTransparent(false);
                }
            });
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final void c() {
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final void d(int i7, int i8) {
        if (i7 <= 0 || i8 <= 0) {
            return;
        }
        r("onSurfaceChanged");
        this.f4941r = new com.google.android.libraries.geo.mapcore.renderer.g(i7, i8);
        this.f33034a.i();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final void e() {
        r("onSurfaceCreated");
        if (this.f33054z) {
            ak akVar = this.f33035b;
            if (akVar != null) {
                akVar.au();
            }
            synchronized (this.f33050v) {
                try {
                    Iterator it = this.f33050v.iterator();
                    while (it.hasNext()) {
                        ((aj) it.next()).au();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f33054z = true;
        this.f33034a.j();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final void f() {
    }

    public final void g(aj ajVar) {
        synchronized (this.f33050v) {
            try {
                if (this.f33050v.contains(ajVar)) {
                    return;
                }
                this.f33050v.add(ajVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(boolean z6) {
        ar.q(this.f33042i);
        if (z6) {
            this.f33042i.e();
        } else {
            this.f33042i.d();
        }
    }

    public final void i(aj ajVar) {
        synchronized (this.f33050v) {
            this.f33050v.remove(ajVar);
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final void j() {
        this.f33034a.w();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final boolean k() {
        return ((Boolean) this.C.a()).booleanValue() && this.f33034a.x();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.dy
    public final boolean l() {
        return this.f33040g;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final boolean m() {
        if (!this.f33040g) {
            this.f33040g = true;
        }
        this.f33036c.e();
        ar.q(this.f33042i);
        com.google.android.libraries.navigation.internal.jx.c cVar = this.f33039f;
        boolean zH = this.f33042i.h();
        long j7 = ((com.google.android.libraries.navigation.internal.of.a) this.f33042i).f29871a;
        if (cVar.f27219p == com.google.android.libraries.navigation.internal.jx.b.f27201a) {
            if (zH && j7 == 30) {
                cVar.f27213j.a();
            }
            cVar.f27213j.b();
        }
        cVar.f27207d = cVar.f27204a.c();
        cVar.f27212i.b();
        Iterator it = cVar.f27214k.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.jx.a) it.next()).b();
        }
        this.f33042i.c();
        this.f33043j.b();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GL_onDrawFrame");
        try {
            if (!this.f33051w.d()) {
                cm cmVar = this.f33051w;
                ah ahVar = new ah(this);
                synchronized (cmVar.f32664a) {
                    try {
                        if (cmVar.f32665b) {
                            ahVar.a();
                        } else {
                            cmVar.f32664a.add(ahVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ak akVar = this.f33035b;
                if (akVar != null) {
                    akVar.x();
                }
                this.f33034a.b().K(this.f4942s, p(), o());
                this.f33034a.b().q();
                if (dVarB != null) {
                    Trace.endSection();
                }
                return true;
            }
            ak akVar2 = this.f33035b;
            if (akVar2 != null) {
                akVar2.y();
            }
            try {
                this.f33034a.g();
            } catch (ew e7) {
                long jC = this.f33036c.c();
                long j8 = this.f33052x;
                if (j8 != 0 && jC < WorkRequest.MIN_BACKOFF_MILLIS + j8) {
                    throw new ew("GL context is unusable again after " + (jC - j8) + "ms", e7);
                }
                this.f33052x = jC;
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1079)).p("GL context is unusable. This may be due to an invalid shader, or may be due to bad GL state. Resetting GL context to attempt to recover.");
                bg bgVar = this.f33038e;
                if (bgVar != null) {
                    bgVar.b();
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            this.f33043j.a(p(), o());
            return true;
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
        if (dVarB != null) {
            Trace.endSection();
        }
        throw th2;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bh
    public final void n() {
    }
}
