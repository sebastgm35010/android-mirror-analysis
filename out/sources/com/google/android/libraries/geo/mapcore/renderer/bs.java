package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bs f4679a = new bs(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f4682d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    bs f4680b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    bs f4681c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f4683e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f4684f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f4685g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f4686h = false;

    public bs(int i7) {
        this.f4682d = i7;
    }

    final void a(bs bsVar, bs bsVar2) {
        if (bsVar != null) {
            bsVar.f4681c = this;
        }
        if (bsVar2 != null) {
            bsVar2.f4680b = this;
        }
        this.f4680b = bsVar;
        this.f4681c = bsVar2;
        this.f4685g = true;
    }

    public final boolean b() {
        return this.f4682d != 0 && this.f4685g;
    }
}
