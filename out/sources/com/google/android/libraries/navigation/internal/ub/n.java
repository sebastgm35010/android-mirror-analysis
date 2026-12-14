package com.google.android.libraries.navigation.internal.ub;

import android.view.View;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class n implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ q f37316a;

    public n(q qVar) {
        this.f37316a = qVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        q qVar = this.f37316a;
        qVar.f37320b.b(qVar.f37341w);
        q qVar2 = this.f37316a;
        p pVar = qVar2.A;
        ar.q(pVar);
        t tVar = qVar2.f37321c;
        tVar.f37360e = pVar;
        tVar.a();
        tVar.b();
        tVar.f37356a.l(tVar.f37359d);
        pVar.a(tVar.f37357b);
        pVar.b(tVar.f37358c);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        t tVar = this.f37316a.f37321c;
        tVar.f37356a.u(tVar.f37359d);
        tVar.f37360e = null;
        q qVar = this.f37316a;
        qVar.f37320b.c(qVar.f37341w);
    }
}
