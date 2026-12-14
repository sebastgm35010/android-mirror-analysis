package com.google.android.apps.gmm.base.views.linear;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class ClippingLinearLayout extends GmmLinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f2320a = com.google.android.libraries.navigation.internal.f.e.f24257d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2321b = com.google.android.libraries.navigation.internal.f.e.f24259f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet f2322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f2323d;

    public ClippingLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2322c = new HashSet();
        this.f2323d = new ArrayList();
    }

    public static boolean a(View view) {
        Boolean bool = (Boolean) view.getTag(f2320a);
        return bool != null && bool.booleanValue();
    }

    private static boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return (layoutParams instanceof b) && ((b) layoutParams).f2332a;
    }

    @Override // android.view.ViewGroup
    protected final boolean drawChild(Canvas canvas, View view, long j7) {
        if (this.f2322c.contains(view)) {
            return false;
        }
        return super.drawChild(canvas, view, j7);
    }

    @Override // com.google.android.apps.gmm.base.views.linear.GmmLinearLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        this.f2322c.clear();
        int measuredWidth = getMeasuredWidth();
        int childCount = getChildCount();
        View view = null;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && !b(childAt)) {
                int i12 = f2321b;
                childAt.setTag(i12, Boolean.FALSE);
                if (a(childAt)) {
                    int i13 = childAt.getLayoutParams().width;
                    int i14 = childAt.getLayoutParams().height;
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i13, i13 >= 0 ? 1073741824 : 0), View.MeasureSpec.makeMeasureSpec(i14, i14 < 0 ? 0 : 1073741824));
                }
                int measuredWidth2 = childAt.getMeasuredWidth();
                if (childAt.getRight() - measuredWidth2 >= 0 && childAt.getLeft() + measuredWidth2 <= measuredWidth) {
                    view = childAt;
                } else if (a(childAt)) {
                    this.f2322c.add(childAt);
                    childAt.setTag(i12, Boolean.TRUE);
                }
            }
        }
        this.f2323d.clear();
        ArrayList arrayList = this.f2323d;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt2 = getChildAt(i15);
            if (b(childAt2)) {
                arrayList.add(childAt2);
            }
        }
        ArrayList arrayList2 = this.f2323d;
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view2 = (View) arrayList2.get(i16);
            if (view == null) {
                this.f2322c.add(view2);
            } else {
                view2.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
    }
}
