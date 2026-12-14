package com.google.android.libraries.navigation.internal.an;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.libraries.navigation.internal.hp.s;
import com.google.android.libraries.navigation.internal.mk.bq;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c f20338a;

    public d(c cVar) {
        this.f20338a = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean a(cw cwVar, Object obj, ck ckVar) {
        if (!(cwVar instanceof com.google.android.libraries.navigation.internal.ah.c) || ((com.google.android.libraries.navigation.internal.ah.c) cwVar).ordinal() != 6) {
            return false;
        }
        View view = ckVar.f28817c;
        if (!(view instanceof View)) {
            return false;
        }
        if (obj != null && obj != c.f20321a) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            bq bqVar = c.f20322b;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = (ViewTreeObserver.OnPreDrawListener) ckVar.l(bqVar);
            if (onPreDrawListener != null) {
                view.getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
            }
            a aVar = new a(view, ckVar, cVar);
            view.getViewTreeObserver().addOnPreDrawListener(aVar);
            ckVar.o(bqVar, aVar);
            return true;
        }
        view.animate().cancel();
        c cVar2 = c.f20321a;
        view.setTranslationX(cVar2.f20324c.a(view.getContext()));
        view.setTranslationY(cVar2.f20326e.a(view.getContext()));
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
        s.d(view);
        view.setRotation(0.0f);
        bq bqVar2 = c.f20322b;
        ViewTreeObserver.OnPreDrawListener onPreDrawListener2 = (ViewTreeObserver.OnPreDrawListener) ckVar.l(bqVar2);
        if (onPreDrawListener2 == null) {
            return true;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener2);
        ckVar.o(bqVar2, null);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean b(cw cwVar, ck ckVar) {
        return false;
    }
}
