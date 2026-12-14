package com.google.android.libraries.geo.navcore.ui.header.views;

import android.animation.Animator;

/* JADX INFO: loaded from: classes4.dex */
final class o implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f5511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ float f5512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ SwipeableHeaderView f5513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5514d;

    public o(SwipeableHeaderView swipeableHeaderView, float f7, float f8) {
        this.f5511a = f7;
        this.f5512b = f8;
        this.f5513c = swipeableHeaderView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f5514d = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f5514d) {
            this.f5513c.setTranslationX(this.f5511a * this.f5512b);
        }
        this.f5513c.f5446t = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f5513c.f5446t = animator;
    }
}
