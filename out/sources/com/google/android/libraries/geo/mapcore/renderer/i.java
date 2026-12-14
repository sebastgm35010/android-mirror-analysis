package com.google.android.libraries.geo.mapcore.renderer;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f5084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ed f5085b;

    public i(Bitmap bitmap) {
        this.f5084a = bitmap;
        this.f5085b = bitmap != null ? new g(bitmap.getWidth(), bitmap.getHeight()) : new g(0, 0);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.h
    public final Bitmap a() {
        return this.f5084a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.h
    public final ed b() {
        return this.f5085b;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.h
    public final void c() {
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ae
    public final boolean d() {
        return true;
    }
}
