package com.google.android.libraries.geo.mapcore.renderer;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public final class eh extends ev {
    public eh(String str, int i7, int i8) {
        super(str, null, i7, i8);
    }

    final synchronized void a(Bitmap bitmap, int i7, int i8) {
        int width;
        int height;
        boolean z6 = true;
        try {
            if (bitmap == null) {
                width = com.google.android.libraries.navigation.internal.hp.l.f(i7, 1);
                height = com.google.android.libraries.navigation.internal.hp.l.f(i8, 1);
            } else {
                width = bitmap.getWidth();
                height = bitmap.getHeight();
            }
            int i9 = bp.a().f4644b;
            if (width <= i9 && height <= i9) {
                if (this.f5038f == 1) {
                    z6 = false;
                }
                if (bitmap != null) {
                    d(new cp(bitmap, z6));
                    bitmap.getRowBytes();
                    bitmap.getHeight();
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Textures with dimensions " + width + "x" + height + " are larger than  the maximum supported size " + i9 + "x" + i9);
        } catch (Throwable th) {
            throw th;
        }
    }
}
