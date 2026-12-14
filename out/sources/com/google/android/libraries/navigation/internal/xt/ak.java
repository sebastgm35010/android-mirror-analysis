package com.google.android.libraries.navigation.internal.xt;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import java.util.HashMap;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"TikTok.UnpropagatedTraceOnStartActivity"})
@SourceDebugExtension({"SMAP\nTracePropagation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,843:1\n819#1,9:845\n819#1,9:854\n819#1,9:863\n819#1,9:872\n819#1,9:881\n819#1,9:890\n819#1,9:899\n819#1,9:908\n819#1,9:917\n819#1,9:926\n819#1,9:935\n819#1,9:944\n819#1,9:953\n1#2:844\n*S KotlinDebug\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation\n*L\n322#1:845,9\n361#1:854,9\n369#1:863,9\n412#1:872,9\n419#1:881,9\n428#1:890,9\n438#1:899,9\n449#1:908,9\n459#1:917,9\n466#1:926,9\n474#1:935,9\n802#1:944,9\n813#1:953,9\n*E\n"})
public final class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ak f39350a = new ak();

    static {
        new Random().nextInt();
        new HashMap();
    }

    private ak() {
    }

    @JvmStatic
    @TargetApi(23)
    public static final AnimatorListenerAdapter a(AnimatorListenerAdapter delegate) {
        Intrinsics.j(delegate, "delegate");
        return new a(delegate, delegate);
    }

    @JvmStatic
    public static final com.google.android.libraries.navigation.internal.ya.aa b(com.google.android.libraries.navigation.internal.ya.aa function) {
        Intrinsics.j(function, "function");
        return new ao(j.c(), function);
    }

    @JvmStatic
    public static final com.google.android.libraries.navigation.internal.ze.s c(com.google.android.libraries.navigation.internal.ze.s asyncCallable) {
        Intrinsics.j(asyncCallable, "asyncCallable");
        return new al(j.c(), asyncCallable);
    }

    @JvmStatic
    public static final com.google.android.libraries.navigation.internal.ze.t d(com.google.android.libraries.navigation.internal.ze.t asyncFunction) {
        Intrinsics.j(asyncFunction, "asyncFunction");
        return new am(j.c(), asyncFunction);
    }

    @JvmStatic
    public static final Runnable e(Runnable runnable) {
        Intrinsics.j(runnable, "runnable");
        af afVarC = j.c();
        Intrinsics.i(afVarC, "getOrCreateDebug(...)");
        return new aq(new Ref.ObjectRef(), afVarC, runnable);
    }

    @TargetApi(23)
    @SourceDebugExtension({"SMAP\nTracePropagation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$TraceCapturingAnimatorListenerAdapter\n+ 2 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation\n*L\n1#1,843:1\n671#1,3:844\n671#1,3:847\n712#1,14:850\n727#1:873\n712#1,14:874\n727#1:897\n819#2,9:864\n819#2,9:888\n819#2,9:898\n*S KotlinDebug\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$TraceCapturingAnimatorListenerAdapter\n*L\n653#1:844,3\n658#1:847,3\n701#1:850,14\n701#1:873\n707#1:874,14\n707#1:897\n701#1:864,9\n707#1:888,9\n725#1:898,9\n*E\n"})
    final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Animator.AnimatorListener f39351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Animator.AnimatorPauseListener f39352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private af f39353c;

        public a(Animator.AnimatorListener delegate, Animator.AnimatorPauseListener animatorPauseListener) {
            Intrinsics.j(delegate, "delegate");
            this.f39351a = delegate;
            this.f39352b = animatorPauseListener;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            Intrinsics.j(animator, "animator");
            this.f39353c = null;
            this.f39351a.onAnimationCancel(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Intrinsics.j(animator, "animator");
            af afVar = this.f39353c;
            this.f39353c = null;
            if (j.h() || afVar == null) {
                this.f39351a.onAnimationEnd(animator);
                return;
            }
            ae aeVarA = j.a();
            af afVarE = j.e(aeVarA, afVar);
            try {
                this.f39351a.onAnimationEnd(animator);
                Unit unit = Unit.f48771a;
                j.e(aeVarA, afVarE);
            } catch (Throwable th) {
                try {
                    f.a(th);
                    throw th;
                } catch (Throwable th2) {
                    j.e(aeVarA, afVarE);
                    throw th2;
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            Intrinsics.j(animator, "animator");
            this.f39353c = null;
            Animator.AnimatorPauseListener animatorPauseListener = this.f39352b;
            if (animatorPauseListener != null) {
                animatorPauseListener.onAnimationPause(animator);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            Intrinsics.j(animator, "animator");
            this.f39353c = null;
            this.f39351a.onAnimationRepeat(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            Intrinsics.j(animator, "animator");
            this.f39353c = j.c();
            Animator.AnimatorPauseListener animatorPauseListener = this.f39352b;
            if (animatorPauseListener != null) {
                animatorPauseListener.onAnimationResume(animator);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Intrinsics.j(animator, "animator");
            this.f39353c = j.c();
            this.f39351a.onAnimationStart(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        @TargetApi(26)
        public void onAnimationStart(Animator animator, boolean z6) {
            Intrinsics.j(animator, "animator");
            this.f39353c = j.c();
            this.f39351a.onAnimationStart(animator, z6);
        }

        @Override // android.animation.Animator.AnimatorListener
        @TargetApi(26)
        public void onAnimationEnd(Animator animator, boolean z6) {
            Intrinsics.j(animator, "animator");
            af afVar = this.f39353c;
            this.f39353c = null;
            if (j.h() || afVar == null) {
                this.f39351a.onAnimationEnd(animator, z6);
                return;
            }
            ae aeVarA = j.a();
            af afVarE = j.e(aeVarA, afVar);
            try {
                this.f39351a.onAnimationEnd(animator, z6);
                Unit unit = Unit.f48771a;
                j.e(aeVarA, afVarE);
            } catch (Throwable th) {
                try {
                    f.a(th);
                    throw th;
                } catch (Throwable th2) {
                    j.e(aeVarA, afVarE);
                    throw th2;
                }
            }
        }
    }
}
