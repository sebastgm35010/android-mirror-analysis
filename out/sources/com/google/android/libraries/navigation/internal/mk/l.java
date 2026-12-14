package com.google.android.libraries.navigation.internal.mk;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes4.dex */
final class l implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ck f28885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f28886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f28887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewTreeObserver f28888d;

    public l(d dVar, ck ckVar) {
        this.f28887c = dVar;
        this.f28885a = ckVar;
        View view = ckVar.f28817c;
        this.f28886b = view;
        view.addOnAttachStateChangeListener(this);
        if (view.getWindowToken() != null) {
            onViewAttachedToWindow(null);
        } else {
            onViewDetachedFromWindow(null);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.f28887c.a(this.f28886b);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ViewTreeObserver viewTreeObserver = this.f28886b.getViewTreeObserver();
        this.f28888d = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewTreeObserver viewTreeObserver = this.f28888d;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.f28888d.removeOnPreDrawListener(this);
        }
        this.f28888d = null;
    }
}
