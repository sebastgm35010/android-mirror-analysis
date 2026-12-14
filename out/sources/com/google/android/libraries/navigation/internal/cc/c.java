package com.google.android.libraries.navigation.internal.cc;

import android.R;
import android.app.Dialog;
import android.view.View;
import com.google.android.libraries.navigation.internal.cd.d;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cq;
import com.google.android.libraries.navigation.internal.mk.cs;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements cs.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f21550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.cg.b f21551b;

    public final void a() {
        Dialog dialog = this.f21550a;
        if (dialog != null) {
            dialog.dismiss();
            this.f21550a = null;
            this.f21551b = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cs.b
    public final /* bridge */ /* synthetic */ void b(cs csVar, View view) {
        a();
        cq cqVarC = ck.j(view).f28821g.l().c(new d(), null);
        View viewA = cqVarC.a();
        com.google.android.libraries.navigation.internal.ch.a aVarC = com.google.android.libraries.navigation.internal.ch.a.c((com.google.android.libraries.navigation.internal.cg.c) csVar, new a(this));
        this.f21551b = aVarC;
        cqVarC.c(aVarC);
        Dialog dialog = new Dialog(view.getContext(), R.style.Theme.Holo.Light.Dialog.NoActionBar.MinWidth);
        this.f21550a = dialog;
        dialog.requestWindowFeature(1);
        this.f21550a.setContentView(viewA);
        this.f21550a.setOnDismissListener(new b(cqVarC));
        this.f21550a.show();
    }
}
