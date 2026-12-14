package com.google.android.libraries.navigation.internal.um;

import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

/* JADX INFO: loaded from: classes4.dex */
final class a extends Animatable2Compat.AnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f37603a;

    public a(c cVar) {
        this.f37603a = cVar;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        c cVar = this.f37603a;
        cVar.f37622b.postDelayed(cVar.f37626f, 1500L);
    }
}
