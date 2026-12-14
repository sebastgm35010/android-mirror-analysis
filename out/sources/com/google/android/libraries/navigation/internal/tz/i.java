package com.google.android.libraries.navigation.internal.tz;

import android.animation.Animator;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class i implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f37144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ View f37145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ j f37146c;

    public i(j jVar, View view, View view2) {
        this.f37144a = view;
        this.f37145b = view2;
        this.f37146c = jVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f37146c.f37149b.f37152a.f37164l = true;
        this.f37144a.setVisibility(8);
        this.f37145b.setVisibility(0);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
