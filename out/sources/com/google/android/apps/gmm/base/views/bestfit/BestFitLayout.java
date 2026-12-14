package com.google.android.apps.gmm.base.views.bestfit;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import com.google.android.libraries.navigation.internal.xp.a;

/* JADX INFO: loaded from: classes3.dex */
public final class BestFitLayout extends FrameLayout {
    public BestFitLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private static boolean a(View view) {
        if (view.getVisibility() == 8) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                if (!a(viewGroup.getChildAt(i7))) {
                    return false;
                }
            }
        } else {
            if (view instanceof a) {
                throw null;
            }
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                if (textView.getMaxLines() == Integer.MAX_VALUE && textView.getLineCount() > 1) {
                    return false;
                }
                Layout layout = textView.getLayout();
                if (layout != null) {
                    int lineCount = layout.getLineCount();
                    for (int i8 = 0; i8 < lineCount; i8++) {
                        if (layout.getEllipsisCount(i8) > 0) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i7, int i8) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            getChildAt(i9).setVisibility(8);
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            childAt.setVisibility(0);
            super.onMeasure(i7, i8);
            if (i10 == childCount - 1 || a(childAt)) {
                return;
            }
            childAt.setVisibility(8);
        }
    }

    public BestFitLayout(Context context, AttributeSet attributeSet, @AttrRes int i7) {
        super(context, attributeSet, i7);
    }
}
