package net.easyconn.carman.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public class CustomProgressBar extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f57859b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f57860f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f57861g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Paint f57862h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f57863i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f57864j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f57865k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f57866l0;

    public CustomProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int measuredWidth = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        int iMin = Math.min(measuredWidth, measuredHeight) - (this.f57859b / 2);
        RectF rectF = new RectF(measuredWidth - iMin, measuredHeight - iMin, measuredWidth + iMin, measuredHeight + iMin);
        this.f57862h0.setStyle(this.f57865k0 ? Paint.Style.FILL : Paint.Style.STROKE);
        this.f57862h0.setStrokeCap(this.f57865k0 ? Paint.Cap.BUTT : Paint.Cap.ROUND);
        this.f57862h0.setColor(this.f57860f0);
        canvas.drawArc(rectF, this.f57866l0 * 90, 360.0f, this.f57865k0, this.f57862h0);
        this.f57862h0.setColor(this.f57861g0);
        canvas.drawArc(rectF, this.f57866l0 * 90, (((this.f57863i0 * 100) / getMax()) / 100.0f) * 360.0f, this.f57865k0, this.f57862h0);
        invalidate();
    }

    public int getColor() {
        return this.f57860f0;
    }

    public int getDrawWidth() {
        return this.f57859b;
    }

    public int getMax() {
        return this.f57864j0;
    }

    public int getProgress() {
        return this.f57863i0;
    }

    public int getProgressColor() {
        return this.f57861g0;
    }

    public void setColor(int i7) {
        this.f57860f0 = i7;
    }

    public void setDrawWidth(int i7) {
        this.f57859b = i7;
    }

    public void setMax(int i7) {
        this.f57864j0 = i7;
    }

    public synchronized void setProgress(int i7) {
        this.f57863i0 = i7;
    }

    public void setProgressColor(int i7) {
        this.f57861g0 = i7;
    }

    public CustomProgressBar(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public CustomProgressBar(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f57859b = 40;
        this.f57860f0 = -7829368;
        this.f57861g0 = SupportMenu.CATEGORY_MASK;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CustomProgressBar);
        this.f57861g0 = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomProgressBar_progressColor, SupportMenu.CATEGORY_MASK);
        this.f57860f0 = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomProgressBar_drawColor, -7829368);
        this.f57859b = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CustomProgressBar_progressWidth, 40.0f);
        this.f57864j0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CustomProgressBar_max, 100);
        this.f57865k0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CustomProgressBar_pieChart, false);
        this.f57866l0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CustomProgressBar_start, 1);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f57862h0 = paint;
        paint.setAntiAlias(true);
        this.f57862h0.setStrokeWidth(this.f57859b);
    }
}
