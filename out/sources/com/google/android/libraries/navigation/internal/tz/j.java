package com.google.android.libraries.navigation.internal.tz;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.android.libraries.navigation.internal.yc.em;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.libraries.navigation.internal.mk.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f37147c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.tz.j");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f37148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f37149b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AnimatorSet f37150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37151e;

    public j(k kVar) {
        AnimatorSet animatorSet = new AnimatorSet();
        Handler handler = new Handler(Looper.getMainLooper());
        this.f37149b = kVar;
        this.f37150d = animatorSet;
        this.f37148a = handler;
        this.f37151e = false;
    }

    private final synchronized void b(View view) {
        if (this.f37151e) {
            this.f37149b.a();
            return;
        }
        this.f37151e = true;
        View viewFindViewById = view.findViewById(com.google.android.libraries.navigation.internal.ef.d.f23782o);
        if (viewFindViewById == null) {
            this.f37149b.a();
            ((com.google.android.libraries.navigation.internal.ye.h) f37147c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1863)).p("Layout is badly formed. Cannot perform animation.");
            return;
        }
        View viewFindViewById2 = view.findViewById(com.google.android.libraries.navigation.internal.ef.d.f23783p);
        if (viewFindViewById2 == null) {
            this.f37149b.a();
            ((com.google.android.libraries.navigation.internal.ye.h) f37147c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1862)).p("Layout is badly formed. Cannot perform animation.");
            return;
        }
        em emVar = new em();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("translationY", 0.0f, view.getHeight()));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(com.google.android.libraries.navigation.internal.j.a.f26775c);
        objectAnimatorOfPropertyValuesHolder.setStartDelay(0L);
        objectAnimatorOfPropertyValuesHolder.setDuration(100L);
        objectAnimatorOfPropertyValuesHolder.addListener(new i(this, viewFindViewById, viewFindViewById2));
        emVar.h(objectAnimatorOfPropertyValuesHolder);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("translationY", view.getHeight(), 0.0f));
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(com.google.android.libraries.navigation.internal.j.a.f26773a);
        objectAnimatorOfPropertyValuesHolder2.setStartDelay(0L);
        objectAnimatorOfPropertyValuesHolder2.setDuration(250L);
        emVar.h(objectAnimatorOfPropertyValuesHolder2);
        this.f37150d.playSequentially(emVar.g());
        this.f37150d.addListener(new h(this));
        this.f37150d.start();
    }

    @Override // com.google.android.libraries.navigation.internal.mk.c
    public final void a(View view, boolean z6) {
        b(view);
    }
}
