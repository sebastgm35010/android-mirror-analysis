package com.google.android.libraries.navigation.internal.mk;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes4.dex */
final class k implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f28880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ck f28881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f28882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f28883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewTreeObserver f28884e;

    public k(c cVar, ck ckVar) {
        this.f28880a = cVar;
        this.f28881b = ckVar;
        View view = ckVar.f28817c;
        this.f28882c = view;
        view.addOnAttachStateChangeListener(this);
        if (view.getWindowToken() != null) {
            onViewAttachedToWindow(null);
            this.f28883d = true;
        } else {
            onViewDetachedFromWindow(null);
            this.f28883d = false;
        }
    }

    public final void a() {
        this.f28882c.removeOnAttachStateChangeListener(this);
        onViewDetachedFromWindow(null);
        this.f28881b.o(m.f28891c, null);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a();
        this.f28880a.a(this.f28882c, !this.f28883d);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ViewTreeObserver viewTreeObserver = this.f28882c.getViewTreeObserver();
        this.f28884e = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewTreeObserver viewTreeObserver = this.f28884e;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.f28884e.removeOnPreDrawListener(this);
        }
        this.f28884e = null;
    }
}
