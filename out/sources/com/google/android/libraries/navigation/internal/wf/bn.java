package com.google.android.libraries.navigation.internal.wf;

import android.animation.Animator;
import android.view.ViewGroup;
import com.google.android.libraries.navigation.CustomControlPosition;

/* JADX INFO: loaded from: classes4.dex */
final class bn extends bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ViewGroup f38321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ CustomControlPosition f38322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bp f38323c;

    public bn(bp bpVar, ViewGroup viewGroup, CustomControlPosition customControlPosition) {
        this.f38321a = viewGroup;
        this.f38322b = customControlPosition;
        this.f38323c = bpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.bo, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        dq dqVar;
        this.f38321a.removeAllViews();
        this.f38321a.setTranslationY(0.0f);
        if (this.f38322b != CustomControlPosition.SECONDARY_HEADER || (dqVar = this.f38323c.f38335l) == null) {
            return;
        }
        dqVar.D(Boolean.FALSE);
    }
}
