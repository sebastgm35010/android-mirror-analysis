package net.easyconn.carman.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public class BatteryView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f57811b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f57812f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f57813g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f57814h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f57815i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f57816j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f57817k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f57818l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Paint f57819m0;

    public BatteryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f57819m0.setStyle(Paint.Style.STROKE);
        this.f57819m0.setStrokeWidth(this.f57814h0);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i7 = this.f57812f0 + paddingLeft;
        float f7 = i7;
        canvas.drawRect(paddingLeft, paddingTop, f7, this.f57813g0 + paddingTop, this.f57819m0);
        this.f57819m0.setStyle(Paint.Style.FILL);
        int i8 = this.f57815i0;
        int i9 = paddingLeft + i8;
        int i10 = paddingTop + i8;
        canvas.drawRect(i9, i10, ((int) ((this.f57812f0 - (i8 * 2)) * (this.f57811b / 100.0f))) + i9, (this.f57813g0 - (i8 * 2)) + i10, this.f57819m0);
        int i11 = this.f57813g0;
        int i12 = this.f57817k0;
        int i13 = paddingTop + ((i11 - i12) / 2);
        canvas.drawRect(f7, i13, i7 + this.f57816j0, i12 + i13, this.f57819m0);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode != 1073741824) {
            size = getPaddingLeft() + this.f57812f0 + this.f57816j0 + getPaddingRight();
        }
        int mode2 = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i8);
        if (mode2 != 1073741824) {
            size2 = getPaddingTop() + this.f57813g0 + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    public void setPower(int i7) {
        float f7 = i7;
        this.f57811b = f7;
        if (f7 < 0.0f) {
            this.f57811b = 0.0f;
        }
        invalidate();
    }

    public BatteryView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57811b = 50.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BatteryView);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i8 = 0; i8 < indexCount; i8++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i8);
            if (index == R.styleable.BatteryView_bodyWidth) {
                this.f57812f0 = (int) typedArrayObtainStyledAttributes.getDimension(index, 100.0f);
            } else if (index == R.styleable.BatteryView_bodyHeight) {
                this.f57813g0 = (int) typedArrayObtainStyledAttributes.getDimension(index, 50.0f);
            } else if (index == R.styleable.BatteryView_bodyFrameWidth) {
                this.f57814h0 = (int) typedArrayObtainStyledAttributes.getDimension(index, 5.0f);
            } else if (index == R.styleable.BatteryView_insideSpace) {
                this.f57815i0 = (int) typedArrayObtainStyledAttributes.getDimension(index, 5.0f);
            } else if (index == R.styleable.BatteryView_headWidth) {
                this.f57816j0 = (int) typedArrayObtainStyledAttributes.getDimension(index, 10.0f);
            } else if (index == R.styleable.BatteryView_headHeight) {
                this.f57817k0 = (int) typedArrayObtainStyledAttributes.getDimension(index, 80.0f);
            } else if (index == R.styleable.BatteryView_batteryColor) {
                this.f57818l0 = typedArrayObtainStyledAttributes.getColor(index, SupportMenu.CATEGORY_MASK);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f57819m0 = paint;
        paint.setColor(this.f57818l0);
    }
}
