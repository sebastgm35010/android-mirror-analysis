package com.google.android.libraries.navigation.internal.ue;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.mk.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37406a = com.google.android.libraries.navigation.internal.mu.a.g(55);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37407b = com.google.android.libraries.navigation.internal.mu.a.i(55);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37408c = com.google.android.libraries.navigation.internal.mu.a.i(98);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37409d = com.google.android.libraries.navigation.internal.mu.a.i(107);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37410e = com.google.android.libraries.navigation.internal.mu.a.i(100);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37411f = com.google.android.libraries.navigation.internal.mu.a.i(103);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mu.a f37413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f37414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f37415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f37416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f37417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f37418m;

    public c(int i7, f fVar) {
        this.f37418m = i7;
        this.f37414i = !fVar.f().h().equals("--");
        this.f37415j = fVar.k().booleanValue();
        this.f37416k = fVar.o().booleanValue();
        fVar.n().booleanValue();
        this.f37417l = true;
        this.f37412g = i7 == 4;
        this.f37413h = fVar.l().booleanValue() ? fVar.j().booleanValue() ? f37409d : f37411f : fVar.j().booleanValue() ? f37408c : f37410e;
    }

    private final synchronized void b(View view) {
        boolean z6;
        synchronized (this) {
            try {
                View viewFindViewById = view.findViewById(com.google.android.libraries.navigation.internal.ef.d.f23792y);
                View viewFindViewById2 = view.findViewById(com.google.android.libraries.navigation.internal.ef.d.f23793z);
                int i7 = this.f37418m;
                if (i7 != 1) {
                    viewFindViewById2 = viewFindViewById;
                }
                if (i7 != 2 || !this.f37415j) {
                    z6 = i7 == 1 && this.f37416k;
                }
                float f7 = 1.0f;
                if ((i7 == 2 && !this.f37416k) || (i7 == 1 && !this.f37415j)) {
                    viewFindViewById2.setAlpha(true != z6 ? 0.0f : 1.0f);
                    viewFindViewById2.setVisibility(true != z6 ? 8 : 0);
                    return;
                }
                ValueAnimator duration = ValueAnimator.ofInt(view.getMeasuredWidth(), z6 ? this.f37413h.e(view.getContext()) : f37406a.e(view.getContext())).setDuration(200L);
                duration.addUpdateListener(new b(view));
                viewFindViewById2.setAlpha(true != z6 ? 1.0f : 0.0f);
                viewFindViewById2.setVisibility(0);
                if (this.f37418m == 2 && !z6 && !this.f37414i) {
                    viewFindViewById.setVisibility(4);
                }
                float[] fArr = new float[1];
                fArr[0] = true != z6 ? 0.0f : 1.0f;
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(viewFindViewById2, "alpha", fArr).setDuration(100L);
                if (z6) {
                    duration2.setStartDelay(100L);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                Animator[] animatorArr = new Animator[5];
                float[] fArr2 = new float[1];
                if (true == z6) {
                    f7 = 0.95f;
                }
                fArr2[0] = f7;
                animatorArr[0] = ObjectAnimator.ofFloat(viewFindViewById, "scaleX", fArr2);
                animatorArr[1] = ObjectAnimator.ofFloat(viewFindViewById, "scaleY", f7);
                animatorArr[2] = ObjectAnimator.ofFloat(view, "scaleX", f7);
                animatorArr[3] = ObjectAnimator.ofFloat(view, "scaleY", f7);
                float[] fArr3 = new float[1];
                fArr3[0] = true != z6 ? 0.0f : -10.0f;
                animatorArr[4] = ObjectAnimator.ofFloat(view, "X", fArr3);
                animatorSet.playTogether(animatorArr);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(duration, duration2, animatorSet);
                animatorSet2.setInterpolator(com.google.android.libraries.navigation.internal.j.a.f26773a);
                animatorSet2.start();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final synchronized void c(View view) {
        ValueAnimator duration = ValueAnimator.ofInt(view.getMeasuredWidth(), this.f37413h.e(view.getContext())).setDuration(200L);
        duration.addUpdateListener(new a(view));
        duration.start();
    }

    @Override // com.google.android.libraries.navigation.internal.mk.d
    public final void a(View view) {
        if (!this.f37417l || this.f37412g) {
            return;
        }
        this.f37412g = true;
        int i7 = this.f37418m;
        if (i7 == 3) {
            c(view);
        } else if (i7 != 4) {
            b(view);
        }
    }
}
