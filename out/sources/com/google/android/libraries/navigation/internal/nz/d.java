package com.google.android.libraries.navigation.internal.nz;

import com.google.android.libraries.geo.mapcore.api.model.r;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public abstract float a();

    public abstract float b();

    public abstract float c();

    public abstract e d();

    public abstract void e(float f7);

    public abstract void f(f fVar);

    public abstract void g(r rVar);

    public abstract void h(float f7);

    public abstract void i(float f7);

    public final e j() {
        float fA = a() % 360.0f;
        if (fA < 0.0f) {
            fA += 360.0f;
        }
        e(fA);
        h(Math.max(0.0f, Math.min(90.0f, b())));
        i(Math.max(0.0f, c()));
        return d();
    }
}
