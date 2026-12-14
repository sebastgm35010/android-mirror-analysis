package net.easyconn.carman.common.view;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.theme.dark.R;

/* JADX INFO: loaded from: classes7.dex */
public class PagerIndicatorView extends LinearLayout {
    private static final int DEFAULT_SIZE = 9;
    private static final int DEFAULT_SIZE_SELECT = 12;
    private int mCurrentSelectIndex;
    private int mIndicatorMargin;

    @NonNull
    private final ShapeDrawable mSelectedBackground;
    private int mSelectedHeight;
    private int mSelectedWidth;
    private int mTotalSize;

    @NonNull
    private final ShapeDrawable mUnSelectedBackground;
    private int mUnSelectedHeight;
    private int mUnSelectedWidth;

    public PagerIndicatorView(@NonNull Context context) {
        this(context, null);
    }

    private void addIndicator(ShapeDrawable shapeDrawable, int i7, int i8, int i9, boolean z6) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i7, i8);
        int i10 = this.mIndicatorMargin;
        layoutParams.leftMargin = i10 / 2;
        layoutParams.rightMargin = i10 / 2;
        if (getGravity() != 17) {
            if (z6) {
                layoutParams.topMargin = 0;
            } else {
                layoutParams.topMargin = Math.max((int) ((this.mSelectedHeight - this.mUnSelectedHeight) / 2.0f), 0);
            }
        }
        View view = new View(getContext());
        view.setBackground(shapeDrawable);
        addView(view, layoutParams);
    }

    private int dp2px(int i7) {
        return (int) TypedValue.applyDimension(1, i7, getResources().getDisplayMetrics());
    }

    private void updateIndicator(View view, ShapeDrawable shapeDrawable, int i7, int i8, boolean z6) {
        int i9;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i7;
        layoutParams.height = i8;
        if (!z6 && (i9 = (int) ((this.mSelectedHeight - this.mUnSelectedHeight) / 2.0f)) > 0) {
            layoutParams.topMargin = i9;
        } else {
            layoutParams.topMargin = 0;
        }
        view.setLayoutParams(layoutParams);
        view.setBackground(shapeDrawable);
    }

    public void createIndicators(int i7, int i8) {
        removeAllViews();
        if (i7 <= 0 || i8 < 0) {
            return;
        }
        this.mTotalSize = i7;
        this.mCurrentSelectIndex = i8;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i8 == i9) {
                addIndicator(this.mSelectedBackground, this.mSelectedWidth, this.mSelectedHeight, i9, true);
            } else {
                addIndicator(this.mUnSelectedBackground, this.mUnSelectedWidth, this.mUnSelectedHeight, i9, false);
            }
        }
    }

    public void onDataSetChanged(int i7) {
        if (i7 == getChildCount()) {
            return;
        }
        createIndicators(i7, this.mCurrentSelectIndex);
    }

    public void onPageSelected(int i7) {
        View childAt;
        int i8 = this.mCurrentSelectIndex;
        if (i8 >= 0 && (childAt = getChildAt(i8)) != null) {
            updateIndicator(childAt, this.mUnSelectedBackground, this.mUnSelectedWidth, this.mUnSelectedHeight, false);
        }
        View childAt2 = getChildAt(i7);
        if (childAt2 != null) {
            updateIndicator(childAt2, this.mSelectedBackground, this.mSelectedWidth, this.mSelectedHeight, true);
        }
        this.mCurrentSelectIndex = i7;
    }

    public PagerIndicatorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerIndicatorView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.mSelectedWidth = -1;
        this.mUnSelectedWidth = -1;
        this.mSelectedHeight = -1;
        this.mUnSelectedHeight = -1;
        this.mIndicatorMargin = -1;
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
        this.mUnSelectedWidth = i9 < 0 ? dp2px(9) : i9;
        int i10 = this.mSelectedHeight;
        this.mSelectedHeight = i10 < 0 ? dp2px(12) : i10;
        int i11 = this.mUnSelectedHeight;
        this.mUnSelectedHeight = i11 < 0 ? dp2px(9) : i11;
        int i12 = this.mIndicatorMargin;
        this.mIndicatorMargin = i12 < 0 ? dp2px(12) : i12;
        float fMin = Math.min(this.mSelectedWidth, this.mSelectedHeight) / 2.0f;
        shapeDrawable.setShape(new RoundRectShape(new float[]{fMin, fMin, fMin, fMin, fMin, fMin, fMin, fMin}, null, null));
        float fMin2 = Math.min(this.mUnSelectedWidth, this.mUnSelectedHeight) / 2.0f;
        shapeDrawable2.setShape(new RoundRectShape(new float[]{fMin2, fMin2, fMin2, fMin2, fMin2, fMin2, fMin2, fMin2}, null, null));
        shapeDrawable.getPaint().setColor(getResources().getColor(R.color.c_page_l));
        shapeDrawable2.getPaint().setColor(getResources().getColor(R.color.c_page_r));
    }
}
