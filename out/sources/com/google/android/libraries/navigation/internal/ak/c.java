package com.google.android.libraries.navigation.internal.ak;

import android.animation.ValueAnimator;
import com.google.android.libraries.navigation.internal.mk.cy;

/* JADX INFO: loaded from: classes4.dex */
final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f20278a;

    public c(e eVar) {
        this.f20278a = eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        e eVar = this.f20278a;
        ValueAnimator valueAnimator2 = eVar.f20282c;
        if (valueAnimator2 != null) {
            eVar.f20281b = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
            cy.a(this.f20278a);
        }
    }
}
