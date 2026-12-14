package com.google.android.libraries.navigation.internal.pk;

import com.google.android.libraries.geo.mapcore.renderer.eq;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f31953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f31954i;

    protected i(float f7, float f8) {
        this.f31953h = f7;
        this.f31954i = f8;
    }

    public float c() {
        return 0.0f;
    }

    public final float d() {
        return (this.f31954i - c()) - k();
    }

    public abstract eq j();

    public float k() {
        return 0.0f;
    }
}
