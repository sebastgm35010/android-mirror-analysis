package com.google.android.libraries.navigation.internal.oj;

/* JADX INFO: loaded from: classes4.dex */
public final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f29911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f29912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f29913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f29914d;

    final float a(float f7) {
        float f8 = this.f29913c;
        if (f8 == 0.0f) {
            return 0.0f;
        }
        float f9 = this.f29911a;
        float f10 = ((this.f29912b - f9) * f7) + f9;
        return (f8 * 1.1f * (f10 - f9)) + (((float) (Math.pow(f9, 3.0d) - Math.pow(f10, 3.0d))) / 3.0f);
    }
}
