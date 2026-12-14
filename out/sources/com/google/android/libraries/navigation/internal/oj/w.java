package com.google.android.libraries.navigation.internal.oj;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends ValueAnimator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x f30020a;

    protected w(x xVar) {
        this.f30020a = xVar;
    }

    final void a(long j7) {
        long startDelay = getStartDelay() + getDuration();
        if (startDelay == 0) {
            super.setDuration(j7);
            return;
        }
        long startDelay2 = (long) ((j7 / startDelay) * getStartDelay());
        super.setStartDelay(startDelay2);
        super.setDuration(j7 - startDelay2);
    }

    public final void b(long j7) {
        super.setDuration(j7);
        this.f30020a.q();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator setDuration(long j7) {
        b(j7);
        return this;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j7) {
        super.setStartDelay(j7);
        this.f30020a.q();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ ValueAnimator setDuration(long j7) {
        b(j7);
        return this;
    }
}
