package com.google.android.libraries.navigation.internal.dl;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class t implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ v f22833a;

    public t(v vVar) {
        this.f22833a = vVar;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i7) {
        float f7;
        synchronized (this.f22833a.f22841g) {
            v vVar = this.f22833a;
            if (sensor == vVar.f22857w) {
                if (vVar.f22852r.f16508c && vVar.f22851q != null) {
                    synchronized (vVar.f22841g) {
                        f7 = vVar.f22842h.f22866e;
                    }
                    i7 = com.google.android.libraries.navigation.internal.dd.o.a((int) f7);
                }
                w wVar = this.f22833a.f22842h;
                wVar.f22865d = i7;
                wVar.b();
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        com.google.android.libraries.navigation.internal.dm.f fVar;
        synchronized (this.f22833a.f22841g) {
            try {
                long jC = this.f22833a.f22842h.f22863b.c();
                Sensor sensor = sensorEvent.sensor;
                v vVar = this.f22833a;
                int i7 = 0;
                if (sensor == vVar.f22848n) {
                    System.arraycopy(sensorEvent.values, 0, vVar.f22849o, 0, 3);
                } else if (sensor == vVar.f22850p) {
                    System.arraycopy(sensorEvent.values, 0, vVar.f22859y, 0, 3);
                    v vVar2 = this.f22833a;
                    v.j(vVar2.f22859y, vVar2.A);
                    v vVar3 = this.f22833a;
                    vVar3.E = jC;
                    com.google.android.libraries.navigation.internal.dm.b bVar = vVar3.f22851q;
                    if (bVar != null) {
                        bVar.f(vVar3.f22859y, sensorEvent.accuracy, TimeUnit.NANOSECONDS.toMillis(sensorEvent.timestamp));
                    }
                } else if (sensor == vVar.f22858x) {
                    System.arraycopy(sensorEvent.values, 0, vVar.f22860z, 0, 3);
                    v vVar4 = this.f22833a;
                    v.j(vVar4.f22860z, vVar4.B);
                    this.f22833a.F = jC;
                } else {
                    if (sensor != vVar.G) {
                        if (sensor == vVar.f22857w) {
                            com.google.android.libraries.navigation.internal.dm.b bVar2 = vVar.f22851q;
                            if (bVar2 != null) {
                                float[] fArr = sensorEvent.values;
                                if (fArr.length >= 3) {
                                    bVar2.f(Arrays.copyOf(fArr, 3), sensorEvent.accuracy, TimeUnit.NANOSECONDS.toMillis(sensorEvent.timestamp));
                                }
                            }
                            return;
                        }
                        Sensor sensor2 = vVar.f22855u;
                        if (sensor == sensor2 && vVar.f22856v == null) {
                            com.google.android.libraries.navigation.internal.dm.b bVar3 = vVar.f22851q;
                            if (bVar3 != null) {
                                float[] fArr2 = sensorEvent.values;
                                long j7 = sensorEvent.timestamp;
                                int i8 = vVar.R;
                                long j8 = bVar3.f22894m;
                                if (j8 > 0 && TimeUnit.NANOSECONDS.toSeconds(j7 - j8) > 1) {
                                    bVar3.d();
                                }
                                System.arraycopy(fArr2, 0, bVar3.f22883b, 0, 3);
                                bVar3.f22894m = j7;
                                bVar3.c(j7, i8);
                            }
                            return;
                        }
                        Sensor sensor3 = vVar.f22856v;
                        if (sensor != sensor3 || sensor2 != null) {
                            v.i(sensor);
                            return;
                        }
                        com.google.android.libraries.navigation.internal.dm.b bVar4 = vVar.f22851q;
                        if (bVar4 != null) {
                            if (v.n(sensor3, sensorEvent.values)) {
                                return;
                            }
                            float[] fArr3 = sensorEvent.values;
                            long j9 = sensorEvent.timestamp;
                            int i9 = this.f22833a.R;
                            long millis = TimeUnit.NANOSECONDS.toMillis(j9);
                            float[] fArr4 = bVar4.f22891j;
                            if (fArr4 != null && (fVar = bVar4.f22900s) != null) {
                                SensorManager.getQuaternionFromVector(bVar4.f22904w, fArr3);
                                x xVar = bVar4.f22906y;
                                float[] fArr5 = bVar4.f22904w;
                                xVar.h(fArr5[1], fArr5[2], fArr5[3], fArr5[0]);
                                if (bVar4.f22896o) {
                                    x xVar2 = bVar4.f22885d;
                                    x xVar3 = bVar4.f22905x;
                                    x xVar4 = bVar4.f22906y;
                                    float f7 = xVar3.f22881d;
                                    float f8 = xVar4.f22878a;
                                    float f9 = xVar3.f22878a;
                                    float f10 = xVar4.f22881d;
                                    float f11 = xVar3.f22879b;
                                    float f12 = xVar4.f22880c;
                                    float f13 = xVar3.f22880c;
                                    float f14 = xVar4.f22879b;
                                    xVar2.f22878a = (((f7 * f8) - (f9 * f10)) - (f11 * f12)) + (f13 * f14);
                                    xVar2.f22879b = (((f7 * f14) + (f9 * f12)) - (f11 * f10)) - (f13 * f8);
                                    xVar2.f22880c = (((f7 * f12) - (f9 * f14)) + (f11 * f8)) - (f13 * f10);
                                    xVar2.f22881d = (f7 * f10) + (f9 * f8) + (f11 * f14) + (f13 * f12);
                                    xVar3.i(xVar4);
                                    x xVar5 = bVar4.f22888g;
                                    xVar5.e(xVar5, bVar4.f22885d);
                                    xVar5.f(xVar5);
                                    SensorManager.getRotationMatrixFromVector(bVar4.f22886e, fArr3);
                                    float fA = bVar4.a(i9, bVar4.f22886e);
                                    bVar4.f22887f = fA;
                                    fVar.c(fA, millis);
                                    if (millis - bVar4.f22902u > 1000) {
                                        bVar4.f22888g.b(bVar4.f22889h);
                                        bVar4.a(i9, bVar4.f22889h);
                                        bVar4.f22902u = millis;
                                    }
                                    bVar4.b(millis);
                                } else {
                                    System.arraycopy(fArr4, 0, bVar4.f22889h, 0, 9);
                                    bVar4.f22888g.d(bVar4.f22889h);
                                    bVar4.f22905x.i(bVar4.f22906y);
                                    bVar4.f22896o = true;
                                }
                            }
                        }
                        return;
                    }
                    float[] fArr6 = sensorEvent.values;
                    System.arraycopy(fArr6, 0, vVar.H, 0, Math.min(fArr6.length, 4));
                    if (sensorEvent.values.length == 3) {
                        float[] fArr7 = this.f22833a.H;
                        float f15 = 0.0f;
                        for (int i10 = 0; i10 < 3; i10++) {
                            float f16 = fArr7[i10];
                            f15 += f16 * f16;
                        }
                        fArr7[3] = (float) Math.sqrt(1.0d - ((double) Math.min(f15, 1.0f)));
                    }
                    v vVar5 = this.f22833a;
                    if (v.n(vVar5.G, vVar5.H)) {
                        return;
                    }
                    if (sensorEvent.values.length >= 5) {
                        synchronized (this.f22833a.f22841g) {
                            this.f22833a.f22842h.f22873l = Float.valueOf(sensorEvent.values[4]);
                        }
                    }
                }
                v vVar6 = this.f22833a;
                Sensor sensor4 = sensorEvent.sensor;
                synchronized (vVar6.f22841g) {
                    try {
                        if (sensor4 != vVar6.f22848n) {
                            if (sensor4 == vVar6.G) {
                                if (vVar6.J != Long.MIN_VALUE) {
                                    while (true) {
                                        if (i7 >= 4) {
                                            if (Math.abs(v.f(vVar6.H, vVar6.I)) < (vVar6.f22844j == com.google.android.libraries.navigation.internal.dd.n.UPDATE_FREQUENCY_FAST ? v.f22840f : v.f22839e)) {
                                                break;
                                            }
                                        } else if (Float.isNaN(vVar6.H[i7]) != Float.isNaN(vVar6.I[i7])) {
                                            break;
                                        } else {
                                            i7++;
                                        }
                                    }
                                }
                            } else if (sensor4 != vVar6.f22855u && sensor4 != vVar6.f22856v) {
                                if (Math.abs(vVar6.E - vVar6.F) <= v.f22835a) {
                                    if (vVar6.J != Long.MIN_VALUE) {
                                        double d7 = vVar6.f22844j == com.google.android.libraries.navigation.internal.dd.n.UPDATE_FREQUENCY_FAST ? v.f22838d : v.f22837c;
                                        if (v.f(vVar6.A, vVar6.C) < d7 || v.f(vVar6.B, vVar6.D) < d7) {
                                        }
                                    }
                                }
                            }
                        }
                        v vVar7 = this.f22833a;
                        if (vVar7.f22851q != null) {
                            vVar7.K = TimeUnit.NANOSECONDS.toMillis(sensorEvent.timestamp);
                        }
                        this.f22833a.m(jC, sensorEvent.sensor);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
