package com.google.android.libraries.navigation.internal.aaq;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class j extends ExploreByTouchHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final m f8094a;

    public j(@NonNull m mVar, @NonNull View view) {
        super(view);
        this.f8094a = mVar;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final int getVirtualViewAt(float f7, float f8) {
        int iA = this.f8094a.a(f7, f8);
        if (iA == -1) {
            return Integer.MIN_VALUE;
        }
        return iA;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void getVisibleVirtualViews(List list) {
        RectF[] rectFArr;
        m mVar = this.f8094a;
        synchronized (mVar) {
            if (mVar.f8106f && (rectFArr = mVar.f8110j) != null) {
                int length = rectFArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    list.add(Integer.valueOf(i7));
                }
            }
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final boolean onPerformActionForVirtualView(int i7, int i8, Bundle bundle) {
        return true;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void onPopulateEventForVirtualView(int i7, AccessibilityEvent accessibilityEvent) {
        Float fValueOf;
        m mVar = this.f8094a;
        synchronized (mVar) {
            try {
                List list = mVar.f8108h;
                fValueOf = null;
                if (list != null && i7 < ((lr) list).f40144c) {
                    fValueOf = Float.valueOf(((com.google.android.libraries.navigation.internal.aar.b) list.get(i7)).bearing);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        accessibilityEvent.setContentDescription(fValueOf == null ? "" : mVar.f8104d[com.google.android.libraries.navigation.internal.aau.k.n(fValueOf.floatValue())]);
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void onPopulateNodeForVirtualView(int i7, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Float fValueOf;
        RectF rectF;
        RectF[] rectFArr;
        m mVar = this.f8094a;
        synchronized (mVar) {
            try {
                List list = mVar.f8108h;
                fValueOf = null;
                if (list == null || i7 >= ((lr) list).f40144c || (rectFArr = mVar.f8110j) == null || i7 >= rectFArr.length) {
                    rectF = null;
                } else {
                    fValueOf = Float.valueOf(((com.google.android.libraries.navigation.internal.aar.b) list.get(i7)).bearing);
                    rectF = mVar.f8110j[i7];
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (fValueOf == null) {
            accessibilityNodeInfoCompat.setFocusable(false);
            accessibilityNodeInfoCompat.setContentDescription("");
            accessibilityNodeInfoCompat.setBoundsInParent(m.f8101b);
        } else {
            accessibilityNodeInfoCompat.setFocusable(true);
            accessibilityNodeInfoCompat.setContentDescription(mVar.f8104d[com.google.android.libraries.navigation.internal.aau.k.n(fValueOf.floatValue())]);
            com.google.android.libraries.navigation.internal.aad.s.k(rectF, "rectF");
            accessibilityNodeInfoCompat.setBoundsInParent(new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
        }
    }
}
