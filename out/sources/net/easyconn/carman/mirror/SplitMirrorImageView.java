package net.easyconn.carman.mirror;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;

/* JADX INFO: loaded from: classes7.dex */
public class SplitMirrorImageView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f55705b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Rect f55706f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Rect f55707g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Boolean f55708h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final int f55709i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Matrix f55710j0;

    public SplitMirrorImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap = this.f55705b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        int marginStart = marginLayoutParams.getMarginStart();
        int i7 = marginLayoutParams.topMargin;
        int marginEnd = marginLayoutParams.getMarginEnd();
        int i8 = marginLayoutParams.bottomMargin;
        int width = this.f55705b.getWidth();
        int height = this.f55705b.getHeight();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        L.d("SplitMirrorImageView", "bitmapWidth:" + width + ", bitmapHeight:" + height + ", measuredWidth:" + measuredWidth + ", measuredHeight:" + measuredHeight);
        if (width == measuredWidth && height == measuredHeight) {
            canvas.drawBitmap(this.f55705b, 0.0f, 0.0f, (Paint) null);
            return;
        }
        if (width == marginStart + measuredWidth + marginEnd && height == i7 + measuredHeight + i8) {
            this.f55710j0.reset();
            float f7 = measuredHeight;
            this.f55710j0.setScale(measuredWidth / width, f7 / f7);
            canvas.drawBitmap(this.f55705b, this.f55710j0, null);
            return;
        }
        Rect rect = this.f55706f0;
        rect.right = measuredWidth;
        rect.bottom = measuredHeight;
        Rect rect2 = this.f55707g0;
        rect2.right = measuredWidth;
        rect2.bottom = measuredHeight;
        canvas.drawBitmap(this.f55705b, rect, rect2, (Paint) null);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f55705b = bitmap;
        postInvalidate();
    }

    public void setOrientation(boolean z6) {
        Boolean bool = this.f55708h0;
        if (bool == null || bool.booleanValue() != z6) {
            this.f55708h0 = Boolean.valueOf(z6);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            if (z6) {
                marginLayoutParams.setMarginStart(this.f55709i0);
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.setMarginEnd(this.f55709i0);
                marginLayoutParams.bottomMargin = 0;
                OutlineProvider.clipRoundRect((View) this, R.dimen.r_2);
            } else {
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.setMarginEnd(0);
                marginLayoutParams.bottomMargin = 0;
                OutlineProvider.clipRoundRect((View) this, 0.0f);
            }
            setLayoutParams(marginLayoutParams);
        }
    }

    public SplitMirrorImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55706f0 = new Rect();
        this.f55707g0 = new Rect();
        this.f55708h0 = null;
        this.f55710j0 = new Matrix();
        this.f55709i0 = DimenUtil.getDimensionPixelSize(getContext(), R.dimen.r_4);
    }
}
