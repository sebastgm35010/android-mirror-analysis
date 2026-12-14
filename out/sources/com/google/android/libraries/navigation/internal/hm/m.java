package com.google.android.libraries.navigation.internal.hm;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f25998a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f25999b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f26000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bitmap f26002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f26003f = new RectF();

    public m(k kVar) {
        this.f26000c = kVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        com.google.android.libraries.navigation.internal.p.b bVar;
        com.google.android.libraries.navigation.internal.p.d dVar;
        Bitmap bitmapA;
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        Matrix matrix = (Matrix) f25998a.get();
        float[] fArr = (float[]) f25999b.get();
        canvas.getMatrix(matrix);
        matrix.getValues(fArr);
        float fHypot = (float) Math.hypot(fArr[0], fArr[3]);
        float fHypot2 = (float) Math.hypot(fArr[4], fArr[1]);
        float f7 = fArr[2];
        float f8 = fArr[5];
        float fFloor = f7 - ((float) Math.floor(f7));
        float fFloor2 = f8 - ((float) Math.floor(f8));
        float f9 = iWidth * fHypot;
        float f10 = fFloor + f9;
        double dCeil = Math.ceil(f10) - Math.floor(fFloor);
        float f11 = iHeight * fHypot2;
        float f12 = fFloor2 + f11;
        double dCeil2 = Math.ceil(f12) - Math.floor(fFloor2);
        int i7 = bounds.left;
        RectF rectF = this.f26003f;
        rectF.left = i7 - (fFloor / fHypot);
        int i8 = bounds.top;
        rectF.top = i8 - (fFloor2 / fHypot2);
        int i9 = (int) dCeil;
        rectF.right = i7 + ((i9 - fFloor) / fHypot);
        int i10 = (int) dCeil2;
        rectF.bottom = i8 + ((i10 - fFloor2) / fHypot2);
        if (i9 <= 0 || i10 <= 0) {
            this.f26002e = null;
        } else {
            l lVar = this.f26000c.f25989a;
            u uVar = lVar.f25991a;
            int i11 = lVar.f25996f;
            int i12 = lVar.f25997g;
            Picture picture = lVar.f25992b;
            com.google.android.libraries.navigation.internal.p.d dVar2 = lVar.f25993c;
            Bitmap.Config config = lVar.f25994d;
            if (i11 <= 0 || i12 <= 0) {
                bVar = new com.google.android.libraries.navigation.internal.p.b(fFloor, fFloor2, f10, f12);
            } else {
                float f13 = f9 / i11;
                float f14 = f11 / i12;
                bVar = new com.google.android.libraries.navigation.internal.p.b((dVar2.b() * f13) + fFloor, fFloor2 + (dVar2.d() * f14), fFloor + (dVar2.c() * f13), fFloor2 + (dVar2.a() * f14));
            }
            a aVar = new a();
            Objects.requireNonNull(picture);
            aVar.f25959a = picture;
            aVar.f25960b = bVar;
            Objects.requireNonNull(config);
            aVar.f25961c = config;
            aVar.f25962d = i9;
            byte b7 = aVar.f25964f;
            aVar.f25963e = i10;
            aVar.f25964f = (byte) (b7 | 3);
            Picture picture2 = aVar.f25959a;
            if (picture2 == null || (dVar = aVar.f25960b) == null) {
                throw new IllegalStateException();
            }
            b bVar2 = new b(picture2, dVar, config, i9, i10);
            j jVar = new j(picture, bVar, i9, i10, config);
            synchronized (uVar.f26009b) {
                try {
                    bitmapA = (Bitmap) uVar.f26009b.f(bVar2);
                    if (bitmapA == null) {
                        bitmapA = (Bitmap) uVar.f26011d.b(bVar2);
                        if (bitmapA == null) {
                            bitmapA = jVar.a();
                        }
                        uVar.f26009b.m(bVar2, bitmapA);
                    }
                    uVar.f26011d.c(bVar2, bitmapA);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f26002e = bitmapA;
        }
        Bitmap bitmap = this.f26002e;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f26003f, this.f26000c.f25990b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f26000c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f26000c.f25989a.f25997g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f26000c.f25989a.f25996f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int i7 = this.f26000c.f25989a.f25995e;
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f26001d) {
            k kVar = this.f26000c;
            this.f26000c = new k(kVar.f25989a, new Paint(kVar.f25990b));
            this.f26001d = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f26000c.f25990b.setAlpha(i7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f26000c.f25990b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z6) {
        this.f26000c.f25990b.setDither(z6);
        invalidateSelf();
    }
}
