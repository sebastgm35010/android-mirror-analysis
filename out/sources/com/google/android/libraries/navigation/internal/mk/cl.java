package com.google.android.libraries.navigation.internal.mk;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class cl implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f28825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f28826b;

    public cl(View view, Object obj) {
        this.f28825a = view;
        this.f28826b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (ck.k(this.f28825a) != null) {
            ((View.OnClickListener) this.f28826b).onClick(this.f28825a);
        }
    }
}
