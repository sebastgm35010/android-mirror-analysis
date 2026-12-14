package net.easyconn.custom.home;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes8.dex */
public class CornerRadiusImageView extends AppCompatImageView {
    private int cornerRounded;
    private int defaultRadius;
    private float height;
    private int radius;
    private float width;

    class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f58455a;

        a(int i7) {
            this.f58455a = i7;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f58455a);
        }
    }

    public CornerRadiusImageView(Context context) {
        this(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CornerRadiusImageView);
        this.radius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.CornerRadiusImageView_radius, this.defaultRadius);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        int i7 = this.radius;
        int i8 = i7 * 2;
        int i9 = i7 * 2;
        float f7 = this.width;
        float f8 = i8;
        if ((f7 < f8 || this.height <= i9) && this.cornerRounded == 0) {
            super.onDraw(canvas);
            return;
        }
        if (f7 != 0.0f && this.height != 0.0f) {
            Path path = new Path();
            RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            int i10 = this.cornerRounded;
            if (i10 != 0) {
                if (i10 == 1) {
                    int i11 = this.radius;
                    path.addRoundRect(rectF, new float[]{i11, i11, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
                } else if (i10 == 2) {
                    int i12 = this.radius;
                    path.addRoundRect(rectF, new float[]{0.0f, 0.0f, i12, i12, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
                } else if (i10 == 3) {
                    int i13 = this.radius;
                    path.addRoundRect(rectF, new float[]{0.0f, 0.0f, 0.0f, 0.0f, i13, i13, 0.0f, 0.0f}, Path.Direction.CW);
                } else if (i10 == 4) {
                    int i14 = this.radius;
                    path.addRoundRect(rectF, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, i14, i14}, Path.Direction.CW);
                }
            } else if (this.width >= f8 && this.height > i9) {
                path.moveTo(this.radius, 0.0f);
                path.lineTo(this.width - this.radius, 0.0f);
                float f9 = this.width;
                path.quadTo(f9, 0.0f, f9, this.radius);
                path.lineTo(this.width, this.height - this.radius);
                float f10 = this.width;
                float f11 = this.height;
                path.quadTo(f10, f11, f10 - this.radius, f11);
                path.lineTo(this.radius, this.height);
                float f12 = this.height;
                path.quadTo(0.0f, f12, 0.0f, f12 - this.radius);
                path.lineTo(0.0f, this.radius);
                path.quadTo(0.0f, 0.0f, this.radius, 0.0f);
            }
            canvas.clipPath(path);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        this.width = getWidth();
        this.height = getHeight();
    }

    public void setCornerRadius(int i7) {
        this.radius = i7;
        setOutlineProvider(new a(i7));
        setClipToOutline(true);
    }

    public void setCornerRounded(int i7, int i8) {
        this.radius = i7;
        this.cornerRounded = i8;
        invalidate();
    }

    public CornerRadiusImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CornerRadiusImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.defaultRadius = 0;
        init(context, attributeSet);
    }
}
