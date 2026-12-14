package net.easyconn.carman.common.view;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridIndicatorView extends LinearLayout {
    private static final int DEFAULT_SIZE = 12;
    private static final String TAG = "PalaceGridIndicatorView";
    private int mCurrentSelectIndex;
    private int mIndicatorHeight;
    private int mIndicatorMargin;
    private float mScaleSize;

    @NonNull
    private final ShapeDrawable mSelectedBackground;
    private int mSelectedWidth;
    private int mTotalSize;

    @NonNull
    private final ShapeDrawable mUnSelectedBackground;
    private int mUnSelectedWidth;
    private a onSelectedIndexChanged;

    public interface a {
    }

    public PalaceGridIndicatorView(@NonNull Context context) {
        this(context, null);
    }

    private void addIndicator(ShapeDrawable shapeDrawable, int i7, int i8, int i9) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i7, i8);
        int i10 = this.mIndicatorMargin;
        layoutParams.leftMargin = i10;
        layoutParams.rightMargin = i10;
        layoutParams.gravity = 17;
        View view = new View(getContext());
        view.setBackground(shapeDrawable);
        addView(view, layoutParams);
    }

    private void adjust() {
        int iDp2px;
        Object parent = getParent();
        if (parent instanceof View) {
            iDp2px = ((View) parent).getWidth() - dp2px(80);
            L.d(TAG, "adjust: isView: width=" + iDp2px);
        } else {
            iDp2px = getResources().getDisplayMetrics().widthPixels - dp2px(80);
            L.d(TAG, "adjust: !isView: width=" + iDp2px);
        }
        int i7 = this.mTotalSize;
        int i8 = this.mUnSelectedWidth;
        if (iDp2px < (i7 * i8) + ((i7 - 1) * 2 * this.mIndicatorMargin)) {
            int i9 = (iDp2px - (i7 * i8)) / ((i7 - 1) * 2);
            this.mIndicatorMargin = i9;
            if (this.mSelectedWidth - i8 >= (i9 * 2) - dp2px(2)) {
                int i10 = this.mUnSelectedWidth;
                this.mSelectedWidth = i10;
                this.mUnSelectedWidth = (int) (i10 * this.mScaleSize);
            }
            L.d(TAG, "adjust mIndicatorMargin=" + this.mIndicatorMargin + ",mSelectedWidth=" + this.mSelectedWidth + ",mUnSelectedWidth=" + this.mUnSelectedWidth);
        }
        if (this.mIndicatorMargin < dp2px(1)) {
            int iDp2px2 = dp2px(1);
            this.mIndicatorMargin = iDp2px2;
            int i11 = this.mTotalSize;
            int i12 = (iDp2px - (((i11 - 1) * 2) * iDp2px2)) / i11;
            this.mUnSelectedWidth = i12;
            int i13 = (int) (i12 / this.mScaleSize);
            this.mSelectedWidth = i13;
            this.mIndicatorHeight = i13;
            L.d(TAG, "adjust: mSelectedWidth=" + this.mSelectedWidth + ",mUnSelectedWidth=" + this.mUnSelectedWidth);
        }
    }

    private int dp2px(int i7) {
        return (int) TypedValue.applyDimension(1, i7, getResources().getDisplayMetrics());
    }

    private void updateIndicator(View view, ShapeDrawable shapeDrawable, int i7, int i8) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i7;
        layoutParams.height = i8;
        view.setLayoutParams(layoutParams);
        view.setBackground(shapeDrawable);
    }

    private void updatePageSelected(int i7) {
        View childAt;
        int i8 = this.mCurrentSelectIndex;
        if (i8 != i7) {
            if (i8 >= 0 && (childAt = getChildAt(i8)) != null) {
                ShapeDrawable shapeDrawable = this.mUnSelectedBackground;
                int i9 = this.mUnSelectedWidth;
                updateIndicator(childAt, shapeDrawable, i9, i9);
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != null) {
                ShapeDrawable shapeDrawable2 = this.mSelectedBackground;
                int i10 = this.mSelectedWidth;
                updateIndicator(childAt2, shapeDrawable2, i10, i10);
            }
            this.mCurrentSelectIndex = i7;
        }
    }

    public void createIndicators(int i7, int i8) {
        removeAllViews();
        this.mTotalSize = i7;
        this.mCurrentSelectIndex = i8;
        if (i7 <= 1 || i8 < 0) {
            return;
        }
        adjust();
        for (int i9 = 0; i9 < i7; i9++) {
            if (i8 == i9) {
                ShapeDrawable shapeDrawable = this.mSelectedBackground;
                int i10 = this.mSelectedWidth;
                addIndicator(shapeDrawable, i10, i10, i9);
            } else {
                ShapeDrawable shapeDrawable2 = this.mUnSelectedBackground;
                int i11 = this.mUnSelectedWidth;
                addIndicator(shapeDrawable2, i11, i11, i9);
            }
        }
    }

    public void onPageSelected(int i7) {
        Log.d(TAG, "onPageSelected:" + i7);
        updatePageSelected(i7);
    }

    public void onThemeChanged(boolean z6) {
        if (z6) {
            this.mSelectedBackground.getPaint().setColor(getResources().getColor(R.color.c_page_l));
            this.mUnSelectedBackground.getPaint().setColor(getResources().getColor(R.color.c_page_r));
        } else {
            this.mSelectedBackground.getPaint().setColor(getResources().getColor(R.color.c_page_l));
            this.mUnSelectedBackground.getPaint().setColor(getResources().getColor(R.color.c_page_r));
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (this.mCurrentSelectIndex == i7) {
                View childAt = getChildAt(i7);
                ShapeDrawable shapeDrawable = this.mSelectedBackground;
                int i8 = this.mSelectedWidth;
                updateIndicator(childAt, shapeDrawable, i8, i8);
            } else {
                View childAt2 = getChildAt(i7);
                ShapeDrawable shapeDrawable2 = this.mUnSelectedBackground;
                int i9 = this.mUnSelectedWidth;
                updateIndicator(childAt2, shapeDrawable2, i9, i9);
            }
        }
    }

    public void setOnSelectedIndexChanged(a aVar) {
        this.onSelectedIndexChanged = aVar;
    }

    public PalaceGridIndicatorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PalaceGridIndicatorView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.mSelectedWidth = -1;
        this.mUnSelectedWidth = -1;
        this.mIndicatorHeight = -1;
        this.mIndicatorMargin = -1;
        this.mScaleSize = 0.0f;
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        this.mSelectedBackground = shapeDrawable;
        ShapeDrawable shapeDrawable2 = new ShapeDrawable();
        this.mUnSelectedBackground = shapeDrawable2;
        this.mCurrentSelectIndex = -1;
        this.mTotalSize = -1;
        setOrientation(0);
        int i8 = this.mSelectedWidth;
        this.mSelectedWidth = i8 < 0 ? dp2px(12) : i8;
        int i9 = this.mUnSelectedWidth;
        this.mUnSelectedWidth = i9 < 0 ? dp2px(10) : i9;
        int i10 = this.mIndicatorHeight;
        this.mIndicatorHeight = i10 < 0 ? dp2px(12) : i10;
        int i11 = this.mIndicatorMargin;
        this.mIndicatorMargin = i11 < 0 ? dp2px(6) : i11;
        this.mScaleSize = this.mUnSelectedWidth / this.mSelectedWidth;
        shapeDrawable.setShape(new OvalShape());
        shapeDrawable2.setShape(new OvalShape());
        shapeDrawable.getPaint().setColor(getResources().getColor(R.color.c_page_l));
        shapeDrawable2.getPaint().setColor(getResources().getColor(R.color.c_page_r));
    }
}
