package com.google.android.libraries.geo.mapcore.internal.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f4338c;

    public l(int i7, float f7, Paint paint) {
        this.f4336a = i7;
        this.f4337b = f7;
        this.f4338c = paint;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i7, int i8, float f7, int i9, int i10, int i11, Paint paint) {
        Paint paint2 = this.f4338c;
        int i12 = this.f4336a;
        int color = paint2.getColor();
        paint2.setColor(i12);
        this.f4338c.setStrokeWidth(this.f4337b);
        this.f4338c.setStyle(Paint.Style.STROKE);
        float f8 = i10;
        canvas.drawText(charSequence, i7, i8, f7, f8, this.f4338c);
        this.f4338c.setColor(color);
        this.f4338c.setStrokeWidth(0.0f);
        this.f4338c.setStyle(Paint.Style.FILL);
        canvas.drawText(charSequence, i7, i8, f7, f8, this.f4338c);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i7, int i8, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f4338c.getFontMetricsInt();
        if (fontMetricsInt2 != null && fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.leading = fontMetricsInt2.leading;
            fontMetricsInt.top = fontMetricsInt2.top;
        }
        return (int) this.f4338c.measureText(charSequence, i7, i8);
    }
}
