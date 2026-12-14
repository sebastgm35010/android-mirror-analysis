package com.google.android.libraries.navigation.internal.aaf;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes4.dex */
final class di implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dm f6505a;

    public di(dm dmVar) {
        this.f6505a = dmVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f6505a.b();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
