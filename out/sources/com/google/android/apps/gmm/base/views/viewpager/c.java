package com.google.android.apps.gmm.base.views.viewpager;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
final class c implements ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ArrowViewPager f2409a;

    public c(ArrowViewPager arrowViewPager) {
        this.f2409a = arrowViewPager;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        ArrowViewPager arrowViewPager = this.f2409a;
        if (view != arrowViewPager) {
            return;
        }
        if (view2 instanceof ArrowViewPager.ArrowViewPrevious) {
            View view3 = arrowViewPager.f2368e;
            if (view3 != view2) {
                if (view3 != null) {
                    arrowViewPager.removeView(view3);
                }
                arrowViewPager.f2368e = view2;
                arrowViewPager.f2370g = new f(arrowViewPager, view2);
                arrowViewPager.e(arrowViewPager.f2368e);
            }
            ArrowViewPager arrowViewPager2 = this.f2409a;
            arrowViewPager2.f(arrowViewPager2.f2366c.getCurrentItem());
            return;
        }
        if (view2 instanceof ArrowViewPager.ArrowViewNext) {
            View view4 = arrowViewPager.f2369f;
            if (view4 != view2) {
                if (view4 != null) {
                    arrowViewPager.removeView(view4);
                }
                arrowViewPager.f2369f = view2;
                arrowViewPager.f2371h = new f(arrowViewPager, view2);
                arrowViewPager.e(arrowViewPager.f2369f);
            }
            ArrowViewPager arrowViewPager3 = this.f2409a;
            arrowViewPager3.f(arrowViewPager3.f2366c.getCurrentItem());
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
    }
}
