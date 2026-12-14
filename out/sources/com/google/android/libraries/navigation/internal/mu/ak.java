package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.navigation.internal.ya.bq;

/* JADX INFO: loaded from: classes4.dex */
public class ak extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f29054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ap f29055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ap f29056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ap f29057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ x f29058e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(Object[] objArr, ah ahVar, ap apVar, ap apVar2, ap apVar3, x xVar) {
        super(objArr);
        this.f29054a = ahVar;
        this.f29055b = apVar;
        this.f29056c = apVar2;
        this.f29057d = apVar3;
        this.f29058e = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        Bitmap bitmapExtractAlpha;
        Drawable drawableA = this.f29054a.a(context);
        int iE = this.f29055b.e(context);
        int iD = this.f29056c.d(context);
        int iD2 = this.f29057d.d(context);
        Drawable.ConstantState constantState = drawableA.getConstantState();
        int i7 = ((ae) this.f29058e).f29046a;
        com.google.android.libraries.navigation.internal.mm.a aVar = new com.google.android.libraries.navigation.internal.mm.a(constantState, iE, iD, iD2, i7);
        Bitmap bitmap = (Bitmap) com.google.android.libraries.navigation.internal.mm.e.f28941a.b(aVar);
        if (bitmap == null) {
            int[] iArr = new int[2];
            int intrinsicWidth = drawableA.getIntrinsicWidth();
            int intrinsicHeight = drawableA.getIntrinsicHeight();
            boolean z6 = intrinsicWidth > 0 && intrinsicHeight > 0;
            Integer numValueOf = Integer.valueOf(intrinsicWidth);
            Integer numValueOf2 = Integer.valueOf(intrinsicHeight);
            if (!z6) {
                throw new IllegalArgumentException(bq.a("The original Drawable doesn't have an intrinsic size. Drawable: %s, Width: %s, Height:%s", drawableA, numValueOf, numValueOf2));
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ALPHA_8);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableA.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawableA.draw(canvas);
            Paint paint = new Paint();
            paint.setMaskFilter(new BlurMaskFilter(iE, BlurMaskFilter.Blur.NORMAL));
            try {
                bitmapExtractAlpha = bitmapCreateBitmap.extractAlpha(paint, iArr);
            } catch (RuntimeException unused) {
                bitmapExtractAlpha = bitmapCreateBitmap;
            }
            bitmapCreateBitmap.getWidth();
            bitmapCreateBitmap.getHeight();
            int width = bitmapExtractAlpha.getWidth();
            int height = bitmapExtractAlpha.getHeight();
            int iAbs = Math.abs(iD);
            int i8 = width + iAbs + iAbs;
            int iAbs2 = Math.abs(iD2);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i8, height + iAbs2 + iAbs2, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_ATOP));
            canvas2.translate(Math.abs(iD), Math.abs(iD2));
            canvas2.drawBitmap(bitmapExtractAlpha, iD, iD2, paint2);
            canvas2.translate(-iArr[0], -iArr[1]);
            drawableA.draw(canvas2);
            com.google.android.libraries.navigation.internal.mm.e.f28941a.c(aVar, bitmapCreateBitmap2);
            bitmap = bitmapCreateBitmap2;
        }
        return new BitmapDrawable(context.getResources(), bitmap);
    }
}
