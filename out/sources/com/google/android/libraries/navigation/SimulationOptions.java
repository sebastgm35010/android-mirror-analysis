package com.google.android.libraries.navigation;

/* JADX INFO: loaded from: classes4.dex */
public class SimulationOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f5656a = 1.0f;

    public final com.google.android.libraries.navigation.internal.uu.h a() {
        com.google.android.libraries.navigation.internal.uu.h hVar = new com.google.android.libraries.navigation.internal.uu.h();
        float f7 = this.f5656a;
        com.google.android.libraries.navigation.internal.ya.ar.b(f7 > 0.0f, "Speed multiplier must be positive.");
        hVar.f37793a = f7;
        return hVar;
    }

    public float getSpeedMultiplier() {
        try {
            return this.f5656a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public SimulationOptions speedMultiplier(float f7) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.a(f7 > 0.0f, "Speed multiplier must be positive.");
            this.f5656a = f7;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
