package com.google.android.libraries.navigation.internal.yc;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes4.dex */
final class ir extends ih {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReferenceQueue f40056g;

    public ir(jg jgVar, int i7) {
        super(jgVar, i7);
        this.f40056g = new ReferenceQueue();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ih
    public final /* bridge */ /* synthetic */ ih d() {
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ih
    public final void h() {
        ih.o(this.f40056g);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ih
    public final void i() {
        g(this.f40056g);
    }
}
