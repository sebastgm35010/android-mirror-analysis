package com.google.android.libraries.navigation.internal.dx;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
final class j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f23246a;

    public j(k kVar) {
        this.f23246a = kVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f23246a.f23260g.f23690m = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }
}
