package com.google.android.libraries.navigation.internal.p002do;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.android.libraries.navigation.internal.ir.e;
import com.google.android.libraries.navigation.internal.kb.j;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.kd.ag;
import com.google.android.libraries.navigation.internal.mb.b;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SensorManager f23064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sensor f23065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f23066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f23067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f23068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23069f = 0;

    public h(e eVar, SensorManager sensorManager, b bVar) {
        this.f23067d = eVar;
        this.f23068e = bVar;
        this.f23064a = sensorManager;
        this.f23065b = sensorManager.getDefaultSensor(6);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i7) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (sensorEvent.sensor.getType() != 6 || fArr.length <= 0) {
            return;
        }
        long j7 = sensorEvent.timestamp;
        if (j7 - this.f23069f >= 9.0E8d) {
            this.f23069f = j7;
            long jC = this.f23068e.c();
            long j8 = sensorEvent.timestamp / 1000000;
            long j9 = jC - 500;
            if (j8 < j9) {
                a aVar = this.f23066c;
                if (aVar != null) {
                    ((j) aVar.a(ag.f27341k)).b(17);
                }
                j8 = j9;
            }
            this.f23067d.a(new g(j8, fArr[0] * 100.0f));
        }
    }
}
