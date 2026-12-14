package com.google.android.libraries.navigation.internal.aaf;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes4.dex */
final class dj implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dm f6506a;

    public dj(dm dmVar) {
        this.f6506a = dmVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f6506a.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        this.f6506a.setVisibility(0);
    }
}
