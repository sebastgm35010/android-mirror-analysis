package com.google.android.libraries.navigation.internal.mk;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class cm implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f28827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f28828b;

    public cm(View view, Object obj) {
        this.f28827a = view;
        this.f28828b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        cs csVarK = ck.k(this.f28827a);
        if (csVarK != null) {
            ((cs.b) this.f28828b).b(csVarK, this.f28827a);
        }
    }
}
