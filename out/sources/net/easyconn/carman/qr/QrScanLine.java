package net.easyconn.carman.qr;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import net.easyconn.carman.theme.dark.R;

/* JADX INFO: loaded from: classes7.dex */
public class QrScanLine extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f56787b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Rect f56788f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f56789g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f56790h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f56791i0;

    public QrScanLine(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a() {
        this.f56791i0 = true;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.f56791i0 || (rect = this.f56788f0) == null || this.f56787b == null) {
            return;
        }
        int i7 = this.f56790h0 + (this.f56789g0 * 2);
        this.f56790h0 = i7;
        if (i7 >= rect.top + rect.height()) {
            this.f56790h0 = this.f56788f0.top;
        }
        Drawable drawable = this.f56787b;
        Rect rect2 = this.f56788f0;
        int i8 = rect2.left;
        int i9 = this.f56790h0;
        drawable.setBounds(i8, i9, rect2.right, this.f56789g0 + i9);
        this.f56787b.draw(canvas);
        postInvalidateDelayed(16L);
    }

    public void setRect(Rect rect) {
        if (rect == null) {
            return;
        }
        this.f56788f0 = rect;
        this.f56790h0 = rect.top;
        this.f56791i0 = false;
        invalidate();
    }

    public QrScanLine(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f56789g0 = (int) TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
        int color = ContextCompat.getColor(context, R.color.c_navy);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setShape(0);
        gradientDrawable.setColors(new int[]{0, color, 0});
        this.f56787b = gradientDrawable;
    }
}
