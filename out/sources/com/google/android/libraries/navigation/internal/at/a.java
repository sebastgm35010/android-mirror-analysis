package com.google.android.libraries.navigation.internal.at;

import android.view.View;
import android.view.ViewGroup;
import j$.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    static {
        Duration.ofSeconds(1L);
    }

    public static boolean a(View view, float f7, float f8) {
        if (view.getBackground() != null) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                View childAt = viewGroup.getChildAt(i7);
                if (childAt.getVisibility() == 0) {
                    float scrollX = ((view.getScrollX() + f7) - childAt.getLeft()) - childAt.getTranslationX();
                    float scrollY = ((view.getScrollY() + f8) - childAt.getTop()) - childAt.getTranslationY();
                    if (scrollX >= 0.0f && scrollX <= childAt.getWidth() && scrollY >= 0.0f && scrollY <= childAt.getHeight() && a(childAt, scrollX, scrollY)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
