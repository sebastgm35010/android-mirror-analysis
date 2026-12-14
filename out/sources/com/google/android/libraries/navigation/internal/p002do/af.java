package com.google.android.libraries.navigation.internal.p002do;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.apps.gmm.location.navigation.ao;
import com.google.android.libraries.navigation.internal.ir.e;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.mb.b;
import com.google.android.libraries.navigation.internal.qj.c;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f22964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ah f22965b;

    public af(e eVar, SensorManager sensorManager, bl blVar, b bVar) {
        this.f22964a = eVar;
        this.f22965b = new ah(new ae(this), sensorManager, blVar, bVar);
    }

    public final void a() {
        c.f33756g.f();
        ah ahVar = this.f22965b;
        ahVar.f22980m = false;
        ahVar.f22975h.cancel(false);
        if (ahVar.f22975h.isDone() && !ahVar.f22975h.isCancelled()) {
            try {
                ax.l(ahVar.f22975h);
            } catch (ExecutionException unused) {
                ((h) j.f40274b.F((char) 380)).p("Encountered exception when flushing sensors.");
            }
        }
        ahVar.f22968a.unregisterListener(ahVar);
        ahVar.f22979l = true;
        ahVar.f22984q = 0L;
        ahVar.b(ahVar.f22977j / 1000000);
        ahVar.f22977j = 0L;
        ahVar.f22978k = false;
        ahVar.f22983p = 0.0f;
        ahVar.f22982o = 0.0f;
    }

    public final boolean b(a aVar) {
        c.f33756g.f();
        ah ahVar = this.f22965b;
        ahVar.f22976i = aVar;
        Sensor sensor = ahVar.f22970c;
        boolean z6 = false;
        boolean z7 = sensor == null;
        ahVar.f22981n = z7;
        Sensor sensor2 = z7 ? ahVar.f22971d : sensor;
        if (sensor2 == null || sensor == null || ahVar.f22973f == null || ahVar.f22972e == null) {
            ahVar.f22980m = true;
        } else {
            ahVar.f22985r = ahVar.f22969b.c() - ahVar.f22969b.f().toMillis();
            ahVar.f22979l = true;
            ahVar.a();
            Handler handler = new Handler();
            boolean zRegisterListener = ahVar.f22968a.registerListener(ahVar, sensor2, 5000, 500000, handler);
            Sensor sensor3 = ahVar.f22972e;
            if (sensor3 != null) {
                zRegisterListener &= ahVar.f22968a.registerListener(ahVar, sensor3, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, 500000, handler);
            }
            Sensor sensor4 = ahVar.f22973f;
            if (sensor4 != null) {
                zRegisterListener = ahVar.f22968a.registerListener(ahVar, sensor4, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, 500000, handler) & zRegisterListener;
            }
            Sensor sensor5 = ahVar.f22974g;
            if (sensor5 != null) {
                ahVar.f22968a.registerListener(ahVar, sensor5, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, 500000, handler);
            }
            ahVar.f22980m = true;
            ahVar.c();
            z6 = zRegisterListener;
        }
        ao.a(aVar, 11, z6);
        return z6;
    }
}
