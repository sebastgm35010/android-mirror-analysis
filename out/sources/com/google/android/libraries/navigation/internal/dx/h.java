package com.google.android.libraries.navigation.internal.dx;

import android.animation.ValueAnimator;
import com.google.android.libraries.geo.mapcore.api.model.z;

/* JADX INFO: loaded from: classes4.dex */
final class h implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f23244a;

    public h(k kVar) {
        this.f23244a = kVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f23244a.f23260g.f23684g = (z) valueAnimator.getAnimatedValue();
    }
}
