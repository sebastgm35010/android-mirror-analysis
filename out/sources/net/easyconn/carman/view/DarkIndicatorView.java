package net.easyconn.carman.view;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes8.dex */
public class DarkIndicatorView extends LinearLayout {
    private static final int DEFAULT_SIZE = 8;
    private static final String TAG = "DarkIndicatorView";
    private int mCurrentSelectIndex;
    private int mIndicatorHeight;
    private int mIndicatorMargin;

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

    public DarkIndicatorView(@NonNull Context context) {
        this(context, null);
    }

    private void addIndicator(ShapeDrawable shapeDrawable, int i7, int i8, final int i9) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i7, i8);
        int i10 = this.mIndicatorMargin;
        layoutParams.leftMargin = i10;
        layoutParams.rightMargin = i10;
        layoutParams.gravity = 17;
        View view = new View(getContext());
        view.setBackground(shapeDrawable);
        addView(view, layoutParams);
        switch (i9) {
            case 0:
                view.setId(R.id.home_page_index0);
                break;
            case 1:
                view.setId(R.id.home_page_index1);
                break;
            case 2:
                view.setId(R.id.home_page_index2);
                break;
            case 3:
                view.setId(R.id.home_page_index3);
                break;
            case 4:
                view.setId(R.id.home_page_index4);
                break;
            case 5:
                view.setId(R.id.home_page_index5);
                break;
            case 6:
                view.setId(R.id.home_page_index6);
                break;
            case 7:
                view.setId(R.id.home_page_index7);
                break;
            case 8:
                view.setId(R.id.home_page_index8);
                break;
            case 9:
                view.setId(R.id.home_page_index9);
                break;
            case 10:
                view.setId(R.id.home_page_index10);
                break;
            default:
                view.setId(R.id.home_page_index);
                break;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f58317b.lambda$addIndicator$0(i9, view2);
            }
        });
    }

    private void adjust() {
        int iDp2px = getResources().getDisplayMetrics().widthPixels - dp2px(80);
        int i7 = this.mTotalSize;
        int i8 = this.mUnSelectedWidth;
        if (iDp2px < (i7 * i8) + ((i7 - 1) * 2 * this.mIndicatorMargin)) {
            int i9 = (iDp2px - (i7 * i8)) / ((i7 - 1) * 2);
            this.mIndicatorMargin = i9;
            if (this.mSelectedWidth - i8 >= (i9 * 2) - dp2px(2)) {
                this.mSelectedWidth = this.mUnSelectedWidth;
            }
        }
        if (this.mIndicatorMargin < dp2px(1)) {
            int iDp2px2 = dp2px(1);
            this.mIndicatorMargin = iDp2px2;
            int i10 = this.mTotalSize;
            int i11 = (iDp2px - (((i10 - 1) * 2) * iDp2px2)) / i10;
            this.mUnSelectedWidth = i11;
            int i12 = (int) (i11 / 0.84f);
            this.mSelectedWidth = i12;
            this.mIndicatorHeight = i12;
        }
    }

    private int dp2px(int i7) {
        return (int) TypedValue.applyDimension(1, i7, getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addIndicator$0(int i7, View view) {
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

    public void setColor(@ColorInt int i7, @ColorInt int i8) {
        this.mSelectedBackground.getPaint().setColor(i7);
        this.mUnSelectedBackground.getPaint().setColor(i8);
    }

    public void setOnSelectedIndexChanged(a aVar) {
    }

    public DarkIndicatorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DarkIndicatorView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.mSelectedWidth = -1;
        this.mUnSelectedWidth = -1;
        this.mIndicatorHeight = -1;
        this.mIndicatorMargin = -1;
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        this.mSelectedBackground = shapeDrawable;
        ShapeDrawable shapeDrawable2 = new ShapeDrawable();
        this.mUnSelectedBackground = shapeDrawable2;
        this.mCurrentSelectIndex = -1;
        this.mTotalSize = -1;
        setOrientation(0);
        int i8 = this.mSelectedWidth;
        this.mSelectedWidth = i8 < 0 ? dp2px(8) : i8;
        int i9 = this.mUnSelectedWidth;
        this.mUnSelectedWidth = i9 < 0 ? dp2px(6) : i9;
        int i10 = this.mIndicatorHeight;
        this.mIndicatorHeight = i10 < 0 ? dp2px(8) : i10;
        int i11 = this.mIndicatorMargin;
        this.mIndicatorMargin = i11 < 0 ? dp2px(4) : i11;
        shapeDrawable.setShape(new OvalShape());
        shapeDrawable2.setShape(new OvalShape());
    }
}
