package com.google.android.libraries.navigation.internal.oj;

import android.animation.TimeInterpolator;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class r implements TimeInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TimeInterpolator f30002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ab f30003b;

    public r(TimeInterpolator timeInterpolator, ab abVar) {
        ar.q(timeInterpolator);
        this.f30002a = timeInterpolator;
        this.f30003b = abVar;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f7) {
        float interpolation = this.f30002a.getInterpolation(f7);
        ab abVar = this.f30003b;
        float fA = abVar.f29914d == 0.0f ? 0.0f : abVar.a(interpolation) / abVar.f29914d;
        return fA != 0.0f ? fA : interpolation;
    }
}
