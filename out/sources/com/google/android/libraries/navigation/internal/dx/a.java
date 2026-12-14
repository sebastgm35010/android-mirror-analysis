package com.google.android.libraries.navigation.internal.dx;

import android.animation.ValueAnimator;
import com.google.android.libraries.navigation.internal.ea.ae;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ez f23241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ValueAnimator f23242b = new ValueAnimator();

    static {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(1.085f);
        Float fValueOf3 = Float.valueOf(0.0f);
        f23241a = ez.m("chevron_size", fValueOf, "shadow_size", fValueOf2, "opacity", fValueOf3);
        ez.m("chevron_size", Float.valueOf(0.875f), "shadow_size", Float.valueOf(1.6666666f), "opacity", fValueOf);
        ez.m("chevron_size", fValueOf, "shadow_size", Float.valueOf(2.3f), "opacity", fValueOf3);
    }

    private final float c(String str) {
        if (this.f23242b.isRunning()) {
            return ((Float) this.f23242b.getAnimatedValue(str)).floatValue();
        }
        Float f7 = (Float) f23241a.get(str);
        ar.q(f7);
        return f7.floatValue();
    }

    public final void a(com.google.android.libraries.navigation.internal.ec.e eVar, float f7) {
        float fC = c("chevron_size") * ae.a(f7);
        eVar.f23690m = fC;
        eVar.f23691n = c("opacity");
        eVar.f23692o = c("shadow_size") / fC;
    }

    public final void b() {
        if (this.f23242b.isRunning()) {
            this.f23242b.end();
        }
    }
}
