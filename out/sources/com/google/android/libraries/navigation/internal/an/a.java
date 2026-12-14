package com.google.android.libraries.navigation.internal.an;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import com.google.android.libraries.navigation.internal.hp.s;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mu.ap;

/* JADX INFO: loaded from: classes4.dex */
final class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f20307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ck f20308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f20309c;

    public a(View view, ck ckVar, c cVar) {
        this.f20307a = view;
        this.f20308b = ckVar;
        this.f20309c = cVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.f20307a.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f20308b.o(c.f20322b, null);
        ap apVar = this.f20309c.f20324c;
        View view = this.f20307a;
        view.setTranslationX(apVar.a(view.getContext()));
        ap apVar2 = this.f20309c.f20326e;
        View view2 = this.f20307a;
        view2.setTranslationY(apVar2.a(view2.getContext()));
        this.f20307a.setScaleX(1.0f);
        this.f20307a.setScaleY(1.0f);
        this.f20307a.setAlpha(1.0f);
        View view3 = this.f20307a;
        s.d(view3);
        view3.setRotation(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = this.f20307a.animate().translationX(this.f20309c.f20325d.a(this.f20307a.getContext())).translationY(this.f20309c.f20327f.a(this.f20307a.getContext())).scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
        s.d(this.f20307a);
        viewPropertyAnimatorAlpha.rotation(0.0f).setDuration(this.f20309c.f20335n).setInterpolator(this.f20309c.f20334m).setStartDelay(this.f20309c.f20336o).start();
        return true;
    }
}
