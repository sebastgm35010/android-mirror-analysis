package com.google.android.libraries.geo.mapcore.renderer;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap f5086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ed f5087b;

    public j(Bitmap bitmap) {
        this.f5086a = bitmap;
        this.f5087b = new g(bitmap.getWidth(), bitmap.getHeight());
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.h
    public final Bitmap a() {
        Bitmap bitmap = this.f5086a;
        this.f5086a = null;
        return bitmap;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.h
    public final ed b() {
        return this.f5087b;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.h
    public final void c() {
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ae
    public final boolean d() {
        return this.f5086a != null;
    }
}
