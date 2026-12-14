package com.google.android.libraries.geo.navcore.ui.header.views;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import com.google.android.apps.gmm.base.views.viewpager.ArrowViewPager;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.mp.w;

/* JADX INFO: loaded from: classes4.dex */
public final class SwipeableHeaderView extends ArrowViewPager {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final cx f5443q = new q();
    private float A;
    private boolean B;
    private int C;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5444r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f5445s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Animator f5446t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5447u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Context f5448v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final GestureDetector f5449w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final GestureDetector.OnGestureListener f5450x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f5451y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f5452z;

    public SwipeableHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5444r = false;
        this.C = -1;
        this.f5447u = 1;
        this.f5448v = context;
        p pVar = new p(this);
        this.f5450x = pVar;
        this.f5449w = new GestureDetector(context, pVar, k());
        l(context);
    }

    public static w h(Long l6) {
        return ch.f(com.google.android.libraries.navigation.internal.ah.c.DURATION, l6, f5443q);
    }

    private final float j(float f7, float f8) {
        return (i() ? f8 - f7 : f7 - f8) / this.f5452z;
    }

    private static Handler k() {
        return new Handler(Looper.getMainLooper());
    }

    private final void l(Context context) {
        this.f5451y = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.f5452z = context.getResources().getDisplayMetrics().widthPixels;
    }

    private final Animator m(float f7, int i7, Interpolator interpolator) {
        if (i7 == 1) {
            return ValueAnimator.ofFloat(new float[0]);
        }
        float f8 = i7 == 2 ? 0.0f : 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f7, f8);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.setDuration((long) (Math.abs(f8 - f7) * this.f5445s));
        final float f9 = i() ? -this.f5452z : this.f5452z;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.libraries.geo.navcore.ui.header.views.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f5509a.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue() * f9);
            }
        });
        if (this.f5444r) {
            valueAnimatorOfFloat.addListener(new o(this, f8, f9));
        }
        return valueAnimatorOfFloat;
    }

    private final void n(float f7, int i7) {
        m(f7, i7, i7 == 2 ? new FastOutSlowInInterpolator() : new FastOutLinearInInterpolator()).start();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dc  */
    @Override // com.google.android.apps.gmm.base.views.viewpager.ArrowViewPager, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Animator animator;
        if (a() != 0 || this.f2378o || !this.f5444r) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!i() ? getTranslationX() >= 0.0f : getTranslationX() <= 0.0f) {
            this.B = false;
            setTranslationX(0.0f);
            return super.dispatchTouchEvent(motionEvent);
        }
        motionEvent.offsetLocation(getTranslationX(), getTranslationY());
        this.f5449w.onTouchEvent(motionEvent);
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        int i7 = this.C;
        if (i7 == -1 || pointerId == i7) {
            float x6 = motionEvent.getX(motionEvent.findPointerIndex(pointerId));
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        if (!this.B && (!i() ? x6 - this.A > this.f5451y : this.A - x6 > this.f5451y)) {
                            this.B = true;
                            this.C = pointerId;
                        }
                        if (this.B) {
                            setTranslationX(x6 - this.A);
                            return true;
                        }
                    } else if (actionMasked == 5) {
                        this.C = pointerId;
                        this.f5447u = 1;
                        this.A = x6;
                        this.B = false;
                        animator = this.f5446t;
                        if (animator != null) {
                            animator.cancel();
                            this.A -= getTranslationX();
                            this.B = true;
                            return true;
                        }
                    } else if (actionMasked == 6) {
                    }
                }
                if (this.B) {
                    this.B = false;
                    this.C = -1;
                    float fJ = j(x6, this.A);
                    int i8 = this.f5447u;
                    if (i8 != 1) {
                        m(fJ, i8, i8 == 2 ? new LinearOutSlowInInterpolator() : new LinearInterpolator()).start();
                    } else {
                        n(fJ, fJ > 0.3f ? 3 : 2);
                    }
                }
            } else {
                this.C = pointerId;
                this.f5447u = 1;
                this.A = x6;
                this.B = false;
                animator = this.f5446t;
                if (animator != null) {
                    animator.cancel();
                    this.A -= getTranslationX();
                    this.B = true;
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final boolean i() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    @Override // android.view.View
    protected final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f5451y = ViewConfiguration.get(this.f5448v).getScaledPagingTouchSlop();
        this.f5452z = this.f5448v.getResources().getDisplayMetrics().widthPixels;
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(View view, int i7) {
        if (view == this && i7 == 0) {
            this.B = false;
            this.C = -1;
            n(j(getTranslationX(), 0.0f), 2);
        }
    }

    public SwipeableHeaderView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f5444r = false;
        this.C = -1;
        this.f5447u = 1;
        this.f5448v = context;
        p pVar = new p(this);
        this.f5450x = pVar;
        this.f5449w = new GestureDetector(context, pVar, k());
        l(context);
    }
}
