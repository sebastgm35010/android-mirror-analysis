package com.google.android.libraries.geo.mapcore.internal.vector.gl;

import com.google.android.libraries.geo.mapcore.api.model.bg;

/* JADX INFO: loaded from: classes4.dex */
final class i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f4384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f4385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f4386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f4387l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g f4388m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    bg f4376a = new bg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final bg f4377b = new bg();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    bg f4378c = new bg();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final bg f4380e = new bg();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final bg f4381f = new bg();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    bg f4383h = new bg();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final bg f4379d = new bg();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final bg f4382g = new bg();

    public i(g gVar) {
        this.f4388m = gVar;
    }

    final void a() {
        bg.r(this.f4377b, this.f4376a, this.f4379d);
        if (this.f4388m.f4367l) {
            bg bgVar = this.f4379d;
            bgVar.f3713b = m.a(bgVar.f3713b);
        }
        bg.n(this.f4379d, this.f4380e);
        bg bgVar2 = this.f4380e;
        bg.m(bgVar2, bgVar2);
        bg.k(bgVar2, 255.0f, bgVar2);
    }
}
