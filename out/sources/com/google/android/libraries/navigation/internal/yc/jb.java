package com.google.android.libraries.navigation.internal.yc;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes4.dex */
final class jb extends ih {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReferenceQueue f40065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReferenceQueue f40066h;

    public jb(jg jgVar, int i7) {
        super(jgVar, i7);
        this.f40065g = new ReferenceQueue();
        this.f40066h = new ReferenceQueue();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ih
    public final /* bridge */ /* synthetic */ ih d() {
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ih
    public final void h() {
        ih.o(this.f40065g);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ih
    public final void i() {
        f(this.f40065g);
        g(this.f40066h);
    }
}
