package com.google.android.libraries.geo.navcore.turncard.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import com.google.android.libraries.navigation.internal.hp.s;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class FlexibleVerticalPriorityLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TreeMap f5413a;

    public FlexibleVerticalPriorityLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5413a = new TreeMap();
        b(context);
    }

    private final void b(Context context) {
        setLayoutDirection(s.a(context) ? 1 : 0);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected final void onMeasure(int i7, int i8) {
        if (View.MeasureSpec.getMode(i8) == 0) {
            super.onMeasure(i7, i8);
            return;
        }
        int size = (View.MeasureSpec.getSize(i8) - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        this.f5413a.clear();
        int measuredHeight = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                TreeMap treeMap = this.f5413a;
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                treeMap.put(Integer.valueOf(layoutParams instanceof a ? ((a) layoutParams).f5414a : Integer.MAX_VALUE), childAt);
            }
        }
        for (View view : this.f5413a.values()) {
            if (view.getLayoutParams().width == -1) {
                i7 = View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i7) - getPaddingLeft()) - getPaddingRight(), 1073741824);
            }
            measureChild(view, i7, View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE));
            size -= view.getMeasuredHeight();
            measuredHeight += view.getMeasuredHeight();
        }
        setMeasuredDimension(i7, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public FlexibleVerticalPriorityLayout(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.f5413a = new TreeMap();
        b(context);
    }
}
