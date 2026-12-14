package com.google.android.libraries.navigation.internal.af;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.jp.h;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f19007a;

    public a(h hVar) {
        this.f19007a = hVar;
    }

    public static final void b(View view) {
        int i7 = c.f19012a;
        c cVar = (c) view.getTag(i7);
        if (cVar != null) {
            view.setTag(i7, null);
            cVar.b();
            c.a(view);
            view.removeOnAttachStateChangeListener(cVar);
        }
    }

    public final void a(View view) {
        int i7 = c.f19012a;
        c cVar = (c) view.getTag(i7);
        if (cVar == null) {
            c cVar2 = new c(view, this.f19007a);
            view.setTag(i7, cVar2);
            view.addOnAttachStateChangeListener(cVar2);
            if (ViewCompat.isAttachedToWindow(view)) {
                cVar2.onViewAttachedToWindow(view);
            }
            cVar = cVar2;
        }
        cVar.f19013b = false;
    }
}
