package com.huawei.hms.scankit.drawable;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes5.dex */
class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ScanDrawable f43867a;

    b(ScanDrawable scanDrawable) {
        this.f43867a = scanDrawable;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) this.f43867a.f43839f.getAnimatedValue()).floatValue();
        ScanDrawable scanDrawable = this.f43867a;
        scanDrawable.f43854u = scanDrawable.f43848o.top + ((int) (this.f43867a.f43848o.height() * ScanDrawable.f43835b.getInterpolation(fFloatValue)));
        if (fFloatValue < 0.389f) {
            this.f43867a.f43853t = ScanDrawable.f43836c.getInterpolation(fFloatValue / 0.389f);
        } else {
            this.f43867a.f43853t = 1.0f - ScanDrawable.f43837d.getInterpolation((fFloatValue - 0.389f) / 0.611f);
        }
        this.f43867a.invalidateSelf();
    }
}
