package com.google.android.libraries.navigation.internal.dm;

import android.hardware.GeomagneticField;
import android.hardware.SensorManager;
import com.google.android.libraries.navigation.internal.dl.x;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float[] f22904w = new float[4];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final x f22905x = new x();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final x f22906y = new x();

    public b(float f7, float f8, float f9, long j7) {
        e(f7, f8, f9, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.dm.a
    public final float a(int i7, float[] fArr) {
        if (i7 == 0) {
            return d.b(((float) Math.toDegrees(Math.atan2(fArr[0], fArr[3]))) - 90.0f, -180.0f, 180.0f);
        }
        float[] fArr2 = new float[9];
        int i8 = 129;
        int i9 = 2;
        if (i7 == 1) {
            i9 = 129;
            i8 = 2;
        } else if (i7 == 2) {
            i9 = 130;
        } else if (i7 != 3) {
            i8 = 1;
        } else {
            i9 = 1;
            i8 = 130;
        }
        SensorManager.remapCoordinateSystem(fArr, i8, i9, fArr2);
        return d.b(((float) Math.toDegrees(Math.atan2(fArr2[0], fArr2[3]))) - 90.0f, -180.0f, 180.0f);
    }

    @Override // com.google.android.libraries.navigation.internal.dm.a
    public final void e(float f7, float f8, float f9, long j7) {
        float fieldStrength = 45.0f;
        if (!Float.isNaN(f7) && !Float.isNaN(f8) && !Float.isNaN(f9) && f9 >= 0.0f) {
            fieldStrength = (float) (((double) new GeomagneticField(f7, f8, f9, j7).getFieldStrength()) / 1000.0d);
            this.f22901t = fieldStrength;
        }
        f fVar = this.f22900s;
        if (fVar == null) {
            this.f22900s = new f(fieldStrength);
            return;
        }
        fVar.f22922d = Float.NaN;
        fVar.f22923e = Float.NaN;
        fVar.f22925g = Float.NaN;
        fVar.f22927i = Float.NaN;
        fVar.f22930l = Float.NaN;
        fVar.f22931m = Float.NaN;
        fVar.f22932n.d();
        fVar.f22933o.d();
        fVar.f22934p.d();
        fVar.f22921c = fieldStrength;
        fVar.f22935q = true;
    }
}
