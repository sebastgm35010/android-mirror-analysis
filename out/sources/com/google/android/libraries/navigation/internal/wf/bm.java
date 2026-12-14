package com.google.android.libraries.navigation.internal.wf;

import android.animation.Animator;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
final class bm extends bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ViewGroup f38320a;

    public bm(ViewGroup viewGroup) {
        this.f38320a = viewGroup;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.bo, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f38320a.setVisibility(0);
    }
}
