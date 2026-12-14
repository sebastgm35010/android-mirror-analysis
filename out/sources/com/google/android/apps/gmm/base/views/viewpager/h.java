package com.google.android.apps.gmm.base.views.viewpager;

import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class h implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ GmmViewPager f2416a;

    public h(GmmViewPager gmmViewPager) {
        this.f2416a = gmmViewPager;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i7) {
        GmmViewPager gmmViewPager = this.f2416a;
        ViewPager.OnPageChangeListener onPageChangeListener = gmmViewPager.f2394h;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i7);
        }
        ArrayList arrayList = gmmViewPager.f2395i;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((ViewPager.OnPageChangeListener) arrayList.get(i8)).onPageScrollStateChanged(i7);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i7, float f7, int i8) {
        GmmViewPager gmmViewPager = this.f2416a;
        if (gmmViewPager.f2389c) {
            i7 = gmmViewPager.a(i7);
            if (f7 == 0.0f) {
                f7 = 0.0f;
                i8 = 0;
            } else {
                i7--;
                f7 = 1.0f - f7;
                i8 = this.f2416a.getWidth() - i8;
            }
        }
        GmmViewPager gmmViewPager2 = this.f2416a;
        ViewPager.OnPageChangeListener onPageChangeListener = gmmViewPager2.f2394h;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i7, f7, i8);
        }
        ArrayList arrayList = gmmViewPager2.f2395i;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((ViewPager.OnPageChangeListener) arrayList.get(i9)).onPageScrolled(i7, f7, i8);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i7) {
        GmmViewPager gmmViewPager = this.f2416a;
        gmmViewPager.b(gmmViewPager.a(i7));
    }
}
