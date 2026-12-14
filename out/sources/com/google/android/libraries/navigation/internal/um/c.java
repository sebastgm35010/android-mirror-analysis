package com.google.android.libraries.navigation.internal.um;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.libraries.navigation.internal.mk.be;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.mk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f37621a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.um.c");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f37622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f37623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final be f37624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnimatedVectorDrawableCompat f37625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f37626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AnimatedVectorDrawableCompat f37627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f37628h = false;

    public c(Handler handler, Context context, be beVar, AnimatedVectorDrawableCompat animatedVectorDrawableCompat, AnimatedVectorDrawableCompat animatedVectorDrawableCompat2, Runnable runnable) {
        this.f37622b = handler;
        this.f37623c = context;
        this.f37624d = beVar;
        this.f37625e = animatedVectorDrawableCompat;
        this.f37627g = animatedVectorDrawableCompat2;
        this.f37626f = runnable;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.c
    public final void a(View view, boolean z6) {
        if (this.f37628h) {
            return;
        }
        this.f37628h = true;
        TextView textView = (TextView) be.a(view, j.f37634c);
        if (textView == null) {
            this.f37626f.run();
            ((com.google.android.libraries.navigation.internal.ye.h) f37621a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1885)).p("TextView not found. Cannot perform animation.");
            return;
        }
        View viewA = be.a(view, j.f37633b);
        if (viewA == null) {
            this.f37626f.run();
            ((com.google.android.libraries.navigation.internal.ye.h) f37621a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1884)).p("IconView not found. Cannot perform animation.");
            return;
        }
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat = this.f37625e;
        if (animatedVectorDrawableCompat == null) {
            this.f37626f.run();
            ((com.google.android.libraries.navigation.internal.ye.h) f37621a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1883)).p("IconAnimator not found. Cannot perform animation.");
            return;
        }
        ((ImageView) viewA).setImageDrawable(animatedVectorDrawableCompat);
        this.f37625e.registerAnimationCallback(new a(this));
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat2 = this.f37627g;
        if (animatedVectorDrawableCompat2 == null) {
            this.f37626f.run();
            ((com.google.android.libraries.navigation.internal.ye.h) f37621a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1882)).p("BackgroundAnimator not found. Cannot perform animation.");
        } else {
            view.setBackground(animatedVectorDrawableCompat2);
            this.f37627g.registerAnimationCallback(new b(this, textView, view, viewA));
            this.f37627g.start();
        }
    }
}
