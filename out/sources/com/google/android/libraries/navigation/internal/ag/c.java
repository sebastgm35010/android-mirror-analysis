package com.google.android.libraries.navigation.internal.ag;

import android.view.View;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cs;

/* JADX INFO: loaded from: classes4.dex */
final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f20199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f20200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ck f20201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ f f20202d;

    public c(f fVar, View view, Object obj, ck ckVar) {
        this.f20199a = view;
        this.f20200b = obj;
        this.f20201c = ckVar;
        this.f20202d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n nVar = this.f20202d.f20208b;
        View view2 = this.f20199a;
        com.google.android.libraries.navigation.internal.jp.e eVarH = com.google.android.libraries.navigation.internal.jn.d.h(nVar, view);
        com.google.android.libraries.navigation.internal.jo.a aVar = com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK;
        com.google.android.libraries.navigation.internal.jn.d.f(aVar, view2, eVarH);
        Object obj = this.f20200b;
        boolean z6 = true;
        if (obj instanceof View.OnClickListener) {
            if (this.f20201c.f28824j != null) {
                ((View.OnClickListener) obj).onClick(view);
            }
        } else if (obj instanceof cs.b) {
            cs csVar = this.f20201c.f28824j;
            if (csVar != null) {
                ((cs.b) obj).b(csVar, view);
            }
        } else {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.jn.d.f(aVar, this.f20199a, null);
        if (!z6) {
            throw new RuntimeException("Can't apply method to an unsupported type.");
        }
    }
}
