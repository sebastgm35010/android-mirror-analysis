package com.google.android.libraries.navigation;

import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.wf.fg;

/* JADX INFO: loaded from: classes4.dex */
final class ap implements com.google.android.libraries.navigation.internal.oq.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ NavigationView f5733a;

    public ap(NavigationView navigationView) {
        this.f5733a = navigationView;
    }

    @Override // com.google.android.libraries.navigation.internal.oq.n
    public final void i(com.google.android.libraries.navigation.internal.oq.w wVar) {
        if (wVar instanceof com.google.android.libraries.navigation.internal.oq.z) {
            bd bdVar = (bd) wVar.a(bd.class);
            fg fgVar = this.f5733a.f5621j;
            if (fgVar == null || bdVar == null) {
                return;
            }
            fgVar.k(bdVar);
        }
    }
}
