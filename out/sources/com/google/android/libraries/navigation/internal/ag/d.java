package com.google.android.libraries.navigation.internal.ag;

import android.view.View;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.ju.ac;
import com.google.android.libraries.navigation.internal.yw.ao;

/* JADX INFO: loaded from: classes4.dex */
final class d implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f20203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f20204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ f f20205c;

    public d(f fVar, View view, Object obj) {
        this.f20203a = view;
        this.f20204b = obj;
        this.f20205c = fVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean z6;
        com.google.android.libraries.navigation.internal.jp.d dVarA;
        ab abVarC = com.google.android.libraries.navigation.internal.jn.d.c(view);
        com.google.android.libraries.navigation.internal.jp.e eVarD = com.google.android.libraries.navigation.internal.jp.e.f26927a;
        if (abVarC != null && !abVarC.equals(ab.f26943c) && (dVarA = com.google.android.libraries.navigation.internal.jn.d.a(view)) != null) {
            eVarD = this.f20205c.f20208b.d(dVarA, new ac(ao.LONG_PRESS), abVarC);
        }
        View view2 = this.f20203a;
        com.google.android.libraries.navigation.internal.jo.a aVar = com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK;
        com.google.android.libraries.navigation.internal.jn.d.f(aVar, view2, eVarD);
        Object obj = this.f20204b;
        if (obj instanceof View.OnLongClickListener) {
            ((View.OnLongClickListener) obj).onLongClick(view);
            z6 = true;
        } else {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.jn.d.f(aVar, this.f20203a, null);
        return z6;
    }
}
