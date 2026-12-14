package com.google.android.apps.gmm.base.views.viewpager;

import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes3.dex */
final class b extends ViewPager.SimpleOnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ArrowViewPager f2408a;

    public b(ArrowViewPager arrowViewPager) {
        this.f2408a = arrowViewPager;
    }

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i7) {
        this.f2408a.f2378o = i7 != 0;
    }

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i7, float f7, int i8) {
        if (f7 > 0.0f) {
            this.f2408a.f2378o = true;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i7) {
        this.f2408a.f(i7);
        ArrowViewPager arrowViewPager = this.f2408a;
        if (arrowViewPager.f2373j != null) {
            com.google.android.libraries.navigation.internal.jp.d dVarB = ArrowViewPager.b(arrowViewPager.f2366c);
            ArrowViewPager arrowViewPager2 = this.f2408a;
            arrowViewPager2.f2373j.a(i7, arrowViewPager2.f2379p, dVarB);
        }
        this.f2408a.f2379p = ArrowViewPager.b.PROGRAMMATIC;
    }
}
