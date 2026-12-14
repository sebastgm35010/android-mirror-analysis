package com.google.android.libraries.navigation.internal.ar;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends RecyclerView.LayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20342a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OrientationHelper f20343b = OrientationHelper.createOrientationHelper(this, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20345d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20344c = 0;

    private final int a(View view, int i7, boolean z6) {
        int width;
        int height;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int decoratedMeasuredWidth = getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
        int decoratedMeasuredHeight = getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        if (this.f20342a == 0) {
            height = ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - decoratedMeasuredHeight) / 2) + getPaddingTop();
            width = 0;
        } else {
            width = ((((getWidth() - getPaddingLeft()) - getPaddingRight()) - decoratedMeasuredWidth) / 2) + getPaddingLeft();
            height = 0;
        }
        int decoratedMeasurement = this.f20343b.getDecoratedMeasurement(view);
        layoutDecoratedWithMargins(view, width, height, width + decoratedMeasuredWidth, height + decoratedMeasuredHeight);
        if (!z6) {
            this.f20343b.offsetChild(view, i7);
            return i7 + decoratedMeasurement;
        }
        int i8 = i7 - decoratedMeasurement;
        this.f20343b.offsetChild(view, i8);
        return i8;
    }

    private final int b(int i7, RecyclerView.Recycler recycler) {
        if (getChildCount() == 0) {
            return 0;
        }
        int i8 = this.f20344c;
        int i9 = i8 - i7;
        if (i7 >= 0) {
            View childAt = getChildAt(getChildCount() - 1);
            if (getPosition(childAt) == getItemCount() - 1) {
                int decoratedEnd = this.f20343b.getDecoratedEnd(childAt);
                int i10 = decoratedEnd - i7;
                int end = this.f20343b.getEnd();
                if (decoratedEnd <= end) {
                    i7 = 0;
                } else if (i10 <= end) {
                    i7 = decoratedEnd - end;
                }
            }
        } else if (this.f20345d == 0 && i9 >= 0) {
            i7 = i8;
        }
        this.f20343b.offsetChildren(-i7);
        this.f20344c -= i7;
        d(recycler);
        return i7;
    }

    private final void c(RecyclerView.Recycler recycler, int i7, int i8, boolean z6) {
        int end = this.f20343b.getEnd();
        while (i7 >= 0 && i7 < getItemCount()) {
            if (z6 && i8 <= 0) {
                return;
            }
            if (!z6 && i8 >= end) {
                return;
            }
            View viewForPosition = recycler.getViewForPosition(i7);
            measureChildWithMargins(viewForPosition, 0, 0);
            if (z6) {
                addView(viewForPosition, 0);
            } else {
                addView(viewForPosition);
            }
            i8 = a(viewForPosition, i8, z6);
            i7 = z6 ? i7 - 1 : i7 + 1;
        }
    }

    private final void d(RecyclerView.Recycler recycler) {
        if (getChildCount() == 0) {
            c(recycler, this.f20345d, this.f20344c, false);
            c(recycler, this.f20345d - 1, this.f20344c, true);
            View childAt = getChildAt(0);
            int endAfterPadding = this.f20343b.getEndAfterPadding() - this.f20343b.getDecoratedEnd(getChildAt(getChildCount() - 1));
            if (endAfterPadding > 0) {
                int decoratedStart = this.f20343b.getDecoratedStart(childAt);
                int i7 = 0;
                for (int position = getPosition(getChildAt(0)) - 1; position >= 0 && endAfterPadding > i7; position--) {
                    View viewForPosition = recycler.getViewForPosition(position);
                    addView(viewForPosition, 0);
                    measureChildWithMargins(viewForPosition, 0, 0);
                    int decoratedMeasurement = this.f20343b.getDecoratedMeasurement(viewForPosition);
                    decoratedStart -= decoratedMeasurement;
                    a(viewForPosition, decoratedStart, false);
                    i7 += decoratedMeasurement;
                }
                this.f20343b.offsetChildren(Math.min(endAfterPadding, i7));
            }
        } else {
            View childAt2 = getChildAt(0);
            View childAt3 = getChildAt(getChildCount() - 1);
            int decoratedStart2 = this.f20343b.getDecoratedStart(childAt2);
            c(recycler, getPosition(childAt3) + 1, this.f20343b.getDecoratedEnd(childAt3), false);
            c(recycler, getPosition(childAt2) - 1, decoratedStart2, true);
        }
        int end = this.f20343b.getEnd();
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            View childAt4 = getChildAt(childCount);
            int decoratedStart3 = this.f20343b.getDecoratedStart(childAt4);
            int decoratedEnd = this.f20343b.getDecoratedEnd(childAt4);
            if (decoratedStart3 >= end || decoratedEnd <= 0) {
                detachViewAt(childCount);
                recycler.recycleView(childAt4);
            }
        }
        if (getChildCount() == 0) {
            this.f20345d = 0;
            this.f20344c = 0;
        } else {
            this.f20345d = getPosition(getChildAt(0));
            this.f20344c = this.f20343b.getDecoratedStart(getChildAt(0));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return this.f20342a == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return this.f20342a == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void measureChildWithMargins(View view, int i7, int i8) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        view.measure(RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), 1073741824, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), 1073741824, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int itemCount = getItemCount();
        if (itemCount <= 1) {
            this.f20345d = 0;
        } else if (this.f20345d >= itemCount) {
            this.f20345d = itemCount - 1;
        }
        if (getItemCount() == 0) {
            detachAndScrapAttachedViews(recycler);
        } else {
            detachAndScrapAttachedViews(recycler);
            d(recycler);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (canScrollHorizontally()) {
            return b(i7, recycler);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i7) {
        if (i7 < 0 || i7 >= getItemCount()) {
            getItemCount();
            return;
        }
        this.f20345d = i7;
        this.f20344c = 0;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (canScrollVertically()) {
            return b(i7, recycler);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        return false;
    }
}
