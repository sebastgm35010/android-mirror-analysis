package com.google.android.libraries.geo.mapcore.renderer;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f5089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f5090c;

    public k(Resources resources, int i7) {
        this.f5089b = resources;
        this.f5088a = i7;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.h
    public final Bitmap a() {
        Bitmap bitmap = this.f5090c;
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.f5089b, this.f5088a);
        this.f5090c = bitmapDecodeResource;
        return bitmapDecodeResource;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.h
    public final ed b() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(this.f5089b, this.f5088a, options);
        int i7 = this.f5089b.getDisplayMetrics().densityDpi;
        TypedValue typedValue = new TypedValue();
        this.f5089b.getValue(this.f5088a, typedValue, true);
        int i8 = typedValue.density;
        if (i8 == 65535) {
            i8 = i7;
        } else if (i8 == 0) {
            i8 = 160;
        }
        float f7 = i7 / i8;
        return new g((int) ((options.outWidth * f7) + 0.5f), (int) ((options.outHeight * f7) + 0.5f));
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.h
    public final void c() {
        this.f5090c = null;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ae
    public final boolean d() {
        return true;
    }
}
