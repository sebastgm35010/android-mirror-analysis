package net.easyconn.custom.home.palace_grid;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.badge.BadgeDrawable;
import net.easyconn.custom.home.CornerRadiusImageView;
import net.easyconn.custom.home.GridImageView;
import net.easyconn.custom.home.R;

/* JADX INFO: loaded from: classes8.dex */
public class PalaceGridItemLayout extends FrameLayout {
    private static final String TAG = "PalaceGridItemLayout";
    private ConstraintLayout clTitle;
    private GridImageView iv_grid_view;
    private int mSubscriptGravity;
    private View vClick;
    private CornerRadiusImageView vHintPoint;
    private CornerRadiusImageView vIcon;
    private CornerRadiusImageView vIconPause;
    private CornerRadiusImageView vNewSubscript;
    private CornerRadiusImageView vNewSubscriptBottom_right;
    private CornerRadiusImageView vNewSubscriptHalf;
    private WaveProgressView vProgress;
    private CornerRadiusImageView vSubscript;
    private TextView vTitle;
    private CornerRadiusImageView vTopRight;

    public PalaceGridItemLayout(@NonNull Context context) {
        this(context, null);
    }

    public int dip2px(float f7) {
        return (int) ((f7 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        super.onLayout(z6, i7, i8, i9, i10);
        boolean z7 = ViewCompat.getLayoutDirection(this) == 1;
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        int measuredWidth2 = this.vClick.getMeasuredWidth();
        int measuredHeight = this.vClick.getMeasuredHeight();
        int measuredWidth3 = this.vTitle.getMeasuredWidth();
        int measuredHeight2 = this.vTitle.getMeasuredHeight();
        dip2px(4.0f);
        Rect rect = new Rect();
        rect.left = (measuredWidth - measuredWidth2) / 2;
        int iDip2px = dip2px(10.0f);
        rect.top = iDip2px;
        int i13 = rect.left;
        int i14 = i13 + measuredWidth2;
        rect.right = i14;
        int i15 = iDip2px + measuredHeight;
        rect.bottom = i15;
        this.vClick.layout(i13, iDip2px, i14, i15);
        int measuredWidth4 = this.vIcon.getMeasuredWidth();
        int measuredHeight3 = this.vIcon.getMeasuredHeight();
        int i16 = rect.left + ((measuredWidth2 - measuredWidth4) / 2);
        int i17 = rect.top + ((measuredHeight - measuredHeight3) / 2);
        int i18 = measuredWidth4 + i16;
        int i19 = measuredHeight3 + i17;
        this.vIcon.layout(i16, i17, i18, i19);
        this.iv_grid_view.layout(i16, i17, i18, i19);
        int measuredWidth5 = this.vHintPoint.getMeasuredWidth();
        int measuredHeight4 = this.vHintPoint.getMeasuredHeight();
        int i20 = z7 ? rect.left : rect.right;
        int i21 = rect.top;
        this.vHintPoint.layout(i20 - measuredWidth5, i21, i20, measuredHeight4 + i21);
        int measuredWidth6 = this.vNewSubscript.getMeasuredWidth();
        int measuredHeight5 = this.vNewSubscript.getMeasuredHeight();
        int i22 = z7 ? i16 + measuredWidth6 : i18;
        this.vNewSubscript.layout(i22 - measuredWidth6, i17, i22, measuredHeight5 + i17);
        int measuredWidth7 = this.vNewSubscriptHalf.getMeasuredWidth();
        int measuredHeight6 = this.vNewSubscriptHalf.getMeasuredHeight();
        int i23 = z7 ? i16 + measuredWidth7 : i18;
        this.vNewSubscriptHalf.layout(i23 - measuredWidth7, i17, i23, measuredHeight6 + i17);
        int measuredWidth8 = this.vNewSubscriptBottom_right.getMeasuredWidth();
        int measuredHeight7 = this.vNewSubscriptBottom_right.getMeasuredHeight();
        int i24 = z7 ? i16 + measuredWidth8 : i18;
        this.vNewSubscriptBottom_right.layout(i24 - measuredWidth8, i19 - measuredHeight7, i24, i19);
        this.vProgress.layout(i16, i17, this.vProgress.getMeasuredWidth() + i16, this.vProgress.getMeasuredHeight() + i17);
        this.vIconPause.layout(i16, i17, this.vIconPause.getMeasuredWidth() + i16, this.vIconPause.getMeasuredHeight() + i17);
        int measuredWidth9 = this.vSubscript.getMeasuredWidth();
        int measuredHeight8 = this.vSubscript.getMeasuredHeight();
        int i25 = this.mSubscriptGravity;
        if ((i25 & GravityCompat.END) == 8388613) {
            if (z7) {
                i11 = rect.left;
                i12 = i11 + measuredWidth9;
            } else {
                i12 = rect.right;
            }
        } else if (z7) {
            i12 = rect.right;
        } else {
            i11 = rect.left;
            i12 = i11 + measuredWidth9;
        }
        int i26 = (i25 & 80) == 80 ? rect.bottom : rect.top + measuredHeight8;
        this.vSubscript.layout(i12 - measuredWidth9, i26 - measuredHeight8, i12, i26);
        int i27 = (measuredWidth - measuredWidth3) / 2;
        int i28 = measuredWidth3 + i27;
        int i29 = measuredHeight2 + i19;
        this.clTitle.layout(i27, i19, i28, i29);
        this.vTitle.layout(i27, i19, i28, i29);
        int iMin = Math.min((int) (((double) measuredWidth) * 0.16d), i17 * 2);
        this.vTopRight.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec(iMin, 1073741824));
        int measuredWidth10 = this.vTopRight.getMeasuredWidth();
        int measuredHeight9 = this.vTopRight.getMeasuredHeight();
        int i30 = (int) (measuredHeight9 * 0.2f);
        int i31 = (int) (measuredWidth10 * 0.7f);
        this.vTopRight.layout(i18 - i31, i17 - i30, i18 + (measuredWidth10 - i31), i17 + (measuredHeight9 - i30));
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        int measuredHeight = getMeasuredHeight();
        float f7 = measuredHeight;
        int i9 = (int) (0.56f * f7);
        this.vClick.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
        this.vIcon.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
        this.iv_grid_view.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
        this.vProgress.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
        this.vIconPause.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
        int i10 = (int) (0.1f * f7);
        this.vHintPoint.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
        int i11 = (int) (f7 * 0.2f);
        this.vSubscript.measure(View.MeasureSpec.makeMeasureSpec(i11, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
        float f8 = i9;
        int i12 = (int) (0.5f * f8);
        this.vNewSubscriptHalf.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
        int i13 = (int) (f8 * 0.36f);
        this.vNewSubscriptBottom_right.measure(View.MeasureSpec.makeMeasureSpec(i13, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
        int iDip2px = ((measuredHeight - dip2px(10.0f)) - i9) + ((i9 - i9) / 2);
        this.clTitle.measure(i7, View.MeasureSpec.makeMeasureSpec(iDip2px, 1073741824));
        this.vTitle.measure(i7, View.MeasureSpec.makeMeasureSpec(iDip2px, 1073741824));
    }

    protected void setSubscriptGravity(int i7) {
        this.mSubscriptGravity = i7;
        invalidate();
    }

    public PalaceGridItemLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PalaceGridItemLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mSubscriptGravity = BadgeDrawable.BOTTOM_END;
        View.inflate(context, R.layout.palace_grid_item_custom, this);
        this.iv_grid_view = (GridImageView) findViewById(R.id.iv_grid_view);
        this.clTitle = (ConstraintLayout) findViewById(R.id.cl_title);
        this.vClick = findViewById(R.id.v_click);
        this.vIcon = (CornerRadiusImageView) findViewById(R.id.iv_icon);
        this.vHintPoint = (CornerRadiusImageView) findViewById(R.id.iv_hint_point);
        this.vNewSubscript = (CornerRadiusImageView) findViewById(R.id.iv_new_subscript);
        this.vNewSubscriptHalf = (CornerRadiusImageView) findViewById(R.id.iv_new_subscript_half);
        this.vNewSubscriptBottom_right = (CornerRadiusImageView) findViewById(R.id.iv_subscript_bottom_right);
        this.vSubscript = (CornerRadiusImageView) findViewById(R.id.iv_subscript);
        this.vProgress = (WaveProgressView) findViewById(R.id.iv_progress);
        this.vIconPause = (CornerRadiusImageView) findViewById(R.id.iv_pause);
        this.vTopRight = (CornerRadiusImageView) findViewById(R.id.iv_top_right);
        this.vTitle = (TextView) findViewById(R.id.tv_title);
    }
}
