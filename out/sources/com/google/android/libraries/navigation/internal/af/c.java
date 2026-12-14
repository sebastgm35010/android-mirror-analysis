package com.google.android.libraries.navigation.internal.af;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.google.android.libraries.navigation.internal.jp.g;
import com.google.android.libraries.navigation.internal.jp.h;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.ju.r;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ys.ca;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f19012a = com.google.android.libraries.navigation.internal.f.e.f24258e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f19014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f19015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f19016e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference f19017f = new WeakReference(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private an f19018g = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    public c(View view, h hVar) {
        this.f19014c = view;
        this.f19015d = hVar;
    }

    public static void a(View view) {
        com.google.android.libraries.navigation.internal.jn.d.e(view, null);
    }

    public final void b() {
        g gVar = (g) this.f19017f.get();
        r rVar = (r) this.f19018g.f();
        if (gVar == null || rVar == null) {
            return;
        }
        this.f19017f.clear();
        this.f19018g = com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ab abVarC;
        if (!this.f19013b && (abVarC = com.google.android.libraries.navigation.internal.jn.d.c(this.f19014c)) != null && !abVarC.equals(ab.f26943c)) {
            View view = this.f19014c;
            int width = view.getWidth();
            int height = view.getHeight();
            if (abVarC.h() != ca.VISIBILITY_VISIBLE || (width != 0 && height != 0)) {
                b bVar = this.f19016e;
                View view2 = this.f19014c;
                view2.getLocationOnScreen(bVar.f19008a);
                int[] iArr = bVar.f19008a;
                int i7 = iArr[0];
                bVar.f19009b.set(i7, iArr[1], view2.getWidth() + i7, bVar.f19008a[1] + view2.getHeight());
                b bVar2 = this.f19016e;
                Rect rect = bVar2.f19009b;
                int i8 = rect.left;
                int i9 = rect.right;
                if (i8 != i9) {
                    i9--;
                }
                int i10 = rect.bottom;
                int i11 = rect.top;
                if (i10 != i11) {
                    i10--;
                }
                Rect rect2 = bVar2.f19011d;
                if (i9 >= rect2.left && i8 < rect2.right && i10 >= rect2.top && i11 < rect2.bottom) {
                    h hVar = this.f19015d;
                    View view3 = this.f19014c;
                    g gVarB = hVar.b(view3);
                    com.google.android.libraries.navigation.internal.jn.d.e(this.f19014c, gVarB.a(view3));
                    this.f19013b = true;
                    gVarB.c();
                }
            }
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f19013b = false;
        Display defaultDisplay = ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        this.f19016e.f19011d.set(0, 0, point.x, point.y);
        view.getViewTreeObserver().addOnPreDrawListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        b();
        a(this.f19014c);
    }
}
