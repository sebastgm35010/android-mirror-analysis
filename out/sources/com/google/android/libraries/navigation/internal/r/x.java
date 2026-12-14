package com.google.android.libraries.navigation.internal.r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class x extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f33954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y f33955b;

    public x(y yVar, View view) {
        this.f33954a = view;
        this.f33955b = yVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (ab.b(this.f33954a)) {
            this.f33955b.b(this.f33954a);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (ab.b(this.f33954a)) {
            this.f33954a.setVisibility(0);
        }
    }
}
