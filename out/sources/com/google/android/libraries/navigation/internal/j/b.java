package com.google.android.libraries.navigation.internal.j;

import android.view.animation.Interpolator;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f26776a = new b();

    public b() {
        ar.f(true, "The exponent should be greater than 0 and less than 1, but %s was given.", Double.valueOf(0.01d));
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f7) {
        return (float) ((1.0d - Math.pow(0.01d, f7)) / 0.99d);
    }
}
