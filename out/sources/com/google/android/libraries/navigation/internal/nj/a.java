package com.google.android.libraries.navigation.internal.nj;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.LineHeightSpan;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends ReplacementSpan implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f29315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f29316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f29317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f29318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f29319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f29320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f29321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f29322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f29324j;

    public a(Drawable drawable, float f7) {
        if (drawable instanceof BitmapDrawable) {
            drawable.setFilterBitmap(true);
        }
        this.f29315a = drawable;
        this.f29316b = f7;
    }

    private final void a(Paint paint) {
        if (paint.getTextSize() == this.f29317c && paint.getTextScaleX() == this.f29318d) {
            return;
        }
        this.f29317c = paint.getTextSize();
        this.f29318d = paint.getTextScaleX();
        float f7 = this.f29316b;
        if (f7 > 0.0f) {
            int iCeil = (int) Math.ceil(this.f29317c * f7);
            this.f29319e = iCeil;
            this.f29320f = (int) Math.ceil(((iCeil * this.f29315a.getIntrinsicWidth()) / this.f29315a.getIntrinsicHeight()) * this.f29318d);
        }
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i7 = fontMetricsInt.ascent;
        int i8 = fontMetricsInt.descent;
        int i9 = this.f29319e;
        int i10 = ((i7 + i8) + i9) / 2;
        this.f29321g = i10;
        int i11 = i10 - i9;
        this.f29322h = i11;
        this.f29323i = (i11 + fontMetricsInt.top) - i7;
        this.f29324j = (i10 + fontMetricsInt.bottom) - i8;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i7, int i8, int i9, int i10, Paint.FontMetricsInt fontMetricsInt) {
        int i11 = fontMetricsInt.ascent;
        int i12 = this.f29322h;
        if (i11 > i12) {
            fontMetricsInt.ascent = i12;
        }
        int i13 = fontMetricsInt.descent;
        int i14 = this.f29321g;
        if (i13 < i14) {
            fontMetricsInt.descent = i14;
        }
        int i15 = fontMetricsInt.top;
        int i16 = this.f29323i;
        if (i15 > i16) {
            fontMetricsInt.top = i16;
        }
        int i17 = fontMetricsInt.bottom;
        int i18 = this.f29324j;
        if (i17 < i18) {
            fontMetricsInt.bottom = i18;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i7, int i8, float f7, int i9, int i10, int i11, Paint paint) {
        canvas.save();
        a(paint);
        this.f29315a.setBounds(0, 0, this.f29320f, this.f29319e);
        canvas.translate(f7, i10 + this.f29322h);
        this.f29315a.draw(canvas);
        canvas.restore();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (aVar.f29315a.equals(this.f29315a) && aVar.f29316b == this.f29316b) {
                return true;
            }
        }
        return false;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i7, int i8, Paint.FontMetricsInt fontMetricsInt) {
        a(paint);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = this.f29322h;
            fontMetricsInt.descent = this.f29321g;
            fontMetricsInt.top = this.f29323i;
            fontMetricsInt.bottom = this.f29324j;
        }
        return this.f29320f;
    }

    public final int hashCode() {
        return (this.f29315a.hashCode() * 31) + Float.floatToIntBits(this.f29316b);
    }

    public a(Drawable drawable, float f7, float f8) {
        if (drawable instanceof BitmapDrawable) {
            drawable.setFilterBitmap(true);
        }
        this.f29315a = drawable;
        this.f29316b = -1.0f;
        this.f29320f = (int) Math.ceil(f7);
        this.f29319e = (int) Math.ceil(f8);
    }
}
