package net.easyconn.carman.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class AverageLayout extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55073b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f55074f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f55075g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f55076h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f55077i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f55078j0;

    public AverageLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i11 = 0;
        int i12 = paddingLeft;
        int i13 = 1;
        int i14 = 0;
        while (i11 < getChildCount()) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (i14 <= (this.f55074f0 * i13) - 1) {
                    childAt.layout(i12, paddingTop, this.f55077i0 + i12, this.f55078j0 + paddingTop);
                    i14++;
                    i12 = (int) (i12 + this.f55077i0 + this.f55076h0);
                } else {
                    i13++;
                    i11--;
                    i14--;
                    paddingTop = (int) (paddingTop + this.f55078j0 + this.f55075g0);
                    i12 = paddingLeft;
                }
            }
            i11++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i8);
        int paddingLeft = size - (getPaddingLeft() + getPaddingRight());
        int i9 = this.f55074f0;
        this.f55077i0 = (paddingLeft - ((int) ((i9 - 1) * this.f55076h0))) / i9;
        int paddingTop = size2 - (getPaddingTop() + getPaddingBottom());
        int i10 = this.f55073b;
        this.f55078j0 = (paddingTop - ((int) ((i10 - 1) * this.f55075g0))) / i10;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f55077i0, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f55078j0, 1073741824);
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8) {
                childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public AverageLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AverageLayout);
        try {
            this.f55073b = typedArrayObtainStyledAttributes.getInt(R.styleable.AverageLayout_row, 1);
            this.f55074f0 = typedArrayObtainStyledAttributes.getInt(R.styleable.AverageLayout_col, 1);
            this.f55075g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AverageLayout_rowSpace, 0);
            this.f55076h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AverageLayout_colSpace, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (this.f55073b <= 0) {
                throw new RuntimeException("row must > 0");
            }
            if (this.f55074f0 <= 0) {
                throw new RuntimeException("col must > 0");
            }
            if (this.f55075g0 <= 0.0f) {
                this.f55075g0 = 0.0f;
            }
            if (this.f55076h0 <= 0.0f) {
                this.f55076h0 = 0.0f;
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
