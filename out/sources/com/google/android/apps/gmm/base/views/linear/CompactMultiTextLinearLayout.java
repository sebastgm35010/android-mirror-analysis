package com.google.android.apps.gmm.base.views.linear;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.libraries.navigation.internal.f.j;

/* JADX INFO: loaded from: classes3.dex */
public final class CompactMultiTextLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2325b;

    public CompactMultiTextLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected final void onMeasure(int i7, int i8) {
        int lineCount = this.f2324a;
        if (lineCount == Integer.MAX_VALUE) {
            super.onMeasure(i7, i8);
            return;
        }
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                int iMin = Math.min(lineCount, Math.min(this.f2325b, textView.getMaxLines()));
                if (iMin >= 0) {
                    textView.setMaxLines(iMin);
                    super.measureChildWithMargins(childAt, i7, 0, i8, 0);
                    if (textView.getMeasuredHeight() > 0) {
                        lineCount -= textView.getLineCount();
                    }
                }
            }
        }
        super.onMeasure(i7, i8);
    }

    public final void setMaxLinesInTotal(int i7) {
        if (this.f2324a == i7 || i7 <= 0) {
            return;
        }
        this.f2324a = i7;
        requestLayout();
    }

    public final void setMaxLinesPerView(int i7) {
        if (this.f2325b == i7 || i7 <= 0) {
            return;
        }
        this.f2325b = i7;
        requestLayout();
    }

    public CompactMultiTextLinearLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f2324a = Integer.MAX_VALUE;
        this.f2325b = Integer.MAX_VALUE;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j.f24309a);
            setMaxLinesInTotal(typedArrayObtainStyledAttributes.getInt(j.f24310b, Integer.MAX_VALUE));
            setMaxLinesPerView(typedArrayObtainStyledAttributes.getInt(j.f24311c, Integer.MAX_VALUE));
            typedArrayObtainStyledAttributes.recycle();
        }
        setOrientation(1);
    }
}
