package com.google.android.libraries.navigation.internal.cc;

import android.content.DialogInterface;
import com.google.android.libraries.navigation.internal.mk.cq;

/* JADX INFO: loaded from: classes4.dex */
final class b implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cq f21549a;

    public b(cq cqVar) {
        this.f21549a = cqVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f21549a.e();
    }
}
