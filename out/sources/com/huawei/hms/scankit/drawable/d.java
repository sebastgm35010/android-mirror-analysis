package com.huawei.hms.scankit.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.huawei.hms.scankit.p.Yc;

/* JADX INFO: loaded from: classes5.dex */
class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ScanDrawable f43869a;

    d(ScanDrawable scanDrawable) {
        this.f43869a = scanDrawable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        float fAbs = Math.abs(((Float) this.f43869a.f43839f.getAnimatedValue()).floatValue() - 0.5f);
        ScanDrawable scanDrawable = this.f43869a;
        scanDrawable.f43857x = !scanDrawable.f43857x;
        if (this.f43869a.f43857x) {
            if (fAbs > 0.35f) {
                this.f43869a.f43851r = 0.0f;
            } else {
                this.f43869a.f43851r = Yc.a(0.5f);
            }
        }
    }
}
