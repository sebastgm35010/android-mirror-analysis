package com.mapbox.navigation.ui.status.internal.extensions;

import android.animation.Animator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u001a5\u0010\u0000\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0080\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"doOnFinish", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animator", "", "libnavui-status_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AnimatorKt {
    @NotNull
    public static final Animator.AnimatorListener doOnFinish(@NotNull Animator animator, @NotNull final Function1<? super Animator, Unit> action) {
        Intrinsics.j(animator, "<this>");
        Intrinsics.j(action, "action");
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: com.mapbox.navigation.ui.status.internal.extensions.AnimatorKt.doOnFinish.1
            private boolean cancelled;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator2) {
                Intrinsics.j(animator2, "animator");
                this.cancelled = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator2) {
                Intrinsics.j(animator2, "animator");
                if (this.cancelled) {
                    return;
                }
                action.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator2) {
                Intrinsics.j(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator2) {
                Intrinsics.j(animator2, "animator");
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }
}
