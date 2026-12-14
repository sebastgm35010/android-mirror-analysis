package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public class dy {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected volatile ed f4941r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected volatile float[] f4942s = new float[4];

    public dy(int i7, int i8) {
        this.f4941r = new g(0, 0);
        this.f4941r = new g(i7, i8);
        q(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public boolean l() {
        throw null;
    }

    public final int o() {
        return ((g) this.f4941r).f5083b;
    }

    public final int p() {
        return ((g) this.f4941r).f5082a;
    }

    public final void q(float f7, float f8, float f9, float f10) {
        this.f4942s = new float[]{f7, f8, f9, f10};
    }
}
