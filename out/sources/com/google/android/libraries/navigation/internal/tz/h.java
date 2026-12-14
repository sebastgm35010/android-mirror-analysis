package com.google.android.libraries.navigation.internal.tz;

import android.animation.Animator;

/* JADX INFO: loaded from: classes4.dex */
final class h implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f37143a;

    public h(j jVar) {
        this.f37143a = jVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f37143a.f37149b.a();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f37143a.f37148a.postDelayed(new Runnable() { // from class: com.google.android.libraries.navigation.internal.tz.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f37142a.f37143a.f37149b.a();
            }
        }, 600L);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
