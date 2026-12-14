package com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl;

import com.google.android.libraries.geo.mapcore.renderer.ec;

/* JADX INFO: loaded from: classes4.dex */
public class e extends ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final float f3882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.pz.d f3884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected float f3885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f3887h;

    protected e(Class cls, float f7, com.google.android.libraries.navigation.internal.pz.d dVar) {
        super(cls);
        this.f3880a = false;
        this.f3881b = 1.0f;
        this.f3883d = 1.0f;
        this.f3885f = 0.0f;
        this.f3886g = 1.0f;
        this.f3887h = false;
        this.f3882c = (float) Math.pow(2.0d, 22.0f - f7);
        this.f3884e = dVar;
    }

    public final void a(float f7, float f8, boolean z6) {
        double dFloor = Math.floor(((double) f7) / 0.25d) * 0.25d;
        if (!this.f3880a) {
            this.f3881b = this.f3883d * this.f3882c * ((float) Math.pow(2.0d, -(dFloor - ((double) f8))));
        }
        this.f3885f = f7;
        this.f3887h = z6;
    }
}
