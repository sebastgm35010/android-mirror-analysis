package com.huawei.hms.scankit;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes5.dex */
class G implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ViewfinderView f43602a;

    G(ViewfinderView viewfinderView) {
        this.f43602a = viewfinderView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f43602a.f43616m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.f43602a.invalidate();
    }
}
