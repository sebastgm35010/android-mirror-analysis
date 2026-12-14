package com.google.android.libraries.navigation.internal.p002do;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener2;
import android.hardware.SensorManager;
import com.google.android.libraries.navigation.internal.dl.x;
import com.google.android.libraries.navigation.internal.kb.j;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.kd.ag;
import com.google.android.libraries.navigation.internal.mb.b;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ah implements SensorEventListener2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f22967s = (float) Math.toRadians(90.0d);
    private long E;
    private final ae F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SensorManager f22968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f22969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sensor f22970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Sensor f22971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Sensor f22972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Sensor f22973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Sensor f22974g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f22976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f22977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22978k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f22982o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f22983p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f22985r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final bl f22986t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float[] f22987u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f22989w;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Future f22975h = ax.e();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final x f22988v = new x();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float[] f22990x = new float[3];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22991y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float[] f22992z = new float[3];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22979l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22980m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f22981n = false;
    private final float[] A = new float[4];
    private final x B = new x();
    private final float[] C = new float[3];
    private int D = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f22984q = 0;

    public ah(ae aeVar, SensorManager sensorManager, bl blVar, b bVar) {
        this.F = aeVar;
        this.f22968a = sensorManager;
        this.f22986t = blVar;
        this.f22969b = bVar;
        this.f22970c = sensorManager.getDefaultSensor(16);
        this.f22973f = sensorManager.getDefaultSensor(9);
        this.f22972e = sensorManager.getDefaultSensor(10);
        this.f22974g = sensorManager.getDefaultSensor(14);
        this.f22971d = null;
        for (Sensor sensor : sensorManager.getSensorList(-1)) {
            if ("android.sensor.gyroscope_limited_axes_uncalibrated".equals(sensor.getStringType())) {
                this.f22971d = sensor;
                return;
            }
        }
    }

    private final void d(long j7, float f7, float f8, float f9, boolean z6, boolean z7) {
        float[] fArr = this.f22987u;
        if (fArr != null) {
            f7 -= fArr[0];
            f8 -= fArr[1];
            f9 -= fArr[2];
        }
        float[] fArr2 = this.A;
        if (true != z6) {
            f7 = 0.0f;
        }
        fArr2[0] = f7;
        if (true != z7) {
            f8 = 0.0f;
        }
        fArr2[1] = f8;
        fArr2[2] = f9;
        this.f22983p = Math.max(this.f22983p, (f7 * f7) + (f8 * f8) + (f9 * f9));
        long j8 = this.f22977j;
        if (j8 != 0 && j7 > j8) {
            long j9 = j7 - j8;
            this.B.c(fArr2, j9 * 1.0E-9f);
            x xVar = this.f22988v;
            xVar.e(xVar, this.B);
            this.f22989w += j9;
        }
        this.f22977j = j7;
    }

    public final void a() {
        this.f22988v.h(0.0f, 0.0f, 0.0f, 1.0f);
        this.f22989w = 0L;
        float[] fArr = this.f22990x;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        this.f22991y = 0;
        float[] fArr2 = this.C;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 0.0f;
        this.D = 0;
    }

    public final void b(long j7) {
        long j8;
        long jC = this.f22969b.c();
        long millis = jC - this.f22969b.f().toMillis();
        long j9 = millis - this.f22985r;
        this.f22985r = millis;
        if (j9 > 1000) {
            this.f22984q = 200 + jC;
        }
        long j10 = this.f22984q;
        if (j10 > 0) {
            if (jC < j10) {
                a aVar = this.f22976i;
                if (aVar != null) {
                    if (j7 < j10 - 300 || j7 > jC + 100) {
                        ((j) aVar.a(ag.f27341k)).b(21);
                        return;
                    }
                    return;
                }
                return;
            }
            this.f22979l = true;
        }
        float f7 = this.f22983p;
        float f8 = f22967s;
        float fSqrt = f7 > f8 * f8 ? (float) Math.sqrt(f7) : Float.NaN;
        float f9 = this.f22982o;
        float fSqrt2 = f9 > 9.0f ? (float) Math.sqrt(f9) : Float.NaN;
        this.f22983p = 0.0f;
        this.f22982o = 0.0f;
        if (this.f22979l) {
            this.f22988v.h(0.0f, 0.0f, 0.0f, 1.0f);
        }
        x xVar = this.f22988v;
        xVar.f(xVar);
        int i7 = this.f22991y;
        if (i7 > 0) {
            float[] fArr = this.f22990x;
            float f10 = i7;
            fArr[0] = fArr[0] / f10;
            fArr[1] = fArr[1] / f10;
            fArr[2] = fArr[2] / f10;
        }
        int i8 = this.D;
        if (i8 > 0) {
            float[] fArr2 = this.C;
            float f11 = i8;
            fArr2[0] = fArr2[0] / f11;
            fArr2[1] = fArr2[1] / f11;
            fArr2[2] = fArr2[2] / f11;
        }
        if (this.f22984q > 0) {
            j8 = -1;
        } else {
            j8 = this.f22979l ? 0L : this.f22989w;
        }
        this.F.f22963a.f22964a.a(new ad(j7, j8, this.f22988v, this.f22981n, i7 > 0 ? this.f22990x : null, this.f22978k ? this.f22992z : null, fSqrt, fSqrt2, i8 > 0 ? this.C : null));
        this.f22979l = false;
        this.f22984q = 0L;
        a();
    }

    public final void c() {
        this.f22975h.cancel(false);
        if (this.f22975h.isDone() && !this.f22975h.isCancelled()) {
            try {
                ax.l(this.f22975h);
            } catch (ExecutionException unused) {
                ((h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 378)).p("Encountered exception when flushing sensors.");
            }
        }
        if (this.f22980m) {
            this.f22975h = this.f22986t.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.do.ag
                @Override // java.lang.Runnable
                public final void run() {
                    ah ahVar = this.f22966a;
                    ahVar.f22968a.flush(ahVar);
                }
            }, 333000L, TimeUnit.MICROSECONDS);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i7) {
    }

    @Override // android.hardware.SensorEventListener2
    public final void onFlushCompleted(Sensor sensor) {
        if (sensor.getType() == 16 || "android.sensor.gyroscope_limited_axes_uncalibrated".equals(sensor.getStringType())) {
            if (this.f22973f == null || this.f22991y > 0) {
                if (this.f22979l || this.f22989w > 0) {
                    b(this.f22977j / 1000000);
                    this.E = this.f22977j;
                    c();
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        int type = sensorEvent.sensor.getType();
        if (type == 9) {
            float[] fArr2 = this.f22990x;
            fArr2[0] = fArr2[0] + fArr[0];
            fArr2[1] = fArr2[1] + fArr[1];
            fArr2[2] = fArr2[2] + fArr[2];
            this.f22991y++;
        } else if (type == 10) {
            float f7 = this.f22982o;
            float f8 = fArr[0];
            float f9 = fArr[1];
            float f10 = fArr[2];
            this.f22982o = Math.max(f7, (f8 * f8) + (f9 * f9) + (f10 * f10));
            float[] fArr3 = this.C;
            fArr3[0] = fArr3[0] + f8;
            fArr3[1] = fArr3[1] + fArr[1];
            fArr3[2] = fArr3[2] + fArr[2];
            this.D++;
        } else if (type == 14) {
            float[] fArr4 = this.f22992z;
            fArr4[0] = fArr[0];
            fArr4[1] = fArr[1];
            fArr4[2] = fArr[2];
            this.f22978k = true;
        } else if (type == 16) {
            if (fArr.length >= 6 && this.f22987u == null) {
                this.f22987u = new float[]{fArr[3], fArr[4], fArr[5]};
            }
            d(sensorEvent.timestamp, fArr[0], fArr[1], fArr[2], true, true);
        } else if ("android.sensor.gyroscope_limited_axes_uncalibrated".equals(sensorEvent.sensor.getStringType())) {
            float[] fArr5 = sensorEvent.values;
            float f11 = fArr5[0];
            float f12 = fArr5[1];
            float f13 = fArr5[2];
            float f14 = fArr5[3];
            float f15 = fArr5[4];
            float f16 = fArr5[5];
            float f17 = fArr5[6];
            boolean z6 = f17 != 0.0f;
            float f18 = fArr5[7];
            boolean z7 = f18 != 0.0f;
            if (fArr5[8] != 0.0f) {
                if (this.f22987u == null) {
                    float[] fArr6 = new float[3];
                    if (f17 == 0.0f) {
                        f14 = 0.0f;
                    }
                    fArr6[0] = f14;
                    if (f18 == 0.0f) {
                        f15 = 0.0f;
                    }
                    fArr6[1] = f15;
                    fArr6[2] = f16;
                    this.f22987u = fArr6;
                }
                d(sensorEvent.timestamp, f11, f12, f13, z6, z7);
            }
        }
        if (Math.abs(sensorEvent.timestamp - this.E) > 33300000000L) {
            this.f22979l = true;
            b(sensorEvent.timestamp / 1000000);
            this.E = sensorEvent.timestamp;
            c();
            return;
        }
        if (sensorEvent.timestamp >= this.E + 500000000) {
            if (this.f22973f == null || this.f22991y > 0) {
                if (this.f22979l || this.f22989w > 0) {
                    b(this.f22977j / 1000000);
                    this.E = sensorEvent.timestamp;
                    c();
                    a aVar = this.f22976i;
                    if (aVar != null) {
                        ((j) aVar.a(ag.f27341k)).b(22);
                    }
                }
            }
        }
    }
}
