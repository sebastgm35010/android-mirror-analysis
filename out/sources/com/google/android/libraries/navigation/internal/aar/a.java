package com.google.android.libraries.navigation.internal.aar;

import android.opengl.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.aas.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8188a = "a";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal f8189h = com.google.android.libraries.navigation.internal.aau.k.q();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ThreadLocal f8190i = com.google.android.libraries.navigation.internal.aau.k.q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public float[] f8191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public float[] f8192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f8193d;

    public a(@NonNull com.google.android.libraries.navigation.internal.aas.b bVar) {
        super(bVar.f8273e, bVar.f8274f, bVar.f8275g);
        synchronized (this) {
            this.f8191b = null;
            this.f8192c = null;
            this.f8193d = 0.0d;
        }
    }

    public static float[] b(@NonNull com.google.android.libraries.navigation.internal.aas.b bVar, @NonNull n nVar, boolean z6) {
        float[] fArr = (float[]) f8189h.get();
        float[] fArr2 = (float[]) f8190i.get();
        float f7 = true != z6 ? 1.0f : -1.0f;
        float[] fArr3 = new float[4];
        fArr[0] = bVar.f8274f * f7;
        fArr[1] = 0.0f * f7;
        fArr[2] = f7 * (-bVar.f8275g);
        fArr[3] = 1.0f;
        s.k(fArr, "originalRay");
        s.k(fArr2, "outputRay");
        Matrix.multiplyMV(fArr2, 0, nVar.f8265f, 0, fArr, 0);
        Matrix.multiplyMV(fArr3, 0, nVar.f8264e, 0, fArr2, 0);
        return fArr3;
    }

    public final synchronized double a() {
        return this.f8193d;
    }

    @Nullable
    public final synchronized float[] c() {
        return this.f8192c;
    }

    @NonNull
    public final synchronized float[] d() {
        return this.f8191b;
    }

    @Override // com.google.android.libraries.navigation.internal.aas.b
    public final synchronized String toString() {
        return String.format("%s=>{%s,%s,%s}", super.toString(), Double.valueOf(this.f8193d), Arrays.toString(this.f8191b), Arrays.toString(this.f8192c));
    }
}
