package com.google.android.libraries.navigation.internal.r;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class y implements com.google.android.libraries.navigation.internal.mk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f33956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ float f33957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ float f33958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f33959d;

    public y(int i7, float f7, float f8, int i8) {
        this.f33956a = i7;
        this.f33957b = f7;
        this.f33958c = f8;
        this.f33959d = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.c
    public final void a(View view, boolean z6) {
        if (!z6 && view.getVisibility() != this.f33956a) {
            view.animate().alpha(this.f33957b).scaleX(this.f33958c).scaleY(this.f33958c).setInterpolator(com.google.android.libraries.navigation.internal.j.a.f26773a).setDuration(this.f33959d).setListener(new x(this, view)).start();
        } else {
            view.animate().cancel();
            b(view);
        }
    }

    public final void b(View view) {
        view.setVisibility(this.f33956a);
        view.setAlpha(this.f33957b);
        view.setScaleX(this.f33958c);
        view.setScaleY(this.f33958c);
    }
}
