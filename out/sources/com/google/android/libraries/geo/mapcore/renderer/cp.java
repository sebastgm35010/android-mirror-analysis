package com.google.android.libraries.geo.mapcore.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes4.dex */
public final class cp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f4796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ad f4798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f4799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ac f4806k;

    public cp(ac acVar, int i7, int i8) {
        this.f4796a = null;
        this.f4797b = null;
        this.f4798c = null;
        this.f4799d = null;
        this.f4806k = acVar;
        this.f4800e = 0;
        this.f4801f = i7;
        this.f4802g = i8;
        this.f4803h = i7;
        this.f4804i = i8;
        this.f4805j = false;
    }

    public static Bitmap e(Bitmap bitmap, Bitmap.Config config, boolean z6) {
        if (g(bitmap.getWidth()) && g(bitmap.getHeight())) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iF = f(width);
        int iF2 = f(height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iF, iF2, config);
        if (bitmapCreateBitmap == null) {
            throw new OutOfMemoryError(com.google.android.libraries.navigation.internal.b.b.l(iF2, iF, "Could not allocate new bitmap of size ", " * "));
        }
        bitmapCreateBitmap.setDensity(bitmap.getDensity());
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        if (z6) {
            canvas.drawBitmap(bitmap, new Rect(0, 0, width, height), new Rect(0, 0, iF, iF2), paint);
            return bitmapCreateBitmap;
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (iF > width) {
            canvas.drawBitmap(bitmap, new Rect(width - 1, 0, width, height), new Rect(width, 0, width + 1, height), paint);
        }
        if (iF2 > height) {
            canvas.drawBitmap(bitmap, new Rect(0, height - 1, width, height), new Rect(0, height, width, height + 1), paint);
        }
        if (iF > width && iF2 > height) {
            canvas.drawBitmap(bitmap, new Rect(width - 1, height - 1, width, height), new Rect(width, height, width + 1, height + 1), paint);
        }
        return bitmapCreateBitmap;
    }

    public static int f(int i7) {
        int i8 = 1;
        while (i8 < i7) {
            i8 += i8;
        }
        return i8;
    }

    private static boolean g(int i7) {
        return i7 != 0 && (i7 & (i7 + (-1))) == 0;
    }

    public final float a() {
        float f7 = this.f4801f;
        float f8 = this.f4803h;
        return ((f7 + f7) - 1.0f) * (1.0f / (f8 + f8));
    }

    public final float b() {
        float f7 = this.f4802g;
        float f8 = this.f4804i;
        return ((f7 + f7) - 1.0f) * (1.0f / (f8 + f8));
    }

    public final float c() {
        float f7 = this.f4803h;
        return 1.0f / (f7 + f7);
    }

    public final float d() {
        float f7 = this.f4804i;
        return 1.0f / (f7 + f7);
    }

    public cp(h hVar, int i7, int i8, int i9, int i10, boolean z6) {
        this.f4796a = null;
        this.f4797b = null;
        this.f4798c = null;
        this.f4799d = hVar;
        this.f4806k = null;
        this.f4800e = 0;
        this.f4801f = i7;
        this.f4802g = i8;
        this.f4803h = i9;
        this.f4804i = i10;
        this.f4805j = z6;
    }

    public cp(Bitmap bitmap, boolean z6) {
        int width;
        int height;
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        if (bp.a().a(z6)) {
            width = width2;
            height = height2;
        } else {
            bitmap = e(bitmap, bitmap.getConfig(), z6);
            width = bitmap.getWidth();
            height = bitmap.getHeight();
            if (z6) {
                width2 = width;
                height2 = height;
            }
        }
        this.f4796a = bitmap;
        this.f4797b = null;
        this.f4798c = null;
        this.f4799d = null;
        this.f4806k = null;
        this.f4800e = 0;
        this.f4801f = width2;
        this.f4802g = height2;
        this.f4803h = width;
        this.f4804i = height;
        this.f4805j = z6;
    }

    public cp(byte[] bArr, int i7, int i8, int i9, boolean z6) {
        int iF;
        int iF2;
        if (bp.a().a(z6)) {
            iF = i8;
            iF2 = i9;
        } else {
            iF = f(i8);
            iF2 = f(i9);
            if (!g(i8) || !g(i9)) {
                byte[] bArr2 = new byte[i7 * iF * iF2];
                for (int i10 = 0; i10 < i9; i10++) {
                    System.arraycopy(bArr, i10 * i8 * i7, bArr2, i10 * iF * i7, i8 * i7);
                }
                bArr = bArr2;
            }
            if (z6) {
                i8 = iF;
                i9 = iF2;
            }
        }
        this.f4796a = null;
        this.f4797b = bArr;
        this.f4798c = null;
        this.f4799d = null;
        this.f4806k = null;
        this.f4800e = i7;
        this.f4801f = i8;
        this.f4802g = i9;
        this.f4803h = iF;
        this.f4804i = iF2;
        this.f4805j = z6;
    }
}
