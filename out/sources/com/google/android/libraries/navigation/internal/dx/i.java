package com.google.android.libraries.navigation.internal.dx;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
final class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f23245a;

    public i(k kVar) {
        this.f23245a = kVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f23245a.f23260g.f23683f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
    }
}
