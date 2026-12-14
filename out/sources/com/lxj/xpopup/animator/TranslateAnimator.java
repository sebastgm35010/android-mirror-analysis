package com.lxj.xpopup.animator;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

/* JADX INFO: loaded from: classes5.dex */
public class TranslateAnimator extends PopupAnimator {
    public float endTranslationX;
    public float endTranslationY;
    public boolean hasInit;
    public float startTranslationX;
    public float startTranslationY;

    /* JADX INFO: renamed from: com.lxj.xpopup.animator.TranslateAnimator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;

        static {
            int[] iArr = new int[PopupAnimation.values().length];
            $SwitchMap$com$lxj$xpopup$enums$PopupAnimation = iArr;
            try {
                iArr[PopupAnimation.TranslateFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TranslateAnimator(View view, int i7, PopupAnimation popupAnimation) {
        super(view, i7, popupAnimation);
        this.hasInit = false;
    }

    private void applyTranslation() {
        int i7 = AnonymousClass1.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
        if (i7 == 1) {
            View view = this.targetView;
            view.setTranslationX((-view.getRight()) + this.targetView.getTranslationX());
            return;
        }
        if (i7 == 2) {
            View view2 = this.targetView;
            view2.setTranslationY((-view2.getBottom()) + this.targetView.getTranslationY());
        } else if (i7 == 3) {
            View view3 = this.targetView;
            view3.setTranslationX((((View) view3.getParent()).getMeasuredWidth() - this.targetView.getLeft()) + this.targetView.getTranslationX());
        } else {
            if (i7 != 4) {
                return;
            }
            View view4 = this.targetView;
            view4.setTranslationY((((View) view4.getParent()).getMeasuredHeight() - this.targetView.getTop()) + this.targetView.getTranslationY());
        }
    }

    @Override // com.lxj.xpopup.animator.PopupAnimator
    public void animateDismiss() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        if (this.animating) {
            return;
        }
        int i7 = AnonymousClass1.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
        if (i7 == 1) {
            this.startTranslationX = -this.targetView.getRight();
            viewPropertyAnimatorTranslationX = this.targetView.animate().translationX(this.startTranslationX);
        } else if (i7 == 2) {
            this.startTranslationY = -this.targetView.getBottom();
            viewPropertyAnimatorTranslationX = this.targetView.animate().translationY(this.startTranslationY);
        } else if (i7 == 3) {
            this.startTranslationX = ((View) this.targetView.getParent()).getMeasuredWidth() - this.targetView.getLeft();
            viewPropertyAnimatorTranslationX = this.targetView.animate().translationX(this.startTranslationX);
        } else if (i7 != 4) {
            viewPropertyAnimatorTranslationX = null;
        } else {
            this.startTranslationY = ((View) this.targetView.getParent()).getMeasuredHeight() - this.targetView.getTop();
            viewPropertyAnimatorTranslationX = this.targetView.animate().translationY(this.startTranslationY);
        }
        if (viewPropertyAnimatorTranslationX != null) {
            observerAnimator(viewPropertyAnimatorTranslationX.setInterpolator(new FastOutSlowInInterpolator()).setDuration((long) (((double) this.animationDuration) * 0.8d)).withLayer()).start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    @Override // com.lxj.xpopup.animator.PopupAnimator
    public void animateShow() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        int i7 = AnonymousClass1.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
        if (i7 == 1) {
            viewPropertyAnimatorTranslationX = this.targetView.animate().translationX(this.endTranslationX);
        } else if (i7 == 2) {
            viewPropertyAnimatorTranslationX = this.targetView.animate().translationY(this.endTranslationY);
        } else if (i7 == 3) {
            viewPropertyAnimatorTranslationX = this.targetView.animate().translationX(this.endTranslationX);
        } else if (i7 != 4) {
            viewPropertyAnimatorTranslationX = null;
        } else {
            viewPropertyAnimatorTranslationX = this.targetView.animate().translationY(this.endTranslationY);
        }
        if (viewPropertyAnimatorTranslationX != null) {
            viewPropertyAnimatorTranslationX.setInterpolator(new FastOutSlowInInterpolator()).setDuration(this.animationDuration).withLayer().start();
        }
    }

    @Override // com.lxj.xpopup.animator.PopupAnimator
    public void initAnimator() {
        if (this.hasInit) {
            return;
        }
        this.endTranslationX = this.targetView.getTranslationX();
        this.endTranslationY = this.targetView.getTranslationY();
        applyTranslation();
        this.startTranslationX = this.targetView.getTranslationX();
        this.startTranslationY = this.targetView.getTranslationY();
    }
}
