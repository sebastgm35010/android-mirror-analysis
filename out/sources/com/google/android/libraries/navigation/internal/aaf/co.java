package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import java.util.List;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class co extends ExploreByTouchHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f6438b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Rect f6439c = new Rect(-2, -2, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f6440a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final fb f6441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6442e;

    public co(View view, fb fbVar, be beVar) {
        super(view);
        this.f6442e = beVar.n(com.google.android.gms.maps.am.f3378n);
        this.f6441d = fbVar;
    }

    public static String a(ew ewVar) {
        if (ewVar == null) {
            return "";
        }
        String strJ = ewVar.j();
        String strI = ewVar.i();
        String strConcat = com.google.android.libraries.navigation.internal.aad.x.a(strJ) ? "" : String.valueOf(strJ).concat(". ");
        if (com.google.android.libraries.navigation.internal.aad.x.a(strI)) {
            return strConcat;
        }
        return strConcat + strI + FileUtils.FILE_EXTENSION_SEPARATOR;
    }

    private static String b(ew ewVar) {
        String strJ = ewVar.j();
        return !com.google.android.libraries.navigation.internal.aad.x.a(strJ) ? strJ : "";
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected final int getVirtualViewAt(float f7, float f8) {
        if (this.f6440a == null) {
            return Integer.MIN_VALUE;
        }
        for (int i7 = 0; i7 < this.f6440a.size(); i7++) {
            ew ewVar = (ew) this.f6440a.get(i7);
            if (!ewVar.Y() && ewVar.P().contains((int) f7, (int) f8)) {
                return i7;
            }
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected final void getVisibleVirtualViews(List list) {
        List listC = this.f6441d.c();
        this.f6440a = listC;
        if (listC == null) {
            return;
        }
        int size = listC.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.add(Integer.valueOf(i7));
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected final boolean onPerformActionForVirtualView(int i7, int i8, Bundle bundle) {
        return false;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected final void onPopulateEventForVirtualView(int i7, AccessibilityEvent accessibilityEvent) {
        List list = this.f6440a;
        if (list == null || i7 >= list.size()) {
            this.f6440a = this.f6441d.c();
        }
        List list2 = this.f6440a;
        if (list2 == null || i7 >= list2.size()) {
            accessibilityEvent.setContentDescription("");
        } else {
            accessibilityEvent.setContentDescription(a((ew) this.f6440a.get(i7)));
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    protected final void onPopulateNodeForVirtualView(int i7, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        List list = this.f6440a;
        String strB = "";
        if (list == null || i7 >= list.size() || ((ew) this.f6440a.get(i7)).Y()) {
            accessibilityNodeInfoCompat.setContentDescription("");
            accessibilityNodeInfoCompat.setBoundsInParent(f6439c);
            return;
        }
        ew ewVar = (ew) this.f6440a.get(i7);
        if (com.google.android.libraries.navigation.internal.aeo.ae.c()) {
            if (ewVar != null) {
                if (ewVar.R() != null) {
                    strB = ewVar.R();
                } else {
                    strB = !com.google.android.libraries.navigation.internal.ya.aq.c(b(ewVar)) ? b(ewVar) : this.f6442e;
                }
            }
            accessibilityNodeInfoCompat.setContentDescription(strB);
        } else {
            accessibilityNodeInfoCompat.setContentDescription(a(ewVar));
            if (com.google.android.libraries.navigation.internal.aeo.d.j()) {
                accessibilityNodeInfoCompat.addAction(16);
            }
        }
        if (!com.google.android.libraries.navigation.internal.aeo.d.j()) {
            accessibilityNodeInfoCompat.addAction(16);
        }
        accessibilityNodeInfoCompat.setBoundsInParent(ewVar.P());
        accessibilityNodeInfoCompat.setFocusable(true);
    }
}
