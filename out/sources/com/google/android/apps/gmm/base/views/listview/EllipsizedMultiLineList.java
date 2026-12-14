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
public final class EllipsizedMultiLineList extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private er f2348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2349e;

    public EllipsizedMultiLineList(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private final int c(int i7, int i8) {
        this.f2349e = 1;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i9 = i7;
        while (true) {
            int i10 = this.f2349e;
            if (i10 >= 2 || i8 <= i9) {
                break;
            }
            int i11 = i10 + 1;
            this.f2349e = i11;
            i9 = (i7 - paddingLeft) * i11;
        }
        return i9;
    }

    public final View a() {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (b(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean b(View view) {
        return view.getId() == this.f2345a && view.getParent() == this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int paddingTop = getPaddingTop();
        int paddingStart = getPaddingStart();
        er erVar = this.f2348d;
        int i11 = ((lr) erVar).f40144c;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i9 - i7;
            View view = (View) erVar.get(i12);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i14 = c.b(this) ? (i13 - paddingStart) - measuredWidth : paddingStart;
            if (paddingStart + measuredWidth > i13) {
                paddingTop += this.f2347c + measuredHeight;
                paddingStart = getPaddingStart();
                i14 = c.b(this) ? (i13 - paddingStart) - measuredWidth : paddingStart;
            }
            view.layout(i14, paddingTop, i14 + measuredWidth, paddingTop + measuredHeight);
            paddingStart = paddingStart + measuredWidth + this.f2346b;
            if (paddingStart > i13) {
                paddingTop += measuredHeight + this.f2347c;
                paddingStart = getPaddingStart() + this.f2346b;
            }
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int i7, int i8) {
        boolean z6;
        int measuredWidth;
        int i9;
        int i10 = 0;
        while (true) {
            z6 = true;
            if (i10 >= getChildCount()) {
                break;
            }
            c.d(getChildAt(i10), true);
            i10++;
        }
        this.f2349e = 1;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        measureChildren(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i7), 0), i8);
        int size = View.MeasureSpec.getMode(i7) == 0 ? Integer.MAX_VALUE : View.MeasureSpec.getSize(i7) - paddingLeft;
        c.d(a(), false);
        int paddingStart = getPaddingStart() + getPaddingEnd();
        int i11 = 0;
        int i12 = paddingStart;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (!b(childAt)) {
                int measuredWidth2 = childAt.getMeasuredWidth();
                int i14 = i11 + measuredWidth2;
                if (i12 + measuredWidth2 > size) {
                    i14 += size - i12;
                    i12 = paddingStart;
                }
                int i15 = i12 + measuredWidth2;
                int i16 = this.f2346b;
                int i17 = i15 + i16;
                if (i17 > size) {
                    i14 += size - i15;
                    i12 = paddingStart + i16;
                } else {
                    i12 = i17;
                }
                i11 = i14 + i16;
            }
        }
        int i18 = i11 - this.f2346b;
        int iC = c(size, i18);
        if (i18 >= iC && i18 > iC) {
            View viewA = a();
            if (viewA != null) {
                c.d(viewA, true);
                measuredWidth = viewA.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int i19 = 0;
            while (i19 < getChildCount()) {
                View childAt2 = getChildAt(i19);
                if (!b(childAt2)) {
                    int measuredWidth3 = childAt2.getMeasuredWidth();
                    if (!z6 || viewA != null) {
                        int i20 = this.f2346b;
                        measuredWidth3 += i20;
                    }
                    if (measuredWidth3 > size || (i9 = measuredWidth3 + measuredWidth) > iC) {
                        while (i19 < getChildCount()) {
                            if (!b(getChildAt(i19))) {
                                c.d(getChildAt(i19), false);
                            }
                            i19++;
                        }
                        break;
                    }
                    z6 = false;
                    measuredWidth = i9;
                }
                i19++;
            }
            c(size, measuredWidth);
        }
        int iMax = 0;
        for (int i21 = 0; i21 < getChildCount(); i21++) {
            View childAt3 = getChildAt(i21);
            if (c.c(childAt3)) {
                iMax = Math.max(iMax, childAt3.getMeasuredHeight());
            }
        }
        int i22 = this.f2349e;
        int i23 = this.f2347c;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(size, getSuggestedMinimumWidth()), i7, 0), View.resolveSizeAndState(Math.max((((iMax * i22) + (i22 * i23)) - i23) + paddingTop, getSuggestedMinimumHeight()), i8, 0));
        em emVar = new em();
        for (int i24 = 0; i24 < getChildCount(); i24++) {
            View childAt4 = getChildAt(i24);
            if (!b(childAt4) && c.c(childAt4)) {
                emVar.h(childAt4);
            }
        }
        View viewA2 = a();
        if (c.c(viewA2)) {
            emVar.h(viewA2);
        }
        this.f2348d = emVar.g();
    }

    public final void setMarginBetweenItems(int i7) {
        if (this.f2346b == i7) {
            return;
        }
        this.f2346b = i7;
        requestLayout();
        invalidate();
    }

    public final void setMarginBetweenLines(int i7) {
        if (this.f2347c == i7) {
            return;
        }
        this.f2347c = i7;
        requestLayout();
        invalidate();
    }

    public EllipsizedMultiLineList(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
        this.f2346b = 0;
        this.f2347c = 0;
        int i8 = er.f39868d;
        this.f2348d = lr.f40142a;
        this.f2345a = -2;
        this.f2349e = 1;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j.f24314f, i7, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f24315g, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f24316h, 0);
        typedArrayObtainStyledAttributes.recycle();
        setMarginBetweenItems(dimensionPixelSize);
        setMarginBetweenLines(dimensionPixelSize2);
    }
}
