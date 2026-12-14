package com.google.android.libraries.navigation.internal.aar;

import android.opengl.Matrix;
import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f8260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final float[] f8264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final float[] f8265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final float[] f8266g;

    public n(@NonNull String str, float f7, float f8, float f9) {
        s.k(str, "panoId");
        this.f8260a = str;
        s.i(f7, "sceneCameraBearingDeg cannot be NaN");
        this.f8261b = f7;
        s.i(f8, "sceneTiltYawDeg cannot be NaN");
        this.f8262c = f8;
        s.i(f9, "sceneTiltPitchDeg cannot be NaN");
        this.f8263d = f9;
        float[] fArr = new float[16];
        this.f8264e = fArr;
        Matrix.setIdentityM(fArr, 0);
        double radians = Math.toRadians(f8);
        Matrix.rotateM(fArr, 0, -f9, (float) (-Math.cos(radians)), 0.0f, (float) (-Math.sin(radians)));
        float[] fArr2 = new float[16];
        this.f8265f = fArr2;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.rotateM(fArr2, 0, -f7, 0.0f, 1.0f, 0.0f);
        float[] fArr3 = new float[16];
        this.f8266g = fArr3;
        Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return r.a(this.f8260a, nVar.f8260a) && r.a(Float.valueOf(this.f8261b), Float.valueOf(nVar.f8261b)) && r.a(Float.valueOf(this.f8262c), Float.valueOf(nVar.f8262c)) && r.a(Float.valueOf(this.f8263d), Float.valueOf(nVar.f8263d));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8260a, Float.valueOf(this.f8261b), Float.valueOf(this.f8262c), Float.valueOf(this.f8263d)});
    }

    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("panoId", this.f8260a);
        return ajVarF.b("sceneCameraBearingDeg", this.f8261b).b("sceneTiltYawDeg", this.f8262c).b("sceneTiltPitchDeg", this.f8263d).toString();
    }
}
