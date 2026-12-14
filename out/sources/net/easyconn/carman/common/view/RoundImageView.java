package net.easyconn.carman.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class RoundImageView extends AppCompatImageView {
    private float height;
    private int leftBottomRadius;
    private int leftTopRadius;
    private int paddingBottom;
    private int paddingLeft;
    private int paddingRight;
    private int paddingTop;

    @NonNull
    private Path path;
    private int rightBottomRadius;
    private int rightTopRadius;
    private float width;

    public RoundImageView(@NonNull Context context) {
        this(context, null);
        init(context, null);
    }

    private void init(@NonNull Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RoundImageView);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.RoundImageView_radius, 0);
        this.leftTopRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.RoundImageView_left_top_radius, 0);
        this.rightTopRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.RoundImageView_right_top_radius, 0);
        this.rightBottomRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.RoundImageView_right_bottom_radius, 0);
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.RoundImageView_left_bottom_radius, 0);
        this.leftBottomRadius = dimensionPixelOffset2;
        if (this.leftTopRadius == 0) {
            this.leftTopRadius = dimensionPixelOffset;
        }
        if (this.rightTopRadius == 0) {
            this.rightTopRadius = dimensionPixelOffset;
        }
        if (this.rightBottomRadius == 0) {
            this.rightBottomRadius = dimensionPixelOffset;
        }
        if (dimensionPixelOffset2 == 0) {
            this.leftBottomRadius = dimensionPixelOffset;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(@NonNull Canvas canvas) {
        int iMax = Math.max(this.leftTopRadius, this.leftBottomRadius) + Math.max(this.rightTopRadius, this.rightBottomRadius);
        int iMax2 = Math.max(this.leftTopRadius, this.rightTopRadius) + Math.max(this.leftBottomRadius, this.rightBottomRadius);
        if (this.width >= iMax && this.height > iMax2) {
            this.path.moveTo(this.leftTopRadius + this.paddingLeft, this.paddingTop);
            this.path.lineTo((this.width - this.rightTopRadius) - this.paddingRight, this.paddingTop);
            Path path = this.path;
            float f7 = this.width;
            int i7 = this.paddingRight;
            int i8 = this.paddingTop;
            path.quadTo(f7 - i7, i8, f7 - i7, this.rightTopRadius + i8);
            this.path.lineTo(this.width - this.paddingRight, (this.height - this.rightBottomRadius) - this.paddingBottom);
            Path path2 = this.path;
            float f8 = this.width;
            int i9 = this.paddingRight;
            float f9 = this.height;
            int i10 = this.paddingBottom;
            path2.quadTo(f8 - i9, f9 - i10, (f8 - this.rightBottomRadius) - i9, f9 - i10);
            this.path.lineTo(this.leftBottomRadius + this.paddingLeft, this.height - this.paddingTop);
            Path path3 = this.path;
            int i11 = this.paddingLeft;
            float f10 = this.height;
            int i12 = this.paddingTop;
            path3.quadTo(i11, f10 - i12, i11, (f10 - this.leftBottomRadius) - i12);
            this.path.lineTo(this.paddingLeft, this.leftTopRadius + this.paddingTop);
            Path path4 = this.path;
            int i13 = this.paddingLeft;
            int i14 = this.paddingTop;
            path4.quadTo(i13, i14, this.leftTopRadius + i13, i14);
            canvas.clipPath(this.path);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        this.paddingLeft = getPaddingLeft();
        this.paddingTop = getPaddingTop();
        this.paddingRight = getPaddingRight();
        this.paddingBottom = getPaddingBottom();
        this.width = getWidth();
        this.height = getHeight();
    }

    public RoundImageView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        init(context, attributeSet);
    }

    public RoundImageView(@NonNull Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.path = new Path();
        init(context, attributeSet);
    }
}
