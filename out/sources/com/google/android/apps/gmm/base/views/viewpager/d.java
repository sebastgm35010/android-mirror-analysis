package com.google.android.apps.gmm.base.views.viewpager;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ArrowViewPager f2410a;

    public d(ArrowViewPager arrowViewPager) {
        this.f2410a = arrowViewPager;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrowViewPager arrowViewPager = this.f2410a;
        if (view == arrowViewPager.f2368e) {
            arrowViewPager.d();
        }
        ArrowViewPager arrowViewPager2 = this.f2410a;
        if (view == arrowViewPager2.f2369f) {
            arrowViewPager2.c();
        }
    }
}
