package com.google.android.apps.gmm.base.views.listview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import com.google.android.libraries.navigation.internal.f.j;
import com.google.android.libraries.navigation.internal.ka.c;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes3.dex */
public class EllipsizedList extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private er f2344c;

    public EllipsizedList(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected int a() {
        c.d(b(), false);
        boolean z6 = true;
        int measuredWidth = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (!c(childAt)) {
                if (!z6) {
                    measuredWidth += this.f2343b;
                }
                measuredWidth += childAt.getMeasuredWidth();
                z6 = false;
            }
        }
        return measuredWidth;
    }

    public final View b() {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (c(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean c(View view) {
        return view.getId() == this.f2342a && view.getParent() == this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int paddingTop = ((i10 - i8) - getPaddingTop()) - getPaddingBottom();
        int paddingStart = getPaddingStart();
        er erVar = this.f2344c;
        int i11 = ((lr) erVar).f40144c;
        for (int i12 = 0; i12 < i11; i12++) {
            View view = (View) erVar.get(i12);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int paddingTop2 = getPaddingTop() + ((paddingTop - measuredHeight) / 2);
            int i13 = c.b(this) ? ((i9 - i7) - paddingStart) - measuredWidth : paddingStart;
            view.layout(i13, paddingTop2, i13 + measuredWidth, measuredHeight + paddingTop2);
            paddingStart += measuredWidth + this.f2343b;
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int i7, int i8) {
        boolean z6;
        int measuredWidth;
        int i9 = 0;
        while (true) {
            z6 = true;
            if (i9 >= getChildCount()) {
                break;
            }
            c.d(getChildAt(i9), true);
            i9++;
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        measureChildren(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i7), 0), i8);
        int size = View.MeasureSpec.getMode(i7) == 0 ? Integer.MAX_VALUE : View.MeasureSpec.getSize(i7) - paddingLeft;
        int iA = a();
        if (iA > size && iA > size) {
            View viewB = b();
            if (viewB != null) {
                c.d(viewB, true);
                measuredWidth = viewB.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int i10 = 0;
            while (i10 < getChildCount()) {
                View childAt = getChildAt(i10);
                if (!c(childAt)) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    if (!z6 || viewB != null) {
                        int i11 = this.f2343b;
                        measuredWidth2 += i11;
                    }
                    int i12 = measuredWidth2 + measuredWidth;
                    if (i12 > size) {
                        while (i10 < getChildCount()) {
                            if (!c(getChildAt(i10))) {
                                c.d(getChildAt(i10), false);
                            }
                            i10++;
                        }
                        break;
                    }
                    z6 = false;
                    measuredWidth = i12;
                }
                i10++;
            }
            iA = measuredWidth;
        }
        int i13 = iA + paddingLeft;
        int iMax = 0;
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt2 = getChildAt(i14);
            if (c.c(childAt2)) {
                iMax = Math.max(iMax, childAt2.getMeasuredHeight());
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i13, getSuggestedMinimumWidth()), i7, 0), View.resolveSizeAndState(Math.max(iMax + paddingTop, getSuggestedMinimumHeight()), i8, 0));
        em emVar = new em();
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt3 = getChildAt(i15);
            if (!c(childAt3) && c.c(childAt3)) {
                emVar.h(childAt3);
            }
        }
        View viewB2 = b();
        if (c.c(viewB2)) {
            emVar.h(viewB2);
        }
        this.f2344c = emVar.g();
    }

    public final void setMarginBetweenItems(int i7) {
        if (this.f2343b == i7) {
            return;
        }
        this.f2343b = i7;
        requestLayout();
        invalidate();
    }

    public EllipsizedList(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.f2343b = 0;
        int i8 = er.f39868d;
        this.f2344c = lr.f40142a;
        this.f2342a = -2;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j.f24312d, i7, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f24313e, 0);
        typedArrayObtainStyledAttributes.recycle();
        setMarginBetweenItems(dimensionPixelSize);
    }
}
