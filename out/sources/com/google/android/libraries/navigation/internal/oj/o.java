package com.google.android.libraries.navigation.internal.oj;

import com.google.android.libraries.geo.mapcore.api.model.bg;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f29963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f29964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f29965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f29966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f29967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f29968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f29969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f29970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f29971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f29972j;

    public o() {
        com.google.android.libraries.navigation.internal.mc.b bVar = new com.google.android.libraries.navigation.internal.mc.b();
        this.f29963a = new float[8];
        this.f29964b = new n();
        this.f29965c = new n();
        this.f29972j = bVar;
    }

    static float a(float f7, float f8) {
        return f8 == 0.0f ? f7 : (f7 * 0.3f) + (f8 * 0.7f);
    }

    public final com.google.android.libraries.geo.mapcore.renderer.x b() {
        return this.f29965c.f29960d;
    }

    public final boolean c(com.google.android.libraries.geo.mapcore.renderer.x xVar, bg bgVar) {
        if (xVar == null) {
            return false;
        }
        if (this.f29971i && xVar == this.f29964b.f29960d) {
            bgVar.p(this.f29966d, this.f29967e);
            return true;
        }
        if (xVar != this.f29965c.f29960d) {
            return false;
        }
        bgVar.p(0.0f, 0.0f);
        return true;
    }
}
