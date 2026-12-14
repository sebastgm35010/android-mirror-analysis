package com.google.android.apps.gmm.base.views.linear;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class GmmLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h[] f2331b;

    public GmmLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    protected boolean hasDividerBeforeChildAt(int i7) {
        if (this.f2330a && getOrientation() == 0 && com.google.android.libraries.navigation.internal.ka.c.b(this)) {
            int showDividers = getShowDividers();
            if ((showDividers & 6) == 0) {
                return false;
            }
            for (int i8 = i7 + 1; i8 < getChildCount(); i8++) {
                if (getChildAt(i8).getVisibility() == 8) {
                }
            }
            return (showDividers & 4) != 0;
        }
        int showDividers2 = getShowDividers();
        if (i7 == 0) {
            return (showDividers2 & 1) != 0;
        }
        if (i7 == getChildCount()) {
            return (showDividers2 & 4) != 0;
        }
        if ((showDividers2 & 2) == 0) {
            return false;
        }
        do {
            i7--;
            if (i7 < 0) {
                return false;
            }
        } while (getChildAt(i7).getVisibility() == 8);
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        this.f2330a = true;
        try {
            super.onLayout(z6, i7, i8, i9, i10);
        } finally {
            this.f2330a = false;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected final void onMeasure(int i7, int i8) {
        int length;
        super.onMeasure(i7, i8);
        h[] hVarArr = this.f2331b;
        this.f2331b = null;
        if (getShowDividers() == 0) {
            return;
        }
        int orientation = getOrientation();
        Drawable dividerDrawable = getDividerDrawable();
        if (orientation == 0) {
            if (dividerDrawable.getIntrinsicWidth() == 0) {
                return;
            }
        } else if (orientation == 1 && dividerDrawable.getIntrinsicHeight() == 0) {
            return;
        }
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt != null && childAt.getVisibility() != 8 && ((LinearLayout.LayoutParams) childAt.getLayoutParams()).weight != 0.0f) {
                int childCount = getChildCount();
                if (hVarArr == null) {
                    hVarArr = new h[childCount];
                    length = 0;
                } else {
                    length = hVarArr.length;
                    if (length != childCount) {
                        hVarArr = (h[]) Arrays.copyOf(hVarArr, childCount);
                    }
                }
                while (length < childCount) {
                    hVarArr[length] = new h();
                    length++;
                }
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt2 = getChildAt(i10);
                    h hVar = hVarArr[i10];
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt2.getLayoutParams();
                    hVar.f2339a = layoutParams.weight;
                    hVar.f2340b = layoutParams.width;
                    hVar.f2341c = layoutParams.height;
                    layoutParams.weight = 0.0f;
                    layoutParams.width = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredWidth(), 1073741824);
                    layoutParams.height = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                }
                super.onMeasure(i7, i8);
                for (int i11 = 0; i11 < childCount; i11++) {
                    h hVar2 = hVarArr[i11];
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) getChildAt(i11).getLayoutParams();
                    layoutParams2.weight = hVar2.f2339a;
                    layoutParams2.width = hVar2.f2340b;
                    layoutParams2.height = hVar2.f2341c;
                }
                this.f2331b = hVarArr;
                return;
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        int layoutDirection = getLayoutDirection();
        super.onRtlPropertiesChanged(i7);
        if (i7 == layoutDirection || getOrientation() == 0) {
            return;
        }
        requestLayout();
    }

    public GmmLinearLayout(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
    }
}
