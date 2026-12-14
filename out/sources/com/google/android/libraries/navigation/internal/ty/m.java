package com.google.android.libraries.navigation.internal.ty;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
final class m extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f37013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f37014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f37015c;

    public m(float f7, int i7) {
        Paint paint = new Paint();
        this.f37013a = paint;
        this.f37014b = new RectF();
        this.f37015c = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setColor(i7);
        paint.setStrokeWidth(f7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float f7 = this.f37015c;
        float fMin = Math.min(bounds.height(), bounds.width());
        int i7 = bounds.left;
        int i8 = bounds.top;
        this.f37014b.set(i7, i8, i7 + fMin, i8 + fMin);
        this.f37014b.inset(this.f37013a.getStrokeWidth() / 2.0f, this.f37013a.getStrokeWidth() / 2.0f);
        canvas.drawArc(this.f37014b, -90.0f, (f7 * 360.0f) / 10000.0f, false, this.f37013a);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected final boolean onLevelChange(int i7) {
        if (i7 == this.f37015c) {
            return false;
        }
        this.f37015c = i7;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
