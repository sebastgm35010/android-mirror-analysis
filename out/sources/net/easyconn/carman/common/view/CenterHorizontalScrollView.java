package net.easyconn.carman.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: classes7.dex */
public class CenterHorizontalScrollView extends HorizontalScrollView {
    public CenterHorizontalScrollView(Context context) {
        super(context);
    }

    public void resetScrollWidth(int i7, int i8) {
        ViewGroup viewGroup = (ViewGroup) getChildAt(0);
        if (i7 < 0 || i7 >= viewGroup.getChildCount()) {
            return;
        }
        int measuredWidth = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            childAt.measure(-2, -2);
            measuredWidth += childAt.getMeasuredWidth() + i8;
        }
        View childAt2 = viewGroup.getChildAt(i7);
        childAt2.measure(-2, -2);
        int measuredWidth2 = measuredWidth + childAt2.getMeasuredWidth();
        if (measuredWidth2 < getWidth()) {
            smoothScrollTo(0, 0);
        } else {
            smoothScrollTo(measuredWidth2 - getWidth(), 0);
        }
    }

    public CenterHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CenterHorizontalScrollView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
