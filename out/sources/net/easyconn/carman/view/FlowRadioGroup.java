package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RadioGroup;
import net.easyconn.carman.utils.ScreenUtils;

/* JADX INFO: loaded from: classes8.dex */
public class FlowRadioGroup extends RadioGroup {
    private static final String TAG = "FlowRadioGroup";

    public FlowRadioGroup(Context context) {
        super(context);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int childCount = getChildCount();
        int i11 = i9 - i7;
        int iDp2px = ScreenUtils.dp2px(getContext(), 20);
        int iDp2px2 = ScreenUtils.dp2px(getContext(), 20);
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                i12 = i12 + measuredWidth + iDp2px2;
                if (i12 > i11) {
                    i12 = measuredWidth + iDp2px2;
                    i13++;
                }
                int i15 = ((i13 + 1) * measuredHeight) + (i13 * iDp2px);
                childAt.layout(i12 - measuredWidth, i15 - measuredHeight, i12, i15);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        int size = View.MeasureSpec.getSize(i7);
        int childCount = getChildCount();
        int iDp2px = ScreenUtils.dp2px(getContext(), 40);
        int iDp2px2 = ScreenUtils.dp2px(getContext(), 20);
        int iDp2px3 = ScreenUtils.dp2px(getContext(), 20);
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                childAt.measure(0, View.MeasureSpec.makeMeasureSpec(iDp2px, 1073741824));
                int measuredWidth = childAt.getMeasuredWidth();
                i10 = i10 + measuredWidth + iDp2px3;
                if (i10 > size) {
                    i10 = measuredWidth + iDp2px3;
                    i9++;
                }
            }
        }
        setMeasuredDimension(size, ((i9 + 1) * iDp2px) + (i9 * iDp2px2));
    }

    public FlowRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
