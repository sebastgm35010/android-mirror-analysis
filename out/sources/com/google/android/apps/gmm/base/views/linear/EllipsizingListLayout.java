package com.google.android.apps.gmm.base.views.linear;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class EllipsizingListLayout extends ViewGroup {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f2326c = j.e("com.google.android.apps.gmm.base.views.linear.EllipsizingListLayout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2328b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f2329d;

    public EllipsizingListLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2329d = new ArrayList();
        this.f2327a = false;
        this.f2328b = -2;
    }

    private static int a(LinearLayout.LayoutParams layoutParams, boolean z6) {
        int i7;
        int i8;
        if (z6) {
            i7 = layoutParams.leftMargin;
            i8 = layoutParams.rightMargin;
        } else {
            i7 = layoutParams.bottomMargin;
            i8 = layoutParams.topMargin;
        }
        return i7 + i8;
    }

    private final int b(boolean z6) {
        int paddingTop;
        int paddingBottom;
        if (z6) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        return paddingTop + paddingBottom;
    }

    private final int c() {
        return b(this.f2327a);
    }

    private final int d() {
        return b(!this.f2327a);
    }

    private final boolean e(int i7, int i8, int i9) {
        boolean z6;
        int childCount = getChildCount();
        int i10 = 0;
        int i11 = 0;
        int iMax = 0;
        int measuredWidthAndState = 0;
        while (true) {
            if (i10 >= childCount) {
                z6 = true;
                break;
            }
            g gVar = (g) this.f2329d.get(i10);
            View childAt = getChildAt(gVar.f2336c);
            if (com.google.android.libraries.navigation.internal.ka.c.c(childAt)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                int iA = a(layoutParams, this.f2327a);
                int iA2 = a(layoutParams, !this.f2327a);
                int i12 = (i9 - i11) + 1;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, c() + iA, this.f2327a ? layoutParams.width : layoutParams.height);
                int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, d() + iA2, this.f2327a ? layoutParams.height : layoutParams.width);
                boolean z7 = this.f2327a;
                int i13 = true != z7 ? childMeasureSpec2 : childMeasureSpec;
                if (true == z7) {
                    childMeasureSpec = childMeasureSpec2;
                }
                childAt.measure(i13, childMeasureSpec);
                int measuredWidth = this.f2327a ? childAt.getMeasuredWidth() : childAt.getMeasuredHeight();
                int measuredHeight = (this.f2327a ? childAt.getMeasuredHeight() : childAt.getMeasuredWidth()) + iA2;
                if (measuredHeight >= i12) {
                    z6 = false;
                    break;
                }
                gVar.f2338e = true;
                i11 += measuredHeight;
                iMax = Math.max(iMax, measuredWidth + iA);
                measuredWidthAndState |= (this.f2327a ? childAt.getMeasuredWidthAndState() : childAt.getMeasuredHeightAndState()) & ViewCompat.MEASURED_STATE_MASK;
            }
            i10++;
            childCount = childCount;
        }
        int suggestedMinimumWidth = this.f2327a ? getSuggestedMinimumWidth() : getSuggestedMinimumHeight();
        int suggestedMinimumHeight = this.f2327a ? getSuggestedMinimumHeight() : getSuggestedMinimumWidth();
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(iMax + c(), suggestedMinimumWidth), i7, measuredWidthAndState);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(i11 + d(), suggestedMinimumHeight), i8, true != z6 ? 16777216 : 0);
        boolean z8 = this.f2327a;
        int i14 = true != z8 ? iResolveSizeAndState2 : iResolveSizeAndState;
        if (true == z8) {
            iResolveSizeAndState = iResolveSizeAndState2;
        }
        setMeasuredDimension(i14, iResolveSizeAndState);
        return z6;
    }

    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams;
    }

    @Override // android.view.ViewGroup
    protected final boolean drawChild(Canvas canvas, View view, long j7) {
        int childCount = getChildCount();
        if (childCount == this.f2329d.size()) {
            for (int i7 = 0; i7 < childCount; i7++) {
                if (getChildAt(i7) == view) {
                    if (!((g) this.f2329d.get(i7)).f2338e) {
                        break;
                    }
                    return super.drawChild(canvas, view, j7);
                }
            }
        } else if (isLayoutRequested()) {
            this.f2329d.size();
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) f2326c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(13)).t("Children have been modified between measure (%d children) and draw (%d children)", this.f2329d.size(), childCount);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LinearLayout.LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        ArrayList arrayList = this.f2329d;
        int childCount = getChildCount();
        if (childCount != arrayList.size()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f2326c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(12)).t("Children have been modified between measure (%d children) and layout (%d children)", this.f2329d.size(), childCount);
            return;
        }
        Collections.sort(this.f2329d, g.f2333a);
        boolean z7 = !com.google.android.libraries.navigation.internal.ka.c.b(this);
        int paddingLeft = z7 ? getPaddingLeft() : getMeasuredWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((g) this.f2329d.get(i11)).f2338e) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (z7) {
                    int i12 = layoutParams.leftMargin;
                    int i13 = layoutParams.topMargin;
                    childAt.layout(paddingLeft + i12, paddingTop + i13, i12 + paddingLeft + measuredWidth, i13 + paddingTop + measuredHeight);
                } else {
                    int i14 = layoutParams.rightMargin;
                    int i15 = (paddingLeft - i14) - measuredWidth;
                    int i16 = layoutParams.topMargin;
                    childAt.layout(i15, paddingTop + i16, paddingLeft - i14, i16 + paddingTop + measuredHeight);
                }
                if (this.f2327a) {
                    paddingTop += childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                } else {
                    int measuredWidth2 = childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
                    if (!z7) {
                        measuredWidth2 = -measuredWidth2;
                    }
                    paddingLeft += measuredWidth2;
                }
            } else {
                childAt.layout(1073741823, 1073741823, 1073741823, 1073741823);
            }
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int i7, int i8) {
        ArrayList arrayList = this.f2329d;
        int childCount = getChildCount();
        arrayList.ensureCapacity(childCount);
        while (this.f2329d.size() < childCount) {
            this.f2329d.add(new g());
        }
        while (this.f2329d.size() > childCount) {
            ArrayList arrayList2 = this.f2329d;
            arrayList2.remove(arrayList2.size() - 1);
        }
        View childAt = null;
        for (int i9 = 0; i9 < childCount; i9++) {
            g gVar = (g) this.f2329d.get(i9);
            gVar.f2336c = i9;
            gVar.f2338e = false;
            View childAt2 = getChildAt(i9);
            if (childAt2.getId() == this.f2328b && childAt2.getParent() == this) {
                childAt = getChildAt(i9);
                gVar.f2337d = Float.MAX_VALUE;
            } else {
                gVar.f2337d = ((LinearLayout.LayoutParams) getChildAt(i9).getLayoutParams()).weight;
            }
        }
        boolean z6 = this.f2327a;
        int i10 = true != z6 ? i8 : i7;
        if (true == z6) {
            i7 = i8;
        }
        int iMax = View.MeasureSpec.getMode(i7) == 0 ? Integer.MAX_VALUE : Math.max(View.MeasureSpec.getSize(i7) - d(), 0);
        Collections.sort(this.f2329d, g.f2334b);
        if (childAt != null) {
            childAt.setVisibility(8);
        }
        if (!e(i10, i7, iMax) && childAt != null) {
            for (int i11 = 0; i11 < childCount; i11++) {
                ((g) this.f2329d.get(i11)).f2338e = false;
            }
            childAt.setVisibility(0);
            e(i10, i7, iMax);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt3 = getChildAt(((g) this.f2329d.get(i12)).f2336c);
            if (!((g) this.f2329d.get(i12)).f2338e && com.google.android.libraries.navigation.internal.ka.c.c(childAt3)) {
                childAt3.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LinearLayout.LayoutParams(layoutParams);
    }

    public EllipsizingListLayout(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.f2329d = new ArrayList();
        this.f2327a = false;
        this.f2328b = -2;
    }
}
