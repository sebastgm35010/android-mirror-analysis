package com.google.android.apps.gmm.base.views.viewpager;

import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes3.dex */
final class a implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ArrowViewPager f2407a;

    public a(ArrowViewPager arrowViewPager) {
        this.f2407a = arrowViewPager;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i7) {
        ArrowViewPager arrowViewPager;
        ArrowViewPager arrowViewPager2 = this.f2407a;
        if (arrowViewPager2.f2374k == null) {
            return;
        }
        if (arrowViewPager2.f2377n == 0 && i7 == 1) {
            if (arrowViewPager2.a() == 0) {
                this.f2407a.f2375l = true;
            } else {
                ArrowViewPager arrowViewPager3 = this.f2407a;
                if (arrowViewPager3.a() == arrowViewPager3.f2367d.getCount() - 1) {
                    this.f2407a.f2376m = true;
                }
            }
            i7 = 1;
        }
        if (i7 == 0) {
            ArrowViewPager arrowViewPager4 = this.f2407a;
            if (arrowViewPager4.f2377n != 0) {
                if (arrowViewPager4.a() == this.f2407a.f2367d.getCount() - 1) {
                    ArrowViewPager arrowViewPager5 = this.f2407a;
                    if (arrowViewPager5.f2376m) {
                        arrowViewPager5.f2374k.a();
                    } else if (this.f2407a.a() == 0) {
                        arrowViewPager = this.f2407a;
                        if (arrowViewPager.f2375l) {
                            arrowViewPager.f2374k.b();
                        }
                    }
                } else if (this.f2407a.a() == 0) {
                    arrowViewPager = this.f2407a;
                    if (arrowViewPager.f2375l) {
                        arrowViewPager.f2374k.b();
                    }
                }
                ArrowViewPager arrowViewPager6 = this.f2407a;
                arrowViewPager6.f2376m = false;
                arrowViewPager6.f2375l = false;
            }
        }
        this.f2407a.f2377n = i7;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i7, float f7, int i8) {
        if (f7 > 0.0f) {
            ArrowViewPager arrowViewPager = this.f2407a;
            arrowViewPager.f2375l = false;
            arrowViewPager.f2376m = false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i7) {
    }
}
