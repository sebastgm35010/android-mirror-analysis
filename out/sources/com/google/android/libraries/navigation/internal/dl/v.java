package com.google.android.libraries.navigation.internal.dl;

import android.content.Context;
import android.hardware.GeomagneticField;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Looper;
import android.view.WindowManager;
import androidx.collection.SimpleArrayMap;
import com.google.android.libraries.geo.mapcore.api.model.aa;
import com.google.android.libraries.navigation.internal.aef.bs;
import com.google.android.libraries.navigation.internal.kw.ao;
import com.google.android.libraries.navigation.internal.kw.aq;
import com.google.android.libraries.navigation.internal.kw.bb;
import com.google.android.libraries.navigation.internal.kw.bd;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yu.ap;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.umeng.analytics.pro.bc;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class v implements com.google.android.libraries.navigation.internal.dd.p {
    private static final com.google.android.libraries.navigation.internal.ye.j U = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.dl.v");
    private static final long V = TimeUnit.HOURS.toMillis(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f22835a = TimeUnit.SECONDS.toMillis(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fu f22836b = fu.p("Google Inc.", "LG Electronics Inc.");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f22837c = (float) Math.cos(Math.toRadians(2.0d));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f22838d = (float) Math.cos(Math.toRadians(0.20000000298023224d));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f22839e = (float) Math.cos(Math.toRadians(1.0d));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f22840f = (float) Math.cos(Math.toRadians(0.10000000149011612d));
    public long E;
    public long F;
    public Sensor G;
    public WindowManager L;
    public final bl M;
    public final com.google.android.libraries.navigation.internal.mb.b P;
    public com.google.android.libraries.navigation.internal.lm.m S;
    public boolean T;
    private com.google.android.libraries.navigation.internal.lm.h ac;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f22842h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f22846l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    SensorManager f22847m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Sensor f22848n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Sensor f22850p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.dm.b f22851q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final bs f22852r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f22853s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Sensor f22855u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Sensor f22856v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Sensor f22857w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Sensor f22858x;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f22841g = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22843i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.dd.n f22844j = com.google.android.libraries.navigation.internal.dd.n.UPDATE_FREQUENCY_NONE;
    private final a W = new a(true);
    private final a X = new a(false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f22849o = new float[3];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float[] f22859y = new float[3];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float[] f22860z = new float[3];
    public final float[] A = new float[3];
    public final float[] B = new float[3];
    public final float[] C = new float[3];
    public final float[] D = new float[3];
    public final float[] H = new float[4];
    public final float[] I = new float[4];
    public long J = Long.MIN_VALUE;
    public long K = Long.MIN_VALUE;
    private final float[] Y = new float[9];
    private final float[] Z = new float[9];
    private final int aa = -1;
    private final s ab = new s();
    public final AtomicInteger N = new AtomicInteger();
    final AtomicLong O = new AtomicLong(0);
    public long Q = Long.MIN_VALUE;
    public int R = 0;
    private Looper ad = null;
    private final SensorEventListener ae = new t(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final b f22854t = new b();

    public v(l lVar, com.google.android.libraries.navigation.internal.mb.b bVar, bl blVar, bs bsVar) {
        this.M = blVar;
        this.f22842h = new w(lVar, bVar);
        this.f22852r = bsVar;
        this.f22853s = bsVar.f16508c;
        this.P = bVar;
        r(lVar.a(), bVar.b());
    }

    static float f(float[] fArr, float[] fArr2) {
        ar.a(fArr.length == fArr2.length);
        float f7 = 0.0f;
        for (int i7 = 0; i7 < fArr.length; i7++) {
            f7 += fArr[i7] * fArr2[i7];
        }
        return f7;
    }

    public static String i(Sensor sensor) {
        return String.format(Locale.US, "sensor of %s \"%s\" v%d by %s", q(sensor.getType()), sensor.getName(), Integer.valueOf(sensor.getVersion()), sensor.getVendor());
    }

    static void j(float[] fArr, float[] fArr2) {
        ar.a(true);
        int i7 = 0;
        float f7 = 0.0f;
        for (int i8 = 0; i8 < 3; i8++) {
            float f8 = fArr[i8];
            f7 += f8 * f8;
        }
        float fSqrt = (float) Math.sqrt(f7);
        if (fSqrt == 0.0f) {
            while (i7 < 3) {
                fArr2[i7] = 0.0f;
                i7++;
            }
        } else {
            while (i7 < 3) {
                fArr2[i7] = fArr[i7] / fSqrt;
                i7++;
            }
        }
    }

    static boolean n(Sensor sensor, float[] fArr) {
        if (sensor != null && fArr != null) {
            if (sensor.getType() != 11 && sensor.getType() != 15) {
                return false;
            }
            if (fArr.length >= 3) {
                for (int i7 = 0; i7 < 3; i7++) {
                    float f7 = fArr[i7];
                    if (Float.isNaN(f7) || Math.abs(f7) > 1.0E-6f) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private final SensorManager p() {
        if (this.f22847m == null) {
            ar.q(this.f22846l);
            this.f22847m = (SensorManager) this.f22846l.getSystemService(bc.ac);
        }
        SensorManager sensorManager = this.f22847m;
        ar.q(sensorManager);
        return sensorManager;
    }

    private static String q(int i7) {
        if (i7 == 1) {
            return "TYPE_ACCELEROMETER";
        }
        if (i7 == 2) {
            return "TYPE_MAGNETIC_FIELD";
        }
        if (i7 == 3) {
            return "TYPE_ORIENTATION";
        }
        if (i7 == 4) {
            return "TYPE_GYROSCOPE";
        }
        if (i7 != 11) {
            return i7 != 15 ? com.google.android.libraries.navigation.internal.b.b.b(i7, "type ") : "TYPE_GAME_ROTATION_VECTOR";
        }
        return "TYPE_ROTATION_VECTOR";
    }

    private final void r(com.google.android.libraries.navigation.internal.di.o oVar, long j7) {
        if (!this.f22853s) {
            this.f22851q = null;
            this.Q = Long.MIN_VALUE;
            return;
        }
        float f7 = oVar != null ? (float) oVar.f22704b : Float.NaN;
        com.google.android.libraries.navigation.internal.dm.b bVar = this.f22851q;
        if (bVar == null) {
            this.f22851q = new com.google.android.libraries.navigation.internal.dm.b(f7, f7, f7, j7);
            ar.q(this.P);
            if (this.O.compareAndSet(0L, this.P.b())) {
                ar.q(this.M);
                this.M.execute(new u(this));
            }
        } else {
            bVar.d();
            bVar.f22891j = null;
            bVar.f22893l = Long.MIN_VALUE;
            bVar.e(f7, f7, f7, j7);
            bVar.f22903v = Float.NaN;
        }
        this.Q = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void a() {
        Object obj;
        synchronized (this.f22841g) {
            try {
                if (this.ac == null) {
                    this.ac = new com.google.android.libraries.navigation.internal.lm.h() { // from class: com.google.android.libraries.navigation.internal.dl.p
                        @Override // com.google.android.libraries.navigation.internal.lm.h
                        public final void a(com.google.android.libraries.navigation.internal.lm.f fVar) {
                            this.f22826a.k(fVar);
                        }
                    };
                }
                this.f22843i = true;
                c(com.google.android.libraries.navigation.internal.dd.n.UPDATE_FREQUENCY_SLOW);
                this.f22842h.d();
                if (!o() || (obj = this.S) == null) {
                    r(this.f22842h.a(), this.f22842h.f22863b.b());
                } else {
                    if (this.ad == null) {
                        this.ad = Looper.getMainLooper();
                    }
                    final com.google.android.libraries.navigation.internal.lm.j jVarA = new com.google.android.libraries.navigation.internal.lm.i().a();
                    com.google.android.libraries.navigation.internal.lm.h hVar = this.ac;
                    Looper looperMyLooper = this.ad;
                    if (looperMyLooper == null) {
                        looperMyLooper = Looper.myLooper();
                        ba.k(looperMyLooper, "invalid null looper");
                    }
                    final aq aqVarB = com.google.android.libraries.navigation.internal.kw.ar.b(hVar, looperMyLooper, com.google.android.libraries.navigation.internal.lm.h.class.getSimpleName());
                    bd bdVar = new bd() { // from class: com.google.android.libraries.navigation.internal.ln.p
                        @Override // com.google.android.libraries.navigation.internal.kw.bd
                        public final void a(Object obj2, Object obj3) {
                            aq aqVar = aqVarB;
                            ah ahVar = (ah) obj2;
                            ao aoVar = aqVar.f27994b;
                            Objects.requireNonNull(aoVar);
                            SimpleArrayMap simpleArrayMap = ahVar.f28418u;
                            com.google.android.libraries.navigation.internal.lm.j jVar = jVarA;
                            synchronized (simpleArrayMap) {
                                try {
                                    ac acVar = (ac) ahVar.f28418u.get(aoVar);
                                    if (acVar == null) {
                                        acVar = new ac(aqVar);
                                        ahVar.f28418u.put(aoVar, acVar);
                                    } else {
                                        acVar.b(aqVar);
                                    }
                                    ((l) ahVar.u()).h(new d(1, new b(jVar), acVar.asBinder(), new aa(null, (com.google.android.libraries.navigation.internal.lw.r) obj3)));
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    };
                    bd bdVar2 = new bd() { // from class: com.google.android.libraries.navigation.internal.ln.q
                        @Override // com.google.android.libraries.navigation.internal.kw.bd
                        public final void a(Object obj2, Object obj3) {
                            ah ahVar = (ah) obj2;
                            ao aoVar = aqVarB.f27994b;
                            if (aoVar != null) {
                                synchronized (ahVar.f28418u) {
                                    try {
                                        ac acVar = (ac) ahVar.f28418u.remove(aoVar);
                                        if (acVar == null) {
                                            ((com.google.android.libraries.navigation.internal.lw.r) obj3).b(Boolean.FALSE);
                                        } else {
                                            acVar.a();
                                            ((l) ahVar.u()).h(new d(2, null, acVar.asBinder(), new aa(Boolean.TRUE, (com.google.android.libraries.navigation.internal.lw.r) obj3)));
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }
                    };
                    bb bbVar = new bb();
                    bbVar.f28018a = bdVar;
                    bbVar.f28019b = bdVar2;
                    bbVar.f28020c = aqVarB;
                    bbVar.f28023f = 2434;
                    ((com.google.android.libraries.navigation.internal.kv.o) obj).f(bbVar.a()).f(new com.google.android.libraries.navigation.internal.lw.j() { // from class: com.google.android.libraries.navigation.internal.dl.q
                        @Override // com.google.android.libraries.navigation.internal.lw.j
                        public final void a(Exception exc) {
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(321)).p("Failed to request device orientation updates");
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void b() {
        synchronized (this.f22841g) {
            try {
                l();
                this.f22843i = false;
                this.f22844j = com.google.android.libraries.navigation.internal.dd.n.UPDATE_FREQUENCY_NONE;
                this.G = null;
                this.f22850p = null;
                this.f22858x = null;
                this.f22848n = null;
                this.f22855u = null;
                this.f22856v = null;
                this.f22851q = null;
                this.Q = Long.MIN_VALUE;
                this.f22842h.d();
                this.O.set(0L);
                if (o() && this.S != null) {
                    ar.q(this.ac);
                    ((com.google.android.libraries.navigation.internal.kv.o) this.S).g(com.google.android.libraries.navigation.internal.kw.ar.a(this.ac, com.google.android.libraries.navigation.internal.lm.h.class.getSimpleName()), 2440).a(new com.google.android.libraries.navigation.internal.ln.r(), new com.google.android.libraries.navigation.internal.lw.a() { // from class: com.google.android.libraries.navigation.internal.ln.o
                        @Override // com.google.android.libraries.navigation.internal.lw.a
                        public final Object a(com.google.android.libraries.navigation.internal.lw.o oVar) {
                            return null;
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void c(final com.google.android.libraries.navigation.internal.dd.n nVar) {
        final int iIncrementAndGet = this.N.incrementAndGet();
        this.M.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.dl.r
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.f22827a;
                synchronized (vVar.f22841g) {
                    try {
                        String str = Build.HARDWARE;
                        if (!str.equals("goldfish") && !str.equals("ranchu") && !str.equals("cutf_cvm") && !str.equals("starfish")) {
                            if (vVar.f22843i) {
                                if (iIncrementAndGet != vVar.N.get()) {
                                    return;
                                }
                                com.google.android.libraries.navigation.internal.dd.n nVar2 = vVar.f22844j;
                                com.google.android.libraries.navigation.internal.dd.n nVar3 = nVar;
                                if (nVar2 == nVar3) {
                                    return;
                                }
                                vVar.f22844j = nVar3;
                                int i7 = nVar3.f22457d;
                                if (i7 == 0) {
                                    i7 = 3;
                                }
                                vVar.l();
                                if (vVar.o()) {
                                    return;
                                }
                                Sensor sensorH = vVar.h(i7, 11);
                                if (sensorH != null) {
                                    vVar.G = sensorH;
                                    Sensor sensorH2 = vVar.h(i7, 2);
                                    if (sensorH2 != null) {
                                        vVar.f22857w = sensorH2;
                                    } else if (vVar.f22853s) {
                                        vVar.f22851q = null;
                                        vVar.Q = Long.MIN_VALUE;
                                    }
                                    if (vVar.f22853s) {
                                        Sensor sensorH3 = vVar.h(i7, 15);
                                        if (sensorH3 != null) {
                                            vVar.f22856v = sensorH3;
                                        } else {
                                            vVar.f22851q = null;
                                            vVar.Q = Long.MIN_VALUE;
                                        }
                                    }
                                    return;
                                }
                                Sensor sensorH4 = vVar.h(i7, 2);
                                Sensor sensorH5 = vVar.h(i7, 1);
                                if (sensorH4 != null && sensorH5 != null) {
                                    vVar.f22850p = sensorH4;
                                    vVar.f22858x = sensorH5;
                                    if (vVar.f22853s) {
                                        Sensor sensorH6 = vVar.h(0, 4);
                                        if (sensorH6 != null) {
                                            vVar.f22855u = sensorH6;
                                        } else {
                                            vVar.f22851q = null;
                                            vVar.Q = Long.MIN_VALUE;
                                        }
                                    }
                                    return;
                                }
                                if (sensorH4 != null || sensorH5 != null) {
                                    vVar.l();
                                }
                                if (vVar.f22853s) {
                                    vVar.f22851q = null;
                                    vVar.Q = Long.MIN_VALUE;
                                }
                                Sensor sensorH7 = vVar.h(i7, 3);
                                if (sensorH7 != null) {
                                    vVar.f22848n = sensorH7;
                                    vVar.f22845k = v.f22836b.contains(sensorH7.getVendor());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void d(h hVar) {
        synchronized (this.f22841g) {
            this.f22842h.f22864c.put(hVar, null);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void e(h hVar) {
        synchronized (this.f22841g) {
            this.f22842h.f22864c.remove(hVar);
        }
    }

    public final int g() {
        WindowManager windowManager = this.L;
        if (windowManager == null) {
            return 0;
        }
        return windowManager.getDefaultDisplay().getRotation();
    }

    public final Sensor h(int i7, int i8) {
        q(i8);
        Sensor defaultSensor = p().getDefaultSensor(i8);
        if (defaultSensor == null) {
            return null;
        }
        i(defaultSensor);
        if (p().registerListener(this.ae, defaultSensor, i7, 60000)) {
            return defaultSensor;
        }
        return null;
    }

    public final void k(com.google.android.libraries.navigation.internal.lm.f fVar) {
        synchronized (this.f22841g) {
            long jB = this.f22842h.f22863b.b();
            if (o()) {
                synchronized (this.f22841g) {
                    try {
                        float f7 = this.f22844j == com.google.android.libraries.navigation.internal.dd.n.UPDATE_FREQUENCY_FAST ? 0.2f : 2.0f;
                        w wVar = this.f22842h;
                        if (Math.abs(fVar.f28350a - wVar.f22867f) <= f7) {
                            float f8 = wVar.f22866e;
                            if (!Float.isNaN(f8) && Math.abs(fVar.f28351b - f8) <= f7) {
                                long j7 = this.J;
                                if (j7 != Long.MIN_VALUE) {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                synchronized (this.f22841g) {
                    try {
                        int i7 = com.google.android.libraries.navigation.internal.yu.ao.f40981a;
                        this.J = jB;
                        w wVar2 = this.f22842h;
                        wVar2.f22867f = fVar.f28350a;
                        wVar2.e(fVar.f28351b);
                        this.f22842h.f(i7, ap.f40985a);
                        s sVar = this.ab;
                        w wVar3 = this.f22842h;
                        if (sVar.a(jB, wVar3.f22867f, wVar3.f22868g, this.f22844j)) {
                            this.f22842h.c();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    protected final void l() {
        p().unregisterListener(this.ae);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x010c  */
    final void m(long j7, Sensor sensor) throws Throwable {
        int i7;
        Object obj;
        float fAtan2;
        float f7;
        com.google.android.libraries.navigation.internal.dm.b bVar;
        long j8;
        float[] fArr;
        com.google.android.libraries.navigation.internal.di.o oVarA;
        float fSignum;
        float fAbs;
        Object obj2 = this.f22841g;
        synchronized (obj2) {
            try {
                try {
                    int i8 = ap.f40985a;
                    if (sensor == this.f22848n) {
                        i7 = com.google.android.libraries.navigation.internal.yu.ao.f40981a;
                        float[] fArr2 = this.f22849o;
                        fAtan2 = fArr2[0];
                        f7 = fArr2[1];
                        float f8 = fArr2[2];
                        int iG = g();
                        if (iG != 1) {
                            if (iG == 2) {
                                fAtan2 += 180.0f;
                                f7 = -f7;
                            } else if (iG == 3) {
                                if (Math.abs(f7) > 90.0f) {
                                    fAtan2 -= true != this.f22845k ? 90.0f : -90.0f;
                                    fSignum = Math.signum(f8);
                                    fAbs = Math.abs(f8);
                                    f7 = fSignum * (180.0f - fAbs);
                                } else {
                                    fAtan2 -= 90.0f;
                                    obj = obj2;
                                    f7 = f8;
                                }
                            }
                            obj = obj2;
                        } else {
                            if (Math.abs(f7) > 90.0f) {
                                fAtan2 += true != this.f22845k ? 90.0f : -90.0f;
                                fSignum = -Math.signum(f8);
                                fAbs = Math.abs(f8);
                                f7 = fSignum * (180.0f - fAbs);
                            } else {
                                fAtan2 += 90.0f;
                                f7 = -f8;
                            }
                            obj = obj2;
                        }
                    } else {
                        this.J = j7;
                        if (sensor == this.G) {
                            i7 = com.google.android.libraries.navigation.internal.yu.ao.f40982b;
                            System.arraycopy(this.H, 0, this.I, 0, 4);
                            SensorManager.getRotationMatrixFromVector(this.Y, this.H);
                        } else {
                            i7 = com.google.android.libraries.navigation.internal.yu.ao.f40983c;
                            System.arraycopy(this.A, 0, this.C, 0, 3);
                            System.arraycopy(this.B, 0, this.D, 0, 3);
                            if (!SensorManager.getRotationMatrix(this.Y, null, this.f22860z, this.f22859y)) {
                                this.f22842h.f(i7, ap.f40986b);
                                return;
                            }
                        }
                        bs bsVar = this.f22852r;
                        if (bsVar == null || !bsVar.f16508c || (bVar = this.f22851q) == null) {
                            obj = obj2;
                        } else {
                            if (this.Q != Long.MIN_VALUE) {
                                long jB = this.f22842h.f22863b.b();
                                com.google.android.libraries.navigation.internal.di.o oVarA2 = this.f22842h.a();
                                if (oVarA2 != null) {
                                    obj = obj2;
                                    if (jB - this.Q > V || Float.isNaN(bVar.f22901t)) {
                                        bVar.e((float) oVarA2.f22704b, (float) oVarA2.f22705c, (float) oVarA2.f22707e, jB);
                                        this.Q = jB;
                                    }
                                } else {
                                    obj = obj2;
                                }
                            } else {
                                obj = obj2;
                            }
                            float[] fArr3 = this.Y;
                            long j9 = this.K;
                            int i9 = this.R;
                            if (bVar.f22891j == null) {
                                bVar.f22891j = new float[9];
                            }
                            System.arraycopy(fArr3, 0, bVar.f22891j, 0, 9);
                            bVar.f22893l = j9;
                            bVar.f22890i.d(bVar.f22891j);
                            com.google.android.libraries.navigation.internal.dm.f fVar = bVar.f22900s;
                            if (fVar != null) {
                                float fA = bVar.a(i9, bVar.f22891j);
                                bVar.f22892k = fA;
                                j8 = j9;
                                long j10 = bVar.f22893l;
                                if (!Float.isNaN(fA)) {
                                    float f9 = fVar.f22927i;
                                    if (Float.isNaN(f9)) {
                                        fVar.f22927i = fA;
                                    } else {
                                        fVar.f22927i = com.google.android.libraries.navigation.internal.dm.d.b((aa.d(fA, f9) * 0.7f) + fA, -180.0f, 180.0f);
                                    }
                                    fVar.f22928j = j10;
                                    fVar.d(Long.valueOf(j10));
                                }
                            } else {
                                j8 = j9;
                            }
                            bVar.b(j8);
                            if (bVar.g(this.K)) {
                                if (bVar.g(this.K)) {
                                    bVar.f22888g.b(bVar.f22889h);
                                    fArr = bVar.f22889h;
                                } else {
                                    fArr = null;
                                }
                                if (fArr != null) {
                                    System.arraycopy(fArr, 0, this.Y, 0, 9);
                                }
                                w wVar = this.f22842h;
                                float f10 = bVar.f22903v;
                                if (true == Float.isNaN(f10)) {
                                    f10 = Float.NaN;
                                }
                                wVar.e(f10);
                            } else {
                                this.f22842h.d();
                            }
                        }
                        int iG2 = g();
                        int i10 = 129;
                        int i11 = 1;
                        if (iG2 == 1) {
                            i11 = 2;
                        } else if (iG2 == 2) {
                            i11 = 129;
                            i10 = 130;
                        } else if (iG2 != 3) {
                            i10 = 2;
                        } else {
                            i10 = 1;
                            i11 = 130;
                        }
                        if (!SensorManager.remapCoordinateSystem(this.Y, i11, i10, this.Z)) {
                            i8 = ap.f40987c;
                        }
                        float[] fArr4 = this.Z;
                        double d7 = -Math.atan2(fArr4[7], fArr4[8]);
                        fAtan2 = (float) ((Math.atan2(fArr4[0], fArr4[3]) * 57.2957763671875d) - 90.0d);
                        f7 = (float) (d7 * 57.2957763671875d);
                    }
                    if (Float.isNaN(fAtan2) || n(sensor, this.H)) {
                        f7 = f7;
                        this.f22842h.f22867f = -1.0f;
                        i8 = ap.f40987c;
                    } else {
                        float fC = com.google.android.libraries.navigation.internal.hp.l.c(fAtan2);
                        w wVar2 = this.f22842h;
                        long jC = wVar2.f22863b.c();
                        if (jC - wVar2.f22871j > w.f22861a && (oVarA = wVar2.f22874m.a()) != null) {
                            wVar2.f22871j = jC;
                            wVar2.f22872k = new GeomagneticField((float) oVarA.f22704b, (float) oVarA.f22705c, (float) oVarA.f22707e, jC).getDeclination();
                        }
                        this.f22842h.f22867f = this.W.a(j7, com.google.android.libraries.navigation.internal.hp.l.c(fC + wVar2.f22872k));
                    }
                    if (Float.isNaN(f7)) {
                        this.f22842h.f22868g = -1000.0f;
                        i8 = ap.f40989e;
                    } else {
                        this.f22842h.f22868g = f7 != -1000.0f ? this.X.a(j7, f7) : f7;
                    }
                    this.f22842h.f(i7, i8);
                    s sVar = this.ab;
                    w wVar3 = this.f22842h;
                    if (sVar.a(j7, wVar3.f22867f, wVar3.f22868g, this.f22844j)) {
                        this.f22842h.c();
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final boolean o() {
        return false;
    }
}
