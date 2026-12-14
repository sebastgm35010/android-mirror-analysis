package com.google.android.libraries.navigation.internal.cj;

import android.view.View;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c f21585a;

    public a(c cVar) {
        this.f21585a = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean a(cw cwVar, Object obj, ck ckVar) {
        if (!(cwVar instanceof com.google.android.libraries.navigation.internal.mk.e) || ((com.google.android.libraries.navigation.internal.mk.e) cwVar).ordinal() != 140) {
            return false;
        }
        View view = ckVar.f28817c;
        if (!(view instanceof View)) {
            return false;
        }
        this.f21585a.a(obj, view, ckVar);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean b(cw cwVar, ck ckVar) {
        if (!(cwVar instanceof com.google.android.libraries.navigation.internal.mk.e) || ((com.google.android.libraries.navigation.internal.mk.e) cwVar).ordinal() != 140) {
            return false;
        }
        View view = ckVar.f28817c;
        if (!(view instanceof View)) {
            return false;
        }
        this.f21585a.a(null, view, ckVar);
        return true;
    }
}
